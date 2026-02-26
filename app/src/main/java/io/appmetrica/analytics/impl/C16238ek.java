package io.appmetrica.analytics.impl;

import android.app.Activity;

/* renamed from: io.appmetrica.analytics.impl.ek */
/* loaded from: classes6.dex */
public final class C16238ek implements InterfaceC16706xd {

    /* renamed from: a */
    public final /* synthetic */ Activity f47618a;

    /* renamed from: b */
    public final /* synthetic */ C16263fk f47619b;

    public C16238ek(C16263fk c16263fk, Activity activity) {
        this.f47619b = c16263fk;
        this.f47618a = activity;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16706xd
    public final void consume(Object obj) {
        C16056Xb c16056Xb = (C16056Xb) obj;
        C16288gk c16288gk = this.f47619b.f47683a;
        Activity activity = this.f47618a;
        if (c16288gk.f47779e.m55368a(activity, EnumC16542r.PAUSED)) {
            c16056Xb.mo53673b(activity);
        }
    }
}
