package v20;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* renamed from: v20.u */
/* loaded from: classes5.dex */
public final class C22355u extends AbstractRunnableC22349o {

    /* renamed from: b */
    public final /* synthetic */ IBinder f66394b;

    /* renamed from: c */
    public final /* synthetic */ ServiceConnectionC22358x f66395c;

    public C22355u(ServiceConnectionC22358x serviceConnectionC22358x, IBinder iBinder) {
        this.f66395c = serviceConnectionC22358x;
        this.f66394b = iBinder;
    }

    @Override // v20.AbstractRunnableC22349o
    /* renamed from: b */
    public final void mo64321b() throws RemoteException {
        this.f66395c.f66397a.f66411m = AbstractBinderC22344j.m71250B2(this.f66394b);
        C22359y.m71269n(this.f66395c.f66397a);
        this.f66395c.f66397a.f66405g = false;
        Iterator it = this.f66395c.f66397a.f66402d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f66395c.f66397a.f66402d.clear();
    }
}
