package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.mb */
/* loaded from: classes5.dex */
public final class RunnableC10565mb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f31937a;

    /* renamed from: b */
    public final /* synthetic */ C10598oc f31938b;

    public RunnableC10565mb(C10598oc c10598oc, zzr zzrVar, boolean z11) {
        this.f31937a = zzrVar;
        Objects.requireNonNull(c10598oc);
        this.f31938b = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f31938b;
        InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
        if (interfaceC10383b5M37356N == null) {
            c10598oc.f31753a.mo36887a().m37580o().m37556a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            zzr zzrVar = this.f31937a;
            AbstractC13910m.m49335l(zzrVar);
            C10433e7 c10433e7 = c10598oc.f31753a;
            C10521k c10521kM36904w = c10433e7.m36904w();
            C10718w4 c10718w4 = AbstractC10734x4.f32383d1;
            if (c10521kM36904w.m37142H(null, c10718w4)) {
                c10598oc.m37369b0(interfaceC10383b5M37356N, null, zzrVar);
            }
            interfaceC10383b5M37356N.mo36735i2(zzrVar);
            c10598oc.f31753a.m36876E().m37183v();
            c10433e7.m36904w().m37142H(null, c10718w4);
            c10598oc.m37369b0(interfaceC10383b5M37356N, null, zzrVar);
            c10598oc.m37352J();
        } catch (RemoteException e11) {
            this.f31938b.f31753a.mo36887a().m37580o().m37557b("Failed to send app launch to the service", e11);
        }
    }
}
