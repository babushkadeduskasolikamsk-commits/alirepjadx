package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ob */
/* loaded from: classes5.dex */
public final class C10597ob extends AbstractC10697v {

    /* renamed from: e */
    public final /* synthetic */ C10598oc f32018e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10597ob(C10598oc c10598oc, InterfaceC10514j8 interfaceC10514j8) {
        super(interfaceC10514j8);
        Objects.requireNonNull(c10598oc);
        this.f32018e = c10598oc;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10697v
    /* renamed from: a */
    public final void mo36848a() {
        C10598oc c10598oc = this.f32018e;
        c10598oc.mo36698h();
        if (c10598oc.m37364W()) {
            c10598oc.f31753a.mo36887a().m37588w().m37556a("Inactivity, disconnecting from the service");
            c10598oc.m37343A();
        }
    }
}
