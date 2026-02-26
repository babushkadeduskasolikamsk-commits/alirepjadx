package ma0;

import androidx.concurrent.futures.AbstractC1425a;
import ja0.AbstractC17479a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref;

/* renamed from: ma0.k */
/* loaded from: classes3.dex */
public final class C19080k {

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f55556b = AtomicReferenceFieldUpdater.newUpdater(C19080k.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f55557c = AtomicIntegerFieldUpdater.newUpdater(C19080k.class, "producerIndex$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f55558d = AtomicIntegerFieldUpdater.newUpdater(C19080k.class, "consumerIndex$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f55559e = AtomicIntegerFieldUpdater.newUpdater(C19080k.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a */
    public final AtomicReferenceArray f55560a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* renamed from: a */
    public final AbstractRunnableC19076g m61165a(AbstractRunnableC19076g abstractRunnableC19076g, boolean z11) {
        if (z11) {
            return m61166b(abstractRunnableC19076g);
        }
        AbstractRunnableC19076g abstractRunnableC19076g2 = (AbstractRunnableC19076g) f55556b.getAndSet(this, abstractRunnableC19076g);
        if (abstractRunnableC19076g2 == null) {
            return null;
        }
        return m61166b(abstractRunnableC19076g2);
    }

    /* renamed from: b */
    public final AbstractRunnableC19076g m61166b(AbstractRunnableC19076g abstractRunnableC19076g) {
        if (m61168e() == 127) {
            return abstractRunnableC19076g;
        }
        if (abstractRunnableC19076g.f55547b) {
            f55559e.incrementAndGet(this);
        }
        int i11 = f55557c.get(this) & 127;
        while (this.f55560a.get(i11) != null) {
            Thread.yield();
        }
        this.f55560a.lazySet(i11, abstractRunnableC19076g);
        f55557c.incrementAndGet(this);
        return null;
    }

    /* renamed from: c */
    public final void m61167c(AbstractRunnableC19076g abstractRunnableC19076g) {
        if (abstractRunnableC19076g == null || !abstractRunnableC19076g.f55547b) {
            return;
        }
        f55559e.decrementAndGet(this);
    }

    /* renamed from: e */
    public final int m61168e() {
        return f55557c.get(this) - f55558d.get(this);
    }

    /* renamed from: i */
    public final int m61169i() {
        return f55556b.get(this) != null ? m61168e() + 1 : m61168e();
    }

    /* renamed from: j */
    public final void m61170j(C19072c c19072c) {
        AbstractRunnableC19076g abstractRunnableC19076g = (AbstractRunnableC19076g) f55556b.getAndSet(this, null);
        if (abstractRunnableC19076g != null) {
            c19072c.m59072a(abstractRunnableC19076g);
        }
        while (m61174n(c19072c)) {
        }
    }

    /* renamed from: k */
    public final AbstractRunnableC19076g m61171k() {
        AbstractRunnableC19076g abstractRunnableC19076g = (AbstractRunnableC19076g) f55556b.getAndSet(this, null);
        return abstractRunnableC19076g == null ? m61173m() : abstractRunnableC19076g;
    }

    /* renamed from: l */
    public final AbstractRunnableC19076g m61172l() {
        return m61175o(true);
    }

    /* renamed from: m */
    public final AbstractRunnableC19076g m61173m() {
        AbstractRunnableC19076g abstractRunnableC19076g;
        while (true) {
            int i11 = f55558d.get(this);
            if (i11 - f55557c.get(this) == 0) {
                return null;
            }
            int i12 = i11 & 127;
            if (f55558d.compareAndSet(this, i11, i11 + 1) && (abstractRunnableC19076g = (AbstractRunnableC19076g) this.f55560a.getAndSet(i12, null)) != null) {
                m61167c(abstractRunnableC19076g);
                return abstractRunnableC19076g;
            }
        }
    }

    /* renamed from: n */
    public final boolean m61174n(C19072c c19072c) {
        AbstractRunnableC19076g abstractRunnableC19076gM61173m = m61173m();
        if (abstractRunnableC19076gM61173m == null) {
            return false;
        }
        c19072c.m59072a(abstractRunnableC19076gM61173m);
        return true;
    }

    /* renamed from: o */
    public final AbstractRunnableC19076g m61175o(boolean z11) {
        AbstractRunnableC19076g abstractRunnableC19076g;
        do {
            abstractRunnableC19076g = (AbstractRunnableC19076g) f55556b.get(this);
            if (abstractRunnableC19076g == null || abstractRunnableC19076g.f55547b != z11) {
                int i11 = f55558d.get(this);
                int i12 = f55557c.get(this);
                while (i11 != i12) {
                    if (z11 && f55559e.get(this) == 0) {
                        return null;
                    }
                    i12--;
                    AbstractRunnableC19076g abstractRunnableC19076gM61177q = m61177q(i12, z11);
                    if (abstractRunnableC19076gM61177q != null) {
                        return abstractRunnableC19076gM61177q;
                    }
                }
                return null;
            }
        } while (!AbstractC1425a.m5639a(f55556b, this, abstractRunnableC19076g, null));
        return abstractRunnableC19076g;
    }

    /* renamed from: p */
    public final AbstractRunnableC19076g m61176p(int i11) {
        int i12 = f55558d.get(this);
        int i13 = f55557c.get(this);
        boolean z11 = i11 == 1;
        while (i12 != i13) {
            if (z11 && f55559e.get(this) == 0) {
                return null;
            }
            int i14 = i12 + 1;
            AbstractRunnableC19076g abstractRunnableC19076gM61177q = m61177q(i12, z11);
            if (abstractRunnableC19076gM61177q != null) {
                return abstractRunnableC19076gM61177q;
            }
            i12 = i14;
        }
        return null;
    }

    /* renamed from: q */
    public final AbstractRunnableC19076g m61177q(int i11, boolean z11) {
        int i12 = i11 & 127;
        AbstractRunnableC19076g abstractRunnableC19076g = (AbstractRunnableC19076g) this.f55560a.get(i12);
        if (abstractRunnableC19076g == null || abstractRunnableC19076g.f55547b != z11 || !AbstractC17479a.m57122a(this.f55560a, i12, abstractRunnableC19076g, null)) {
            return null;
        }
        if (z11) {
            f55559e.decrementAndGet(this);
        }
        return abstractRunnableC19076g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final long m61178r(int i11, Ref.ObjectRef objectRef) {
        T tM61173m = i11 == 3 ? m61173m() : m61176p(i11);
        if (tM61173m == 0) {
            return m61179s(i11, objectRef);
        }
        objectRef.element = tM61173m;
        return -1L;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object, ma0.g] */
    /* renamed from: s */
    public final long m61179s(int i11, Ref.ObjectRef objectRef) {
        ?? r02;
        do {
            r02 = (AbstractRunnableC19076g) f55556b.get(this);
            if (r02 == 0) {
                return -2L;
            }
            if (((r02.f55547b ? 1 : 2) & i11) == 0) {
                return -2L;
            }
            long jMo61155a = AbstractC19078i.f55554f.mo61155a() - r02.f55546a;
            long j11 = AbstractC19078i.f55550b;
            if (jMo61155a < j11) {
                return j11 - jMo61155a;
            }
        } while (!AbstractC1425a.m5639a(f55556b, this, r02, null));
        objectRef.element = r02;
        return -1L;
    }
}
