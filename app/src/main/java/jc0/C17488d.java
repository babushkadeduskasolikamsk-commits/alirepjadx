package jc0;

import hc0.AbstractC15098b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: jc0.d */
/* loaded from: classes3.dex */
public final class C17488d {

    /* renamed from: a */
    public boolean f50548a;

    /* renamed from: b */
    public AbstractC17485a f50549b;

    /* renamed from: c */
    public final List f50550c;

    /* renamed from: d */
    public boolean f50551d;

    /* renamed from: e */
    public final C17489e f50552e;

    /* renamed from: f */
    public final String f50553f;

    public C17488d(C17489e taskRunner, String name) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f50552e = taskRunner;
        this.f50553f = name;
        this.f50550c = new ArrayList();
    }

    /* renamed from: j */
    public static /* synthetic */ void m57166j(C17488d c17488d, AbstractC17485a abstractC17485a, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        c17488d.m57175i(abstractC17485a, j11);
    }

    /* renamed from: a */
    public final void m57167a() {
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
        synchronized (this.f50552e) {
            try {
                if (m57168b()) {
                    this.f50552e.m57187h(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final boolean m57168b() {
        AbstractC17485a abstractC17485a = this.f50549b;
        if (abstractC17485a != null) {
            Intrinsics.checkNotNull(abstractC17485a);
            if (abstractC17485a.m57156a()) {
                this.f50551d = true;
            }
        }
        boolean z11 = false;
        for (int size = this.f50550c.size() - 1; size >= 0; size--) {
            if (((AbstractC17485a) this.f50550c.get(size)).m57156a()) {
                AbstractC17485a abstractC17485a2 = (AbstractC17485a) this.f50550c.get(size);
                if (C17489e.f50556j.m57193a().isLoggable(Level.FINE)) {
                    AbstractC17486b.m57165c(abstractC17485a2, this, "canceled");
                }
                this.f50550c.remove(size);
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: c */
    public final AbstractC17485a m57169c() {
        return this.f50549b;
    }

    /* renamed from: d */
    public final boolean m57170d() {
        return this.f50551d;
    }

    /* renamed from: e */
    public final List m57171e() {
        return this.f50550c;
    }

    /* renamed from: f */
    public final String m57172f() {
        return this.f50553f;
    }

    /* renamed from: g */
    public final boolean m57173g() {
        return this.f50548a;
    }

    /* renamed from: h */
    public final C17489e m57174h() {
        return this.f50552e;
    }

    /* renamed from: i */
    public final void m57175i(AbstractC17485a task, long j11) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this.f50552e) {
            if (!this.f50548a) {
                if (m57176k(task, j11, false)) {
                    this.f50552e.m57187h(this);
                }
                Unit unit = Unit.INSTANCE;
            } else if (task.m57156a()) {
                if (C17489e.f50556j.m57193a().isLoggable(Level.FINE)) {
                    AbstractC17486b.m57165c(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (C17489e.f50556j.m57193a().isLoggable(Level.FINE)) {
                    AbstractC17486b.m57165c(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* renamed from: k */
    public final boolean m57176k(AbstractC17485a task, long j11, boolean z11) {
        String str;
        Intrinsics.checkNotNullParameter(task, "task");
        task.m57160e(this);
        long jMo57190a = this.f50552e.m57186g().mo57190a();
        long j12 = jMo57190a + j11;
        int iIndexOf = this.f50550c.indexOf(task);
        if (iIndexOf != -1) {
            if (task.m57158c() <= j12) {
                if (C17489e.f50556j.m57193a().isLoggable(Level.FINE)) {
                    AbstractC17486b.m57165c(task, this, "already scheduled");
                }
                return false;
            }
            this.f50550c.remove(iIndexOf);
        }
        task.m57162g(j12);
        if (C17489e.f50556j.m57193a().isLoggable(Level.FINE)) {
            if (z11) {
                str = "run again after " + AbstractC17486b.m57164b(j12 - jMo57190a);
            } else {
                str = "scheduled after " + AbstractC17486b.m57164b(j12 - jMo57190a);
            }
            AbstractC17486b.m57165c(task, this, str);
        }
        Iterator it = this.f50550c.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((AbstractC17485a) it.next()).m57158c() - jMo57190a > j11) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f50550c.size();
        }
        this.f50550c.add(size, task);
        return size == 0;
    }

    /* renamed from: l */
    public final void m57177l(AbstractC17485a abstractC17485a) {
        this.f50549b = abstractC17485a;
    }

    /* renamed from: m */
    public final void m57178m(boolean z11) {
        this.f50551d = z11;
    }

    /* renamed from: n */
    public final void m57179n() {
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
        synchronized (this.f50552e) {
            try {
                this.f50548a = true;
                if (m57168b()) {
                    this.f50552e.m57187h(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        return this.f50553f;
    }
}
