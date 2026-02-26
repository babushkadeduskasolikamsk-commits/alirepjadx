package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* renamed from: io.appmetrica.analytics.impl.oh */
/* loaded from: classes6.dex */
public final class RunnableC16485oh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Revenue f48302a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f48303b;

    public RunnableC16485oh(C15627Fh c15627Fh, Revenue revenue) {
        this.f48303b = c15627Fh;
        this.f48302a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48303b;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportRevenue(this.f48302a);
    }
}
