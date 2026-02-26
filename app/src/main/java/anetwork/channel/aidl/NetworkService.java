package anetwork.channel.aidl;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC3066b;
import anetwork.channel.aidl.InterfaceC3070f;
import p034b6.BinderC3303b;
import p805z5.BinderC23335b;

/* loaded from: classes3.dex */
public class NetworkService extends Service {

    /* renamed from: a */
    public Context f11191a;

    /* renamed from: b */
    public InterfaceC3070f.a f11192b = null;

    /* renamed from: c */
    public InterfaceC3070f.a f11193c = null;

    /* renamed from: d */
    public InterfaceC3066b.a f11194d = new BinderC3062a();

    /* renamed from: anetwork.channel.aidl.NetworkService$a */
    public class BinderC3062a extends InterfaceC3066b.a {
        public BinderC3062a() {
        }

        @Override // anetwork.channel.aidl.InterfaceC3066b
        public InterfaceC3070f get(int i11) {
            return i11 == 1 ? NetworkService.this.f11192b : NetworkService.this.f11193c;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.f11191a = getApplicationContext();
        if (ALog.m14361g(2)) {
            ALog.m14360f("anet.NetworkService", "onBind:" + intent.getAction(), null, new Object[0]);
        }
        this.f11192b = new BinderC23335b(this.f11191a);
        this.f11193c = new BinderC3303b(this.f11191a);
        if (InterfaceC3066b.class.getName().equals(intent.getAction())) {
            return this.f11194d;
        }
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        return 2;
    }
}
