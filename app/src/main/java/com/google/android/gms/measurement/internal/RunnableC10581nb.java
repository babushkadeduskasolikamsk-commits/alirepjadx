package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.nb */
/* loaded from: classes5.dex */
public final class RunnableC10581nb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f31988a;

    /* renamed from: b */
    public final /* synthetic */ C10598oc f31989b;

    public RunnableC10581nb(C10598oc c10598oc, zzr zzrVar) {
        this.f31988a = zzrVar;
        Objects.requireNonNull(c10598oc);
        this.f31989b = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f31989b;
        InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
        if (interfaceC10383b5M37356N == null) {
            c10598oc.f31753a.mo36887a().m37583r().m37556a("Failed to send app backgrounded");
            return;
        }
        try {
            zzr zzrVar = this.f31988a;
            AbstractC13910m.m49335l(zzrVar);
            interfaceC10383b5M37356N.mo36736j2(zzrVar);
            c10598oc.m37352J();
        } catch (RemoteException e11) {
            this.f31989b.f31753a.mo36887a().m37580o().m37557b("Failed to send app backgrounded to the service", e11);
        }
    }
}
