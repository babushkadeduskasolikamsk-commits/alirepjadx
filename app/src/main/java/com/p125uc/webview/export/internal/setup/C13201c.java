package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.c */
/* loaded from: classes5.dex */
final class C13201c implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final ValueCallback<AbstractC13213l> f39305a;

    /* renamed from: b */
    final /* synthetic */ C13174b f39306b;

    public C13201c(C13174b c13174b) {
        this.f39306b = c13174b;
        this.f39305a = c13174b.getCallback(UCCore.LEGACY_EVENT_SETUP);
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        Log.m47241d("DecompressSetupTask", "setup callback.");
        ValueCallback<AbstractC13213l> valueCallback = this.f39305a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(abstractC13213l2);
        } else {
            if (C13264p.m47391a(UCSetupTask.getTotalLoadedUCM())) {
                return;
            }
            abstractC13213l2.stop();
        }
    }
}
