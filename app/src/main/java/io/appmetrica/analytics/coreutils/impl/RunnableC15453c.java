package io.appmetrica.analytics.coreutils.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;

/* renamed from: io.appmetrica.analytics.coreutils.impl.c */
/* loaded from: classes5.dex */
public final class RunnableC15453c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ActivationBarrierCallback f45720a;

    public RunnableC15453c(ActivationBarrierCallback activationBarrierCallback) {
        this.f45720a = activationBarrierCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f45720a.onWaitFinished();
    }
}
