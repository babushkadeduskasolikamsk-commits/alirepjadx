package io.appmetrica.analytics.impl;

import android.app.Activity;

/* renamed from: io.appmetrica.analytics.impl.ck */
/* loaded from: classes6.dex */
public final class C16188ck implements InterfaceC16706xd {

    /* renamed from: a */
    public final /* synthetic */ Activity f47491a;

    /* renamed from: b */
    public final /* synthetic */ C16213dk f47492b;

    public C16188ck(C16213dk c16213dk, Activity activity) {
        this.f47492b = c16213dk;
        this.f47491a = activity;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16706xd
    public final void consume(Object obj) {
        C16056Xb c16056Xb = (C16056Xb) obj;
        C16288gk c16288gk = this.f47492b.f47547a;
        Activity activity = this.f47491a;
        if (c16288gk.f47779e.m55368a(activity, EnumC16542r.RESUMED)) {
            c16056Xb.mo53663a(activity);
        }
    }
}
