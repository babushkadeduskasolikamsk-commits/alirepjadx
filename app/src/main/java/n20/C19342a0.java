package n20;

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
import com.google.android.play.core.appupdate.C11141p;
import com.google.android.play.core.appupdate.internal.zzy;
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

/* renamed from: n20.a0 */
/* loaded from: classes5.dex */
public final class C19342a0 {

    /* renamed from: o */
    public static final Map f56731o = new HashMap();

    /* renamed from: a */
    public final Context f56732a;

    /* renamed from: b */
    public final C19358p f56733b;

    /* renamed from: g */
    public boolean f56738g;

    /* renamed from: h */
    public final Intent f56739h;

    /* renamed from: l */
    public ServiceConnection f56743l;

    /* renamed from: m */
    public IInterface f56744m;

    /* renamed from: n */
    public final C11141p f56745n;

    /* renamed from: d */
    public final List f56735d = new ArrayList();

    /* renamed from: e */
    public final Set f56736e = new HashSet();

    /* renamed from: f */
    public final Object f56737f = new Object();

    /* renamed from: j */
    public final IBinder.DeathRecipient f56741j = new IBinder.DeathRecipient() { // from class: n20.s
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C19342a0.m62067j(this.f56764a);
        }
    };

    /* renamed from: k */
    public final AtomicInteger f56742k = new AtomicInteger(0);

    /* renamed from: c */
    public final String f56734c = "AppUpdateService";

    /* renamed from: i */
    public final WeakReference f56740i = new WeakReference(null);

    public C19342a0(Context context, C19358p c19358p, String str, Intent intent, C11141p c11141p, InterfaceC19364v interfaceC19364v) {
        this.f56732a = context;
        this.f56733b = c19358p;
        this.f56739h = intent;
        this.f56745n = c11141p;
    }

    /* renamed from: j */
    public static /* synthetic */ void m62067j(C19342a0 c19342a0) {
        c19342a0.f56733b.m62098c("reportBinderDeath", new Object[0]);
        AbstractC0272a.m854a(c19342a0.f56740i.get());
        c19342a0.f56733b.m62098c("%s : Binder has died.", c19342a0.f56734c);
        Iterator it = c19342a0.f56735d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC19359q) it.next()).m62101c(c19342a0.m62081v());
        }
        c19342a0.f56735d.clear();
        synchronized (c19342a0.f56737f) {
            c19342a0.m62082w();
        }
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ void m62071n(final C19342a0 c19342a0, final C15270j c15270j) {
        c19342a0.f56736e.add(c15270j);
        c15270j.m53167a().mo37719c(new InterfaceC15260e() { // from class: n20.r
            @Override // i10.InterfaceC15260e
            public final void onComplete(Task task) {
                this.f56762a.m62079t(c15270j, task);
            }
        });
    }

    /* renamed from: p */
    public static /* bridge */ /* synthetic */ void m62073p(C19342a0 c19342a0, AbstractRunnableC19359q abstractRunnableC19359q) {
        if (c19342a0.f56744m != null || c19342a0.f56738g) {
            if (!c19342a0.f56738g) {
                abstractRunnableC19359q.run();
                return;
            } else {
                c19342a0.f56733b.m62098c("Waiting to bind to the service.", new Object[0]);
                c19342a0.f56735d.add(abstractRunnableC19359q);
                return;
            }
        }
        c19342a0.f56733b.m62098c("Initiate binding to the service.", new Object[0]);
        c19342a0.f56735d.add(abstractRunnableC19359q);
        ServiceConnectionC19368z serviceConnectionC19368z = new ServiceConnectionC19368z(c19342a0, null);
        c19342a0.f56743l = serviceConnectionC19368z;
        c19342a0.f56738g = true;
        if (c19342a0.f56732a.bindService(c19342a0.f56739h, serviceConnectionC19368z, 1)) {
            return;
        }
        c19342a0.f56733b.m62098c("Failed to bind to the service.", new Object[0]);
        c19342a0.f56738g = false;
        Iterator it = c19342a0.f56735d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC19359q) it.next()).m62101c(new zzy());
        }
        c19342a0.f56735d.clear();
    }

    /* renamed from: q */
    public static /* bridge */ /* synthetic */ void m62074q(C19342a0 c19342a0) throws RemoteException {
        c19342a0.f56733b.m62098c("linkToDeath", new Object[0]);
        try {
            c19342a0.f56744m.asBinder().linkToDeath(c19342a0.f56741j, 0);
        } catch (RemoteException e11) {
            c19342a0.f56733b.m62097b(e11, "linkToDeath failed", new Object[0]);
        }
    }

    /* renamed from: r */
    public static /* bridge */ /* synthetic */ void m62075r(C19342a0 c19342a0) {
        c19342a0.f56733b.m62098c("unlinkToDeath", new Object[0]);
        c19342a0.f56744m.asBinder().unlinkToDeath(c19342a0.f56741j, 0);
    }

    /* renamed from: c */
    public final Handler m62076c() {
        Handler handler;
        Map map = f56731o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f56734c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f56734c, 10);
                    handlerThread.start();
                    map.put(this.f56734c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f56734c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    /* renamed from: e */
    public final IInterface m62077e() {
        return this.f56744m;
    }

    /* renamed from: s */
    public final void m62078s(AbstractRunnableC19359q abstractRunnableC19359q, C15270j c15270j) {
        m62076c().post(new C19362t(this, abstractRunnableC19359q.m62100b(), c15270j, abstractRunnableC19359q));
    }

    /* renamed from: t */
    public final /* synthetic */ void m62079t(C15270j c15270j, Task task) {
        synchronized (this.f56737f) {
            this.f56736e.remove(c15270j);
        }
    }

    /* renamed from: u */
    public final void m62080u(C15270j c15270j) {
        synchronized (this.f56737f) {
            this.f56736e.remove(c15270j);
        }
        m62076c().post(new C19363u(this));
    }

    /* renamed from: v */
    public final RemoteException m62081v() {
        return new RemoteException(String.valueOf(this.f56734c).concat(" : Binder has died."));
    }

    /* renamed from: w */
    public final void m62082w() {
        Iterator it = this.f56736e.iterator();
        while (it.hasNext()) {
            ((C15270j) it.next()).m53170d(m62081v());
        }
        this.f56736e.clear();
    }
}
