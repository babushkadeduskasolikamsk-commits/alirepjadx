package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;

/* renamed from: com.uc.webview.export.internal.setup.t */
/* loaded from: classes5.dex */
final class C13221t implements ValueCallback<C13207f> {

    /* renamed from: a */
    final /* synthetic */ C13216o f39359a;

    public C13221t(C13216o c13216o) {
        this.f39359a = c13216o;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(C13207f c13207f) {
        ValueCallback<CALLBACK_TYPE> callback = this.f39359a.getCallback(UCCore.EVENT_DELETE_FILE_FINISH);
        if (callback != 0) {
            callback.onReceiveValue(this.f39359a);
        }
    }
}
