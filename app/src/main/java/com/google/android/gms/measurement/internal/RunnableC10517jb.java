package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.jb */
/* loaded from: classes5.dex */
public final class RunnableC10517jb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f31851a;

    /* renamed from: b */
    public final /* synthetic */ C10598oc f31852b;

    public RunnableC10517jb(C10598oc c10598oc, zzr zzrVar) {
        this.f31851a = zzrVar;
        Objects.requireNonNull(c10598oc);
        this.f31852b = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f31852b;
        InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
        if (interfaceC10383b5M37356N == null) {
            c10598oc.f31753a.mo36887a().m37580o().m37556a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            zzr zzrVar = this.f31851a;
            AbstractC13910m.m49335l(zzrVar);
            interfaceC10383b5M37356N.mo36733e1(zzrVar);
        } catch (RemoteException e11) {
            this.f31852b.f31753a.mo36887a().m37580o().m37557b("Failed to reset data on the service: remote exception", e11);
        }
        this.f31852b.m37352J();
    }
}
