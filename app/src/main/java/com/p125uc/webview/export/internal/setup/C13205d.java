package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.d */
/* loaded from: classes5.dex */
final class C13205d implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final ValueCallback f39316a;

    /* renamed from: b */
    final /* synthetic */ C13174b f39317b;

    public C13205d(C13174b c13174b) {
        this.f39317b = c13174b;
        this.f39316a = c13174b.getCallback(UCCore.LEGACY_EVENT_SWITCH);
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        Log.m47241d("DecompressSetupTask", "switch callback.");
        ValueCallback valueCallback = this.f39316a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(abstractC13213l2);
        }
    }
}
