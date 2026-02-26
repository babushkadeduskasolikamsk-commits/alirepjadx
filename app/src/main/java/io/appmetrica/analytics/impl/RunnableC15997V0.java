package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkListener;

/* renamed from: io.appmetrica.analytics.impl.V0 */
/* loaded from: classes6.dex */
public final class RunnableC15997V0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ DeferredDeeplinkListener f46950a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46951b;

    public RunnableC15997V0(C16444n1 c16444n1, DeferredDeeplinkListener deferredDeeplinkListener) {
        this.f46951b = c16444n1;
        this.f46950a = deferredDeeplinkListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46951b.f48200a.getClass();
        C16543r0 c16543r0 = C16543r0.f48449f;
        c16543r0.m55300i().mo55412a(this.f46950a);
    }
}
