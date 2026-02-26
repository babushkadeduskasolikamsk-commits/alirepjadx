package com.p125uc.webview.export.internal.android;

import android.annotation.TargetApi;
import com.p125uc.webview.export.WebSettings;

/* renamed from: com.uc.webview.export.internal.android.p */
/* loaded from: classes5.dex */
final class C13132p extends WebSettings {
    public C13132p(android.webkit.WebSettings webSettings) {
        this.mSettings = webSettings;
    }

    @Override // com.p125uc.webview.export.WebSettings
    @TargetApi(14)
    public final synchronized int getTextZoom() {
        return this.mSettings.getTextZoom();
    }

    @Override // com.p125uc.webview.export.WebSettings
    @TargetApi(14)
    public final synchronized void setTextZoom(int i11) {
        this.mSettings.setTextZoom(i11);
    }
}
