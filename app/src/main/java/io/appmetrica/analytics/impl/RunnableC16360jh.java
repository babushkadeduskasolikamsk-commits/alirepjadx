package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.jh */
/* loaded from: classes6.dex */
public final class RunnableC16360jh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Throwable f47997a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f47998b;

    public RunnableC16360jh(C15627Fh c15627Fh, Throwable th2) {
        this.f47998b = c15627Fh;
        this.f47997a = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f47998b;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportUnhandledException(this.f47997a);
    }
}
