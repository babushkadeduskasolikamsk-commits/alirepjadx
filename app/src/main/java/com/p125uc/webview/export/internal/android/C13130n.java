package com.p125uc.webview.export.internal.android;

import android.annotation.TargetApi;
import android.os.Handler;
import com.p125uc.webview.export.WebMessage;
import com.p125uc.webview.export.WebMessagePort;

@TargetApi(23)
/* renamed from: com.uc.webview.export.internal.android.n */
/* loaded from: classes5.dex */
public final class C13130n extends WebMessagePort {

    /* renamed from: a */
    android.webkit.WebMessagePort f39037a;

    public C13130n(android.webkit.WebMessagePort webMessagePort) {
        this.f39037a = webMessagePort;
    }

    @Override // com.p125uc.webview.export.WebMessagePort
    public final void close() {
        this.f39037a.close();
    }

    @Override // com.p125uc.webview.export.WebMessagePort
    public final void postMessage(WebMessage webMessage) {
    }

    @Override // com.p125uc.webview.export.WebMessagePort
    public final void setWebMessageCallback(WebMessagePort.WebMessageCallback webMessageCallback) {
        setWebMessageCallback(webMessageCallback, null);
    }

    @Override // com.p125uc.webview.export.WebMessagePort
    public final void setWebMessageCallback(WebMessagePort.WebMessageCallback webMessageCallback, Handler handler) {
        this.f39037a.setWebMessageCallback(new C13131o(this));
    }
}
