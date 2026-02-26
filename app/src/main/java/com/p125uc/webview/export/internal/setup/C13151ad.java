package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.ad */
/* loaded from: classes5.dex */
final class C13151ad implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13216o f39104a;

    public C13151ad(C13216o c13216o) {
        this.f39104a = c13216o;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        Log.m47241d("SdkSetupTask", "mSwitchCB " + abstractC13213l2);
        if (abstractC13213l2.getLoadedUCM() != null) {
            C13216o.m47124a(this.f39104a, abstractC13213l2.getLoadedUCM());
            this.f39104a.m47135f();
            ValueCallback<CALLBACK_TYPE> callback = this.f39104a.getCallback(UCCore.LEGACY_EVENT_SWITCH);
            if (callback != 0) {
                callback.onReceiveValue(this.f39104a);
            }
        }
    }
}
