package androidx.work.impl;

import android.content.Context;
import androidx.work.AbstractC2930i;
import androidx.work.AbstractC2994l;
import androidx.work.AbstractC2995m;
import androidx.work.C2922a;
import androidx.work.C2926e;
import androidx.work.WorkInfo$State;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.utils.futures.C2986a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p636u4.InterfaceC21994a;
import p667v4.AbstractC22390x;
import p667v4.C22379m;
import p667v4.C22387u;
import p667v4.InterfaceC22367b;
import p667v4.InterfaceC22388v;
import p697w4.AbstractC22659m;
import p697w4.C22670x;
import p697w4.C22671y;
import p697w4.ExecutorC22665s;
import p697w4.RunnableC22669w;
import p732x4.InterfaceC22905c;

/* renamed from: androidx.work.impl.j0 */
/* loaded from: classes.dex */
public class RunnableC2965j0 implements Runnable {

    /* renamed from: s */
    public static final String f10755s = AbstractC2995m.m14049i("WorkerWrapper");

    /* renamed from: a */
    public Context f10756a;

    /* renamed from: b */
    public final String f10757b;

    /* renamed from: c */
    public List f10758c;

    /* renamed from: d */
    public WorkerParameters.C2921a f10759d;

    /* renamed from: e */
    public C22387u f10760e;

    /* renamed from: f */
    public AbstractC2994l f10761f;

    /* renamed from: g */
    public InterfaceC22905c f10762g;

    /* renamed from: i */
    public C2922a f10764i;

    /* renamed from: j */
    public InterfaceC21994a f10765j;

    /* renamed from: k */
    public WorkDatabase f10766k;

    /* renamed from: l */
    public InterfaceC22388v f10767l;

    /* renamed from: m */
    public InterfaceC22367b f10768m;

    /* renamed from: n */
    public List f10769n;

    /* renamed from: o */
    public String f10770o;

    /* renamed from: r */
    public volatile boolean f10773r;

    /* renamed from: h */
    public AbstractC2994l.a f10763h = AbstractC2994l.a.m14041a();

    /* renamed from: p */
    public C2986a f10771p = C2986a.m14013t();

    /* renamed from: q */
    public final C2986a f10772q = C2986a.m14013t();

    /* renamed from: androidx.work.impl.j0$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceFutureC11769o f10774a;

        public a(InterfaceFutureC11769o interfaceFutureC11769o) {
            this.f10774a = interfaceFutureC11769o;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RunnableC2965j0.this.f10772q.isCancelled()) {
                return;
            }
            try {
                this.f10774a.get();
                AbstractC2995m.m14047e().mo14050a(RunnableC2965j0.f10755s, "Starting work for " + RunnableC2965j0.this.f10760e.f66480c);
                RunnableC2965j0 runnableC2965j0 = RunnableC2965j0.this;
                runnableC2965j0.f10772q.mo14005r(runnableC2965j0.f10761f.startWork());
            } catch (Throwable th2) {
                RunnableC2965j0.this.f10772q.mo14004q(th2);
            }
        }
    }

    /* renamed from: androidx.work.impl.j0$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f10776a;

        public b(String str) {
            this.f10776a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    AbstractC2994l.a aVar = (AbstractC2994l.a) RunnableC2965j0.this.f10772q.get();
                    if (aVar == null) {
                        AbstractC2995m.m14047e().mo14052c(RunnableC2965j0.f10755s, RunnableC2965j0.this.f10760e.f66480c + " returned a null result. Treating it as a failure.");
                    } else {
                        AbstractC2995m.m14047e().mo14050a(RunnableC2965j0.f10755s, RunnableC2965j0.this.f10760e.f66480c + " returned a " + aVar + ".");
                        RunnableC2965j0.this.f10763h = aVar;
                    }
                    RunnableC2965j0.this.m13940i();
                } catch (InterruptedException e11) {
                    e = e11;
                    AbstractC2995m.m14047e().mo14053d(RunnableC2965j0.f10755s, this.f10776a + " failed because it threw an exception/error", e);
                    RunnableC2965j0.this.m13940i();
                } catch (CancellationException e12) {
                    AbstractC2995m.m14047e().mo14055g(RunnableC2965j0.f10755s, this.f10776a + " was cancelled", e12);
                    RunnableC2965j0.this.m13940i();
                } catch (ExecutionException e13) {
                    e = e13;
                    AbstractC2995m.m14047e().mo14053d(RunnableC2965j0.f10755s, this.f10776a + " failed because it threw an exception/error", e);
                    RunnableC2965j0.this.m13940i();
                }
            } catch (Throwable th2) {
                RunnableC2965j0.this.m13940i();
                throw th2;
            }
        }
    }

    /* renamed from: androidx.work.impl.j0$c */
    public static class c {

        /* renamed from: a */
        public Context f10778a;

        /* renamed from: b */
        public AbstractC2994l f10779b;

        /* renamed from: c */
        public InterfaceC21994a f10780c;

        /* renamed from: d */
        public InterfaceC22905c f10781d;

        /* renamed from: e */
        public C2922a f10782e;

        /* renamed from: f */
        public WorkDatabase f10783f;

        /* renamed from: g */
        public C22387u f10784g;

        /* renamed from: h */
        public List f10785h;

        /* renamed from: i */
        public final List f10786i;

        /* renamed from: j */
        public WorkerParameters.C2921a f10787j = new WorkerParameters.C2921a();

        public c(Context context, C2922a c2922a, InterfaceC22905c interfaceC22905c, InterfaceC21994a interfaceC21994a, WorkDatabase workDatabase, C22387u c22387u, List list) {
            this.f10778a = context.getApplicationContext();
            this.f10781d = interfaceC22905c;
            this.f10780c = interfaceC21994a;
            this.f10782e = c2922a;
            this.f10783f = workDatabase;
            this.f10784g = c22387u;
            this.f10786i = list;
        }

        /* renamed from: b */
        public RunnableC2965j0 m13951b() {
            return new RunnableC2965j0(this);
        }

        /* renamed from: c */
        public c m13952c(WorkerParameters.C2921a c2921a) {
            if (c2921a != null) {
                this.f10787j = c2921a;
            }
            return this;
        }

        /* renamed from: d */
        public c m13953d(List list) {
            this.f10785h = list;
            return this;
        }
    }

    public RunnableC2965j0(c cVar) {
        this.f10756a = cVar.f10778a;
        this.f10762g = cVar.f10781d;
        this.f10765j = cVar.f10780c;
        C22387u c22387u = cVar.f10784g;
        this.f10760e = c22387u;
        this.f10757b = c22387u.f66478a;
        this.f10758c = cVar.f10785h;
        this.f10759d = cVar.f10787j;
        this.f10761f = cVar.f10779b;
        this.f10764i = cVar.f10782e;
        WorkDatabase workDatabase = cVar.f10783f;
        this.f10766k = workDatabase;
        this.f10767l = workDatabase.mo13803k0();
        this.f10768m = this.f10766k.mo13798f0();
        this.f10769n = cVar.f10786i;
    }

    /* renamed from: a */
    public static /* synthetic */ void m13932a(RunnableC2965j0 runnableC2965j0, InterfaceFutureC11769o interfaceFutureC11769o) {
        if (runnableC2965j0.f10772q.isCancelled()) {
            interfaceFutureC11769o.cancel(true);
        }
    }

    /* renamed from: b */
    public final String m13933b(List list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f10757b);
        sb2.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z11) {
                z11 = false;
            } else {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            sb2.append(str);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    /* renamed from: c */
    public InterfaceFutureC11769o m13934c() {
        return this.f10771p;
    }

    /* renamed from: d */
    public C22379m m13935d() {
        return AbstractC22390x.m71375a(this.f10760e);
    }

    /* renamed from: e */
    public C22387u m13936e() {
        return this.f10760e;
    }

    /* renamed from: f */
    public final void m13937f(AbstractC2994l.a aVar) {
        if (aVar instanceof AbstractC2994l.a.c) {
            AbstractC2995m.m14047e().mo14054f(f10755s, "Worker result SUCCESS for " + this.f10770o);
            if (this.f10760e.m71347j()) {
                m13942k();
                return;
            } else {
                m13947p();
                return;
            }
        }
        if (aVar instanceof AbstractC2994l.a.b) {
            AbstractC2995m.m14047e().mo14054f(f10755s, "Worker result RETRY for " + this.f10770o);
            m13941j();
            return;
        }
        AbstractC2995m.m14047e().mo14054f(f10755s, "Worker result FAILURE for " + this.f10770o);
        if (this.f10760e.m71347j()) {
            m13942k();
        } else {
            m13946o();
        }
    }

    /* renamed from: g */
    public void m13938g() {
        this.f10773r = true;
        m13948q();
        this.f10772q.cancel(true);
        if (this.f10761f != null && this.f10772q.isCancelled()) {
            this.f10761f.stop();
            return;
        }
        AbstractC2995m.m14047e().mo14050a(f10755s, "WorkSpec " + this.f10760e + " is already done. Not interrupting.");
    }

    /* renamed from: h */
    public final void m13939h(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f10767l.mo71356g(str2) != WorkInfo$State.CANCELLED) {
                this.f10767l.mo71366q(WorkInfo$State.FAILED, str2);
            }
            linkedList.addAll(this.f10768m.mo71287a(str2));
        }
    }

    /* renamed from: i */
    public void m13940i() {
        if (!m13948q()) {
            this.f10766k.m12638l();
            try {
                WorkInfo$State workInfo$StateMo71356g = this.f10767l.mo71356g(this.f10757b);
                this.f10766k.mo13802j0().mo71333a(this.f10757b);
                if (workInfo$StateMo71356g == null) {
                    m13943l(false);
                } else if (workInfo$StateMo71356g == WorkInfo$State.RUNNING) {
                    m13937f(this.f10763h);
                } else if (!workInfo$StateMo71356g.isFinished()) {
                    m13941j();
                }
                this.f10766k.m12633c0();
                this.f10766k.m12645u();
            } catch (Throwable th2) {
                this.f10766k.m12645u();
                throw th2;
            }
        }
        List list = this.f10758c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC2975t) it.next()).mo13974d(this.f10757b);
            }
            AbstractC2976u.m13977b(this.f10764i, this.f10766k, this.f10758c);
        }
    }

    /* renamed from: j */
    public final void m13941j() {
        this.f10766k.m12638l();
        try {
            this.f10767l.mo71366q(WorkInfo$State.ENQUEUED, this.f10757b);
            this.f10767l.mo71358i(this.f10757b, System.currentTimeMillis());
            this.f10767l.mo71363n(this.f10757b, -1L);
            this.f10766k.m12633c0();
        } finally {
            this.f10766k.m12645u();
            m13943l(true);
        }
    }

    /* renamed from: k */
    public final void m13942k() {
        this.f10766k.m12638l();
        try {
            this.f10767l.mo71358i(this.f10757b, System.currentTimeMillis());
            this.f10767l.mo71366q(WorkInfo$State.ENQUEUED, this.f10757b);
            this.f10767l.mo71370u(this.f10757b);
            this.f10767l.mo71351b(this.f10757b);
            this.f10767l.mo71363n(this.f10757b, -1L);
            this.f10766k.m12633c0();
        } finally {
            this.f10766k.m12645u();
            m13943l(false);
        }
    }

    /* renamed from: l */
    public final void m13943l(boolean z11) {
        this.f10766k.m12638l();
        try {
            if (!this.f10766k.mo13803k0().mo71369t()) {
                AbstractC22659m.m72196a(this.f10756a, RescheduleReceiver.class, false);
            }
            if (z11) {
                this.f10767l.mo71366q(WorkInfo$State.ENQUEUED, this.f10757b);
                this.f10767l.mo71363n(this.f10757b, -1L);
            }
            if (this.f10760e != null && this.f10761f != null && this.f10765j.mo13959b(this.f10757b)) {
                this.f10765j.mo13958a(this.f10757b);
            }
            this.f10766k.m12633c0();
            this.f10766k.m12645u();
            this.f10771p.mo14003p(Boolean.valueOf(z11));
        } catch (Throwable th2) {
            this.f10766k.m12645u();
            throw th2;
        }
    }

    /* renamed from: m */
    public final void m13944m() {
        WorkInfo$State workInfo$StateMo71356g = this.f10767l.mo71356g(this.f10757b);
        if (workInfo$StateMo71356g == WorkInfo$State.RUNNING) {
            AbstractC2995m.m14047e().mo14050a(f10755s, "Status for " + this.f10757b + " is RUNNING; not doing any work and rescheduling for later execution");
            m13943l(true);
            return;
        }
        AbstractC2995m.m14047e().mo14050a(f10755s, "Status for " + this.f10757b + " is " + workInfo$StateMo71356g + " ; not doing any work");
        m13943l(false);
    }

    /* renamed from: n */
    public final void m13945n() {
        C2926e c2926eMo13701b;
        if (m13948q()) {
            return;
        }
        this.f10766k.m12638l();
        try {
            C22387u c22387u = this.f10760e;
            if (c22387u.f66479b != WorkInfo$State.ENQUEUED) {
                m13944m();
                this.f10766k.m12633c0();
                AbstractC2995m.m14047e().mo14050a(f10755s, this.f10760e.f66480c + " is not in ENQUEUED state. Nothing more to do");
                return;
            }
            if ((c22387u.m71347j() || this.f10760e.m71346i()) && System.currentTimeMillis() < this.f10760e.m71341c()) {
                AbstractC2995m.m14047e().mo14050a(f10755s, String.format("Delaying execution for %s because it is being executed before schedule.", this.f10760e.f66480c));
                m13943l(true);
                this.f10766k.m12633c0();
                return;
            }
            this.f10766k.m12633c0();
            this.f10766k.m12645u();
            if (this.f10760e.m71347j()) {
                c2926eMo13701b = this.f10760e.f66482e;
            } else {
                AbstractC2930i abstractC2930iM14040b = this.f10764i.m13742f().m14040b(this.f10760e.f66481d);
                if (abstractC2930iM14040b == null) {
                    AbstractC2995m.m14047e().mo14052c(f10755s, "Could not create Input Merger " + this.f10760e.f66481d);
                    m13946o();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f10760e.f66482e);
                arrayList.addAll(this.f10767l.mo71360k(this.f10757b));
                c2926eMo13701b = abstractC2930iM14040b.mo13701b(arrayList);
            }
            C2926e c2926e = c2926eMo13701b;
            UUID uuidFromString = UUID.fromString(this.f10757b);
            List list = this.f10769n;
            WorkerParameters.C2921a c2921a = this.f10759d;
            C22387u c22387u2 = this.f10760e;
            WorkerParameters workerParameters = new WorkerParameters(uuidFromString, c2926e, list, c2921a, c22387u2.f66488k, c22387u2.m71343f(), this.f10764i.m13740d(), this.f10762g, this.f10764i.m13750n(), new C22671y(this.f10766k, this.f10762g), new C22670x(this.f10766k, this.f10765j, this.f10762g));
            if (this.f10761f == null) {
                this.f10761f = this.f10764i.m13750n().m14084b(this.f10756a, this.f10760e.f66480c, workerParameters);
            }
            AbstractC2994l abstractC2994l = this.f10761f;
            if (abstractC2994l == null) {
                AbstractC2995m.m14047e().mo14052c(f10755s, "Could not create Worker " + this.f10760e.f66480c);
                m13946o();
                return;
            }
            if (abstractC2994l.isUsed()) {
                AbstractC2995m.m14047e().mo14052c(f10755s, "Received an already-used Worker " + this.f10760e.f66480c + "; Worker Factory should return new instances");
                m13946o();
                return;
            }
            this.f10761f.setUsed();
            if (!m13949r()) {
                m13944m();
                return;
            }
            if (m13948q()) {
                return;
            }
            RunnableC22669w runnableC22669w = new RunnableC22669w(this.f10756a, this.f10760e, this.f10761f, workerParameters.m13726b(), this.f10762g);
            this.f10762g.mo72562a().execute(runnableC22669w);
            final InterfaceFutureC11769o interfaceFutureC11769oM72210b = runnableC22669w.m72210b();
            this.f10772q.mo5612b(new Runnable() { // from class: androidx.work.impl.i0
                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC2965j0.m13932a(this.f10752a, interfaceFutureC11769oM72210b);
                }
            }, new ExecutorC22665s());
            interfaceFutureC11769oM72210b.mo5612b(new a(interfaceFutureC11769oM72210b), this.f10762g.mo72562a());
            this.f10772q.mo5612b(new b(this.f10770o), this.f10762g.mo72563b());
        } finally {
            this.f10766k.m12645u();
        }
    }

    /* renamed from: o */
    public void m13946o() {
        this.f10766k.m12638l();
        try {
            m13939h(this.f10757b);
            this.f10767l.mo71367r(this.f10757b, ((AbstractC2994l.a.C23516a) this.f10763h).m14045e());
            this.f10766k.m12633c0();
        } finally {
            this.f10766k.m12645u();
            m13943l(false);
        }
    }

    /* renamed from: p */
    public final void m13947p() {
        this.f10766k.m12638l();
        try {
            this.f10767l.mo71366q(WorkInfo$State.SUCCEEDED, this.f10757b);
            this.f10767l.mo71367r(this.f10757b, ((AbstractC2994l.a.c) this.f10763h).m14046e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.f10768m.mo71287a(this.f10757b)) {
                if (this.f10767l.mo71356g(str) == WorkInfo$State.BLOCKED && this.f10768m.mo71288b(str)) {
                    AbstractC2995m.m14047e().mo14054f(f10755s, "Setting status to enqueued for " + str);
                    this.f10767l.mo71366q(WorkInfo$State.ENQUEUED, str);
                    this.f10767l.mo71358i(str, jCurrentTimeMillis);
                }
            }
            this.f10766k.m12633c0();
            this.f10766k.m12645u();
            m13943l(false);
        } catch (Throwable th2) {
            this.f10766k.m12645u();
            m13943l(false);
            throw th2;
        }
    }

    /* renamed from: q */
    public final boolean m13948q() {
        if (!this.f10773r) {
            return false;
        }
        AbstractC2995m.m14047e().mo14050a(f10755s, "Work interrupted for " + this.f10770o);
        if (this.f10767l.mo71356g(this.f10757b) == null) {
            m13943l(false);
        } else {
            m13943l(!r0.isFinished());
        }
        return true;
    }

    /* renamed from: r */
    public final boolean m13949r() {
        boolean z11;
        this.f10766k.m12638l();
        try {
            if (this.f10767l.mo71356g(this.f10757b) == WorkInfo$State.ENQUEUED) {
                this.f10767l.mo71366q(WorkInfo$State.RUNNING, this.f10757b);
                this.f10767l.mo71371v(this.f10757b);
                z11 = true;
            } else {
                z11 = false;
            }
            this.f10766k.m12633c0();
            this.f10766k.m12645u();
            return z11;
        } catch (Throwable th2) {
            this.f10766k.m12645u();
            throw th2;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f10770o = m13933b(this.f10769n);
        m13945n();
    }
}
