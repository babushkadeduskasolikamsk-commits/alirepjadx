package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.V1 */
/* loaded from: classes6.dex */
public final class RunnableC15998V1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC16706xd f46952a;

    /* renamed from: b */
    public final /* synthetic */ C16750z7 f46953b;

    public RunnableC15998V1(C16046X1 c16046x1, C16750z7 c16750z7) {
        this.f46952a = c16046x1;
        this.f46953b = c16750z7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46952a.consume(this.f46953b);
    }
}
