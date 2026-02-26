package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.m1 */
/* loaded from: classes6.dex */
public final class RunnableC16419m1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f48122a;

    /* renamed from: b */
    public final /* synthetic */ Throwable f48123b;

    /* renamed from: c */
    public final /* synthetic */ C16444n1 f48124c;

    public RunnableC16419m1(C16444n1 c16444n1, String str, Throwable th2) {
        this.f48124c = c16444n1;
        this.f48122a = str;
        this.f48123b = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f48124c).reportError(this.f48122a, this.f48123b);
    }
}
