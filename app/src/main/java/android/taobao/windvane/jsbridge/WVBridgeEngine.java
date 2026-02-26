package android.taobao.windvane.jsbridge;

import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import java.io.Serializable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17370c;

/* loaded from: classes3.dex */
public class WVBridgeEngine implements Serializable {
    private static final String FAILURE_CALLBACK_PREFIX = "javascript:window.__windvane__&&window.__windvane__.onFailure&&window.__windvane__.onFailure";
    private static final String SUCCESS_CALLBACK_PREFIX = "javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess";
    public static final String WINDVANE_CORE_JS = "(function(f){try{if(f.__windvane__.nativeCall){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"})},k)}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);";
    private static final ExecutorService sExecutors = Executors.newFixedThreadPool(5);
    private InterfaceC17370c mWebview;

    /* renamed from: android.taobao.windvane.jsbridge.WVBridgeEngine$a */
    public class C0354a implements IExtJsApiSuccessCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f953a;

        /* renamed from: android.taobao.windvane.jsbridge.WVBridgeEngine$a$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f955a;

            public a(String str) {
                this.f955a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                WVBridgeEngine.this.mWebview.evaluateJavascript(this.f955a);
            }
        }

        /* renamed from: android.taobao.windvane.jsbridge.WVBridgeEngine$a$b */
        public class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f957a;

            public b(String str) {
                this.f957a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                WVBridgeEngine.this.mWebview.evaluateJavascript(this.f957a);
            }
        }

        public C0354a(String str) {
            this.f953a = str;
        }

        @Override // android.taobao.windvane.jsbridge.IJsApiSucceedCallBack
        public void succeed(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "{}";
            }
            WVBridgeEngine.this.runOnUiThread(new b(WVBridgeEngine.this.getCallbackJs(true, this.f953a, WVBridgeEngine.this.formatJsonString(str))));
        }

        @Override // android.taobao.windvane.jsbridge.IExtJsApiSuccessCallBack
        public void successAndKeepAlive(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "{}";
            }
            WVBridgeEngine.this.runOnUiThread(new a("javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess('" + this.f953a + "','" + WVBridgeEngine.this.formatJsonString(str) + "', true);"));
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.WVBridgeEngine$b */
    public class C0355b implements IJsApiFailedCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f959a;

        /* renamed from: android.taobao.windvane.jsbridge.WVBridgeEngine$b$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f961a;

            public a(String str) {
                this.f961a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                WVBridgeEngine.this.mWebview.evaluateJavascript(this.f961a);
            }
        }

        public C0355b(String str) {
            this.f959a = str;
        }

        @Override // android.taobao.windvane.jsbridge.IJsApiFailedCallBack
        public void fail(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "{}";
            }
            WVBridgeEngine.this.runOnUiThread(new a(WVBridgeEngine.this.getCallbackJs(false, this.f959a, WVBridgeEngine.this.formatJsonString(str))));
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.WVBridgeEngine$c */
    public class RunnableC0356c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallMethodContext f963a;

        /* renamed from: b */
        public final /* synthetic */ String f964b;

        public RunnableC0356c(WVCallMethodContext wVCallMethodContext, String str) {
            this.f963a = wVCallMethodContext;
            this.f964b = str;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchMethodException, SecurityException {
            WVJsBridge.getInstance().callMethod(this.f963a, this.f964b);
        }
    }

    public WVBridgeEngine(InterfaceC17370c interfaceC17370c) {
        this.mWebview = interfaceC17370c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatJsonString(String str) {
        if (str.contains("\u2028")) {
            try {
                str = str.replace("\u2028", "\\u2028");
            } catch (Exception unused) {
            }
        }
        if (str.contains("\u2029")) {
            try {
                str = str.replace("\u2029", "\\u2029");
            } catch (Exception unused2) {
            }
        }
        return str.replace("\\", "\\\\").replace("'", "\\'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCallbackJs(boolean z11, String str, String str2) {
        if (z11) {
            return "javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess('" + str + "','" + str2 + "');";
        }
        return "javascript:window.__windvane__&&window.__windvane__.onFailure&&window.__windvane__.onFailure('" + str + "','" + str2 + "');";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnUiThread(Runnable runnable) {
        try {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                runnable.run();
                return;
            }
            InterfaceC17370c interfaceC17370c = this.mWebview;
            if (interfaceC17370c != null) {
                interfaceC17370c.getView().post(runnable);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @JavascriptInterface
    @com.p125uc.webview.export.JavascriptInterface
    public void nativeCall(String str, String str2, String str3, String str4) throws JSONException {
        WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit == null || strArrSplit.length != 2) {
            WVResult wVResult = new WVResult();
            wVResult.setResult(WVResult.NO_METHOD);
            new WVCallBackContext(this.mWebview, str3, "", "", null, null).error(wVResult);
            return;
        }
        wVCallMethodContext.objectName = strArrSplit[0];
        wVCallMethodContext.methodName = strArrSplit[1];
        wVCallMethodContext.webview = this.mWebview;
        wVCallMethodContext.token = str3;
        wVCallMethodContext.params = str2;
        if (TextUtils.isEmpty(str2)) {
            wVCallMethodContext.params = "{}";
        }
        AbstractC14671l.m51727i("WVJsBridge", "new bridge, reqId=[" + str3 + "]");
        wVCallMethodContext.succeedCallBack = new C0354a(str3);
        wVCallMethodContext.failedCallBack = new C0355b(str3);
        sExecutors.submit(new RunnableC0356c(wVCallMethodContext, str4));
    }

    @JavascriptInterface
    @com.p125uc.webview.export.JavascriptInterface
    public String version() {
        AbstractC14671l.m51722d("WVJSPlugin", "WVJSPlugin __windvane__ version 8.5.0");
        return "8.5.0";
    }

    @JavascriptInterface
    @com.p125uc.webview.export.JavascriptInterface
    public String windVaneCoreJs() {
        return WINDVANE_CORE_JS;
    }
}
