package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.C13258j;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.au */
/* loaded from: classes5.dex */
final class C13168au implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13165ar f39216a;

    public C13168au(C13165ar c13165ar) {
        this.f39216a = c13165ar;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        Log.m47241d(C13165ar.f39208b, "exception " + abstractC13213l);
        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_DELAY_SEARE_CORE_FILE_EXCEPTION_PV);
        try {
            C13258j.m47329f(this.f39216a.getContext().getApplicationContext());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
