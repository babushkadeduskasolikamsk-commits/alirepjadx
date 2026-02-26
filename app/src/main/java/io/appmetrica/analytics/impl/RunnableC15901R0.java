package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* renamed from: io.appmetrica.analytics.impl.R0 */
/* loaded from: classes6.dex */
public final class RunnableC15901R0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Revenue f46754a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46755b;

    public RunnableC15901R0(C16444n1 c16444n1, Revenue revenue) {
        this.f46755b = c16444n1;
        this.f46754a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f46755b).reportRevenue(this.f46754a);
    }
}
