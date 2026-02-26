package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.cc */
/* loaded from: classes5.dex */
public final class RunnableC10406cc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC10383b5 f31537a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnectionC10502ic f31538b;

    public RunnableC10406cc(ServiceConnectionC10502ic serviceConnectionC10502ic, InterfaceC10383b5 interfaceC10383b5) {
        this.f31537a = interfaceC10383b5;
        Objects.requireNonNull(serviceConnectionC10502ic);
        this.f31538b = serviceConnectionC10502ic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC10502ic serviceConnectionC10502ic = this.f31538b;
        synchronized (serviceConnectionC10502ic) {
            try {
                serviceConnectionC10502ic.m37098d(false);
                C10598oc c10598oc = serviceConnectionC10502ic.f31825c;
                if (!c10598oc.m37364W()) {
                    c10598oc.f31753a.mo36887a().m37587v().m37556a("Connected to remote service");
                    c10598oc.m37391z(this.f31537a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C10598oc c10598oc2 = this.f31538b.f31825c;
        if (c10598oc2.m37358P() != null) {
            c10598oc2.m37358P().shutdownNow();
            c10598oc2.m37359Q(null);
        }
    }
}
