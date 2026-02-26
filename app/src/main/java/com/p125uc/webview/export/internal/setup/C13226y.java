package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.y */
/* loaded from: classes5.dex */
final class C13226y implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13224w f39364a;

    public C13226y(C13224w c13224w) {
        this.f39364a = c13224w;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        Log.m47241d("SdkSetupTask", "ShareCoreSdcardSetupTask success " + abstractC13213l);
        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_UPD_SC_INIT_SUCCESS_PV);
    }
}
