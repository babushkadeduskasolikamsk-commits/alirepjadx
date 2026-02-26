package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.G0 */
/* loaded from: classes6.dex */
public final class RunnableC15635G0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Throwable f46130a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46131b;

    public RunnableC15635G0(C16444n1 c16444n1, Throwable th2) {
        this.f46131b = c16444n1;
        this.f46130a = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f46131b).reportUnhandledException(this.f46130a);
    }
}
