package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.v1 */
/* loaded from: classes6.dex */
public final class C16644v1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15586E1 f48742a;

    public C16644v1(C15586E1 c15586e1) {
        this.f48742a = c15586e1;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        synchronized (this.f48742a) {
            try {
                C15586E1 c15586e1 = this.f48742a;
                if (c15586e1.f46042c) {
                    c15586e1.f46041b.onCreate();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
