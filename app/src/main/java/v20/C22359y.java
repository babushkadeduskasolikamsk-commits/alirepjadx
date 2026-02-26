package v20;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.support.v4.media.AbstractC0272a;
import com.google.android.gms.tasks.Task;
import com.google.android.play.integrity.internal.C11218w;
import i10.C15270j;
import i10.InterfaceC15260e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p20.C20036u;

/* renamed from: v20.y */
/* loaded from: classes5.dex */
public final class C22359y {

    /* renamed from: o */
    public static final Map f66398o = new HashMap();

    /* renamed from: a */
    public final Context f66399a;

    /* renamed from: b */
    public final C22348n f66400b;

    /* renamed from: g */
    public boolean f66405g;

    /* renamed from: h */
    public final Intent f66406h;

    /* renamed from: l */
    public ServiceConnection f66410l;

    /* renamed from: m */
    public IInterface f66411m;

    /* renamed from: n */
    public final C20036u f66412n;

    /* renamed from: d */
    public final List f66402d = new ArrayList();

    /* renamed from: e */
    public final Set f66403e = new HashSet();

    /* renamed from: f */
    public final Object f66404f = new Object();

    /* renamed from: j */
    public final IBinder.DeathRecipient f66408j = new IBinder.DeathRecipient() { // from class: v20.q
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C22359y.m71263h(this.f66390a);
        }
    };

    /* renamed from: k */
    public final AtomicInteger f66409k = new AtomicInteger(0);

    /* renamed from: c */
    public final String f66401c = "IntegrityService";

    /* renamed from: i */
    public final WeakReference f66407i = new WeakReference(null);

    public C22359y(Context context, C22348n c22348n, String str, Intent intent, C20036u c20036u, InterfaceC22354t interfaceC22354t, byte[] bArr) {
        this.f66399a = context;
        this.f66400b = c22348n;
        this.f66406h = intent;
        this.f66412n = c20036u;
    }

    /* renamed from: h */
    public static /* synthetic */ void m71263h(C22359y c22359y) {
        c22359y.f66400b.m71255d("reportBinderDeath", new Object[0]);
        AbstractC0272a.m854a(c22359y.f66407i.get());
        c22359y.f66400b.m71255d("%s : Binder has died.", c22359y.f66401c);
        Iterator it = c22359y.f66402d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC22349o) it.next()).mo64320a(c22359y.m71276s());
        }
        c22359y.f66402d.clear();
        c22359y.m71277t();
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ void m71268m(C22359y c22359y, AbstractRunnableC22349o abstractRunnableC22349o) {
        if (c22359y.f66411m != null || c22359y.f66405g) {
            if (!c22359y.f66405g) {
                abstractRunnableC22349o.run();
                return;
            } else {
                c22359y.f66400b.m71255d("Waiting to bind to the service.", new Object[0]);
                c22359y.f66402d.add(abstractRunnableC22349o);
                return;
            }
        }
        c22359y.f66400b.m71255d("Initiate binding to the service.", new Object[0]);
        c22359y.f66402d.add(abstractRunnableC22349o);
        ServiceConnectionC22358x serviceConnectionC22358x = new ServiceConnectionC22358x(c22359y, null);
        c22359y.f66410l = serviceConnectionC22358x;
        c22359y.f66405g = true;
        if (c22359y.f66399a.bindService(c22359y.f66406h, serviceConnectionC22358x, 1)) {
            return;
        }
        c22359y.f66400b.m71255d("Failed to bind to the service.", new Object[0]);
        c22359y.f66405g = false;
        Iterator it = c22359y.f66402d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC22349o) it.next()).mo64320a(new C11218w());
        }
        c22359y.f66402d.clear();
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ void m71269n(C22359y c22359y) throws RemoteException {
        c22359y.f66400b.m71255d("linkToDeath", new Object[0]);
        try {
            c22359y.f66411m.asBinder().linkToDeath(c22359y.f66408j, 0);
        } catch (RemoteException e11) {
            c22359y.f66400b.m71254c(e11, "linkToDeath failed", new Object[0]);
        }
    }

    /* renamed from: o */
    public static /* bridge */ /* synthetic */ void m71270o(C22359y c22359y) {
        c22359y.f66400b.m71255d("unlinkToDeath", new Object[0]);
        c22359y.f66411m.asBinder().unlinkToDeath(c22359y.f66408j, 0);
    }

    /* renamed from: c */
    public final Handler m71271c() {
        Handler handler;
        Map map = f66398o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f66401c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f66401c, 10);
                    handlerThread.start();
                    map.put(this.f66401c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f66401c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    /* renamed from: e */
    public final IInterface m71272e() {
        return this.f66411m;
    }

    /* renamed from: p */
    public final void m71273p(AbstractRunnableC22349o abstractRunnableC22349o, final C15270j c15270j) {
        synchronized (this.f66404f) {
            this.f66403e.add(c15270j);
            c15270j.m53167a().mo37719c(new InterfaceC15260e() { // from class: v20.p
                @Override // i10.InterfaceC15260e
                public final void onComplete(Task task) {
                    this.f66388a.m71274q(c15270j, task);
                }
            });
        }
        synchronized (this.f66404f) {
            try {
                if (this.f66409k.getAndIncrement() > 0) {
                    this.f66400b.m71252a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m71271c().post(new C22352r(this, abstractRunnableC22349o.m71257c(), abstractRunnableC22349o));
    }

    /* renamed from: q */
    public final /* synthetic */ void m71274q(C15270j c15270j, Task task) {
        synchronized (this.f66404f) {
            this.f66403e.remove(c15270j);
        }
    }

    /* renamed from: r */
    public final void m71275r(C15270j c15270j) {
        synchronized (this.f66404f) {
            this.f66403e.remove(c15270j);
        }
        synchronized (this.f66404f) {
            try {
                if (this.f66409k.get() > 0 && this.f66409k.decrementAndGet() > 0) {
                    this.f66400b.m71255d("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    m71271c().post(new C22353s(this));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: s */
    public final RemoteException m71276s() {
        return new RemoteException(String.valueOf(this.f66401c).concat(" : Binder has died."));
    }

    /* renamed from: t */
    public final void m71277t() {
        synchronized (this.f66404f) {
            try {
                Iterator it = this.f66403e.iterator();
                while (it.hasNext()) {
                    ((C15270j) it.next()).m53170d(m71276s());
                }
                this.f66403e.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
