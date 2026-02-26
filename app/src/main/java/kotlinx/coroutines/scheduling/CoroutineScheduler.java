package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractC18196c;
import kotlinx.coroutines.AbstractC18456p0;
import kotlinx.coroutines.internal.C18394c0;
import kotlinx.coroutines.internal.C18428x;
import ma0.AbstractC19078i;
import ma0.AbstractRunnableC19076g;
import ma0.C19072c;
import ma0.C19080k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class CoroutineScheduler implements Executor, Closeable {

    /* renamed from: h */
    public static final C18471a f53686h = new C18471a(null);

    /* renamed from: i */
    public static final /* synthetic */ AtomicLongFieldUpdater f53687i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicLongFieldUpdater f53688j = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState$volatile");

    /* renamed from: k */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53689k = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated$volatile");

    /* renamed from: l */
    public static final C18394c0 f53690l = new C18394c0("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* renamed from: a */
    public final int f53691a;

    /* renamed from: b */
    public final int f53692b;

    /* renamed from: c */
    public final long f53693c;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: d */
    public final String f53694d;

    /* renamed from: e */
    public final C19072c f53695e;

    /* renamed from: f */
    public final C19072c f53696f;

    /* renamed from: g */
    public final C18428x f53697g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "<init>", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class WorkerState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ WorkerState[] $VALUES;
        public static final WorkerState CPU_ACQUIRED = new WorkerState("CPU_ACQUIRED", 0);
        public static final WorkerState BLOCKING = new WorkerState("BLOCKING", 1);
        public static final WorkerState PARKING = new WorkerState("PARKING", 2);
        public static final WorkerState DORMANT = new WorkerState("DORMANT", 3);
        public static final WorkerState TERMINATED = new WorkerState("TERMINATED", 4);

        private static final /* synthetic */ WorkerState[] $values() {
            return new WorkerState[]{CPU_ACQUIRED, BLOCKING, PARKING, DORMANT, TERMINATED};
        }

        static {
            WorkerState[] workerStateArr$values = $values();
            $VALUES = workerStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(workerStateArr$values);
        }

        private WorkerState(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<WorkerState> getEntries() {
            return $ENTRIES;
        }

        public static WorkerState valueOf(String str) {
            return (WorkerState) Enum.valueOf(WorkerState.class, str);
        }

        public static WorkerState[] values() {
            return (WorkerState[]) $VALUES.clone();
        }
    }

    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$a */
    public static final class C18471a {
        public /* synthetic */ C18471a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C18471a() {
        }
    }

    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$b */
    /* loaded from: classes6.dex */
    public /* synthetic */ class C18472b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f53698a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f53698a = iArr;
        }
    }

    public CoroutineScheduler(int i11, int i12, long j11, String str) {
        this.f53691a = i11;
        this.f53692b = i12;
        this.f53693c = j11;
        this.f53694d = str;
        if (i11 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i11 + " should be at least 1").toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(("Max pool size " + i12 + " should be greater than or equals to core pool size " + i11).toString());
        }
        if (i12 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i12 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j11 > 0) {
            this.f53695e = new C19072c();
            this.f53696f = new C19072c();
            this.f53697g = new C18428x((i11 + 1) * 2);
            this.controlState$volatile = i11 << 42;
            return;
        }
        throw new IllegalArgumentException(("Idle worker keep alive time " + j11 + " must be positive").toString());
    }

    /* renamed from: j */
    public static /* synthetic */ void m59221j(CoroutineScheduler coroutineScheduler, Runnable runnable, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        coroutineScheduler.m59238i(runnable, z11, z12);
    }

    /* renamed from: k */
    public static final /* synthetic */ AtomicLongFieldUpdater m59222k() {
        return f53688j;
    }

    /* renamed from: q0 */
    public static /* synthetic */ boolean m59225q0(CoroutineScheduler coroutineScheduler, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = f53688j.get(coroutineScheduler);
        }
        return coroutineScheduler.m59239i0(j11);
    }

    /* renamed from: E */
    public final C18473c m59226E() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53687i;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            C18473c c18473c = (C18473c) this.f53697g.m59106b((int) (2097151 & j11));
            if (c18473c == null) {
                return null;
            }
            long j12 = (2097152 + j11) & (-2097152);
            int iM59241s = m59241s(c18473c);
            if (iM59241s >= 0 && f53687i.compareAndSet(this, j11, iM59241s | j12)) {
                c18473c.m59256o(f53690l);
                return c18473c;
            }
        }
    }

    /* renamed from: G */
    public final boolean m59227G(C18473c c18473c) {
        long j11;
        int iM59248f;
        if (c18473c.m59249g() != f53690l) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53687i;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            iM59248f = c18473c.m59248f();
            c18473c.m59256o(this.f53697g.m59106b((int) (2097151 & j11)));
        } while (!f53687i.compareAndSet(this, j11, ((2097152 + j11) & (-2097152)) | iM59248f));
        return true;
    }

    /* renamed from: I */
    public final void m59228I(C18473c c18473c, int i11, int i12) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53687i;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            int iM59241s = (int) (2097151 & j11);
            long j12 = (2097152 + j11) & (-2097152);
            if (iM59241s == i11) {
                iM59241s = i12 == 0 ? m59241s(c18473c) : i12;
            }
            if (iM59241s >= 0 && f53687i.compareAndSet(this, j11, j12 | iM59241s)) {
                return;
            }
        }
    }

    /* renamed from: K */
    public final void m59229K(AbstractRunnableC19076g abstractRunnableC19076g) {
        try {
            abstractRunnableC19076g.run();
        } catch (Throwable th2) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            } finally {
                AbstractC18196c.m58324a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m59230N(long r8) throws java.lang.InterruptedException {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = m59224n()
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r7, r1, r2)
            if (r0 != 0) goto Ld
            return
        Ld:
            kotlinx.coroutines.scheduling.CoroutineScheduler$c r0 = r7.m59237h()
            kotlinx.coroutines.internal.x r1 = r7.f53697g
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = m59220a()     // Catch: java.lang.Throwable -> L8f
            long r3 = r3.get(r7)     // Catch: java.lang.Throwable -> L8f
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r3 = r3 & r5
            int r4 = (int) r3
            monitor-exit(r1)
            if (r2 > r4) goto L4d
            r1 = 1
        L25:
            kotlinx.coroutines.internal.x r3 = r7.f53697g
            java.lang.Object r3 = r3.m59106b(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            kotlinx.coroutines.scheduling.CoroutineScheduler$c r3 = (kotlinx.coroutines.scheduling.CoroutineScheduler.C18473c) r3
            if (r3 == r0) goto L48
        L32:
            java.lang.Thread$State r5 = r3.getState()
            java.lang.Thread$State r6 = java.lang.Thread.State.TERMINATED
            if (r5 == r6) goto L41
            java.util.concurrent.locks.LockSupport.unpark(r3)
            r3.join(r8)
            goto L32
        L41:
            ma0.k r3 = r3.f53700a
            ma0.c r5 = r7.f53696f
            r3.m61170j(r5)
        L48:
            if (r1 == r4) goto L4d
            int r1 = r1 + 1
            goto L25
        L4d:
            ma0.c r8 = r7.f53696f
            r8.m59073b()
            ma0.c r8 = r7.f53695e
            r8.m59073b()
        L57:
            if (r0 == 0) goto L5f
            ma0.g r8 = r0.m59247e(r2)
            if (r8 != 0) goto L8b
        L5f:
            ma0.c r8 = r7.f53695e
            java.lang.Object r8 = r8.m59075e()
            ma0.g r8 = (ma0.AbstractRunnableC19076g) r8
            if (r8 != 0) goto L8b
            ma0.c r8 = r7.f53696f
            java.lang.Object r8 = r8.m59075e()
            ma0.g r8 = (ma0.AbstractRunnableC19076g) r8
            if (r8 != 0) goto L8b
            if (r0 == 0) goto L7a
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r8 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            r0.m59259r(r8)
        L7a:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = m59223m()
            r0 = 0
            r8.set(r7, r0)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = m59222k()
            r8.set(r7, r0)
            return
        L8b:
            r7.m59229K(r8)
            goto L57
        L8f:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.m59230N(long):void");
    }

    /* renamed from: S */
    public final void m59231S(long j11) {
        if (m59240r0() || m59239i0(j11)) {
            return;
        }
        m59240r0();
    }

    /* renamed from: b */
    public final boolean m59232b(AbstractRunnableC19076g abstractRunnableC19076g) {
        return abstractRunnableC19076g.f55547b ? this.f53696f.m59072a(abstractRunnableC19076g) : this.f53695e.m59072a(abstractRunnableC19076g);
    }

    /* renamed from: c0 */
    public final void m59233c0() {
        if (m59240r0() || m59225q0(this, 0L, 1, null)) {
            return;
        }
        m59240r0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m59230N(10000L);
    }

    /* renamed from: d0 */
    public final AbstractRunnableC19076g m59234d0(C18473c c18473c, AbstractRunnableC19076g abstractRunnableC19076g, boolean z11) {
        WorkerState workerState;
        if (c18473c == null || (workerState = c18473c.f53702c) == WorkerState.TERMINATED) {
            return abstractRunnableC19076g;
        }
        if (!abstractRunnableC19076g.f55547b && workerState == WorkerState.BLOCKING) {
            return abstractRunnableC19076g;
        }
        c18473c.f53706g = true;
        return c18473c.f53700a.m61165a(abstractRunnableC19076g, z11);
    }

    /* renamed from: e */
    public final int m59235e() {
        synchronized (this.f53697g) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j11 = f53688j.get(this);
                int i11 = (int) (j11 & 2097151);
                int iCoerceAtLeast = RangesKt.coerceAtLeast(i11 - ((int) ((j11 & 4398044413952L) >> 21)), 0);
                if (iCoerceAtLeast >= this.f53691a) {
                    return 0;
                }
                if (i11 >= this.f53692b) {
                    return 0;
                }
                int i12 = ((int) (m59222k().get(this) & 2097151)) + 1;
                if (i12 <= 0 || this.f53697g.m59106b(i12) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C18473c c18473c = new C18473c(this, i12);
                this.f53697g.m59107c(i12, c18473c);
                if (i12 != ((int) (2097151 & f53688j.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i13 = iCoerceAtLeast + 1;
                c18473c.start();
                return i13;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m59221j(this, runnable, false, false, 6, null);
    }

    /* renamed from: g */
    public final AbstractRunnableC19076g m59236g(Runnable runnable, boolean z11) {
        long jMo61155a = AbstractC19078i.f55554f.mo61155a();
        if (!(runnable instanceof AbstractRunnableC19076g)) {
            return AbstractC19078i.m61159b(runnable, jMo61155a, z11);
        }
        AbstractRunnableC19076g abstractRunnableC19076g = (AbstractRunnableC19076g) runnable;
        abstractRunnableC19076g.f55546a = jMo61155a;
        abstractRunnableC19076g.f55547b = z11;
        return abstractRunnableC19076g;
    }

    /* renamed from: h */
    public final C18473c m59237h() {
        Thread threadCurrentThread = Thread.currentThread();
        C18473c c18473c = threadCurrentThread instanceof C18473c ? (C18473c) threadCurrentThread : null;
        if (c18473c == null || !Intrinsics.areEqual(CoroutineScheduler.this, this)) {
            return null;
        }
        return c18473c;
    }

    /* renamed from: i */
    public final void m59238i(Runnable runnable, boolean z11, boolean z12) {
        AbstractC18196c.m58324a();
        AbstractRunnableC19076g abstractRunnableC19076gM59236g = m59236g(runnable, z11);
        boolean z13 = abstractRunnableC19076gM59236g.f55547b;
        long jAddAndGet = z13 ? f53688j.addAndGet(this, 2097152L) : 0L;
        AbstractRunnableC19076g abstractRunnableC19076gM59234d0 = m59234d0(m59237h(), abstractRunnableC19076gM59236g, z12);
        if (abstractRunnableC19076gM59234d0 != null && !m59232b(abstractRunnableC19076gM59234d0)) {
            throw new RejectedExecutionException(this.f53694d + " was terminated");
        }
        if (z13) {
            m59231S(jAddAndGet);
        } else {
            m59233c0();
        }
    }

    /* renamed from: i0 */
    public final boolean m59239i0(long j11) {
        if (RangesKt.coerceAtLeast(((int) (2097151 & j11)) - ((int) ((j11 & 4398044413952L) >> 21)), 0) < this.f53691a) {
            int iM59235e = m59235e();
            if (iM59235e == 1 && this.f53691a > 1) {
                m59235e();
            }
            if (iM59235e > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean isTerminated() {
        return f53689k.get(this) == 1;
    }

    /* renamed from: r0 */
    public final boolean m59240r0() {
        C18473c c18473cM59226E;
        do {
            c18473cM59226E = m59226E();
            if (c18473cM59226E == null) {
                return false;
            }
        } while (!C18473c.f53699i.compareAndSet(c18473cM59226E, -1, 0));
        LockSupport.unpark(c18473cM59226E);
        return true;
    }

    /* renamed from: s */
    public final int m59241s(C18473c c18473c) {
        Object objM59249g = c18473c.m59249g();
        while (objM59249g != f53690l) {
            if (objM59249g == null) {
                return 0;
            }
            C18473c c18473c2 = (C18473c) objM59249g;
            int iM59248f = c18473c2.m59248f();
            if (iM59248f != 0) {
                return iM59248f;
            }
            objM59249g = c18473c2.m59249g();
        }
        return -1;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM59105a = this.f53697g.m59105a();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 1; i16 < iM59105a; i16++) {
            C18473c c18473c = (C18473c) this.f53697g.m59106b(i16);
            if (c18473c != null) {
                int iM61169i = c18473c.f53700a.m61169i();
                int i17 = C18472b.f53698a[c18473c.f53702c.ordinal()];
                if (i17 == 1) {
                    i13++;
                } else if (i17 == 2) {
                    i12++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM61169i);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i17 == 3) {
                    i11++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(iM61169i);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i17 == 4) {
                    i14++;
                    if (iM61169i > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(iM61169i);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i17 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i15++;
                }
            }
        }
        long j11 = f53688j.get(this);
        return this.f53694d + '@' + AbstractC18456p0.m59195b(this) + "[Pool Size {core = " + this.f53691a + ", max = " + this.f53692b + "}, Worker States {CPU = " + i11 + ", blocking = " + i12 + ", parked = " + i13 + ", dormant = " + i14 + ", terminated = " + i15 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f53695e.m59074c() + ", global blocking queue size = " + this.f53696f.m59074c() + ", Control State {created workers= " + ((int) (2097151 & j11)) + ", blocking tasks = " + ((int) ((4398044413952L & j11) >> 21)) + ", CPUs acquired = " + (this.f53691a - ((int) ((9223367638808264704L & j11) >> 42))) + "}]";
    }

    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$c */
    public final class C18473c extends Thread {

        /* renamed from: i */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f53699i = AtomicIntegerFieldUpdater.newUpdater(C18473c.class, "workerCtl$volatile");

        /* renamed from: a */
        public final C19080k f53700a;

        /* renamed from: b */
        public final Ref.ObjectRef f53701b;

        /* renamed from: c */
        public WorkerState f53702c;

        /* renamed from: d */
        public long f53703d;

        /* renamed from: e */
        public long f53704e;

        /* renamed from: f */
        public int f53705f;

        /* renamed from: g */
        public boolean f53706g;
        private volatile int indexInArray;

        @Nullable
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        public C18473c() {
            setDaemon(true);
            setContextClassLoader(CoroutineScheduler.this.getClass().getClassLoader());
            this.f53700a = new C19080k();
            this.f53701b = new Ref.ObjectRef();
            this.f53702c = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.f53690l;
            int iNanoTime = (int) System.nanoTime();
            this.f53705f = iNanoTime == 0 ? 42 : iNanoTime;
        }

        /* renamed from: b */
        public final void m59244b(AbstractRunnableC19076g abstractRunnableC19076g) {
            this.f53703d = 0L;
            if (this.f53702c == WorkerState.PARKING) {
                this.f53702c = WorkerState.BLOCKING;
            }
            if (!abstractRunnableC19076g.f55547b) {
                CoroutineScheduler.this.m59229K(abstractRunnableC19076g);
                return;
            }
            if (m59259r(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.m59233c0();
            }
            CoroutineScheduler.this.m59229K(abstractRunnableC19076g);
            CoroutineScheduler.m59222k().addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.f53702c != WorkerState.TERMINATED) {
                this.f53702c = WorkerState.DORMANT;
            }
        }

        /* renamed from: c */
        public final AbstractRunnableC19076g m59245c(boolean z11) {
            AbstractRunnableC19076g abstractRunnableC19076gM59253l;
            AbstractRunnableC19076g abstractRunnableC19076gM59253l2;
            if (z11) {
                boolean z12 = m59251j(CoroutineScheduler.this.f53691a * 2) == 0;
                if (z12 && (abstractRunnableC19076gM59253l2 = m59253l()) != null) {
                    return abstractRunnableC19076gM59253l2;
                }
                AbstractRunnableC19076g abstractRunnableC19076gM61171k = this.f53700a.m61171k();
                if (abstractRunnableC19076gM61171k != null) {
                    return abstractRunnableC19076gM61171k;
                }
                if (!z12 && (abstractRunnableC19076gM59253l = m59253l()) != null) {
                    return abstractRunnableC19076gM59253l;
                }
            } else {
                AbstractRunnableC19076g abstractRunnableC19076gM59253l3 = m59253l();
                if (abstractRunnableC19076gM59253l3 != null) {
                    return abstractRunnableC19076gM59253l3;
                }
            }
            return m59260s(3);
        }

        /* renamed from: d */
        public final AbstractRunnableC19076g m59246d() {
            AbstractRunnableC19076g abstractRunnableC19076gM61172l = this.f53700a.m61172l();
            if (abstractRunnableC19076gM61172l != null) {
                return abstractRunnableC19076gM61172l;
            }
            AbstractRunnableC19076g abstractRunnableC19076g = (AbstractRunnableC19076g) CoroutineScheduler.this.f53696f.m59075e();
            return abstractRunnableC19076g == null ? m59260s(1) : abstractRunnableC19076g;
        }

        /* renamed from: e */
        public final AbstractRunnableC19076g m59247e(boolean z11) {
            return m59257p() ? m59245c(z11) : m59246d();
        }

        /* renamed from: f */
        public final int m59248f() {
            return this.indexInArray;
        }

        /* renamed from: g */
        public final Object m59249g() {
            return this.nextParkedWorker;
        }

        /* renamed from: i */
        public final boolean m59250i() {
            return this.nextParkedWorker != CoroutineScheduler.f53690l;
        }

        /* renamed from: j */
        public final int m59251j(int i11) {
            int i12 = this.f53705f;
            int i13 = i12 ^ (i12 << 13);
            int i14 = i13 ^ (i13 >> 17);
            int i15 = i14 ^ (i14 << 5);
            this.f53705f = i15;
            int i16 = i11 - 1;
            return (i16 & i11) == 0 ? i15 & i16 : (i15 & Integer.MAX_VALUE) % i11;
        }

        /* renamed from: k */
        public final void m59252k() {
            if (this.f53703d == 0) {
                this.f53703d = System.nanoTime() + CoroutineScheduler.this.f53693c;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.f53693c);
            if (System.nanoTime() - this.f53703d >= 0) {
                this.f53703d = 0L;
                m59261t();
            }
        }

        /* renamed from: l */
        public final AbstractRunnableC19076g m59253l() {
            if (m59251j(2) == 0) {
                AbstractRunnableC19076g abstractRunnableC19076g = (AbstractRunnableC19076g) CoroutineScheduler.this.f53695e.m59075e();
                return abstractRunnableC19076g != null ? abstractRunnableC19076g : (AbstractRunnableC19076g) CoroutineScheduler.this.f53696f.m59075e();
            }
            AbstractRunnableC19076g abstractRunnableC19076g2 = (AbstractRunnableC19076g) CoroutineScheduler.this.f53696f.m59075e();
            return abstractRunnableC19076g2 != null ? abstractRunnableC19076g2 : (AbstractRunnableC19076g) CoroutineScheduler.this.f53695e.m59075e();
        }

        /* renamed from: m */
        public final void m59254m() {
            loop0: while (true) {
                boolean z11 = false;
                while (!CoroutineScheduler.this.isTerminated() && this.f53702c != WorkerState.TERMINATED) {
                    AbstractRunnableC19076g abstractRunnableC19076gM59247e = m59247e(this.f53706g);
                    if (abstractRunnableC19076gM59247e != null) {
                        this.f53704e = 0L;
                        m59244b(abstractRunnableC19076gM59247e);
                    } else {
                        this.f53706g = false;
                        if (this.f53704e == 0) {
                            m59258q();
                        } else if (z11) {
                            m59259r(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f53704e);
                            this.f53704e = 0L;
                        } else {
                            z11 = true;
                        }
                    }
                }
                break loop0;
            }
            m59259r(WorkerState.TERMINATED);
        }

        /* renamed from: n */
        public final void m59255n(int i11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(CoroutineScheduler.this.f53694d);
            sb2.append("-worker-");
            sb2.append(i11 == 0 ? "TERMINATED" : String.valueOf(i11));
            setName(sb2.toString());
            this.indexInArray = i11;
        }

        /* renamed from: o */
        public final void m59256o(Object obj) {
            this.nextParkedWorker = obj;
        }

        /* renamed from: p */
        public final boolean m59257p() {
            long j11;
            if (this.f53702c == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterM59222k = CoroutineScheduler.m59222k();
            do {
                j11 = atomicLongFieldUpdaterM59222k.get(coroutineScheduler);
                if (((int) ((9223367638808264704L & j11) >> 42)) == 0) {
                    return false;
                }
            } while (!CoroutineScheduler.m59222k().compareAndSet(coroutineScheduler, j11, j11 - 4398046511104L));
            this.f53702c = WorkerState.CPU_ACQUIRED;
            return true;
        }

        /* renamed from: q */
        public final void m59258q() {
            if (!m59250i()) {
                CoroutineScheduler.this.m59227G(this);
                return;
            }
            f53699i.set(this, -1);
            while (m59250i() && f53699i.get(this) == -1 && !CoroutineScheduler.this.isTerminated() && this.f53702c != WorkerState.TERMINATED) {
                m59259r(WorkerState.PARKING);
                Thread.interrupted();
                m59252k();
            }
        }

        /* renamed from: r */
        public final boolean m59259r(WorkerState workerState) {
            WorkerState workerState2 = this.f53702c;
            boolean z11 = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z11) {
                CoroutineScheduler.m59222k().addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.f53702c = workerState;
            }
            return z11;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m59254m();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: s */
        public final AbstractRunnableC19076g m59260s(int i11) {
            int i12 = (int) (CoroutineScheduler.m59222k().get(CoroutineScheduler.this) & 2097151);
            if (i12 < 2) {
                return null;
            }
            int iM59251j = m59251j(i12);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i13 = 0; i13 < i12; i13++) {
                iM59251j++;
                if (iM59251j > i12) {
                    iM59251j = 1;
                }
                C18473c c18473c = (C18473c) coroutineScheduler.f53697g.m59106b(iM59251j);
                if (c18473c != null && c18473c != this) {
                    long jM61178r = c18473c.f53700a.m61178r(i11, this.f53701b);
                    if (jM61178r == -1) {
                        Ref.ObjectRef objectRef = this.f53701b;
                        AbstractRunnableC19076g abstractRunnableC19076g = (AbstractRunnableC19076g) objectRef.element;
                        objectRef.element = null;
                        return abstractRunnableC19076g;
                    }
                    if (jM61178r > 0) {
                        jMin = Math.min(jMin, jM61178r);
                    }
                }
            }
            if (jMin == LongCompanionObject.MAX_VALUE) {
                jMin = 0;
            }
            this.f53704e = jMin;
            return null;
        }

        /* renamed from: t */
        public final void m59261t() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.f53697g) {
                try {
                    if (coroutineScheduler.isTerminated()) {
                        return;
                    }
                    if (((int) (CoroutineScheduler.m59222k().get(coroutineScheduler) & 2097151)) <= coroutineScheduler.f53691a) {
                        return;
                    }
                    if (f53699i.compareAndSet(this, -1, 1)) {
                        int i11 = this.indexInArray;
                        m59255n(0);
                        coroutineScheduler.m59228I(this, i11, 0);
                        int andDecrement = (int) (2097151 & CoroutineScheduler.m59222k().getAndDecrement(coroutineScheduler));
                        if (andDecrement != i11) {
                            Object objM59106b = coroutineScheduler.f53697g.m59106b(andDecrement);
                            Intrinsics.checkNotNull(objM59106b);
                            C18473c c18473c = (C18473c) objM59106b;
                            coroutineScheduler.f53697g.m59107c(i11, c18473c);
                            c18473c.m59255n(i11);
                            coroutineScheduler.m59228I(c18473c, andDecrement, i11);
                        }
                        coroutineScheduler.f53697g.m59107c(andDecrement, null);
                        Unit unit = Unit.INSTANCE;
                        this.f53702c = WorkerState.TERMINATED;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public C18473c(CoroutineScheduler coroutineScheduler, int i11) {
            this();
            m59255n(i11);
        }
    }
}
