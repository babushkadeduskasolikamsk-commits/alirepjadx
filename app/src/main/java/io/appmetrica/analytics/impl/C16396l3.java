package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.ProductInfo;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.l3 */
/* loaded from: classes6.dex */
public final class C16396l3 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ ProductInfo f48080a;

    /* renamed from: b */
    public final /* synthetic */ C16421m3 f48081b;

    public C16396l3(C16421m3 c16421m3, ProductInfo productInfo) {
        this.f48081b = c16421m3;
        this.f48080a = productInfo;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        ((C16348j5) this.f48081b.f48126a).mo53886a(C15954T5.m54253a(new C16158bf(this.f48080a)));
    }
}
