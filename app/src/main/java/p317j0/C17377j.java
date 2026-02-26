package p317j0;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.taobao.windvane.config.C0302b;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.HashMap;
import p142d0.C13871d;
import p202f.AbstractC14329k;
import p203f0.AbstractC14332b;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p479p.C19995a;
import p502q.C20327n;
import p502q.InterfaceC20317d;

/* renamed from: j0.j */
/* loaded from: classes3.dex */
public class C17377j extends WebViewClient {

    /* renamed from: a */
    public Context f50332a;

    /* renamed from: b */
    public boolean f50333b;

    /* renamed from: c */
    public String f50334c = null;

    /* renamed from: d */
    public long f50335d = 0;

    /* renamed from: e */
    public WebViewClient f50336e = null;

    /* renamed from: j0.j$a */
    public class a implements ValueCallback {

        /* renamed from: a */
        public final /* synthetic */ String f50337a;

        public a(String str) {
            this.f50337a = str;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            if (C20327n.getPerformanceMonitor() != null) {
                C20327n.getPerformanceMonitor().didPagePerformanceInfo(this.f50337a, str);
                C20327n.getPerformanceMonitor().didPageFinishLoadAtTime(this.f50337a, C17377j.this.f50335d);
            }
        }
    }

    /* renamed from: j0.j$b */
    public class b implements ValueCallback {

        /* renamed from: a */
        public final /* synthetic */ WVWebView f50339a;

        public b(WVWebView wVWebView) {
            this.f50339a = wVWebView;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            AbstractC14671l.m51727i("WVJsBridge", "has windvane :" + str);
            if ("false".equals(str)) {
                this.f50339a.loadUrl("javascript:(function(f){try{if(f.__windvane__.nativeCall){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"})},k)}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);");
            }
        }
    }

    public C17377j(Context context) {
        this.f50332a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        AbstractC14671l.m51727i("WVWebViewClient", "onPageFinished : " + str);
        this.f50335d = System.currentTimeMillis();
        if (!this.f50333b && webView.getVisibility() == 4) {
            this.f50333b = false;
            webView.setVisibility(0);
        }
        super.onPageFinished(webView, str);
        if (webView instanceof WVWebView) {
            ((WVWebView) webView).m1119l(str, "onPageFinished");
        }
        if (webView instanceof InterfaceC17370c) {
            InterfaceC17370c interfaceC17370c = (InterfaceC17370c) webView;
            C13871d.m49175c().m49179e(1002, interfaceC17370c, str, new Object[0]);
            C19995a.m64256b().m64257a(interfaceC17370c, str);
        }
        WVWebView wVWebView = (WVWebView) webView;
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51737s("WVWebViewClient", "Page finish: " + str);
        }
        wVWebView.m1117j(401, null);
        wVWebView.fireEvent("WindVaneReady", String.format("{'version':'%s'}", "8.5.0"));
        wVWebView.evaluateJavascript("(function(p){if(!p||!p.timing)return;var t=p.timing,s=t.navigationStart,sc=t.secureConnectionStart,dc=t.domComplete,lee=t.loadEventEnd;return JSON.stringify({dns:t.domainLookupEnd-t.domainLookupStart,c:t.connectEnd-t.connectStart,scs:sc>0?sc-s:0,req:t.requestStart-s,rps:t.responseStart-s,rpe:t.responseEnd-s,dl:t.domLoading-s,dcl:t.domContentLoadedEventEnd-s,dc:dc>0?dc-s:0,lee:lee>0?lee-s:0})})(window.performance)", new a(str));
        wVWebView.evaluateJavascript("javascript:(function(f){if(f.__windvane__.call) return true; else return false})(window)", new b(wVWebView));
        WebViewClient webViewClient = this.f50336e;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f50333b = false;
        if (webView instanceof InterfaceC17370c) {
            C13871d.m49175c().m49179e(1001, (InterfaceC17370c) webView, str, bitmap);
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51727i("WVWebViewClient", "onPageStarted : " + str);
        }
        this.f50334c = str;
        ((WVWebView) webView).m1117j(400, null);
        if (C20327n.getPerformanceMonitor() != null) {
            C20327n.getPerformanceMonitor().didPageStartLoadAtTime(str, System.currentTimeMillis());
        }
        WVJsBridge.getInstance().tryToRunTailBridges();
        WebViewClient webViewClient = this.f50336e;
        if (webViewClient != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51722d("WVWebViewClient", "Receive error, code: " + i11 + "; desc: " + str + "; url: " + str2);
        }
        if ((webView instanceof InterfaceC17370c) && C13871d.m49175c().m49179e(1005, (InterfaceC17370c) webView, str2, Integer.valueOf(i11), str, str2).f41218a) {
            return;
        }
        String url = webView.getUrl();
        if (url == null || url.equals(str2)) {
            HashMap map = new HashMap(2);
            map.put("cause", str + " [" + i11 + "]");
            map.put("url", str2);
            ((WVWebView) webView).m1117j(SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY, map);
            this.f50333b = true;
            webView.setVisibility(4);
        }
        if (C20327n.getErrorMonitor() != null) {
            InterfaceC20317d errorMonitor = C20327n.getErrorMonitor();
            if (url == null) {
                url = str2;
            }
            errorMonitor.didOccurNativeError(url, i11, str);
        }
        WebViewClient webViewClient = this.f50336e;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, i11, str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String string = sslError.toString();
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51722d("WVWebViewClient", "onReceivedSslError  url: " + sslError.getUrl() + "errorMsg:" + string);
        }
        String url = webView.getUrl();
        if (webView instanceof InterfaceC17370c) {
            C13871d.m49175c().m49179e(1006, (InterfaceC17370c) webView, url, string);
        }
        if (C20327n.getErrorMonitor() != null) {
            C20327n.getErrorMonitor().didOccurNativeError(url, 1006, string);
        }
        WebViewClient webViewClient = this.f50336e;
        if (webViewClient != null) {
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0126  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView r8, java.lang.String r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p317j0.C17377j.shouldInterceptRequest(android.webkit.WebView, java.lang.String):android.webkit.WebResourceResponse");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (AbstractC14673n.m51750f(str) && AbstractC14329k.m50547b(str)) {
            String strM963b = C0302b.m962c().m963b();
            if (TextUtils.isEmpty(strM963b)) {
                HashMap map = new HashMap(2);
                map.put("cause", "ACCESS_FORBIDDEN");
                map.put("url", str);
                ((WVWebView) webView).m1117j(SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY, map);
            } else {
                webView.loadUrl(strM963b);
            }
            return true;
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51737s("WVWebViewClient", "shouldOverrideUrlLoading: " + str);
        }
        if ((webView instanceof InterfaceC17370c) && C13871d.m49175c().m49179e(1003, (InterfaceC17370c) webView, str, new Object[0]).f41218a) {
            return true;
        }
        if (str.startsWith("mailto:") || str.startsWith("tel:")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                this.f50332a.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                AbstractC14671l.m51722d("WVWebViewClient", "shouldOverrideUrlLoading: ActivityNotFoundException, url=" + str);
            }
            return true;
        }
        try {
            if (webView instanceof InterfaceC17370c) {
                AbstractC14332b.m50568b();
            }
        } catch (Exception e11) {
            AbstractC14671l.m51722d("WVWebViewClient", "shouldOverrideUrlLoading: doFilter error, " + e11.getMessage());
        }
        AbstractC14332b.m50567a();
        if (webView instanceof WVWebView) {
            ((WVWebView) webView).m1119l(str, "shouldOverrideUrlLoading");
        }
        AbstractC14671l.m51727i("WVWebViewClient", "shouldOverrideUrlLoading : " + str);
        WebViewClient webViewClient = this.f50336e;
        if (webViewClient != null) {
            return webViewClient.shouldOverrideUrlLoading(webView, str);
        }
        return false;
    }
}
