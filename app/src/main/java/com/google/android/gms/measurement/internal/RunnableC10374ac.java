package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ac */
/* loaded from: classes5.dex */
public final class RunnableC10374ac implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC10383b5 f31434a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnectionC10502ic f31435b;

    public RunnableC10374ac(ServiceConnectionC10502ic serviceConnectionC10502ic, InterfaceC10383b5 interfaceC10383b5) {
        this.f31434a = interfaceC10383b5;
        Objects.requireNonNull(serviceConnectionC10502ic);
        this.f31435b = serviceConnectionC10502ic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC10502ic serviceConnectionC10502ic = this.f31435b;
        synchronized (serviceConnectionC10502ic) {
            try {
                serviceConnectionC10502ic.m37098d(false);
                C10598oc c10598oc = serviceConnectionC10502ic.f31825c;
                if (!c10598oc.m37364W()) {
                    c10598oc.f31753a.mo36887a().m37588w().m37556a("Connected to service");
                    c10598oc.m37391z(this.f31434a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
