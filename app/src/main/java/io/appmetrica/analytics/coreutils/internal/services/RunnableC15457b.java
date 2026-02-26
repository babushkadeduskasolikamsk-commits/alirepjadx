package io.appmetrica.analytics.coreutils.internal.services;

import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;

/* renamed from: io.appmetrica.analytics.coreutils.internal.services.b */
/* loaded from: classes5.dex */
public final class RunnableC15457b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ WaitForActivationDelayBarrier.ActivationBarrierHelper f45768a;

    public RunnableC15457b(WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper) {
        this.f45768a = activationBarrierHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15456a c15456a = this.f45768a.f45764b;
        c15456a.f45767b.f45763a = true;
        c15456a.f45766a.run();
    }
}
