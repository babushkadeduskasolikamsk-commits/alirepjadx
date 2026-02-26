package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;

/* renamed from: com.uc.webview.export.internal.setup.aa */
/* loaded from: classes5.dex */
final class C13148aa implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final ValueCallback f39098a;

    /* renamed from: b */
    final /* synthetic */ C13216o f39099b;

    public C13148aa(C13216o c13216o) {
        this.f39099b = c13216o;
        this.f39098a = c13216o.getCallback(UCCore.EVENT_UPDATE_PROGRESS);
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        this.f39099b.mPercent = abstractC13213l.getPercent();
        ValueCallback valueCallback = this.f39098a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(this.f39099b);
        }
    }
}
