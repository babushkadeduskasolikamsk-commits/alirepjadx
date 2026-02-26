package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkParametersListener;

/* renamed from: io.appmetrica.analytics.impl.U0 */
/* loaded from: classes6.dex */
public final class RunnableC15973U0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ DeferredDeeplinkParametersListener f46913a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46914b;

    public RunnableC15973U0(C16444n1 c16444n1, DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.f46914b = c16444n1;
        this.f46913a = deferredDeeplinkParametersListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46914b.f48200a.getClass();
        C16543r0 c16543r0 = C16543r0.f48449f;
        c16543r0.m55300i().mo55413a(this.f46913a);
    }
}
