package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.pb */
/* loaded from: classes5.dex */
public final class RunnableC10613pb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C10724wa f32043a;

    /* renamed from: b */
    public final /* synthetic */ C10598oc f32044b;

    public RunnableC10613pb(C10598oc c10598oc, C10724wa c10724wa) {
        this.f32043a = c10724wa;
        Objects.requireNonNull(c10598oc);
        this.f32044b = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f32044b;
        InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
        if (interfaceC10383b5M37356N == null) {
            c10598oc.f31753a.mo36887a().m37580o().m37556a("Failed to send current screen to service");
            return;
        }
        try {
            C10724wa c10724wa = this.f32043a;
            if (c10724wa == null) {
                interfaceC10383b5M37356N.mo36731d1(0L, null, null, c10598oc.f31753a.mo36890d().getPackageName());
            } else {
                interfaceC10383b5M37356N.mo36731d1(c10724wa.f32291c, c10724wa.f32289a, c10724wa.f32290b, c10598oc.f31753a.mo36890d().getPackageName());
            }
            c10598oc.m37352J();
        } catch (RemoteException e11) {
            this.f32044b.f31753a.mo36887a().m37580o().m37557b("Failed to send current screen to the service", e11);
        }
    }
}
