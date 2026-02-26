package com.alibaba.analytics;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;

/* loaded from: classes4.dex */
public class AnalyticsService extends Service {

    /* renamed from: a */
    public InterfaceC4241b f14368a = null;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (this.f14368a == null) {
            this.f14368a = new BinderC4240a(getApplication());
        }
        return (IBinder) this.f14368a;
    }

    @Override // android.app.Service
    public void onDestroy() {
        InterfaceC4241b interfaceC4241b = this.f14368a;
        if (interfaceC4241b != null) {
            try {
                interfaceC4241b.mo17838h2();
            } catch (RemoteException unused) {
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        InterfaceC4241b interfaceC4241b = this.f14368a;
        if (interfaceC4241b != null) {
            try {
                interfaceC4241b.mo17838h2();
            } catch (RemoteException unused) {
            }
        }
        super.onLowMemory();
    }
}
