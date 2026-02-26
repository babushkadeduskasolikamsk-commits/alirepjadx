package com.p125uc.webview.export.internal.android;

import android.annotation.TargetApi;
import android.webkit.WebMessage;

@TargetApi(23)
/* renamed from: com.uc.webview.export.internal.android.m */
/* loaded from: classes5.dex */
public final class C13129m extends WebMessage {

    /* renamed from: a */
    private com.p125uc.webview.export.WebMessage f39036a;

    public C13129m(com.p125uc.webview.export.WebMessage webMessage) {
        super(webMessage.getData());
        this.f39036a = webMessage;
    }

    @Override // android.webkit.WebMessage
    public final String getData() {
        return this.f39036a.getData();
    }
}
