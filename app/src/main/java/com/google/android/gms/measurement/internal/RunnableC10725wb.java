package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.wb */
/* loaded from: classes5.dex */
public final class RunnableC10725wb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32295a;

    /* renamed from: b */
    public final /* synthetic */ boolean f32296b;

    /* renamed from: c */
    public final /* synthetic */ zzah f32297c;

    /* renamed from: d */
    public final /* synthetic */ C10598oc f32298d;

    public RunnableC10725wb(C10598oc c10598oc, boolean z11, zzr zzrVar, boolean z12, zzah zzahVar, zzah zzahVar2) {
        this.f32295a = zzrVar;
        this.f32296b = z12;
        this.f32297c = zzahVar;
        Objects.requireNonNull(c10598oc);
        this.f32298d = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f32298d;
        InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
        if (interfaceC10383b5M37356N == null) {
            c10598oc.f31753a.mo36887a().m37580o().m37556a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        zzr zzrVar = this.f32295a;
        AbstractC13910m.m49335l(zzrVar);
        c10598oc.m37369b0(interfaceC10383b5M37356N, this.f32296b ? null : this.f32297c, zzrVar);
        c10598oc.m37352J();
    }
}
