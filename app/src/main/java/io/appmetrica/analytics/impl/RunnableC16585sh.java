package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.sh */
/* loaded from: classes6.dex */
public final class RunnableC16585sh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f48582a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f48583b;

    public RunnableC16585sh(C15627Fh c15627Fh, boolean z11) {
        this.f48583b = c15627Fh;
        this.f48582a = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48583b;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).setDataSendingEnabled(this.f48582a);
    }
}
