package com.p125uc.webview.export.internal.android;

import com.p125uc.webview.export.JsResult;

/* renamed from: com.uc.webview.export.internal.android.e */
/* loaded from: classes5.dex */
final class C13121e implements JsResult {

    /* renamed from: a */
    private android.webkit.JsResult f39023a;

    public C13121e(android.webkit.JsResult jsResult) {
        this.f39023a = jsResult;
    }

    @Override // com.p125uc.webview.export.JsResult
    public final void cancel() {
        this.f39023a.cancel();
    }

    @Override // com.p125uc.webview.export.JsResult
    public final void confirm() {
        this.f39023a.confirm();
    }
}
