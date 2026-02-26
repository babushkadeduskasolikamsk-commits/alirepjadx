package com.p125uc.webview.export;

import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public interface JsPromptResult extends JsResult {
    @Override // com.p125uc.webview.export.JsResult
    void cancel();

    @Override // com.p125uc.webview.export.JsResult
    void confirm();

    void confirm(String str);
}
