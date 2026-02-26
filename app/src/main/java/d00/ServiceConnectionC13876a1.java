package d00;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import p315j$.util.Objects;

/* renamed from: d00.a1 */
/* loaded from: classes.dex */
public final class ServiceConnectionC13876a1 implements ServiceConnection {

    /* renamed from: a */
    public final int f41229a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC13880c f41230b;

    public ServiceConnectionC13876a1(AbstractC13880c abstractC13880c, int i11) {
        Objects.requireNonNull(abstractC13880c);
        this.f41230b = abstractC13880c;
        this.f41229a = i11;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC13880c abstractC13880c = this.f41230b;
        if (iBinder == null) {
            abstractC13880c.m49218d0(16);
            return;
        }
        synchronized (abstractC13880c.m49221f0()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC13880c.m49223g0((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC13898i)) ? new C13920p0(iBinder) : (InterfaceC13898i) iInterfaceQueryLocalInterface);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f41230b.m49213Z(0, null, this.f41229a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC13880c abstractC13880c = this.f41230b;
        synchronized (abstractC13880c.m49221f0()) {
            abstractC13880c.m49223g0(null);
        }
        AbstractC13880c abstractC13880c2 = this.f41230b;
        int i11 = this.f41229a;
        Handler handler = abstractC13880c2.f41250l;
        handler.sendMessage(handler.obtainMessage(6, i11, 1));
    }
}
