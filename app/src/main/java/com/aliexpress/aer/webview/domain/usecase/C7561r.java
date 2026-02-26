package com.aliexpress.aer.webview.domain.usecase;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.aliexpress.aer.webview.presentation.utils.WebViewSslErrorProcessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.r */
/* loaded from: classes4.dex */
public final class C7561r {

    /* renamed from: a */
    public final WebViewSslErrorProcessor f23436a;

    public C7561r(WebViewSslErrorProcessor webViewSslErrorProcessor) {
        Intrinsics.checkNotNullParameter(webViewSslErrorProcessor, "webViewSslErrorProcessor");
        this.f23436a = webViewSslErrorProcessor;
    }

    /* renamed from: a */
    public final void m28625a(WebView view, SslErrorHandler handler, SslError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.f23436a.m28911d(error)) {
            handler.proceed();
        } else {
            handler.cancel();
        }
    }
}
