package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.AbstractBinderC9516s0;
import com.google.android.gms.internal.measurement.InterfaceC9533t0;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.k6 */
/* loaded from: classes.dex */
public final class ServiceConnectionC10528k6 implements ServiceConnection {

    /* renamed from: a */
    public final String f31877a;

    /* renamed from: b */
    public final /* synthetic */ C10544l6 f31878b;

    public ServiceConnectionC10528k6(C10544l6 c10544l6, String str) {
        Objects.requireNonNull(c10544l6);
        this.f31878b = c10544l6;
        this.f31877a = str;
    }

    /* renamed from: a */
    public final /* synthetic */ String m37166a() {
        return this.f31877a;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f31878b.f31901a.mo36887a().m37583r().m37556a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            InterfaceC9533t0 interfaceC9533t0M35539B2 = AbstractBinderC9516s0.m35539B2(iBinder);
            if (interfaceC9533t0M35539B2 == null) {
                this.f31878b.f31901a.mo36887a().m37583r().m37556a("Install Referrer Service implementation was not found");
                return;
            }
            C10433e7 c10433e7 = this.f31878b.f31901a;
            c10433e7.mo36887a().m37588w().m37556a("Install Referrer Service connected");
            c10433e7.mo36888b().m36705t(new RunnableC10512j6(this, interfaceC9533t0M35539B2, this));
        } catch (RuntimeException e11) {
            this.f31878b.f31901a.mo36887a().m37583r().m37557b("Exception occurred while calling Install Referrer API", e11);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f31878b.f31901a.mo36887a().m37588w().m37556a("Install Referrer Service disconnected");
    }
}
