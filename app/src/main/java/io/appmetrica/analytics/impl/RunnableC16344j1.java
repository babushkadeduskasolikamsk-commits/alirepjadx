package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.j1 */
/* loaded from: classes6.dex */
public final class RunnableC16344j1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f47942a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f47943b;

    public RunnableC16344j1(C16444n1 c16444n1, String str) {
        this.f47943b = c16444n1;
        this.f47942a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f47943b).reportEvent(this.f47942a);
    }
}
