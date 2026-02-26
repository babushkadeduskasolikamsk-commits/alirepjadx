package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.cd */
/* loaded from: classes5.dex */
public final class C10407cd extends AbstractC10697v {

    /* renamed from: e */
    public final /* synthetic */ C10423dd f31539e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10407cd(C10423dd c10423dd, InterfaceC10514j8 interfaceC10514j8) {
        super(interfaceC10514j8);
        Objects.requireNonNull(c10423dd);
        this.f31539e = c10423dd;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10697v
    /* renamed from: a */
    public final void mo36848a() {
        C10423dd c10423dd = this.f31539e;
        C10471gd c10471gd = c10423dd.f31580d;
        c10471gd.mo36698h();
        C10433e7 c10433e7 = c10471gd.f31753a;
        c10423dd.m36859d(false, false, c10433e7.mo36891e().elapsedRealtime());
        c10471gd.f31753a.m36884M().m37682k(c10433e7.mo36891e().elapsedRealtime());
    }
}
