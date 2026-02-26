package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;

/* renamed from: io.appmetrica.analytics.impl.f1 */
/* loaded from: classes6.dex */
public final class RunnableC16244f1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ExternalAttribution f47638a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f47639b;

    public RunnableC16244f1(C16444n1 c16444n1, ExternalAttribution externalAttribution) {
        this.f47639b = c16444n1;
        this.f47638a = externalAttribution;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f47639b).mo53666a(this.f47638a);
    }
}
