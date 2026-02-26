package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import d00.AbstractC13910m;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.xb */
/* loaded from: classes5.dex */
public final class RunnableC10741xb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f32457a;

    /* renamed from: b */
    public final /* synthetic */ String f32458b;

    /* renamed from: c */
    public final /* synthetic */ String f32459c;

    /* renamed from: d */
    public final /* synthetic */ zzr f32460d;

    /* renamed from: e */
    public final /* synthetic */ C10598oc f32461e;

    public RunnableC10741xb(C10598oc c10598oc, AtomicReference atomicReference, String str, String str2, String str3, zzr zzrVar) {
        this.f32457a = atomicReference;
        this.f32458b = str2;
        this.f32459c = str3;
        this.f32460d = zzrVar;
        Objects.requireNonNull(c10598oc);
        this.f32461e = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C10598oc c10598oc;
        InterfaceC10383b5 interfaceC10383b5M37356N;
        AtomicReference atomicReference2 = this.f32457a;
        synchronized (atomicReference2) {
            try {
                try {
                    c10598oc = this.f32461e;
                    interfaceC10383b5M37356N = c10598oc.m37356N();
                } catch (Throwable th2) {
                    this.f32457a.notify();
                    throw th2;
                }
            } catch (RemoteException e11) {
                this.f32461e.f31753a.mo36887a().m37580o().m37559d("(legacy) Failed to get conditional properties; remote exception", null, this.f32458b, e11);
                this.f32457a.set(Collections.EMPTY_LIST);
                atomicReference = this.f32457a;
            }
            if (interfaceC10383b5M37356N == null) {
                c10598oc.f31753a.mo36887a().m37580o().m37559d("(legacy) Failed to get conditional properties; not connected to service", null, this.f32458b, this.f32459c);
                atomicReference2.set(Collections.EMPTY_LIST);
                atomicReference2.notify();
                return;
            }
            if (TextUtils.isEmpty(null)) {
                zzr zzrVar = this.f32460d;
                AbstractC13910m.m49335l(zzrVar);
                atomicReference2.set(interfaceC10383b5M37356N.mo36740q2(this.f32458b, this.f32459c, zzrVar));
            } else {
                atomicReference2.set(interfaceC10383b5M37356N.mo36721O(null, this.f32458b, this.f32459c));
            }
            c10598oc.m37352J();
            atomicReference = this.f32457a;
            atomicReference.notify();
        }
    }
}
