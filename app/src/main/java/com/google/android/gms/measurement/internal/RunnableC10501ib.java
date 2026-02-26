package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ib */
/* loaded from: classes5.dex */
public final class RunnableC10501ib implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f31819a;

    /* renamed from: b */
    public final /* synthetic */ boolean f31820b;

    /* renamed from: c */
    public final /* synthetic */ zzpk f31821c;

    /* renamed from: d */
    public final /* synthetic */ C10598oc f31822d;

    public RunnableC10501ib(C10598oc c10598oc, zzr zzrVar, boolean z11, zzpk zzpkVar) {
        this.f31819a = zzrVar;
        this.f31820b = z11;
        this.f31821c = zzpkVar;
        Objects.requireNonNull(c10598oc);
        this.f31822d = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f31822d;
        InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
        if (interfaceC10383b5M37356N == null) {
            c10598oc.f31753a.mo36887a().m37580o().m37556a("Discarding data. Failed to set user property");
            return;
        }
        zzr zzrVar = this.f31819a;
        AbstractC13910m.m49335l(zzrVar);
        c10598oc.m37369b0(interfaceC10383b5M37356N, this.f31820b ? null : this.f31821c, zzrVar);
        c10598oc.m37352J();
    }
}
