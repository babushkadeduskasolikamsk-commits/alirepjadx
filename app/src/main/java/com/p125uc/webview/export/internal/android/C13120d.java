package com.p125uc.webview.export.internal.android;

import com.p125uc.webview.export.JsPromptResult;

/* renamed from: com.uc.webview.export.internal.android.d */
/* loaded from: classes5.dex */
final class C13120d implements JsPromptResult {

    /* renamed from: a */
    private android.webkit.JsPromptResult f39022a;

    public C13120d(android.webkit.JsPromptResult jsPromptResult) {
        this.f39022a = jsPromptResult;
    }

    @Override // com.p125uc.webview.export.JsPromptResult, com.p125uc.webview.export.JsResult
    public final void cancel() {
        this.f39022a.cancel();
    }

    @Override // com.p125uc.webview.export.JsPromptResult, com.p125uc.webview.export.JsResult
    public final void confirm() {
        this.f39022a.confirm();
    }

    @Override // com.p125uc.webview.export.JsPromptResult
    public final void confirm(String str) {
        this.f39022a.confirm(str);
    }
}
