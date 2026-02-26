package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* renamed from: io.appmetrica.analytics.impl.S0 */
/* loaded from: classes6.dex */
public final class RunnableC15925S0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AdRevenue f46790a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46791b;

    public RunnableC15925S0(C16444n1 c16444n1, AdRevenue adRevenue) {
        this.f46791b = c16444n1;
        this.f46790a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f46791b).reportAdRevenue(this.f46790a);
    }
}
