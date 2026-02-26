package p751xn;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xn.b */
/* loaded from: classes4.dex */
public final class C23020b extends WebViewClient {

    /* renamed from: a */
    public final WebViewClient f68326a;

    /* renamed from: b */
    public final Handler f68327b;

    /* renamed from: c */
    public final C23021c f68328c;

    public C23020b(WebViewClient delegate, String componentName) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.f68326a = delegate;
        this.f68327b = new Handler(Looper.getMainLooper());
        this.f68328c = new C23021c(componentName);
    }

    /* renamed from: b */
    public static final void m72910b(C23020b c23020b, WebResourceRequest webResourceRequest, WebView webView) {
        C23021c c23021c = c23020b.f68328c;
        C23023e c23023eM72921a = null;
        if (webResourceRequest != null) {
            c23023eM72921a = AbstractC23022d.m72921a(webResourceRequest, webView != null ? webView.getOriginalUrl() : null);
        }
        c23021c.m72918h(c23023eM72921a);
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z11) {
        this.f68326a.doUpdateVisitedHistory(webView, str, z11);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f68326a.onFormResubmission(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        this.f68326a.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        this.f68326a.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f68328c.m72913c(webView != null ? webView.getOriginalUrl() : null, str);
        this.f68326a.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f68328c.m72914d(str);
        this.f68326a.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        this.f68326a.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        this.f68328c.m72915e(webView != null ? webView.getOriginalUrl() : null, i11, str2);
        this.f68326a.onReceivedError(webView, i11, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f68326a.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        C23023e c23023eM72921a;
        if (webResourceRequest != null) {
            c23023eM72921a = AbstractC23022d.m72921a(webResourceRequest, webView != null ? webView.getOriginalUrl() : null);
        } else {
            c23023eM72921a = null;
        }
        this.f68328c.m72917g(c23023eM72921a, webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()).toString() : null);
        this.f68326a.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        this.f68326a.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f68326a.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.f68326a.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i11, SafeBrowsingResponse safeBrowsingResponse) {
        this.f68326a.onSafeBrowsingHit(webView, webResourceRequest, i11, safeBrowsingResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f11, float f12) {
        this.f68326a.onScaleChanged(webView, f11, f12);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f68326a.onUnhandledKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return this.f68326a.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        return this.f68326a.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        this.f68328c.m72919i(webView != null ? webView.getOriginalUrl() : null, str);
        return this.f68326a.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(final WebView webView, final WebResourceRequest webResourceRequest) {
        this.f68327b.post(new Runnable() { // from class: xn.a
            @Override // java.lang.Runnable
            public final void run() {
                C23020b.m72910b(this.f68323a, webResourceRequest, webView);
            }
        });
        return this.f68326a.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        C23023e c23023eM72921a;
        if (webResourceRequest != null) {
            c23023eM72921a = AbstractC23022d.m72921a(webResourceRequest, webView != null ? webView.getOriginalUrl() : null);
        } else {
            c23023eM72921a = null;
        }
        this.f68328c.m72916f(c23023eM72921a, webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null);
        this.f68326a.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        C23021c c23021c = this.f68328c;
        C23023e c23023eM72921a = null;
        if (webResourceRequest != null) {
            c23023eM72921a = AbstractC23022d.m72921a(webResourceRequest, webView != null ? webView.getOriginalUrl() : null);
        }
        c23021c.m72920j(c23023eM72921a);
        return this.f68326a.shouldOverrideUrlLoading(webView, webResourceRequest);
    }
}
