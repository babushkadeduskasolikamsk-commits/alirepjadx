package r20;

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
import com.google.android.play.core.review.C11157e;
import com.google.android.play.core.review.internal.zzu;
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

/* renamed from: r20.t */
/* loaded from: classes5.dex */
public final class C20644t {

    /* renamed from: o */
    public static final Map f60767o = new HashMap();

    /* renamed from: a */
    public final Context f60768a;

    /* renamed from: b */
    public final C20633i f60769b;

    /* renamed from: g */
    public boolean f60774g;

    /* renamed from: h */
    public final Intent f60775h;

    /* renamed from: l */
    public ServiceConnection f60779l;

    /* renamed from: m */
    public IInterface f60780m;

    /* renamed from: n */
    public final C11157e f60781n;

    /* renamed from: d */
    public final List f60771d = new ArrayList();

    /* renamed from: e */
    public final Set f60772e = new HashSet();

    /* renamed from: f */
    public final Object f60773f = new Object();

    /* renamed from: j */
    public final IBinder.DeathRecipient f60777j = new IBinder.DeathRecipient() { // from class: r20.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C20644t.m66034h(this.f60759a);
        }
    };

    /* renamed from: k */
    public final AtomicInteger f60778k = new AtomicInteger(0);

    /* renamed from: c */
    public final String f60770c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i */
    public final WeakReference f60776i = new WeakReference(null);

    public C20644t(Context context, C20633i c20633i, String str, Intent intent, C11157e c11157e, InterfaceC20639o interfaceC20639o, byte[] bArr) {
        this.f60768a = context;
        this.f60769b = c20633i;
        this.f60775h = intent;
        this.f60781n = c11157e;
    }

    /* renamed from: h */
    public static /* synthetic */ void m66034h(C20644t c20644t) {
        c20644t.f60769b.m66025d("reportBinderDeath", new Object[0]);
        AbstractC0272a.m854a(c20644t.f60776i.get());
        c20644t.f60769b.m66025d("%s : Binder has died.", c20644t.f60770c);
        Iterator it = c20644t.f60771d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC20634j) it.next()).m66028c(c20644t.m66047s());
        }
        c20644t.f60771d.clear();
        c20644t.m66048t();
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ void m66039m(C20644t c20644t, AbstractRunnableC20634j abstractRunnableC20634j) {
        if (c20644t.f60780m != null || c20644t.f60774g) {
            if (!c20644t.f60774g) {
                abstractRunnableC20634j.run();
                return;
            } else {
                c20644t.f60769b.m66025d("Waiting to bind to the service.", new Object[0]);
                c20644t.f60771d.add(abstractRunnableC20634j);
                return;
            }
        }
        c20644t.f60769b.m66025d("Initiate binding to the service.", new Object[0]);
        c20644t.f60771d.add(abstractRunnableC20634j);
        ServiceConnectionC20643s serviceConnectionC20643s = new ServiceConnectionC20643s(c20644t, null);
        c20644t.f60779l = serviceConnectionC20643s;
        c20644t.f60774g = true;
        if (c20644t.f60768a.bindService(c20644t.f60775h, serviceConnectionC20643s, 1)) {
            return;
        }
        c20644t.f60769b.m66025d("Failed to bind to the service.", new Object[0]);
        c20644t.f60774g = false;
        Iterator it = c20644t.f60771d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC20634j) it.next()).m66028c(new zzu());
        }
        c20644t.f60771d.clear();
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ void m66040n(C20644t c20644t) throws RemoteException {
        c20644t.f60769b.m66025d("linkToDeath", new Object[0]);
        try {
            c20644t.f60780m.asBinder().linkToDeath(c20644t.f60777j, 0);
        } catch (RemoteException e11) {
            c20644t.f60769b.m66024c(e11, "linkToDeath failed", new Object[0]);
        }
    }

    /* renamed from: o */
    public static /* bridge */ /* synthetic */ void m66041o(C20644t c20644t) {
        c20644t.f60769b.m66025d("unlinkToDeath", new Object[0]);
        c20644t.f60780m.asBinder().unlinkToDeath(c20644t.f60777j, 0);
    }

    /* renamed from: c */
    public final Handler m66042c() {
        Handler handler;
        Map map = f60767o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f60770c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f60770c, 10);
                    handlerThread.start();
                    map.put(this.f60770c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f60770c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    /* renamed from: e */
    public final IInterface m66043e() {
        return this.f60780m;
    }

    /* renamed from: p */
    public final void m66044p(AbstractRunnableC20634j abstractRunnableC20634j, final C15270j c15270j) {
        synchronized (this.f60773f) {
            this.f60772e.add(c15270j);
            c15270j.m53167a().mo37719c(new InterfaceC15260e() { // from class: r20.k
                @Override // i10.InterfaceC15260e
                public final void onComplete(Task task) {
                    this.f60757a.m66045q(c15270j, task);
                }
            });
        }
        synchronized (this.f60773f) {
            try {
                if (this.f60778k.getAndIncrement() > 0) {
                    this.f60769b.m66022a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m66042c().post(new C20637m(this, abstractRunnableC20634j.m66027b(), abstractRunnableC20634j));
    }

    /* renamed from: q */
    public final /* synthetic */ void m66045q(C15270j c15270j, Task task) {
        synchronized (this.f60773f) {
            this.f60772e.remove(c15270j);
        }
    }

    /* renamed from: r */
    public final void m66046r(C15270j c15270j) {
        synchronized (this.f60773f) {
            this.f60772e.remove(c15270j);
        }
        synchronized (this.f60773f) {
            try {
                if (this.f60778k.get() > 0 && this.f60778k.decrementAndGet() > 0) {
                    this.f60769b.m66025d("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    m66042c().post(new C20638n(this));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: s */
    public final RemoteException m66047s() {
        return new RemoteException(String.valueOf(this.f60770c).concat(" : Binder has died."));
    }

    /* renamed from: t */
    public final void m66048t() {
        synchronized (this.f60773f) {
            try {
                Iterator it = this.f60772e.iterator();
                while (it.hasNext()) {
                    ((C15270j) it.next()).m53170d(m66047s());
                }
                this.f60772e.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
