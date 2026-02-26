package n20;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: n20.z */
/* loaded from: classes5.dex */
public final class ServiceConnectionC19368z implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C19342a0 f56772a;

    public /* synthetic */ ServiceConnectionC19368z(C19342a0 c19342a0, AbstractC19367y abstractC19367y) {
        this.f56772a = c19342a0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f56772a.f56733b.m62098c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f56772a.m62076c().post(new C19365w(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f56772a.f56733b.m62098c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f56772a.m62076c().post(new C19366x(this));
    }
}
