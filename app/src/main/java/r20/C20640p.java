package r20;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* renamed from: r20.p */
/* loaded from: classes5.dex */
public final class C20640p extends AbstractRunnableC20634j {

    /* renamed from: b */
    public final /* synthetic */ IBinder f60763b;

    /* renamed from: c */
    public final /* synthetic */ ServiceConnectionC20643s f60764c;

    public C20640p(ServiceConnectionC20643s serviceConnectionC20643s, IBinder iBinder) {
        this.f60764c = serviceConnectionC20643s;
        this.f60763b = iBinder;
    }

    @Override // r20.AbstractRunnableC20634j
    /* renamed from: a */
    public final void mo40428a() throws RemoteException {
        this.f60764c.f60766a.f60780m = AbstractBinderC20629e.m66020B2(this.f60763b);
        C20644t.m66040n(this.f60764c.f60766a);
        this.f60764c.f60766a.f60774g = false;
        Iterator it = this.f60764c.f60766a.f60771d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f60764c.f60766a.f60771d.clear();
    }
}
