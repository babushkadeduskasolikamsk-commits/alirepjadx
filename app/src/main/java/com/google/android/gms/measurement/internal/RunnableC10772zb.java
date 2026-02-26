package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import d00.AbstractC13910m;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.zb */
/* loaded from: classes5.dex */
public final class RunnableC10772zb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f32525a;

    /* renamed from: b */
    public final /* synthetic */ String f32526b;

    /* renamed from: c */
    public final /* synthetic */ String f32527c;

    /* renamed from: d */
    public final /* synthetic */ zzr f32528d;

    /* renamed from: e */
    public final /* synthetic */ boolean f32529e;

    /* renamed from: f */
    public final /* synthetic */ C10598oc f32530f;

    public RunnableC10772zb(C10598oc c10598oc, AtomicReference atomicReference, String str, String str2, String str3, zzr zzrVar, boolean z11) {
        this.f32525a = atomicReference;
        this.f32526b = str2;
        this.f32527c = str3;
        this.f32528d = zzrVar;
        this.f32529e = z11;
        Objects.requireNonNull(c10598oc);
        this.f32530f = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C10598oc c10598oc;
        InterfaceC10383b5 interfaceC10383b5M37356N;
        AtomicReference atomicReference2 = this.f32525a;
        synchronized (atomicReference2) {
            try {
                try {
                    c10598oc = this.f32530f;
                    interfaceC10383b5M37356N = c10598oc.m37356N();
                } catch (Throwable th2) {
                    this.f32525a.notify();
                    throw th2;
                }
            } catch (RemoteException e11) {
                this.f32530f.f31753a.mo36887a().m37580o().m37559d("(legacy) Failed to get user properties; remote exception", null, this.f32526b, e11);
                this.f32525a.set(Collections.EMPTY_LIST);
                atomicReference = this.f32525a;
            }
            if (interfaceC10383b5M37356N == null) {
                c10598oc.f31753a.mo36887a().m37580o().m37559d("(legacy) Failed to get user properties; not connected to service", null, this.f32526b, this.f32527c);
                atomicReference2.set(Collections.EMPTY_LIST);
                atomicReference2.notify();
                return;
            }
            if (TextUtils.isEmpty(null)) {
                zzr zzrVar = this.f32528d;
                AbstractC13910m.m49335l(zzrVar);
                atomicReference2.set(interfaceC10383b5M37356N.mo36737l2(this.f32526b, this.f32527c, this.f32529e, zzrVar));
            } else {
                atomicReference2.set(interfaceC10383b5M37356N.mo36738n(null, this.f32526b, this.f32527c, this.f32529e));
            }
            c10598oc.m37352J();
            atomicReference = this.f32525a;
            atomicReference.notify();
        }
    }
}
