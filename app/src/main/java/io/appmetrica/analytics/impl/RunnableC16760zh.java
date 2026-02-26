package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.zh */
/* loaded from: classes6.dex */
public final class RunnableC16760zh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C15627Fh f48930a;

    public RunnableC16760zh(C15627Fh c15627Fh) {
        this.f48930a = c15627Fh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48930a;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).sendEventsBuffer();
    }
}
