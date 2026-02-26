package com.p125uc.webview.export.business.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.setup.AbstractC13213l;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.business.setup.s */
/* loaded from: classes5.dex */
final class C13101s implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13098p f38951a;

    public C13101s(C13098p c13098p) {
        this.f38951a = c13098p;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        Log.m47241d(C13098p.f38942a, "die " + abstractC13213l2);
        IWaStat.WaStat.stat(IWaStat.BUSINESS_DECOMPRESS_AND_ODEX, Long.toString(this.f38951a.f38944b.f38852a), 1);
        if (C13264p.m47424h()) {
            IWaStat.WaStat.saveData();
            IWaStat.WaStat.upload();
        }
        C13098p.m46906a(this.f38951a, abstractC13213l2);
    }
}
