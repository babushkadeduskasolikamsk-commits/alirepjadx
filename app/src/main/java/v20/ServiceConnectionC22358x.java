package v20;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: v20.x */
/* loaded from: classes5.dex */
public final class ServiceConnectionC22358x implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C22359y f66397a;

    public /* synthetic */ ServiceConnectionC22358x(C22359y c22359y, AbstractC22357w abstractC22357w) {
        this.f66397a = c22359y;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f66397a.f66400b.m71255d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f66397a.m71271c().post(new C22355u(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f66397a.f66400b.m71255d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f66397a.m71271c().post(new C22356v(this));
    }
}
