package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.tb */
/* loaded from: classes5.dex */
public final class RunnableC10677tb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32179a;

    /* renamed from: b */
    public final /* synthetic */ C10598oc f32180b;

    public RunnableC10677tb(C10598oc c10598oc, zzr zzrVar) {
        this.f32179a = zzrVar;
        Objects.requireNonNull(c10598oc);
        this.f32180b = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f32180b;
        InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
        if (interfaceC10383b5M37356N == null) {
            c10598oc.f31753a.mo36887a().m37580o().m37556a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            zzr zzrVar = this.f32179a;
            AbstractC13910m.m49335l(zzrVar);
            interfaceC10383b5M37356N.mo36728Z(zzrVar);
            c10598oc.m37352J();
        } catch (RemoteException e11) {
            this.f32180b.f31753a.mo36887a().m37580o().m37557b("Failed to send measurementEnabled to the service", e11);
        }
    }
}
