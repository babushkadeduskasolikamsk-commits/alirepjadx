package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.ca */
/* loaded from: classes5.dex */
final class C13202ca implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final ValueCallback f39307a;

    /* renamed from: b */
    final /* synthetic */ C13199by f39308b;

    public C13202ca(C13199by c13199by) {
        this.f39308b = c13199by;
        this.f39307a = c13199by.getCallback(UCCore.LEGACY_EVENT_SWITCH);
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        Log.m47241d(C13199by.f39298d, "switch callback.");
        ValueCallback valueCallback = this.f39307a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(abstractC13213l2);
        }
    }
}
