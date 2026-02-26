package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.g9 */
/* loaded from: classes5.dex */
public final class C10467g9 extends AbstractC10697v {

    /* renamed from: e */
    public final /* synthetic */ C10580na f31695e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10467g9(C10580na c10580na, InterfaceC10514j8 interfaceC10514j8) {
        super(interfaceC10514j8);
        Objects.requireNonNull(c10580na);
        this.f31695e = c10580na;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10697v
    /* renamed from: a */
    public final void mo36848a() {
        C10580na c10580na = this.f31695e;
        if (c10580na.f31753a.m36900n()) {
            c10580na.m37295b0().m37594b(2000L);
        }
    }
}
