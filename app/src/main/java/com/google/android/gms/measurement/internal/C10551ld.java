package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ld */
/* loaded from: classes5.dex */
public final class C10551ld extends AbstractC10697v {

    /* renamed from: e */
    public final /* synthetic */ C10567md f31921e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10551ld(C10567md c10567md, InterfaceC10514j8 interfaceC10514j8) {
        super(interfaceC10514j8);
        Objects.requireNonNull(c10567md);
        this.f31921e = c10567md;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10697v
    /* renamed from: a */
    public final void mo36848a() {
        C10567md c10567md = this.f31921e;
        c10567md.m37256n();
        c10567md.f31753a.mo36887a().m37588w().m37556a("Starting upload from DelayedRunnable");
        c10567md.f31991b.m37041r();
    }
}
