package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.O0 */
/* loaded from: classes6.dex */
public final class RunnableC15830O0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f46610a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46611b;

    public RunnableC15830O0(C16444n1 c16444n1, String str) {
        this.f46611b = c16444n1;
        this.f46610a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16568s0 c16568s0 = this.f46611b.f48200a;
        String str = this.f46610a;
        c16568s0.getClass();
        C16543r0.m55281e().setUserProfileID(str);
    }
}
