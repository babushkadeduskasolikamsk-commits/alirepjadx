package com.aliexpress.aer.webview.presentation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.kernel.design.errorviews.AbstractC5593a;
import com.aliexpress.aer.webview.data.HttpClient;
import com.aliexpress.aer.webview.domain.usecase.C7553j;
import com.aliexpress.aer.webview.domain.usecase.C7561r;
import com.aliexpress.aer.webview.domain.usecase.C7562s;
import com.aliexpress.aer.webview.domain.usecase.C7563t;
import com.aliexpress.aer.webview.domain.usecase.C7564u;
import com.aliexpress.aer.webview.domain.usecase.InterfaceC7565v;
import com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest;
import com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2;
import com.aliexpress.aer.webview.presentation.utils.WebViewSslErrorProcessor;
import io.C16834j;
import io.InterfaceC16835k;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p248go.C14936a;
import p364kf.C17759a;
import p368ko.InterfaceC17808a;
import p462oi.AbstractC19674a;
import ru.aliexpress.aer.performance.webview.PerformanceAnalyticsWebPage;
import s30.C21415i;

/* loaded from: classes4.dex */
public final class AerWebViewClient extends WebViewClient {

    /* renamed from: s */
    public static final C7609a f23593s = new C7609a(null);

    /* renamed from: a */
    public final C14936a f23594a;

    /* renamed from: b */
    public final InterfaceC7618d f23595b;

    /* renamed from: c */
    public final Function1 f23596c;

    /* renamed from: d */
    public final Function0 f23597d;

    /* renamed from: e */
    public final Function0 f23598e;

    /* renamed from: f */
    public final Function1 f23599f;

    /* renamed from: g */
    public final Function1 f23600g;

    /* renamed from: h */
    public final Set f23601h;

    /* renamed from: i */
    public InterfaceC16835k f23602i;

    /* renamed from: j */
    public InterfaceC17808a f23603j;

    /* renamed from: k */
    public String f23604k;

    /* renamed from: l */
    public boolean f23605l;

    /* renamed from: m */
    public final HashMap f23606m;

    /* renamed from: n */
    public int f23607n;

    /* renamed from: o */
    public final C7553j f23608o;

    /* renamed from: p */
    public final InterfaceC7565v f23609p;

    /* renamed from: q */
    public final C7563t f23610q;

    /* renamed from: r */
    public final C7561r f23611r;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/webview/AerWebViewClient$RenderProcessException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "url", "", "<init>", "(Ljava/lang/String;)V", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RenderProcessException extends Exception {
        public RenderProcessException(@Nullable String str) {
            super("Crash during render process on " + str);
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/webview/AerWebViewClient$RenderProcessNonFatalException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "url", "", "<init>", "(Ljava/lang/String;)V", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RenderProcessNonFatalException extends Exception {
        public RenderProcessNonFatalException(@Nullable String str) {
            super("Non-fatal exception during render process on " + str);
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.webview.AerWebViewClient$a */
    public static final class C7609a {
        public /* synthetic */ C7609a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7609a() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.webview.AerWebViewClient$b */
    public interface InterfaceC7610b {
        /* renamed from: a */
        void mo28768a(WebView webView, String str);

        /* renamed from: b */
        void mo28769b(WebView webView, String str, Bitmap bitmap);

        void onPageCommitVisible(WebView webView, String str);
    }

    public AerWebViewClient(List interceptors, C7564u updateAbTestIdCookie, HttpClient httpClient, AndroidJavaScriptBridge jsBridge, C16834j postUrlPageProcessor, WebViewSslErrorProcessor webViewSslErrorProcessor, C7562s rewriteUrl, C14936a analyticsService, InterfaceC7618d navigationTracker, Function1 updatePullToRefreshVisibility, Function0 updateInsets, Function0 stopPullToRefresh, Function1 showErrorView, Function1 function1) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(updateAbTestIdCookie, "updateAbTestIdCookie");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        Intrinsics.checkNotNullParameter(postUrlPageProcessor, "postUrlPageProcessor");
        Intrinsics.checkNotNullParameter(webViewSslErrorProcessor, "webViewSslErrorProcessor");
        Intrinsics.checkNotNullParameter(rewriteUrl, "rewriteUrl");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(navigationTracker, "navigationTracker");
        Intrinsics.checkNotNullParameter(updatePullToRefreshVisibility, "updatePullToRefreshVisibility");
        Intrinsics.checkNotNullParameter(updateInsets, "updateInsets");
        Intrinsics.checkNotNullParameter(stopPullToRefresh, "stopPullToRefresh");
        Intrinsics.checkNotNullParameter(showErrorView, "showErrorView");
        this.f23594a = analyticsService;
        this.f23595b = navigationTracker;
        this.f23596c = updatePullToRefreshVisibility;
        this.f23597d = updateInsets;
        this.f23598e = stopPullToRefresh;
        this.f23599f = showErrorView;
        this.f23600g = function1;
        this.f23601h = new LinkedHashSet();
        this.f23606m = new HashMap();
        this.f23608o = new C7553j();
        this.f23609p = !C17759a.f52695a.m57882y0() ? new ShouldInterceptRequest(httpClient, jsBridge, postUrlPageProcessor, analyticsService, rewriteUrl, function1) : new ShouldInterceptRequest2(jsBridge, postUrlPageProcessor, analyticsService, rewriteUrl, null, function1, 16, null);
        this.f23610q = new C7563t(interceptors, updateAbTestIdCookie);
        this.f23611r = new C7561r(webViewSslErrorProcessor);
    }

    /* renamed from: d */
    public static final Unit m28917d(WebView webView, AerWebViewClient aerWebViewClient, boolean z11) {
        if (!z11) {
            aerWebViewClient.f23594a.m52291b(new Exception("AERWebViewProblem Url: " + webView.getUrl() + ", body is empty"));
        }
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public final void m28918b(InterfaceC7610b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f23601h.add(listener);
    }

    /* renamed from: c */
    public final void m28919c(final WebView webView) {
        AbstractC7623i.m28946i(webView, new Function1() { // from class: com.aliexpress.aer.webview.presentation.webview.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerWebViewClient.m28917d(webView, this, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: e */
    public final void m28920e(WebView webView, String str) throws IOException {
        HashMap map = this.f23606m;
        Object objM28937b = map.get(str);
        if (objM28937b == null) {
            Context context = webView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            objM28937b = AbstractC7616b.m28937b(context, str);
            map.put(str, objM28937b);
        }
        AbstractC7623i.m28943f(webView, (String) objM28937b, null, 2, null);
    }

    /* renamed from: f */
    public final void m28921f(WebView webView, String str) throws IOException {
        if (this.f23608o.m28609a(Uri.parse(str))) {
            m28920e(webView, "generateUUID.js");
            m28920e(webView, "addFetchInterceptor.js");
            m28920e(webView, "properties.js");
        }
    }

    /* renamed from: g */
    public final void m28922g(InterfaceC16835k interfaceC16835k) {
        this.f23602i = interfaceC16835k;
    }

    /* renamed from: h */
    public final void m28923h(InterfaceC17808a interfaceC17808a) {
        this.f23603j = interfaceC17808a;
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        super.onPageCommitVisible(view, url);
        this.f23595b.mo28776b(url);
        Function1 function1 = this.f23600g;
        if (function1 != null) {
            function1.invoke("onPageCommitVisible");
        }
        Iterator it = this.f23601h.iterator();
        while (it.hasNext()) {
            ((InterfaceC7610b) it.next()).onPageCommitVisible(view, url);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        super.onPageFinished(view, url);
        Function1 function1 = this.f23600g;
        if (function1 != null) {
            function1.invoke("onPageFinished");
        }
        this.f23598e.invoke();
        view.requestApplyInsets();
        m28919c(view);
        Iterator it = this.f23601h.iterator();
        while (it.hasNext()) {
            ((InterfaceC7610b) it.next()).mo28768a(view, url);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap bitmap) throws IOException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC17808a interfaceC17808a = this.f23603j;
        if (interfaceC17808a != null) {
            interfaceC17808a.mo28774d(url);
        }
        super.onPageStarted(view, url, bitmap);
        Function1 function1 = this.f23600g;
        if (function1 != null) {
            function1.invoke("onPageStarted");
        }
        this.f23595b.mo28775a();
        this.f23604k = url;
        m28921f(view, url);
        this.f23596c.invoke(url);
        this.f23597d.invoke();
        Iterator it = this.f23601h.iterator();
        while (it.hasNext()) {
            ((InterfaceC7610b) it.next()).mo28769b(view, url, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        String string;
        CharSequence description;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        if (request.isForMainFrame()) {
            Uri url = request.getUrl();
            String string2 = "";
            if (url == null || (string = url.toString()) == null) {
                string = "";
            }
            InterfaceC16835k interfaceC16835k = this.f23602i;
            if (interfaceC16835k != null) {
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 23 && ((description = error.getDescription()) == null || (string2 = description.toString()) == null)) {
                    string2 = "Description is null";
                }
                interfaceC16835k.mo28754q0(string2, i11 >= 23 ? error.getErrorCode() : -1, string);
            }
            InterfaceC17808a interfaceC17808a = this.f23603j;
            if (interfaceC17808a != null) {
                Uri url2 = request.getUrl();
                interfaceC17808a.mo28771a(url2 != null ? url2.toString() : null, PerformanceAnalyticsWebPage.ErrorType.CONNECTION);
            }
            Function1 function1 = this.f23600g;
            if (function1 != null) {
                function1.invoke("onReceivedError");
            }
            super.onReceivedError(view, request, error);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest request, WebResourceResponse errorResponse) {
        String string;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        if (request.isForMainFrame()) {
            InterfaceC16835k interfaceC16835k = this.f23602i;
            if (interfaceC16835k != null) {
                int statusCode = errorResponse.getStatusCode();
                Uri url = request.getUrl();
                if (url == null || (string = url.toString()) == null) {
                    string = "";
                }
                interfaceC16835k.mo28765y0(statusCode, string);
            }
            InterfaceC17808a interfaceC17808a = this.f23603j;
            if (interfaceC17808a != null) {
                Uri url2 = request.getUrl();
                interfaceC17808a.mo28771a(url2 != null ? url2.toString() : null, PerformanceAnalyticsWebPage.ErrorType.HTTP);
            }
            Function1 function1 = this.f23600g;
            if (function1 != null) {
                function1.invoke("onReceivedHttpError");
            }
            super.onReceivedHttpError(webView, request, errorResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(error, "error");
        this.f23611r.m28625a(view, handler, error);
        Function1 function1 = this.f23600g;
        if (function1 != null) {
            function1.invoke("onReceivedSslError");
        }
        InterfaceC17808a interfaceC17808a = this.f23603j;
        if (interfaceC17808a != null) {
            interfaceC17808a.mo28771a(this.f23604k, PerformanceAnalyticsWebPage.ErrorType.SSL);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(detail, "detail");
        String str = this.f23604k;
        String strM62812b = str != null ? AbstractC19674a.m62812b(str) : null;
        if (!detail.didCrash()) {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new RenderProcessNonFatalException(String.valueOf(strM62812b)), null, 2, null);
            this.f23607n = 0;
            return false;
        }
        this.f23607n++;
        C21415i c21415iM68740b2 = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b2, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b2, new RenderProcessException(String.valueOf(strM62812b)), null, 2, null);
        InterfaceC17808a interfaceC17808a = this.f23603j;
        if (interfaceC17808a != null) {
            interfaceC17808a.mo28771a(strM62812b, PerformanceAnalyticsWebPage.ErrorType.CRASH);
        }
        if (this.f23607n < 3) {
            this.f23599f.invoke(AbstractC5593a.i.f19131b);
            return true;
        }
        this.f23607n = 0;
        return C17759a.m57805E();
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Uri url = request.getUrl();
        String string = url != null ? url.toString() : null;
        InterfaceC17808a interfaceC17808a = this.f23603j;
        if (interfaceC17808a != null) {
            interfaceC17808a.mo28773c(string);
        }
        WebResourceResponse webResourceResponseMo28560a = this.f23609p.mo28560a(request);
        if (!this.f23605l) {
            this.f23605l = true;
            InterfaceC17808a interfaceC17808a2 = this.f23603j;
            if (interfaceC17808a2 != null) {
                interfaceC17808a2.mo28772b(string);
            }
        }
        return webResourceResponseMo28560a;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.f23610q.m28627a(request, webView != null ? webView.getUrl() : null, this.f23602i);
    }
}
