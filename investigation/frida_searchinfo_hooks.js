/*
 * AliExpress searchInfo tracing hooks
 *
 * IMPORTANT (jadx naming):
 * - Use names from comments like "renamed from: x" / "renamed from: o"
 *   because synthetic names like m28116x/m20734o may differ across builds.
 */

Java.perform(function () {
  var Log = Java.use('android.util.Log');
  var Throwable = Java.use('java.lang.Throwable');

  function stack() {
    return Log.getStackTraceString(Throwable.$new());
  }

  function safeToString(v) {
    try {
      if (v === null || v === undefined) return 'null';
      return v.toString();
    } catch (e) {
      return '<toString failed: ' + e + '>';
    }
  }

  function hasSearchInfo(s) {
    if (!s) return false;
    return s.indexOf('searchInfo') >= 0 || s.indexOf('search_info') >= 0;
  }

  // ---------------------------------------------------------
  // 1) SearchResultInterceptor.x(Map): log requestParams + stack
  // ---------------------------------------------------------
  try {
    var Interceptor = Java.use('com.aliexpress.aer.search.SearchResultInterceptor');

    // Primary: original name from JADX comment: "renamed from: x"
    if (Interceptor.x) {
      Interceptor.x.overload('java.util.Map').implementation = function (m) {
        console.log('\n[SearchResultInterceptor.x(Map)] params=' + safeToString(m));
        console.log(stack());
        return this.x(m);
      };
      console.log('[+] Hooked SearchResultInterceptor.x(Map)');
    } else {
      console.log('[-] SearchResultInterceptor.x not found, trying synthetic fallback');
      // Fallback for different decompilation/build
      var hooked = false;
      Interceptor.class.getDeclaredMethods().forEach(function (mm) {
        var n = mm.getName();
        if (n.indexOf('m') === 0 && n.indexOf('x') >= 0) {
          try {
            Interceptor[n].overload('java.util.Map').implementation = function (m) {
              console.log('\n[SearchResultInterceptor.' + n + '(Map)] params=' + safeToString(m));
              console.log(stack());
              return this[n](m);
            };
            console.log('[+] Hooked fallback SearchResultInterceptor.' + n + '(Map)');
            hooked = true;
          } catch (_) {}
        }
      });
      if (!hooked) console.log('[-] Could not hook SearchResultInterceptor map-builder method');
    }
  } catch (e) {
    console.log('[-] Hook #1 failed: ' + e);
  }

  // ---------------------------------------------------------
  // 2) MixerArgs$Builder.o(String): dump payload JSON + stack
  // ---------------------------------------------------------
  try {
    var Builder = Java.use('com.aliexpress.aer.core.mixer.experimental.view.MixerArgs$Builder');

    // Primary: original name from JADX comment: "renamed from: o"
    if (Builder.o) {
      Builder.o.overload('java.lang.String').implementation = function (s) {
        if (hasSearchInfo(s)) {
          console.log('\n[MixerArgs$Builder.o(String)] payload=' + s);
          console.log(stack());
        }
        return this.o(s);
      };
      console.log('[+] Hooked MixerArgs$Builder.o(String)');
    } else {
      console.log('[-] MixerArgs$Builder.o not found, trying synthetic fallback');
      if (Builder.m20734o) {
        Builder.m20734o.overload('java.lang.String').implementation = function (s) {
          if (hasSearchInfo(s)) {
            console.log('\n[MixerArgs$Builder.m20734o(String)] payload=' + s);
            console.log(stack());
          }
          return this.m20734o(s);
        };
        console.log('[+] Hooked fallback MixerArgs$Builder.m20734o(String)');
      } else {
        console.log('[-] Could not hook MixerArgs$Builder JSON setter');
      }
    }
  } catch (e) {
    console.log('[-] Hook #2 failed: ' + e);
  }

  // ---------------------------------------------------------
  // 3) fastjson JSON.toJSONString(Object): find producing object types
  // ---------------------------------------------------------
  try {
    var JSON = Java.use('com.alibaba.fastjson.JSON');
    JSON.toJSONString.overload('java.lang.Object').implementation = function (obj) {
      var out = this.toJSONString(obj);
      if (hasSearchInfo(out)) {
        var cls = 'null';
        try {
          cls = obj ? obj.getClass().getName() : 'null';
        } catch (_) {}
        console.log('\n[JSON.toJSONString(Object)] class=' + cls);
        console.log('[JSON] ' + out);
        console.log(stack());
      }
      return out;
    };
    console.log('[+] Hooked JSON.toJSONString(Object)');
  } catch (e) {
    console.log('[-] Hook #3 failed: ' + e);
  }

  // ---------------------------------------------------------
  // 4) OkHttp outbound body capture: look for searchInfo/search_info
  // ---------------------------------------------------------
  try {
    var Buffer = Java.use('okio.Buffer');
    var RequestBody = Java.use('okhttp3.RequestBody');

    RequestBody.writeTo.overload('okio.BufferedSink').implementation = function (sink) {
      // Clone body by writing into our own Buffer first
      var clone = Buffer.$new();
      this.writeTo(clone);
      var body = '';
      try {
        body = clone.readUtf8();
      } catch (_) {
        body = '<non-utf8 or consumed body>';
      }

      if (hasSearchInfo(body)) {
        console.log('\n[okhttp3.RequestBody.writeTo] body=' + body);
        console.log(stack());
      }

      // Preserve original behavior: write again to real sink
      // (works for repeatable bodies; if crash appears, disable this hook and use interceptor-level hook)
      try {
        var replay = Buffer.$new();
        replay.writeUtf8(body);
        sink.write(replay, replay.size());
      } catch (e) {
        console.log('[-] writeTo replay issue: ' + e);
      }
    };
    console.log('[+] Hooked okhttp3.RequestBody.writeTo(BufferedSink)');
  } catch (e) {
    console.log('[-] Hook #4 failed: ' + e);
  }

  console.log('[*] searchInfo hooks installed');
});
