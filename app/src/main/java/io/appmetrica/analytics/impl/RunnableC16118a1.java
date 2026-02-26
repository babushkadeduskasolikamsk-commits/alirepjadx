package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.a1 */
/* loaded from: classes6.dex */
public final class RunnableC16118a1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C16444n1 f47271a;

    public RunnableC16118a1(C16444n1 c16444n1) {
        this.f47271a = c16444n1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f47271a).sendEventsBuffer();
    }
}
