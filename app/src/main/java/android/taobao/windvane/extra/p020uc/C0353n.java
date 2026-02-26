package android.taobao.windvane.extra.p020uc;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.C0302b;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.SslErrorHandler;
import com.p125uc.webview.export.WebResourceRequest;
import com.p125uc.webview.export.WebResourceResponse;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.WebViewClient;
import com.p125uc.webview.export.extension.RenderProcessGoneDetail;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.taobao.weaver.prefetch.WMLPrefetch;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p142d0.C13871d;
import p202f.AbstractC14329k;
import p202f.C14330l;
import p203f0.AbstractC14332b;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p317j0.InterfaceC17370c;
import p479p.C19995a;
import p502q.C20314a;
import p502q.C20327n;
import p502q.InterfaceC20317d;

/* renamed from: android.taobao.windvane.extra.uc.n */
/* loaded from: classes3.dex */
public class C0353n extends WebViewClient {
    private static final String SANDBOX_TAG = "WVUCWebViewClient.sandbox";
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_SMS = "sms:";
    public static final String SCHEME_TEL = "tel:";
    private static final String TAG = "WVUCWebViewClient";
    boolean isError;
    protected WeakReference<Context> mContext;
    private Handler mRenderProcessHandler;
    public int crashCount = 0;
    private boolean useOldBridge = false;
    private Runnable mCrashCountReseter = new c();

    /* renamed from: android.taobao.windvane.extra.uc.n$a */
    public class a implements ValueCallback {

        /* renamed from: a */
        public final /* synthetic */ String f945a;

        /* renamed from: b */
        public final /* synthetic */ long f946b;

        public a(String str, long j11) {
            this.f945a = str;
            this.f946b = j11;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            if (C20327n.getPerformanceMonitor() != null) {
                C20327n.getPerformanceMonitor().didPagePerformanceInfo(this.f945a, str);
                C20327n.getPerformanceMonitor().didPageFinishLoadAtTime(this.f945a, this.f946b);
            }
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.n$b */
    public class b implements ValueCallback {

        /* renamed from: a */
        public final /* synthetic */ WebView f948a;

        public b(WebView webView) {
            this.f948a = webView;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            AbstractC14671l.m51727i("WVJsBridge", "has windvane :" + str);
            if ("false".equals(str)) {
                this.f948a.loadUrl("javascript:(function(f){try{if(f.__windvane__.nativeCall){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"})},k)}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);");
            }
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.n$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC14671l.m51722d(C0353n.SANDBOX_TAG, "crash count reset - " + C0353n.this.crashCount);
            C0353n.this.crashCount = 0;
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.n$d */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WebView f951a;

        public d(WebView webView) {
            this.f951a = webView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f951a.isDestroied()) {
                return;
            }
            this.f951a.reload();
        }
    }

    public C0353n(Context context) {
        this.mContext = new WeakReference<>(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006c -> B:55:0x0088). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.p125uc.webview.export.WebResourceResponse m1066a(com.p125uc.webview.export.WebView r11, java.lang.String r12, p142d0.C13870c r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.extra.p020uc.C0353n.m1066a(com.uc.webview.export.WebView, java.lang.String, d0.c):com.uc.webview.export.WebResourceResponse");
    }

    /* renamed from: b */
    public final void m1067b(WebView webView) {
        if (C14330l.m50551b()) {
            C14330l.m50557l();
            UCCore.clearPrecacheResources(null);
            C14330l.m50559o(false);
        }
        if (C14330l.m50552c()) {
            C14330l.m50557l();
            C14330l.m50558m();
            HashSet hashSetM50556k = C14330l.m50556k();
            if (hashSetM50556k != null) {
                HashMap map = new HashMap();
                Iterator it = hashSetM50556k.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    WebResourceResponse webResourceResponseShouldInterceptRequest = shouldInterceptRequest(webView, new WebResourceRequest(str, new HashMap()));
                    if (webResourceResponseShouldInterceptRequest != null) {
                        map.put(str, webResourceResponseShouldInterceptRequest);
                    }
                }
                if (map.size() > 0) {
                    HashMap map2 = new HashMap();
                    map2.put("maxAge", "3600");
                    map2.put("ignoreQuery", "1");
                    UCCore.precacheResources(map, map2);
                    C14330l.m50559o(true);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        AbstractC14671l.m51727i(TAG, "onPageFinished : " + str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.isError && webView.getVisibility() == 4) {
            this.isError = false;
            webView.setVisibility(0);
        }
        super.onPageFinished(webView, str);
        if (webView instanceof WVUCWebView) {
            WVUCWebView wVUCWebView = (WVUCWebView) webView;
            wVUCWebView.setCurrentUrl(str, "onPageFinished");
            wVUCWebView.onMessage(401, null);
        }
        if (webView instanceof InterfaceC17370c) {
            InterfaceC17370c interfaceC17370c = (InterfaceC17370c) webView;
            C13871d.m49175c().m49179e(1002, interfaceC17370c, str, new Object[0]);
            C19995a.m64256b().m64257a(interfaceC17370c, str);
            interfaceC17370c.fireEvent("WindVaneReady", String.format("{'version':'%s'}", "8.5.0"));
        }
        if (C20327n.getPerformanceMonitor() != null) {
            UCExtension uCExtension = webView.getUCExtension();
            C20327n.getPerformanceMonitor().didGetPageStatusCode(str, -1, uCExtension != null ? uCExtension.isLoadFromCachedPage() : false ? 72 : WVUCWebView.getFromType(), null, null, null, null, null);
        }
        webView.evaluateJavascript("(function(p){if(!p||!p.timing)return;var t=p.timing,s=t.navigationStart,sc=t.secureConnectionStart,dc=t.domComplete,les=t.loadEventStart,lee=t.loadEventEnd;return JSON.stringify({dns:t.domainLookupEnd-t.domainLookupStart,c:t.connectEnd-t.connectStart,scs:sc>0?sc-s:0,req:t.requestStart-s,rps:t.responseStart-s,rpe:t.responseEnd-s,dl:t.domLoading-s,dcl:t.domContentLoadedEventEnd-s,dc:dc>0?dc-s:0,les:les>0?les-s:0,lee:lee>0?lee-s:0})})(window.performance)", new a(str, jCurrentTimeMillis));
        AbstractC14671l.m51727i(TAG, str + " LayerType : " + webView.getLayerType());
        if (webView.getCurrentViewCoreType() == 2) {
            webView.evaluateJavascript("javascript:(function(f){if(f.__windvane__.call) return true; else return false})(window)", new b(webView));
        }
        if (WebView.getCoreType() == 1 || WebView.getCoreType() == 3) {
            AbstractC14671l.m51719a(TAG, "onPageFinished.  core type = " + WebView.getCoreType());
            C20314a.commitSuccess(C20314a.MONITOR_POINT_WEB_CORE_TYPE_BY_PV, null);
            if (C20327n.getWvMonitorInterface() != null) {
                C20327n.getWvMonitorInterface().commitCoreTypeByPV(String.valueOf(C0301a.f761b.f42357Q), "U4");
            }
        } else {
            C20314a.commitFail(C20314a.MONITOR_POINT_WEB_CORE_TYPE_BY_PV, WebView.getCoreType(), "", "");
            if (C20327n.getWvMonitorInterface() != null) {
                C20327n.getWvMonitorInterface().commitCoreTypeByPV(String.valueOf(C0301a.f761b.f42357Q), "Android");
            }
        }
        if (WebView.getCoreType() == 3) {
            if (webView.getContext() != null) {
                WVUCWebView.createStaticWebViewIfNeeded(webView.getContext());
            }
            m1067b(webView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.isError = false;
        if (C20327n.getPerformanceMonitor() != null) {
            C20327n.getPerformanceMonitor().didPageStartLoadAtTime(str, System.currentTimeMillis());
        }
        if (webView instanceof WVUCWebView) {
            C13871d.m49175c().m49179e(1001, (InterfaceC17370c) webView, str, bitmap);
            WVUCWebView wVUCWebView = (WVUCWebView) webView;
            wVUCWebView.onMessage(400, null);
            wVUCWebView.mPageStart = System.currentTimeMillis();
        }
        WVJsBridge.getInstance().tryToRunTailBridges();
        AbstractC14671l.m51722d(TAG, "onPageStarted : " + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.WebViewClient
    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51722d(TAG, "Receive error, code: " + i11 + "; desc: " + str + "; url: " + str2);
        }
        if ((webView instanceof InterfaceC17370c) && C13871d.m49175c().m49179e(1005, (InterfaceC17370c) webView, str2, Integer.valueOf(i11), str, str2).f41218a) {
            return;
        }
        String url = webView.getUrl();
        if (((i11 > -16 && i11 < 0) || i11 == -80 || i11 == -50) && (webView instanceof WVUCWebView) && (url == null || url.equals(str2))) {
            HashMap map = new HashMap(2);
            map.put("cause", str + " [" + i11 + "]");
            map.put("url", str2);
            this.isError = true;
            webView.setVisibility(4);
            ((WVUCWebView) webView).onMessage(SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY, map);
        }
        if (C20327n.getErrorMonitor() != null) {
            InterfaceC20317d errorMonitor = C20327n.getErrorMonitor();
            if (url != null) {
                str2 = url;
            }
            errorMonitor.didOccurNativeError(str2, i11, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.WebViewClient
    @SuppressLint({"NewApi"})
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String string = sslError.toString();
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51722d(TAG, "onReceivedSslError  url: " + sslError.getUrl() + "errorMsg:" + string);
        }
        String url = webView.getUrl();
        if (webView instanceof WVUCWebView) {
            HashMap map = new HashMap(2);
            map.put("cause", "SSL_ERROR");
            map.put("url", url);
            ((WVUCWebView) webView).onMessage(SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY, map);
        }
        if (webView instanceof InterfaceC17370c) {
            C13871d.m49175c().m49179e(1006, (InterfaceC17370c) webView, url, string);
        }
        if (C20327n.getErrorMonitor() != null) {
            C20327n.getErrorMonitor().didOccurNativeError(url, 1006, string);
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // com.p125uc.webview.export.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC14671l.m51722d(SANDBOX_TAG, "onRenderProcessGone webview:" + webView + ", crash:" + renderProcessGoneDetail.didCrash() + ", priority:" + renderProcessGoneDetail.rendererPriorityAtExit());
        int i11 = this.crashCount;
        if (i11 >= 5) {
            if (C20327n.getWvMonitorInterface() != null) {
                C20327n.getWvMonitorInterface().commitRenderType(webView.getUrl(), "R_Fail", C0301a.f761b.f42359S);
            }
            this.crashCount = 0;
            Log.e(SANDBOX_TAG, "onRenderProcessGone webview:" + webView.getClass().getSimpleName() + ", crash:" + renderProcessGoneDetail.didCrash(), new Throwable());
            return false;
        }
        if (webView == null) {
            Log.e(SANDBOX_TAG, "onRenderProcessGone - WebView is null");
            return false;
        }
        this.crashCount = i11 + 1;
        if (this.mRenderProcessHandler == null) {
            this.mRenderProcessHandler = new Handler(Looper.getMainLooper());
        }
        this.mRenderProcessHandler.postDelayed(new d(webView), 200L);
        this.mRenderProcessHandler.removeCallbacks(this.mCrashCountReseter);
        this.mRenderProcessHandler.postDelayed(this.mCrashCountReseter, 20000L);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (WebView.getCoreType() != 3) {
            AbstractC14671l.m51722d(TAG, "Only U4 WebView will use shouldInterceptRequest(API Level 21), return null.");
            return null;
        }
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            AbstractC14671l.m51722d(TAG, "shouldInterceptRequest, invalid request.");
            return null;
        }
        String string = webResourceRequest.getUrl().toString();
        if (C14330l.m50553f().m50564g(string)) {
            C14330l.m50553f().m50563e(string);
            return null;
        }
        if (webView instanceof InterfaceC17370c) {
            return m1066a(webView, string, C13871d.m49175c().m49179e(1008, (InterfaceC17370c) webView, string, webResourceRequest.getRequestHeaders()));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (AbstractC14673n.m51750f(str) && AbstractC14329k.m50547b(str)) {
            String strM963b = C0302b.m962c().m963b();
            if (TextUtils.isEmpty(strM963b)) {
                HashMap map = new HashMap(2);
                map.put("cause", "ACCESS_FORBIDDEN");
                map.put("url", str);
                ((WVUCWebView) webView).onMessage(SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY, map);
            } else {
                webView.loadUrl(strM963b);
            }
            return true;
        }
        if ((webView instanceof InterfaceC17370c) && C13871d.m49175c().m49179e(1003, (InterfaceC17370c) webView, str, new Object[0]).f41218a) {
            return true;
        }
        Context context = this.mContext.get();
        if (str.startsWith("mailto:") || str.startsWith("tel:") || str.startsWith(SCHEME_SMS)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                AbstractC14671l.m51722d(TAG, "shouldOverrideUrlLoading: ActivityNotFoundException, url=" + str);
            }
            return true;
        }
        try {
            if (webView instanceof InterfaceC17370c) {
                AbstractC14332b.m50568b();
            }
        } catch (Exception e11) {
            AbstractC14671l.m51722d(TAG, "shouldOverrideUrlLoading: doFilter error, " + e11.getMessage());
        }
        if (webView instanceof WVUCWebView) {
            C0346g.m1045h().m1055k((WVUCWebView) webView, str);
        }
        AbstractC14671l.m51727i(TAG, "shouldOverrideUrlLoading : " + str);
        try {
            HashMap map2 = new HashMap();
            map2.put("userAgent", webView.getSettings().getUserAgentString());
            WMLPrefetch.getInstance().prefetchData(str, map2);
        } catch (Throwable th2) {
            AbstractC14671l.m51722d(TAG, "failed to call prefetch: " + th2.getMessage());
            th2.printStackTrace();
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (WebView.getCoreType() == 3) {
            AbstractC14671l.m51722d(TAG, "U4 WebView will not use shouldInterceptRequest(API Level 11), return null.");
            return null;
        }
        if (webView instanceof InterfaceC17370c) {
            return m1066a(webView, str, C13871d.m49175c().m49179e(1004, (InterfaceC17370c) webView, str, new Object[0]));
        }
        return null;
    }
}
