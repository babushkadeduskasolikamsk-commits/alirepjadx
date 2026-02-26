package io.appmetrica.analytics.coreutils.internal.services;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;

/* renamed from: io.appmetrica.analytics.coreutils.internal.services.a */
/* loaded from: classes5.dex */
public final class C15456a implements ActivationBarrierCallback {

    /* renamed from: a */
    public final /* synthetic */ Runnable f45766a;

    /* renamed from: b */
    public final /* synthetic */ WaitForActivationDelayBarrier.ActivationBarrierHelper f45767b;

    public C15456a(WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, Runnable runnable) {
        this.f45767b = activationBarrierHelper;
        this.f45766a = runnable;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
    public final void onWaitFinished() {
        this.f45767b.f45763a = true;
        this.f45766a.run();
    }
}
