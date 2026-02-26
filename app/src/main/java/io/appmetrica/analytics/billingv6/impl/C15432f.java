package io.appmetrica.analytics.billingv6.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.billingv6.impl.f */
/* loaded from: classes5.dex */
public final class C15432f extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15433g f45629a;

    public C15432f(C15433g c15433g) {
        this.f45629a = c15433g;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f45629a.f45630a.endConnection();
    }
}
