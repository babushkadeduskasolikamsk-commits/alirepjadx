package io.appmetrica.analytics.billingv6.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.billingv6.impl.n */
/* loaded from: classes5.dex */
public final class C15440n extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15442p f45652a;

    /* renamed from: b */
    public final /* synthetic */ C15437k f45653b;

    public C15440n(C15442p c15442p, C15437k c15437k) {
        this.f45652a = c15442p;
        this.f45653b = c15437k;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f45652a.f45661e.m53587a(this.f45653b);
    }
}
