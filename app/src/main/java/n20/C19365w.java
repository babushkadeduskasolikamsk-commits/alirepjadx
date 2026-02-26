package n20;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* renamed from: n20.w */
/* loaded from: classes5.dex */
public final class C19365w extends AbstractRunnableC19359q {

    /* renamed from: b */
    public final /* synthetic */ IBinder f56769b;

    /* renamed from: c */
    public final /* synthetic */ ServiceConnectionC19368z f56770c;

    public C19365w(ServiceConnectionC19368z serviceConnectionC19368z, IBinder iBinder) {
        this.f56770c = serviceConnectionC19368z;
        this.f56769b = iBinder;
    }

    @Override // n20.AbstractRunnableC19359q
    /* renamed from: a */
    public final void mo40406a() throws RemoteException {
        this.f56770c.f56772a.f56744m = AbstractBinderC19352j.m62093B2(this.f56769b);
        C19342a0.m62074q(this.f56770c.f56772a);
        this.f56770c.f56772a.f56738g = false;
        Iterator it = this.f56770c.f56772a.f56735d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f56770c.f56772a.f56735d.clear();
    }
}
