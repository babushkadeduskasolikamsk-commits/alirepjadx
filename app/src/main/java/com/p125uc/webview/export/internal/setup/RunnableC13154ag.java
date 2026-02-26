package com.p125uc.webview.export.internal.setup;

import com.p125uc.webview.export.internal.interfaces.IWaStat;

/* renamed from: com.uc.webview.export.internal.setup.ag */
/* loaded from: classes5.dex */
final class RunnableC13154ag implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f39167a;

    public RunnableC13154ag(int i11) {
        this.f39167a = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IWaStat.WaStat.stat("core_sust", "st_" + this.f39167a + ":1", 0);
    }
}
