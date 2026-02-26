package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.rb */
/* loaded from: classes5.dex */
public final class RunnableC10645rb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzbg f32118a;

    /* renamed from: b */
    public final /* synthetic */ String f32119b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC9599x1 f32120c;

    /* renamed from: d */
    public final /* synthetic */ C10598oc f32121d;

    public RunnableC10645rb(C10598oc c10598oc, zzbg zzbgVar, String str, InterfaceC9599x1 interfaceC9599x1) {
        this.f32118a = zzbgVar;
        this.f32119b = str;
        this.f32120c = interfaceC9599x1;
        Objects.requireNonNull(c10598oc);
        this.f32121d = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC9599x1 interfaceC9599x1;
        C10616pe c10616peM36874C;
        C10598oc c10598oc;
        InterfaceC10383b5 interfaceC10383b5M37356N;
        byte[] bArrMo36732e0 = null;
        try {
            try {
                c10598oc = this.f32121d;
                interfaceC10383b5M37356N = c10598oc.m37356N();
            } catch (RemoteException e11) {
                this.f32121d.f31753a.mo36887a().m37580o().m37557b("Failed to send event to the service to bundle", e11);
            }
            if (interfaceC10383b5M37356N == null) {
                C10433e7 c10433e7 = c10598oc.f31753a;
                c10433e7.mo36887a().m37580o().m37556a("Discarding data. Failed to send event to service to bundle");
                c10616peM36874C = c10433e7.m36874C();
                interfaceC9599x1 = this.f32120c;
                c10616peM36874C.m37430d0(interfaceC9599x1, bArrMo36732e0);
            }
            bArrMo36732e0 = interfaceC10383b5M37356N.mo36732e0(this.f32118a, this.f32119b);
            c10598oc.m37352J();
            C10598oc c10598oc2 = this.f32121d;
            interfaceC9599x1 = this.f32120c;
            c10616peM36874C = c10598oc2.f31753a.m36874C();
            c10616peM36874C.m37430d0(interfaceC9599x1, bArrMo36732e0);
        } catch (Throwable th2) {
            C10598oc c10598oc3 = this.f32121d;
            c10598oc3.f31753a.m36874C().m37430d0(this.f32120c, null);
            throw th2;
        }
    }
}
