package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.lb */
/* loaded from: classes5.dex */
public final class RunnableC10549lb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f31914a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC9599x1 f31915b;

    /* renamed from: c */
    public final /* synthetic */ C10598oc f31916c;

    public RunnableC10549lb(C10598oc c10598oc, zzr zzrVar, InterfaceC9599x1 interfaceC9599x1) {
        this.f31914a = zzrVar;
        this.f31915b = interfaceC9599x1;
        Objects.requireNonNull(c10598oc);
        this.f31916c = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC9599x1 interfaceC9599x1;
        C10616pe c10616peM36874C;
        C10598oc c10598oc;
        C10433e7 c10433e7;
        String strMo36719J0 = null;
        try {
            try {
                c10598oc = this.f31916c;
                c10433e7 = c10598oc.f31753a;
            } catch (RemoteException e11) {
                this.f31916c.f31753a.mo36887a().m37580o().m37557b("Failed to get app instance id", e11);
            }
            if (c10433e7.m36905x().m37087w().m37203o(zzjj.ANALYTICS_STORAGE)) {
                InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
                if (interfaceC10383b5M37356N != null) {
                    zzr zzrVar = this.f31914a;
                    AbstractC13910m.m49335l(zzrVar);
                    strMo36719J0 = interfaceC10383b5M37356N.mo36719J0(zzrVar);
                    if (strMo36719J0 != null) {
                        c10598oc.f31753a.m36873B().m37272E(strMo36719J0);
                        c10433e7.m36905x().f31791h.m37058b(strMo36719J0);
                    }
                    c10598oc.m37352J();
                    C10598oc c10598oc2 = this.f31916c;
                    interfaceC9599x1 = this.f31915b;
                    c10616peM36874C = c10598oc2.f31753a.m36874C();
                    c10616peM36874C.m37427a0(interfaceC9599x1, strMo36719J0);
                }
                c10433e7.mo36887a().m37580o().m37556a("Failed to get app instance id");
            } else {
                c10433e7.mo36887a().m37585t().m37556a("Analytics storage consent denied; will not get app instance id");
                c10598oc.f31753a.m36873B().m37272E(null);
                c10433e7.m36905x().f31791h.m37058b(null);
            }
            c10616peM36874C = c10433e7.m36874C();
            interfaceC9599x1 = this.f31915b;
            c10616peM36874C.m37427a0(interfaceC9599x1, strMo36719J0);
        } catch (Throwable th2) {
            C10598oc c10598oc3 = this.f31916c;
            c10598oc3.f31753a.m36874C().m37427a0(this.f31915b, null);
            throw th2;
        }
    }
}
