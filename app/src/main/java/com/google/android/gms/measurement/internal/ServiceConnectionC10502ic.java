package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.gms.common.ConnectionResult;
import d00.AbstractC13880c;
import d00.AbstractC13910m;
import m00.C19009a;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ic */
/* loaded from: classes5.dex */
public final class ServiceConnectionC10502ic implements ServiceConnection, AbstractC13880c.a, AbstractC13880c.b {

    /* renamed from: a */
    public volatile boolean f31823a;

    /* renamed from: b */
    public volatile C10591o5 f31824b;

    /* renamed from: c */
    public final /* synthetic */ C10598oc f31825c;

    public ServiceConnectionC10502ic(C10598oc c10598oc) {
        Objects.requireNonNull(c10598oc);
        this.f31825c = c10598oc;
    }

    /* renamed from: a */
    public final void m37095a(Intent intent) {
        C10598oc c10598oc = this.f31825c;
        c10598oc.mo36698h();
        Context contextMo36890d = c10598oc.f31753a.mo36890d();
        C19009a c19009aM60967b = C19009a.m60967b();
        synchronized (this) {
            try {
                if (this.f31823a) {
                    this.f31825c.f31753a.mo36887a().m37588w().m37556a("Connection attempt already in progress");
                    return;
                }
                C10598oc c10598oc2 = this.f31825c;
                c10598oc2.f31753a.mo36887a().m37588w().m37556a("Using local app measurement service");
                this.f31823a = true;
                c19009aM60967b.m60971a(contextMo36890d, intent, c10598oc2.m37355M(), SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final void m37096b() {
        if (this.f31824b != null && (this.f31824b.m49215b() || this.f31824b.m49220f())) {
            this.f31824b.disconnect();
        }
        this.f31824b = null;
    }

    /* renamed from: c */
    public final void m37097c() {
        C10598oc c10598oc = this.f31825c;
        c10598oc.mo36698h();
        Context contextMo36890d = c10598oc.f31753a.mo36890d();
        synchronized (this) {
            try {
                if (this.f31823a) {
                    this.f31825c.f31753a.mo36887a().m37588w().m37556a("Connection attempt already in progress");
                    return;
                }
                if (this.f31824b != null && (this.f31824b.m49220f() || this.f31824b.m49215b())) {
                    this.f31825c.f31753a.mo36887a().m37588w().m37556a("Already awaiting connection attempt");
                    return;
                }
                this.f31824b = new C10591o5(contextMo36890d, Looper.getMainLooper(), this, this);
                this.f31825c.f31753a.mo36887a().m37588w().m37556a("Connecting to remote service");
                this.f31823a = true;
                AbstractC13910m.m49335l(this.f31824b);
                this.f31824b.m49238u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public final /* synthetic */ void m37098d(boolean z11) {
        this.f31823a = false;
    }

    @Override // d00.AbstractC13880c.a
    public final void onConnected(Bundle bundle) {
        this.f31825c.f31753a.mo36888b().m36700o();
        synchronized (this) {
            try {
                AbstractC13910m.m49335l(this.f31824b);
                this.f31825c.f31753a.mo36888b().m36705t(new RunnableC10406cc(this, (InterfaceC10383b5) this.f31824b.m49200H()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f31824b = null;
                this.f31823a = false;
            }
        }
    }

    @Override // d00.AbstractC13880c.b
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        C10598oc c10598oc = this.f31825c;
        c10598oc.f31753a.mo36888b().m36700o();
        C10687u5 c10687u5M36906y = c10598oc.f31753a.m36906y();
        if (c10687u5M36906y != null) {
            c10687u5M36906y.m37588w().m37557b("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f31823a = false;
            this.f31824b = null;
        }
        this.f31825c.f31753a.mo36888b().m36705t(new RunnableC10486hc(this, connectionResult));
    }

    @Override // d00.AbstractC13880c.a
    public final void onConnectionSuspended(int i11) {
        C10433e7 c10433e7 = this.f31825c.f31753a;
        c10433e7.mo36888b().m36700o();
        c10433e7.mo36887a().m37587v().m37556a("Service connection suspended");
        c10433e7.mo36888b().m36705t(new RunnableC10438ec(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f31825c.f31753a.mo36888b().m36700o();
        synchronized (this) {
            if (iBinder == null) {
                this.f31823a = false;
                this.f31825c.f31753a.mo36887a().m37580o().m37556a("Service connected with null binder");
                return;
            }
            InterfaceC10383b5 c10750y4 = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    c10750y4 = iInterfaceQueryLocalInterface instanceof InterfaceC10383b5 ? (InterfaceC10383b5) iInterfaceQueryLocalInterface : new C10750y4(iBinder);
                    this.f31825c.f31753a.mo36887a().m37588w().m37556a("Bound to IMeasurementService interface");
                } else {
                    this.f31825c.f31753a.mo36887a().m37580o().m37557b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f31825c.f31753a.mo36887a().m37580o().m37556a("Service connect failed to get IMeasurementService");
            }
            if (c10750y4 == null) {
                this.f31823a = false;
                try {
                    C19009a c19009aM60967b = C19009a.m60967b();
                    C10598oc c10598oc = this.f31825c;
                    c19009aM60967b.m60972c(c10598oc.f31753a.mo36890d(), c10598oc.m37355M());
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f31825c.f31753a.mo36888b().m36705t(new RunnableC10374ac(this, c10750y4));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C10433e7 c10433e7 = this.f31825c.f31753a;
        c10433e7.mo36888b().m36700o();
        c10433e7.mo36887a().m37587v().m37556a("Service disconnected");
        c10433e7.mo36888b().m36705t(new RunnableC10390bc(this, componentName));
    }
}
