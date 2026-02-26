package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* renamed from: io.appmetrica.analytics.impl.T0 */
/* loaded from: classes6.dex */
public final class RunnableC15949T0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ECommerceEvent f46863a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46864b;

    public RunnableC15949T0(C16444n1 c16444n1, ECommerceEvent eCommerceEvent) {
        this.f46864b = c16444n1;
        this.f46863a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f46864b).reportECommerce(this.f46863a);
    }
}
