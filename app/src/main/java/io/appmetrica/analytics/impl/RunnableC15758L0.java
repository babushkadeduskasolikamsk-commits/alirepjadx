package io.appmetrica.analytics.impl;

import android.location.Location;

/* renamed from: io.appmetrica.analytics.impl.L0 */
/* loaded from: classes6.dex */
public final class RunnableC15758L0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Location f46420a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46421b;

    public RunnableC15758L0(C16444n1 c16444n1, Location location) {
        this.f46421b = c16444n1;
        this.f46420a = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16568s0 c16568s0 = this.f46421b.f48200a;
        Location location = this.f46420a;
        c16568s0.getClass();
        C16543r0.m55281e().mo53664a(location);
    }
}
