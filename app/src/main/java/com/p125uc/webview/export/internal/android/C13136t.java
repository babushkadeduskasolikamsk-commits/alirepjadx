package com.p125uc.webview.export.internal.android;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebViewClient;
import com.p125uc.webview.export.WebResourceError;
import com.p125uc.webview.export.WebSettings;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IPreloadManager;
import com.p125uc.webview.export.internal.interfaces.IWaStat;

/* renamed from: com.uc.webview.export.internal.android.t */
/* loaded from: classes5.dex */
public final class C13136t extends WebViewClient {

    /* renamed from: a */
    private WebView f39046a;

    /* renamed from: b */
    private com.p125uc.webview.export.WebViewClient f39047b;

    @TargetApi(23)
    /* renamed from: com.uc.webview.export.internal.android.t$a */
    public static class a extends WebResourceError {

        /* renamed from: a */
        private final android.webkit.WebResourceError f39048a;

        public a(android.webkit.WebResourceError webResourceError) {
            this.f39048a = webResourceError;
        }

        @Override // com.p125uc.webview.export.WebResourceError
        public final CharSequence getDescription() {
            return this.f39048a.getDescription();
        }

        @Override // com.p125uc.webview.export.WebResourceError
        public final int getErrorCode() {
            return this.f39048a.getErrorCode();
        }
    }

    public C13136t(WebView webView, com.p125uc.webview.export.WebViewClient webViewClient) {
        this.f39046a = webView;
        this.f39047b = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(android.webkit.WebView webView, String str, boolean z11) {
        this.f39047b.doUpdateVisitedHistory(this.f39046a, str, z11);
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(android.webkit.WebView webView, Message message, Message message2) {
        this.f39047b.onFormResubmission(this.f39046a, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(android.webkit.WebView webView, String str) {
        this.f39047b.onLoadResource(this.f39046a, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(android.webkit.WebView webView, String str) {
        IWaStat.WaStat.statPV(str);
        IWaStat.WaStat.stat(IWaStat.KEY_SYSTEM_WEBVIEW_PV);
        this.f39047b.onPageFinished(this.f39046a, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(android.webkit.WebView webView, String str, Bitmap bitmap) {
        this.f39047b.onPageStarted(this.f39046a, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(android.webkit.WebView webView, int i11, String str, String str2) {
        this.f39047b.onReceivedError(this.f39046a, i11, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(android.webkit.WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        com.p125uc.webview.export.WebViewClient webViewClient = this.f39047b;
        if (webViewClient != null) {
            webViewClient.onReceivedHttpAuthRequest(this.f39046a, new HandlerC13119c(httpAuthHandler), str, str2);
        } else {
            httpAuthHandler.cancel();
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public final void onReceivedHttpError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        com.p125uc.webview.export.WebResourceRequest webResourceRequest2 = new com.p125uc.webview.export.WebResourceRequest(webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders(), webResourceRequest.getUrl(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame());
        com.p125uc.webview.export.WebResourceResponse webResourceResponse2 = new com.p125uc.webview.export.WebResourceResponse(webResourceResponse.getMimeType(), webResourceResponse.getEncoding(), webResourceResponse.getData());
        webResourceResponse2.setStatusCodeAndReasonPhrase(webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
        webResourceResponse2.setResponseHeaders(webResourceResponse.getResponseHeaders());
        this.f39047b.onReceivedHttpError(this.f39046a, webResourceRequest2, webResourceResponse2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(android.webkit.WebView webView, String str, String str2, String str3) {
        this.f39047b.onReceivedLoginRequest(this.f39046a, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(android.webkit.WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f39047b.onReceivedSslError(this.f39046a, new HandlerC13123g(sslErrorHandler), sslError);
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(android.webkit.WebView webView, float f11, float f12) {
        this.f39047b.onScaleChanged(this.f39046a, f11, f12);
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(android.webkit.WebView webView, KeyEvent keyEvent) {
        this.f39047b.onUnhandledKeyEvent(this.f39046a, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public final WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, String str) {
        WebSettings settings;
        String preCacheScope;
        IPreloadManager iPreloadManagerM46954n;
        com.p125uc.webview.export.WebResourceResponse webResourceResponseShouldInterceptRequest = this.f39047b.shouldInterceptRequest(this.f39046a, str);
        if (webResourceResponseShouldInterceptRequest == null) {
            try {
                WebView webView2 = this.f39046a;
                if (webView2 != null && !webView2.isDestroied() && (settings = this.f39046a.getSettings()) != null && (preCacheScope = settings.getPreCacheScope()) != null && preCacheScope.length() > 0 && (iPreloadManagerM46954n = SDKFactory.m46954n()) != null) {
                    webResourceResponseShouldInterceptRequest = iPreloadManagerM46954n.getPreloadResource(preCacheScope, "common", str);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        if (webResourceResponseShouldInterceptRequest == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(webResourceResponseShouldInterceptRequest.getMimeType(), webResourceResponseShouldInterceptRequest.getEncoding(), webResourceResponseShouldInterceptRequest.getData());
        webResourceResponse.setResponseHeaders(webResourceResponseShouldInterceptRequest.getResponseHeaders());
        if (webResourceResponseShouldInterceptRequest.getReasonPhrase() != null) {
            webResourceResponse.setStatusCodeAndReasonPhrase(webResourceResponseShouldInterceptRequest.getStatusCode(), webResourceResponseShouldInterceptRequest.getReasonPhrase());
        }
        return webResourceResponse;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(android.webkit.WebView webView, KeyEvent keyEvent) {
        return this.f39047b.shouldOverrideKeyEvent(this.f39046a, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String str) {
        return this.f39047b.shouldOverrideUrlLoading(this.f39046a, str);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public final void onReceivedError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, android.webkit.WebResourceError webResourceError) {
        if (webResourceRequest.isForMainFrame()) {
            onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
        }
        this.f39047b.onReceivedError(this.f39046a, new com.p125uc.webview.export.WebResourceRequest(webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders(), webResourceRequest.getUrl(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame()), new a(webResourceError));
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView webView, WebResourceRequest webResourceRequest) {
        return this.f39047b.shouldOverrideUrlLoading(this.f39046a, new com.p125uc.webview.export.WebResourceRequest(webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders(), webResourceRequest.getUrl().toString(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame()));
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, WebResourceRequest webResourceRequest) {
        com.p125uc.webview.export.WebResourceRequest webResourceRequest2;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                webResourceRequest2 = new com.p125uc.webview.export.WebResourceRequest(webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders(), webResourceRequest.getUrl().toString(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame(), webResourceRequest.isRedirect());
            } else {
                webResourceRequest2 = new com.p125uc.webview.export.WebResourceRequest(webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders(), webResourceRequest.getUrl().toString(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame());
            }
            com.p125uc.webview.export.WebResourceResponse webResourceResponseShouldInterceptRequest = this.f39047b.shouldInterceptRequest(this.f39046a, webResourceRequest2);
            if (webResourceResponseShouldInterceptRequest == null) {
                return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(webResourceResponseShouldInterceptRequest.getMimeType(), webResourceResponseShouldInterceptRequest.getEncoding(), webResourceResponseShouldInterceptRequest.getData());
            webResourceResponse.setResponseHeaders(webResourceResponseShouldInterceptRequest.getResponseHeaders());
            if (webResourceResponseShouldInterceptRequest.getReasonPhrase() != null) {
                webResourceResponse.setStatusCodeAndReasonPhrase(webResourceResponseShouldInterceptRequest.getStatusCode(), webResourceResponseShouldInterceptRequest.getReasonPhrase());
            }
            return webResourceResponse;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }
}
