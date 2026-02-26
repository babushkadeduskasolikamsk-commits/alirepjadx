package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Gf */
/* loaded from: classes6.dex */
public final class RunnableC15650Gf implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC15916Rf f46156a;

    /* renamed from: b */
    public final /* synthetic */ Throwable f46157b;

    public RunnableC15650Gf(InterfaceC15916Rf interfaceC15916Rf, Throwable th2) {
        this.f46156a = interfaceC15916Rf;
        this.f46157b = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46156a.mo54196a(this.f46157b);
    }
}
