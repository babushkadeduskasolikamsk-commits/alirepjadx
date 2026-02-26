package r20;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: r20.s */
/* loaded from: classes5.dex */
public final class ServiceConnectionC20643s implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C20644t f60766a;

    public /* synthetic */ ServiceConnectionC20643s(C20644t c20644t, AbstractC20642r abstractC20642r) {
        this.f60766a = c20644t;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f60766a.f60769b.m66025d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f60766a.m66042c().post(new C20640p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f60766a.f60769b.m66025d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f60766a.m66042c().post(new C20641q(this));
    }
}
