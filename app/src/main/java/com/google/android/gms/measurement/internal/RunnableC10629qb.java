package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.qb */
/* loaded from: classes5.dex */
public final class RunnableC10629qb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32079a;

    /* renamed from: b */
    public final /* synthetic */ boolean f32080b;

    /* renamed from: c */
    public final /* synthetic */ zzbe f32081c;

    /* renamed from: d */
    public final /* synthetic */ Bundle f32082d;

    /* renamed from: e */
    public final /* synthetic */ C10598oc f32083e;

    public RunnableC10629qb(C10598oc c10598oc, boolean z11, zzr zzrVar, boolean z12, zzbe zzbeVar, Bundle bundle) {
        this.f32079a = zzrVar;
        this.f32080b = z12;
        this.f32081c = zzbeVar;
        this.f32082d = bundle;
        Objects.requireNonNull(c10598oc);
        this.f32083e = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f32083e;
        InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
        if (interfaceC10383b5M37356N == null) {
            c10598oc.f31753a.mo36887a().m37580o().m37556a("Failed to send default event parameters to service");
            return;
        }
        if (c10598oc.f31753a.m36904w().m37142H(null, AbstractC10734x4.f32383d1)) {
            zzr zzrVar = this.f32079a;
            AbstractC13910m.m49335l(zzrVar);
            this.f32083e.m37369b0(interfaceC10383b5M37356N, this.f32080b ? null : this.f32081c, zzrVar);
            return;
        }
        try {
            zzr zzrVar2 = this.f32079a;
            AbstractC13910m.m49335l(zzrVar2);
            interfaceC10383b5M37356N.mo36729a2(this.f32082d, zzrVar2);
            c10598oc.m37352J();
        } catch (RemoteException e11) {
            this.f32083e.f31753a.mo36887a().m37580o().m37557b("Failed to send default event parameters to service", e11);
        }
    }
}
