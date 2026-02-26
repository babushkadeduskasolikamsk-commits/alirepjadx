package io.appmetrica.analytics.billingv6.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.billingv6.impl.b */
/* loaded from: classes5.dex */
public final class C15428b extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15430d f45617a;

    /* renamed from: b */
    public final /* synthetic */ C15442p f45618b;

    public C15428b(C15430d c15430d, C15442p c15442p) {
        this.f45617a = c15430d;
        this.f45618b = c15442p;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f45617a.f45625d.m53587a(this.f45618b);
    }
}
