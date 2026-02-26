package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.b1 */
/* loaded from: classes6.dex */
public final class RunnableC16144b1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f47346a;

    /* renamed from: b */
    public final /* synthetic */ String f47347b;

    /* renamed from: c */
    public final /* synthetic */ C16444n1 f47348c;

    public RunnableC16144b1(C16444n1 c16444n1, String str, String str2) {
        this.f47348c = c16444n1;
        this.f47346a = str;
        this.f47347b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16568s0 c16568s0 = this.f47348c.f48200a;
        String str = this.f47346a;
        String str2 = this.f47347b;
        c16568s0.getClass();
        C16543r0.m55281e().putAppEnvironmentValue(str, str2);
    }
}
