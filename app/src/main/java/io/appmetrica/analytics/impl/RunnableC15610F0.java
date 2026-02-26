package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.F0 */
/* loaded from: classes6.dex */
public final class RunnableC15610F0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f46078a;

    /* renamed from: b */
    public final /* synthetic */ String f46079b;

    /* renamed from: c */
    public final /* synthetic */ Throwable f46080c;

    /* renamed from: d */
    public final /* synthetic */ C16444n1 f46081d;

    public RunnableC15610F0(C16444n1 c16444n1, String str, String str2, Throwable th2) {
        this.f46081d = c16444n1;
        this.f46078a = str;
        this.f46079b = str2;
        this.f46080c = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f46081d).reportError(this.f46078a, this.f46079b, this.f46080c);
    }
}
