package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* renamed from: io.appmetrica.analytics.impl.ph */
/* loaded from: classes6.dex */
public final class RunnableC16510ph implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AdRevenue f48360a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f48361b;

    public RunnableC16510ph(C15627Fh c15627Fh, AdRevenue adRevenue) {
        this.f48361b = c15627Fh;
        this.f48360a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48361b;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportAdRevenue(this.f48360a);
    }
}
