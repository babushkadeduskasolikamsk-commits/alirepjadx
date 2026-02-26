package io.appmetrica.analytics.billingv6.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.billingv6.impl.i */
/* loaded from: classes5.dex */
public final class C15435i extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15437k f45636a;

    /* renamed from: b */
    public final /* synthetic */ C15444r f45637b;

    public C15435i(C15437k c15437k, C15444r c15444r) {
        this.f45636a = c15437k;
        this.f45637b = c15444r;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f45636a.f45645f.m53587a(this.f45637b);
    }
}
