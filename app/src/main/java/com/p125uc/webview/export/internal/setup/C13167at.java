package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.at */
/* loaded from: classes5.dex */
final class C13167at implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13165ar f39215a;

    public C13167at(C13165ar c13165ar) {
        this.f39215a = c13165ar;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        Log.m47241d(C13165ar.f39208b, "setup callback.");
        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_DELAY_SEARE_CORE_FILE_SETUP_PV);
        abstractC13213l.stop();
    }
}
