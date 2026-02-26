package com.p125uc.webview.export.internal.android;

import android.webkit.WebView;
import com.p125uc.webview.export.WebView;

/* renamed from: com.uc.webview.export.internal.android.r */
/* loaded from: classes5.dex */
final class C13134r implements WebView.FindListener {

    /* renamed from: a */
    final /* synthetic */ WebView.FindListener f39042a;

    /* renamed from: b */
    final /* synthetic */ WebViewAndroid f39043b;

    public C13134r(WebViewAndroid webViewAndroid, WebView.FindListener findListener) {
        this.f39043b = webViewAndroid;
        this.f39042a = findListener;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i11, int i12, boolean z11) {
        this.f39042a.onFindResultReceived(i11, i12, z11);
    }
}
