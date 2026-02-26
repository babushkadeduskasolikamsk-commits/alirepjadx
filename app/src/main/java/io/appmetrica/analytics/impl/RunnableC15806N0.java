package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.N0 */
/* loaded from: classes6.dex */
public final class RunnableC15806N0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f46569a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46570b;

    public RunnableC15806N0(C16444n1 c16444n1, boolean z11) {
        this.f46570b = c16444n1;
        this.f46569a = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16568s0 c16568s0 = this.f46570b.f48200a;
        boolean z11 = this.f46569a;
        c16568s0.getClass();
        C16543r0.m55281e().setDataSendingEnabled(z11);
    }
}
