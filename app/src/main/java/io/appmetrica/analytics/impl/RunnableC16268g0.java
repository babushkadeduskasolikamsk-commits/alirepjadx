package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.g0 */
/* loaded from: classes6.dex */
public final class RunnableC16268g0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C16318i0 f47704a;

    public RunnableC16268g0(C16318i0 c16318i0) {
        this.f47704a = c16318i0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16318i0 c16318i0 = this.f47704a;
        synchronized (c16318i0) {
            if (c16318i0.f47858a != null && c16318i0.m54944a()) {
                try {
                    c16318i0.f47861d = null;
                    c16318i0.f47858a.unbindService(c16318i0.f47866i);
                } catch (Throwable unused) {
                }
            }
            c16318i0.f47861d = null;
        }
    }
}
