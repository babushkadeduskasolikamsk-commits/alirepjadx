package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* renamed from: io.appmetrica.analytics.impl.qh */
/* loaded from: classes6.dex */
public final class RunnableC16535qh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ECommerceEvent f48405a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f48406b;

    public RunnableC16535qh(C15627Fh c15627Fh, ECommerceEvent eCommerceEvent) {
        this.f48406b = c15627Fh;
        this.f48405a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48406b;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportECommerce(this.f48405a);
    }
}
