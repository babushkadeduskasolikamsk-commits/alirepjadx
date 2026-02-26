package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.sb */
/* loaded from: classes5.dex */
public final class C10661sb extends AbstractC10697v {

    /* renamed from: e */
    public final /* synthetic */ C10598oc f32159e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10661sb(C10598oc c10598oc, InterfaceC10514j8 interfaceC10514j8) {
        super(interfaceC10514j8);
        Objects.requireNonNull(c10598oc);
        this.f32159e = c10598oc;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10697v
    /* renamed from: a */
    public final void mo36848a() {
        this.f32159e.f31753a.mo36887a().m37583r().m37556a("Tasks have been queued for a long time");
    }
}
