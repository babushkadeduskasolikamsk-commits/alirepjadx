package jc0;

import hc0.AbstractC15098b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: jc0.e */
/* loaded from: classes3.dex */
public final class C17489e {

    /* renamed from: i */
    public static final Logger f50555i;

    /* renamed from: a */
    public int f50557a;

    /* renamed from: b */
    public boolean f50558b;

    /* renamed from: c */
    public long f50559c;

    /* renamed from: d */
    public final List f50560d;

    /* renamed from: e */
    public final List f50561e;

    /* renamed from: f */
    public final Runnable f50562f;

    /* renamed from: g */
    public final a f50563g;

    /* renamed from: j */
    public static final b f50556j = new b(null);

    /* renamed from: h */
    public static final C17489e f50554h = new C17489e(new c(AbstractC15098b.m52740L(AbstractC15098b.f44683i + " TaskRunner", true)));

    /* renamed from: jc0.e$a */
    public interface a {
        /* renamed from: a */
        long mo57190a();

        /* renamed from: b */
        void mo57191b(C17489e c17489e);

        /* renamed from: c */
        void mo57192c(C17489e c17489e, long j11);

        void execute(Runnable runnable);
    }

    /* renamed from: jc0.e$b */
    public static final class b {
        public b() {
        }

        /* renamed from: a */
        public final Logger m57193a() {
            return C17489e.f50555i;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: jc0.e$c */
    public static final class c implements a {

        /* renamed from: a */
        public final ThreadPoolExecutor f50564a;

        public c(ThreadFactory threadFactory) {
            Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
            this.f50564a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // jc0.C17489e.a
        /* renamed from: a */
        public long mo57190a() {
            return System.nanoTime();
        }

        @Override // jc0.C17489e.a
        /* renamed from: b */
        public void mo57191b(C17489e taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // jc0.C17489e.a
        /* renamed from: c */
        public void mo57192c(C17489e taskRunner, long j11) throws InterruptedException {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            long j12 = j11 / 1000000;
            long j13 = j11 - (1000000 * j12);
            if (j12 > 0 || j11 > 0) {
                taskRunner.wait(j12, (int) j13);
            }
        }

        @Override // jc0.C17489e.a
        public void execute(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f50564a.execute(runnable);
        }
    }

    /* renamed from: jc0.e$d */
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC17485a abstractC17485aM57183d;
            long jMo57190a;
            while (true) {
                synchronized (C17489e.this) {
                    abstractC17485aM57183d = C17489e.this.m57183d();
                }
                if (abstractC17485aM57183d == null) {
                    return;
                }
                C17488d c17488dM57159d = abstractC17485aM57183d.m57159d();
                Intrinsics.checkNotNull(c17488dM57159d);
                boolean zIsLoggable = C17489e.f50556j.m57193a().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jMo57190a = c17488dM57159d.m57174h().m57186g().mo57190a();
                    AbstractC17486b.m57165c(abstractC17485aM57183d, c17488dM57159d, "starting");
                } else {
                    jMo57190a = -1;
                }
                try {
                    try {
                        C17489e.this.m57189j(abstractC17485aM57183d);
                        Unit unit = Unit.INSTANCE;
                        if (zIsLoggable) {
                            AbstractC17486b.m57165c(abstractC17485aM57183d, c17488dM57159d, "finished run in " + AbstractC17486b.m57164b(c17488dM57159d.m57174h().m57186g().mo57190a() - jMo57190a));
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    if (zIsLoggable) {
                        AbstractC17486b.m57165c(abstractC17485aM57183d, c17488dM57159d, "failed a run in " + AbstractC17486b.m57164b(c17488dM57159d.m57174h().m57186g().mo57190a() - jMo57190a));
                    }
                    throw th2;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(C17489e.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        f50555i = logger;
    }

    public C17489e(a backend) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.f50563g = backend;
        this.f50557a = 10000;
        this.f50560d = new ArrayList();
        this.f50561e = new ArrayList();
        this.f50562f = new d();
    }

    /* renamed from: c */
    public final void m57182c(AbstractC17485a abstractC17485a, long j11) {
        if (AbstractC15098b.f44682h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        C17488d c17488dM57159d = abstractC17485a.m57159d();
        Intrinsics.checkNotNull(c17488dM57159d);
        if (!(c17488dM57159d.m57169c() == abstractC17485a)) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zM57170d = c17488dM57159d.m57170d();
        c17488dM57159d.m57178m(false);
        c17488dM57159d.m57177l(null);
        this.f50560d.remove(c17488dM57159d);
        if (j11 != -1 && !zM57170d && !c17488dM57159d.m57173g()) {
            c17488dM57159d.m57176k(abstractC17485a, j11, true);
        }
        if (c17488dM57159d.m57171e().isEmpty()) {
            return;
        }
        this.f50561e.add(c17488dM57159d);
    }

    /* renamed from: d */
    public final AbstractC17485a m57183d() {
        boolean z11;
        if (AbstractC15098b.f44682h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        while (!this.f50561e.isEmpty()) {
            long jMo57190a = this.f50563g.mo57190a();
            Iterator it = this.f50561e.iterator();
            long jMin = LongCompanionObject.MAX_VALUE;
            AbstractC17485a abstractC17485a = null;
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                }
                AbstractC17485a abstractC17485a2 = (AbstractC17485a) ((C17488d) it.next()).m57171e().get(0);
                long jMax = Math.max(0L, abstractC17485a2.m57158c() - jMo57190a);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (abstractC17485a != null) {
                        z11 = true;
                        break;
                    }
                    abstractC17485a = abstractC17485a2;
                }
            }
            if (abstractC17485a != null) {
                m57184e(abstractC17485a);
                if (z11 || (!this.f50558b && !this.f50561e.isEmpty())) {
                    this.f50563g.execute(this.f50562f);
                }
                return abstractC17485a;
            }
            if (this.f50558b) {
                if (jMin < this.f50559c - jMo57190a) {
                    this.f50563g.mo57191b(this);
                }
                return null;
            }
            this.f50558b = true;
            this.f50559c = jMo57190a + jMin;
            try {
                try {
                    this.f50563g.mo57192c(this, jMin);
                } catch (InterruptedException unused) {
                    m57185f();
                }
            } finally {
                this.f50558b = false;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m57184e(AbstractC17485a abstractC17485a) {
        if (!AbstractC15098b.f44682h || Thread.holdsLock(this)) {
            abstractC17485a.m57162g(-1L);
            C17488d c17488dM57159d = abstractC17485a.m57159d();
            Intrinsics.checkNotNull(c17488dM57159d);
            c17488dM57159d.m57171e().remove(abstractC17485a);
            this.f50561e.remove(c17488dM57159d);
            c17488dM57159d.m57177l(abstractC17485a);
            this.f50560d.add(c17488dM57159d);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        sb2.append(threadCurrentThread.getName());
        sb2.append(" MUST hold lock on ");
        sb2.append(this);
        throw new AssertionError(sb2.toString());
    }

    /* renamed from: f */
    public final void m57185f() {
        for (int size = this.f50560d.size() - 1; size >= 0; size--) {
            ((C17488d) this.f50560d.get(size)).m57168b();
        }
        for (int size2 = this.f50561e.size() - 1; size2 >= 0; size2--) {
            C17488d c17488d = (C17488d) this.f50561e.get(size2);
            c17488d.m57168b();
            if (c17488d.m57171e().isEmpty()) {
                this.f50561e.remove(size2);
            }
        }
    }

    /* renamed from: g */
    public final a m57186g() {
        return this.f50563g;
    }

    /* renamed from: h */
    public final void m57187h(C17488d taskQueue) {
        Intrinsics.checkNotNullParameter(taskQueue, "taskQueue");
        if (AbstractC15098b.f44682h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        if (taskQueue.m57169c() == null) {
            if (taskQueue.m57171e().isEmpty()) {
                this.f50561e.remove(taskQueue);
            } else {
                AbstractC15098b.m52753a(this.f50561e, taskQueue);
            }
        }
        if (this.f50558b) {
            this.f50563g.mo57191b(this);
        } else {
            this.f50563g.execute(this.f50562f);
        }
    }

    /* renamed from: i */
    public final C17488d m57188i() {
        int i11;
        synchronized (this) {
            i11 = this.f50557a;
            this.f50557a = i11 + 1;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('Q');
        sb2.append(i11);
        return new C17488d(this, sb2.toString());
    }

    /* renamed from: j */
    public final void m57189j(AbstractC17485a abstractC17485a) {
        if (AbstractC15098b.f44682h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        Thread currentThread = Thread.currentThread();
        Intrinsics.checkNotNullExpressionValue(currentThread, "currentThread");
        String name = currentThread.getName();
        currentThread.setName(abstractC17485a.m57157b());
        try {
            long jMo57161f = abstractC17485a.mo57161f();
            synchronized (this) {
                m57182c(abstractC17485a, jMo57161f);
                Unit unit = Unit.INSTANCE;
            }
            currentThread.setName(name);
        } catch (Throwable th2) {
            synchronized (this) {
                m57182c(abstractC17485a, -1L);
                Unit unit2 = Unit.INSTANCE;
                currentThread.setName(name);
                throw th2;
            }
        }
    }
}
