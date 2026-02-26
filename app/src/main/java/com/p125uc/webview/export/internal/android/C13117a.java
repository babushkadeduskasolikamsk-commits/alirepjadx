package com.p125uc.webview.export.internal.android;

import android.webkit.DownloadListener;

/* renamed from: com.uc.webview.export.internal.android.a */
/* loaded from: classes5.dex */
public final class C13117a implements DownloadListener {

    /* renamed from: a */
    private com.p125uc.webview.export.DownloadListener f39020a;

    public C13117a(com.p125uc.webview.export.DownloadListener downloadListener) {
        this.f39020a = downloadListener;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j11) {
        com.p125uc.webview.export.DownloadListener downloadListener = this.f39020a;
        if (downloadListener != null) {
            downloadListener.onDownloadStart(str, str2, str3, str4, j11);
        }
    }
}
