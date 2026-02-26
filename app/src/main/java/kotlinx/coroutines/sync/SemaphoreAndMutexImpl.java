package kotlinx.coroutines.sync;

import androidx.concurrent.futures.AbstractC1425a;
import ja0.AbstractC17479a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18459q;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18190a3;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.internal.AbstractC18390a0;
import kotlinx.coroutines.internal.AbstractC18391b;
import kotlinx.coroutines.internal.AbstractC18430z;
import kotlinx.coroutines.selects.InterfaceC18485j;

/* loaded from: classes6.dex */
public class SemaphoreAndMutexImpl {

    /* renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53743c = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "head$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f53744d = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "deqIdx$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53745e = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "tail$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f53746f = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "enqIdx$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53747g = AtomicIntegerFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a */
    public final int f53748a;

    /* renamed from: b */
    public final Function3 f53749b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public SemaphoreAndMutexImpl(int i11, int i12) {
        this.f53748a = i11;
        if (i11 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i11).toString());
        }
        if (i12 < 0 || i12 > i11) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i11).toString());
        }
        C18501j c18501j = new C18501j(0L, null, 2);
        this.head$volatile = c18501j;
        this.tail$volatile = c18501j;
        this._availablePermits$volatile = i11 - i12;
        this.f53749b = new Function3() { // from class: kotlinx.coroutines.sync.h
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SemaphoreAndMutexImpl.m59334u(this.f53771a, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* renamed from: u */
    public static final Unit m59334u(SemaphoreAndMutexImpl semaphoreAndMutexImpl, Throwable th2, Unit unit, CoroutineContext coroutineContext) {
        semaphoreAndMutexImpl.m59335a();
        return Unit.INSTANCE;
    }

    /* renamed from: a */
    public final void m59335a() {
        do {
            int andIncrement = f53747g.getAndIncrement(this);
            if (andIncrement >= this.f53748a) {
                m59341m();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f53748a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m59346x());
    }

    /* renamed from: b */
    public final int m59336b() {
        return Math.max(f53747g.get(this), 0);
    }

    /* renamed from: d */
    public final Object m59337d(Continuation continuation) {
        if (m59342n() > 0) {
            return Unit.INSTANCE;
        }
        Object objM59339k = m59339k(continuation);
        return objM59339k == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59339k : Unit.INSTANCE;
    }

    /* renamed from: j */
    public final void m59338j(InterfaceC18443m interfaceC18443m) {
        while (m59342n() <= 0) {
            Intrinsics.checkNotNull(interfaceC18443m, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m59340l((InterfaceC18190a3) interfaceC18443m)) {
                return;
            }
        }
        interfaceC18443m.mo59134w(Unit.INSTANCE, this.f53749b);
    }

    /* renamed from: k */
    public final Object m59339k(Continuation continuation) {
        C18451o c18451oM59199b = AbstractC18459q.m59199b(IntrinsicsKt.intercepted(continuation));
        try {
            if (!m59340l(c18451oM59199b)) {
                m59338j(c18451oM59199b);
            }
            Object objM59153B = c18451oM59199b.m59153B();
            if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
        } catch (Throwable th2) {
            c18451oM59199b.m59163Q();
            throw th2;
        }
    }

    /* renamed from: l */
    public final boolean m59340l(InterfaceC18190a3 interfaceC18190a3) {
        Object objM58980c;
        C18501j c18501j = (C18501j) f53745e.get(this);
        long andIncrement = f53746f.getAndIncrement(this);
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53745e;
        long j11 = andIncrement / SemaphoreKt.f53755f;
        loop0: while (true) {
            objM58980c = AbstractC18391b.m58980c(c18501j, j11, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (!AbstractC18390a0.m58977c(objM58980c)) {
                AbstractC18430z abstractC18430zM58976b = AbstractC18390a0.m58976b(objM58980c);
                while (true) {
                    AbstractC18430z abstractC18430z = (AbstractC18430z) atomicReferenceFieldUpdater.get(this);
                    if (abstractC18430z.f53653c >= abstractC18430zM58976b.f53653c) {
                        break loop0;
                    }
                    if (!abstractC18430zM58976b.m59112u()) {
                        break;
                    }
                    if (AbstractC1425a.m5639a(atomicReferenceFieldUpdater, this, abstractC18430z, abstractC18430zM58976b)) {
                        if (abstractC18430z.m59110p()) {
                            abstractC18430z.m58994n();
                        }
                    } else if (abstractC18430zM58976b.m59110p()) {
                        abstractC18430zM58976b.m58994n();
                    }
                }
            } else {
                break;
            }
        }
        C18501j c18501j2 = (C18501j) AbstractC18390a0.m58976b(objM58980c);
        int i11 = (int) (andIncrement % SemaphoreKt.f53755f);
        if (AbstractC17479a.m57122a(c18501j2.m59385v(), i11, null, interfaceC18190a3)) {
            interfaceC18190a3.mo58320b(c18501j2, i11);
            return true;
        }
        if (!AbstractC17479a.m57122a(c18501j2.m59385v(), i11, SemaphoreKt.f53751b, SemaphoreKt.f53752c)) {
            return false;
        }
        if (interfaceC18190a3 instanceof InterfaceC18443m) {
            Intrinsics.checkNotNull(interfaceC18190a3, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC18443m) interfaceC18190a3).mo59134w(Unit.INSTANCE, this.f53749b);
        } else {
            if (!(interfaceC18190a3 instanceof InterfaceC18485j)) {
                throw new IllegalStateException(("unexpected: " + interfaceC18190a3).toString());
            }
            ((InterfaceC18485j) interfaceC18190a3).mo59279d(Unit.INSTANCE);
        }
        return true;
    }

    /* renamed from: m */
    public final void m59341m() {
        int i11;
        do {
            i11 = f53747g.get(this);
            if (i11 <= this.f53748a) {
                return;
            }
        } while (!f53747g.compareAndSet(this, i11, this.f53748a));
    }

    /* renamed from: n */
    public final int m59342n() {
        int andDecrement;
        do {
            andDecrement = f53747g.getAndDecrement(this);
        } while (andDecrement > this.f53748a);
        return andDecrement;
    }

    /* renamed from: t */
    public final void m59343t(InterfaceC18485j interfaceC18485j, Object obj) {
        while (m59342n() <= 0) {
            Intrinsics.checkNotNull(interfaceC18485j, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m59340l((InterfaceC18190a3) interfaceC18485j)) {
                return;
            }
        }
        interfaceC18485j.mo59279d(Unit.INSTANCE);
    }

    /* renamed from: v */
    public final boolean m59344v() {
        while (true) {
            int i11 = f53747g.get(this);
            if (i11 > this.f53748a) {
                m59341m();
            } else {
                if (i11 <= 0) {
                    return false;
                }
                if (f53747g.compareAndSet(this, i11, i11 - 1)) {
                    return true;
                }
            }
        }
    }

    /* renamed from: w */
    public final boolean m59345w(Object obj) {
        if (!(obj instanceof InterfaceC18443m)) {
            if (obj instanceof InterfaceC18485j) {
                return ((InterfaceC18485j) obj).mo59281f(this, Unit.INSTANCE);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC18443m interfaceC18443m = (InterfaceC18443m) obj;
        Object objMo59126A = interfaceC18443m.mo59126A(Unit.INSTANCE, null, this.f53749b);
        if (objMo59126A == null) {
            return false;
        }
        interfaceC18443m.mo59127D(objMo59126A);
        return true;
    }

    /* renamed from: x */
    public final boolean m59346x() {
        Object objM58980c;
        C18501j c18501j = (C18501j) f53743c.get(this);
        long andIncrement = f53744d.getAndIncrement(this);
        long j11 = andIncrement / SemaphoreKt.f53755f;
        SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53743c;
        loop0: while (true) {
            objM58980c = AbstractC18391b.m58980c(c18501j, j11, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
            if (AbstractC18390a0.m58977c(objM58980c)) {
                break;
            }
            AbstractC18430z abstractC18430zM58976b = AbstractC18390a0.m58976b(objM58980c);
            while (true) {
                AbstractC18430z abstractC18430z = (AbstractC18430z) atomicReferenceFieldUpdater.get(this);
                if (abstractC18430z.f53653c >= abstractC18430zM58976b.f53653c) {
                    break loop0;
                }
                if (!abstractC18430zM58976b.m59112u()) {
                    break;
                }
                if (AbstractC1425a.m5639a(atomicReferenceFieldUpdater, this, abstractC18430z, abstractC18430zM58976b)) {
                    if (abstractC18430z.m59110p()) {
                        abstractC18430z.m58994n();
                    }
                } else if (abstractC18430zM58976b.m59110p()) {
                    abstractC18430zM58976b.m58994n();
                }
            }
        }
        C18501j c18501j2 = (C18501j) AbstractC18390a0.m58976b(objM58980c);
        c18501j2.m58985b();
        if (c18501j2.f53653c > j11) {
            return false;
        }
        int i11 = (int) (andIncrement % SemaphoreKt.f53755f);
        Object andSet = c18501j2.m59385v().getAndSet(i11, SemaphoreKt.f53751b);
        if (andSet != null) {
            if (andSet == SemaphoreKt.f53754e) {
                return false;
            }
            return m59345w(andSet);
        }
        int i12 = SemaphoreKt.f53750a;
        for (int i13 = 0; i13 < i12; i13++) {
            if (c18501j2.m59385v().get(i11) == SemaphoreKt.f53752c) {
                return true;
            }
        }
        return !AbstractC17479a.m57122a(c18501j2.m59385v(), i11, SemaphoreKt.f53751b, SemaphoreKt.f53753d);
    }
}
