package io.appmetrica.analytics.identifiers.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: io.appmetrica.analytics.identifiers.impl.e */
/* loaded from: classes5.dex */
public final class ServiceConnectionC15467e implements ServiceConnection {

    /* renamed from: a */
    public final Intent f45836a;

    /* renamed from: b */
    public IBinder f45837b;

    /* renamed from: c */
    public final Object f45838c = new Object();

    public ServiceConnectionC15467e(Intent intent, String str) {
        this.f45836a = intent;
        String.format("[AdvServiceConnection-%s]", str);
    }

    /* renamed from: a */
    public final void m53605a(Context context) {
        synchronized (this.f45838c) {
            this.f45837b = null;
            this.f45838c.notifyAll();
        }
        context.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        synchronized (this.f45838c) {
            this.f45837b = null;
            this.f45838c.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        synchronized (this.f45838c) {
            this.f45838c.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f45838c) {
            this.f45837b = iBinder;
            this.f45838c.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f45838c) {
            this.f45837b = null;
            this.f45838c.notifyAll();
        }
    }
}
