package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.C13258j;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.x */
/* loaded from: classes5.dex */
final class C13225x implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13224w f39363a;

    public C13225x(C13224w c13224w) {
        this.f39363a = c13224w;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        Log.m47241d("SdkSetupTask", "ShareCoreSdcardSetupTask exception " + abstractC13213l);
        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_UPD_SC_INIT_EXCEPTION_PV);
        try {
            C13258j.m47329f(this.f39363a.f39362a.getContext().getApplicationContext());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
