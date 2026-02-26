package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.r5 */
/* loaded from: classes6.dex */
public final class RunnableC16548r5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC16706xd f48465a;

    /* renamed from: b */
    public final /* synthetic */ C16573s5 f48466b;

    public RunnableC16548r5(C16573s5 c16573s5, InterfaceC16706xd interfaceC16706xd) {
        this.f48466b = c16573s5;
        this.f48465a = interfaceC16706xd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f48466b) {
            try {
                C16573s5 c16573s5 = this.f48466b;
                Object obj = c16573s5.f48522a;
                if (obj == null) {
                    c16573s5.f48524c.add(this.f48465a);
                } else {
                    this.f48465a.consume(obj);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
