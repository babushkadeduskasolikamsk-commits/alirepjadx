package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import d00.AbstractC13910m;
import java.util.ArrayList;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.yb */
/* loaded from: classes5.dex */
public final class RunnableC10757yb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f32496a;

    /* renamed from: b */
    public final /* synthetic */ String f32497b;

    /* renamed from: c */
    public final /* synthetic */ zzr f32498c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC9599x1 f32499d;

    /* renamed from: e */
    public final /* synthetic */ C10598oc f32500e;

    public RunnableC10757yb(C10598oc c10598oc, String str, String str2, zzr zzrVar, InterfaceC9599x1 interfaceC9599x1) {
        this.f32496a = str;
        this.f32497b = str2;
        this.f32498c = zzrVar;
        this.f32499d = interfaceC9599x1;
        Objects.requireNonNull(c10598oc);
        this.f32500e = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC9599x1 interfaceC9599x1;
        C10616pe c10616peM36874C;
        C10598oc c10598oc;
        InterfaceC10383b5 interfaceC10383b5M37356N;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                c10598oc = this.f32500e;
                interfaceC10383b5M37356N = c10598oc.m37356N();
            } catch (RemoteException e11) {
                this.f32500e.f31753a.mo36887a().m37580o().m37559d("Failed to get conditional properties; remote exception", this.f32496a, this.f32497b, e11);
            }
            if (interfaceC10383b5M37356N == null) {
                C10433e7 c10433e7 = c10598oc.f31753a;
                c10433e7.mo36887a().m37580o().m37558c("Failed to get conditional properties; not connected to service", this.f32496a, this.f32497b);
                c10616peM36874C = c10433e7.m36874C();
                interfaceC9599x1 = this.f32499d;
                c10616peM36874C.m37433g0(interfaceC9599x1, arrayList);
            }
            zzr zzrVar = this.f32498c;
            AbstractC13910m.m49335l(zzrVar);
            arrayList = C10616pe.m37399h0(interfaceC10383b5M37356N.mo36740q2(this.f32496a, this.f32497b, zzrVar));
            c10598oc.m37352J();
            C10598oc c10598oc2 = this.f32500e;
            interfaceC9599x1 = this.f32499d;
            c10616peM36874C = c10598oc2.f31753a.m36874C();
            c10616peM36874C.m37433g0(interfaceC9599x1, arrayList);
        } catch (Throwable th2) {
            C10598oc c10598oc3 = this.f32500e;
            c10598oc3.f31753a.m36874C().m37433g0(this.f32499d, arrayList);
            throw th2;
        }
    }
}
