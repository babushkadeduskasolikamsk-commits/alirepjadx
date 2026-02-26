package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractC1425a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.InterfaceC18507u0;
import kotlinx.coroutines.internal.C18416n0;
import kotlinx.coroutines.internal.C18419p;
import kotlinx.coroutines.internal.InterfaceC18418o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlinx.coroutines.g1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18378g1 extends AbstractC18382h1 implements InterfaceC18507u0 {

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53579e = AtomicReferenceFieldUpdater.newUpdater(AbstractC18378g1.class, Object.class, "_queue$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53580f = AtomicReferenceFieldUpdater.newUpdater(AbstractC18378g1.class, Object.class, "_delayed$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53581g = AtomicIntegerFieldUpdater.newUpdater(AbstractC18378g1.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* renamed from: kotlinx.coroutines.g1$a */
    public final class a extends c {

        /* renamed from: c */
        public final InterfaceC18443m f53582c;

        public a(long j11, InterfaceC18443m interfaceC18443m) {
            super(j11);
            this.f53582c = interfaceC18443m;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f53582c.mo59135x(AbstractC18378g1.this, Unit.INSTANCE);
        }

        @Override // kotlinx.coroutines.AbstractC18378g1.c
        public String toString() {
            return super.toString() + this.f53582c;
        }
    }

    /* renamed from: kotlinx.coroutines.g1$b */
    public static final class b extends c {

        /* renamed from: c */
        public final Runnable f53584c;

        public b(long j11, Runnable runnable) {
            super(j11);
            this.f53584c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f53584c.run();
        }

        @Override // kotlinx.coroutines.AbstractC18378g1.c
        public String toString() {
            return super.toString() + this.f53584c;
        }
    }

    /* renamed from: kotlinx.coroutines.g1$c */
    public static abstract class c implements Runnable, Comparable, InterfaceC18193b1, InterfaceC18418o0 {

        @Nullable
        private volatile Object _heap;

        /* renamed from: a */
        public long f53585a;

        /* renamed from: b */
        public int f53586b = -1;

        public c(long j11) {
            this.f53585a = j11;
        }

        @Override // kotlinx.coroutines.InterfaceC18193b1
        /* renamed from: a */
        public final void mo8036a() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == AbstractC18433j1.f53656a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.m59064h(this);
                    }
                    this._heap = AbstractC18433j1.f53656a;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // kotlinx.coroutines.internal.InterfaceC18418o0
        /* renamed from: b */
        public void mo58935b(C18416n0 c18416n0) {
            if (this._heap == AbstractC18433j1.f53656a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = c18416n0;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC18418o0
        /* renamed from: e */
        public C18416n0 mo58936e() {
            Object obj = this._heap;
            if (obj instanceof C18416n0) {
                return (C18416n0) obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC18418o0
        public int getIndex() {
            return this.f53586b;
        }

        @Override // java.lang.Comparable
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j11 = this.f53585a - cVar.f53585a;
            if (j11 > 0) {
                return 1;
            }
            return j11 < 0 ? -1 : 0;
        }

        /* renamed from: j */
        public final int m58938j(long j11, d dVar, AbstractC18378g1 abstractC18378g1) {
            synchronized (this) {
                if (this._heap == AbstractC18433j1.f53656a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.m59059b();
                        if (abstractC18378g1.m58921h()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f53587c = j11;
                        } else {
                            long j12 = cVar.f53585a;
                            if (j12 - j11 < 0) {
                                j11 = j12;
                            }
                            if (j11 - dVar.f53587c > 0) {
                                dVar.f53587c = j11;
                            }
                        }
                        long j13 = this.f53585a;
                        long j14 = dVar.f53587c;
                        if (j13 - j14 < 0) {
                            this.f53585a = j14;
                        }
                        dVar.m59058a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        /* renamed from: k */
        public final boolean m58939k(long j11) {
            return j11 - this.f53585a >= 0;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC18418o0
        public void setIndex(int i11) {
            this.f53586b = i11;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f53585a + ']';
        }
    }

    /* renamed from: kotlinx.coroutines.g1$d */
    public static final class d extends C18416n0 {

        /* renamed from: c */
        public long f53587c;

        public d(long j11) {
            this.f53587c = j11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final boolean m58921h() {
        return f53581g.get(this) == 1;
    }

    /* renamed from: D1 */
    public final void m58922D1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53579e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (AbstractC1425a.m5639a(f53579e, this, null, AbstractC18433j1.f53657b)) {
                    return;
                }
            } else if (obj instanceof C18419p) {
                ((C18419p) obj).m59081d();
                return;
            } else {
                if (obj == AbstractC18433j1.f53657b) {
                    return;
                }
                C18419p c18419p = new C18419p(8, true);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c18419p.m59078a((Runnable) obj);
                if (AbstractC1425a.m5639a(f53579e, this, obj, c18419p)) {
                    return;
                }
            }
        }
    }

    /* renamed from: G1 */
    public final Runnable m58923G1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53579e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof C18419p) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C18419p c18419p = (C18419p) obj;
                Object objM59088m = c18419p.m59088m();
                if (objM59088m != C18419p.f53635h) {
                    return (Runnable) objM59088m;
                }
                AbstractC1425a.m5639a(f53579e, this, obj, c18419p.m59087l());
            } else {
                if (obj == AbstractC18433j1.f53657b) {
                    return null;
                }
                if (AbstractC1425a.m5639a(f53579e, this, obj, null)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    /* renamed from: I1 */
    public void mo58924I1(Runnable runnable) {
        m58925K1();
        if (m58926L1(runnable)) {
            m58948u1();
        } else {
            RunnableC18460q0.f53676h.mo58924I1(runnable);
        }
    }

    /* renamed from: K1 */
    public final void m58925K1() {
        InterfaceC18418o0 interfaceC18418o0M59065i;
        d dVar = (d) f53580f.get(this);
        if (dVar == null || dVar.m59061e()) {
            return;
        }
        AbstractC18196c.m58324a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    InterfaceC18418o0 interfaceC18418o0M59059b = dVar.m59059b();
                    if (interfaceC18418o0M59059b != null) {
                        c cVar = (c) interfaceC18418o0M59059b;
                        interfaceC18418o0M59065i = cVar.m58939k(jNanoTime) ? m58926L1(cVar) : false ? dVar.m59065i(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (((c) interfaceC18418o0M59065i) != null);
    }

    @Override // kotlinx.coroutines.AbstractC18235f1
    /* renamed from: L0 */
    public long mo58621L0() {
        c cVar;
        if (super.mo58621L0() == 0) {
            return 0L;
        }
        Object obj = f53579e.get(this);
        if (obj != null) {
            if (!(obj instanceof C18419p)) {
                if (obj == AbstractC18433j1.f53657b) {
                    return LongCompanionObject.MAX_VALUE;
                }
                return 0L;
            }
            if (!((C18419p) obj).m59085j()) {
                return 0L;
            }
        }
        d dVar = (d) f53580f.get(this);
        if (dVar == null || (cVar = (c) dVar.m59062f()) == null) {
            return LongCompanionObject.MAX_VALUE;
        }
        long j11 = cVar.f53585a;
        AbstractC18196c.m58324a();
        return RangesKt.coerceAtLeast(j11 - System.nanoTime(), 0L);
    }

    /* renamed from: L1 */
    public final boolean m58926L1(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53579e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (m58921h()) {
                return false;
            }
            if (obj == null) {
                if (AbstractC1425a.m5639a(f53579e, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof C18419p) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C18419p c18419p = (C18419p) obj;
                int iM59078a = c18419p.m59078a(runnable);
                if (iM59078a == 0) {
                    return true;
                }
                if (iM59078a == 1) {
                    AbstractC1425a.m5639a(f53579e, this, obj, c18419p.m59087l());
                } else if (iM59078a == 2) {
                    return false;
                }
            } else {
                if (obj == AbstractC18433j1.f53657b) {
                    return false;
                }
                C18419p c18419p2 = new C18419p(8, true);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c18419p2.m59078a((Runnable) obj);
                c18419p2.m59078a(runnable);
                if (AbstractC1425a.m5639a(f53579e, this, obj, c18419p2)) {
                    return true;
                }
            }
        }
    }

    /* renamed from: V1 */
    public boolean m58927V1() {
        if (!m58624Y0()) {
            return false;
        }
        d dVar = (d) f53580f.get(this);
        if (dVar != null && !dVar.m59061e()) {
            return false;
        }
        Object obj = f53579e.get(this);
        if (obj == null) {
            return true;
        }
        return obj instanceof C18419p ? ((C18419p) obj).m59085j() : obj == AbstractC18433j1.f53657b;
    }

    /* renamed from: W1 */
    public final void m58928W1() {
        c cVar;
        AbstractC18196c.m58324a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f53580f.get(this);
            if (dVar == null || (cVar = (c) dVar.m59066j()) == null) {
                return;
            } else {
                mo58947r1(jNanoTime, cVar);
            }
        }
    }

    /* renamed from: Y1 */
    public final void m58929Y1() {
        f53579e.set(this, null);
        f53580f.set(this, null);
    }

    @Override // kotlinx.coroutines.AbstractC18235f1
    /* renamed from: Z0 */
    public long mo58625Z0() {
        if (m58626f1()) {
            return 0L;
        }
        m58925K1();
        Runnable runnableM58923G1 = m58923G1();
        if (runnableM58923G1 == null) {
            return mo58621L0();
        }
        runnableM58923G1.run();
        return 0L;
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: e */
    public void mo57681e(long j11, InterfaceC18443m interfaceC18443m) {
        long jM59121d = AbstractC18433j1.m59121d(j11);
        if (jM59121d < DurationKt.MAX_MILLIS) {
            AbstractC18196c.m58324a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jM59121d + jNanoTime, interfaceC18443m);
            m58930e2(jNanoTime, aVar);
            AbstractC18459q.m59198a(interfaceC18443m, aVar);
        }
    }

    /* renamed from: e2 */
    public final void m58930e2(long j11, c cVar) {
        int iM58931f2 = m58931f2(j11, cVar);
        if (iM58931f2 == 0) {
            if (m58934i2(cVar)) {
                m58948u1();
            }
        } else if (iM58931f2 == 1) {
            mo58947r1(j11, cVar);
        } else if (iM58931f2 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    /* renamed from: f2 */
    public final int m58931f2(long j11, c cVar) {
        if (m58921h()) {
            return 1;
        }
        d dVar = (d) f53580f.get(this);
        if (dVar == null) {
            AbstractC1425a.m5639a(f53580f, this, null, new d(j11));
            Object obj = f53580f.get(this);
            Intrinsics.checkNotNull(obj);
            dVar = (d) obj;
        }
        return cVar.m58938j(j11, dVar, this);
    }

    /* renamed from: g2 */
    public final InterfaceC18193b1 m58932g2(long j11, Runnable runnable) {
        long jM59121d = AbstractC18433j1.m59121d(j11);
        if (jM59121d >= DurationKt.MAX_MILLIS) {
            return C18236f2.f53394a;
        }
        AbstractC18196c.m58324a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jM59121d + jNanoTime, runnable);
        m58930e2(jNanoTime, bVar);
        return bVar;
    }

    /* renamed from: h2 */
    public final void m58933h2(boolean z11) {
        f53581g.set(this, z11 ? 1 : 0);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public final void mo10332i0(CoroutineContext coroutineContext, Runnable runnable) {
        mo58924I1(runnable);
    }

    /* renamed from: i2 */
    public final boolean m58934i2(c cVar) {
        d dVar = (d) f53580f.get(this);
        return (dVar != null ? (c) dVar.m59062f() : null) == cVar;
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: n */
    public InterfaceC18193b1 mo57682n(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        return InterfaceC18507u0.a.m59388a(this, j11, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.AbstractC18235f1
    public void shutdown() {
        C18462q2.f53679a.m59209c();
        m58933h2(true);
        m58922D1();
        while (mo58625Z0() <= 0) {
        }
        m58928W1();
    }
}
