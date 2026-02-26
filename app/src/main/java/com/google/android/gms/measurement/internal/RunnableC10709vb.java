package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.vb */
/* loaded from: classes5.dex */
public final class RunnableC10709vb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32254a;

    /* renamed from: b */
    public final /* synthetic */ boolean f32255b;

    /* renamed from: c */
    public final /* synthetic */ zzbg f32256c;

    /* renamed from: d */
    public final /* synthetic */ C10598oc f32257d;

    public RunnableC10709vb(C10598oc c10598oc, boolean z11, zzr zzrVar, boolean z12, zzbg zzbgVar, String str) {
        this.f32254a = zzrVar;
        this.f32255b = z12;
        this.f32256c = zzbgVar;
        Objects.requireNonNull(c10598oc);
        this.f32257d = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f32257d;
        InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
        if (interfaceC10383b5M37356N == null) {
            c10598oc.f31753a.mo36887a().m37580o().m37556a("Discarding data. Failed to send event to service");
            return;
        }
        zzr zzrVar = this.f32254a;
        AbstractC13910m.m49335l(zzrVar);
        c10598oc.m37369b0(interfaceC10383b5M37356N, this.f32255b ? null : this.f32256c, zzrVar);
        c10598oc.m37352J();
    }
}
