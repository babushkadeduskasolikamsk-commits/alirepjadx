package com.p125uc.webview.export.internal.setup;

import com.p125uc.webview.export.cyclone.Log;
import com.p125uc.webview.export.internal.utility.C13252d;

/* renamed from: com.uc.webview.export.internal.setup.ah */
/* loaded from: classes5.dex */
final class RunnableC13155ah implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Throwable f39168a;

    public RunnableC13155ah(Throwable th2) {
        this.f39168a = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Thread.sleep(1000L);
        } catch (Throwable unused) {
        }
        try {
            C13252d.m47277a(C13153af.m47024c(this.f39168a));
        } catch (Throwable th2) {
            Log.rInfo("SetupController", "generateCustomeLogInfo falied", th2);
        }
    }
}
