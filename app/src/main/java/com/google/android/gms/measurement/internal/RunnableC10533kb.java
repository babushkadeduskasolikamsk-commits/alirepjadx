package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import d00.AbstractC13910m;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.kb */
/* loaded from: classes5.dex */
public final class RunnableC10533kb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f31885a;

    /* renamed from: b */
    public final /* synthetic */ zzr f31886b;

    /* renamed from: c */
    public final /* synthetic */ C10598oc f31887c;

    public RunnableC10533kb(C10598oc c10598oc, AtomicReference atomicReference, zzr zzrVar) {
        this.f31885a = atomicReference;
        this.f31886b = zzrVar;
        Objects.requireNonNull(c10598oc);
        this.f31887c = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C10598oc c10598oc;
        C10433e7 c10433e7;
        AtomicReference atomicReference2 = this.f31885a;
        synchronized (atomicReference2) {
            try {
                try {
                    c10598oc = this.f31887c;
                    c10433e7 = c10598oc.f31753a;
                } catch (RemoteException e11) {
                    this.f31887c.f31753a.mo36887a().m37580o().m37557b("Failed to get app instance id", e11);
                    atomicReference = this.f31885a;
                }
                if (c10433e7.m36905x().m37087w().m37203o(zzjj.ANALYTICS_STORAGE)) {
                    InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
                    if (interfaceC10383b5M37356N != null) {
                        zzr zzrVar = this.f31886b;
                        AbstractC13910m.m49335l(zzrVar);
                        atomicReference2.set(interfaceC10383b5M37356N.mo36719J0(zzrVar));
                        String str = (String) atomicReference2.get();
                        if (str != null) {
                            c10598oc.f31753a.m36873B().m37272E(str);
                            c10433e7.m36905x().f31791h.m37058b(str);
                        }
                        c10598oc.m37352J();
                        atomicReference = this.f31885a;
                        atomicReference.notify();
                        return;
                    }
                    c10433e7.mo36887a().m37580o().m37556a("Failed to get app instance id");
                } else {
                    c10433e7.mo36887a().m37585t().m37556a("Analytics storage consent denied; will not get app instance id");
                    c10598oc.f31753a.m36873B().m37272E(null);
                    c10433e7.m36905x().f31791h.m37058b(null);
                    atomicReference2.set(null);
                }
                atomicReference2.notify();
            } catch (Throwable th2) {
                this.f31885a.notify();
                throw th2;
            }
        }
    }
}
