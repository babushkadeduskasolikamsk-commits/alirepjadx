package io.appmetrica.analytics.impl;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* renamed from: io.appmetrica.analytics.impl.h0 */
/* loaded from: classes6.dex */
public final class ServiceConnectionC16293h0 implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C16318i0 f47794a;

    public ServiceConnectionC16293h0(C16318i0 c16318i0) {
        this.f47794a = c16318i0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f47794a) {
            this.f47794a.f47861d = IAppMetricaService.Stub.asInterface(iBinder);
            this.f47794a.f47862e.countDown();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f47794a) {
            this.f47794a.f47861d = null;
        }
    }
}
