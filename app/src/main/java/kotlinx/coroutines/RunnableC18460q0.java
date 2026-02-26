package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractC18378g1;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlinx.coroutines.q0 */
/* loaded from: classes3.dex */
public final class RunnableC18460q0 extends AbstractC18378g1 implements Runnable {

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: h */
    public static final RunnableC18460q0 f53676h;

    /* renamed from: i */
    public static final long f53677i;

    static {
        Long l11;
        RunnableC18460q0 runnableC18460q0 = new RunnableC18460q0();
        f53676h = runnableC18460q0;
        AbstractC18235f1.m58617T0(runnableC18460q0, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l11 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l11 = 1000L;
        }
        f53677i = timeUnit.toNanos(l11.longValue());
    }

    @Override // kotlinx.coroutines.AbstractC18378g1
    /* renamed from: I1 */
    public void mo58924I1(Runnable runnable) {
        if (m59203l2()) {
            m59206o2();
        }
        super.mo58924I1(runnable);
    }

    /* renamed from: j2 */
    public final synchronized void m59201j2() {
        if (m59204m2()) {
            debugStatus = 3;
            m58929Y1();
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* renamed from: k2 */
    public final synchronized Thread m59202k2() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f53676h.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* renamed from: l2 */
    public final boolean m59203l2() {
        return debugStatus == 4;
    }

    /* renamed from: m2 */
    public final boolean m59204m2() {
        int i11 = debugStatus;
        return i11 == 2 || i11 == 3;
    }

    @Override // kotlinx.coroutines.AbstractC18378g1, kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: n */
    public InterfaceC18193b1 mo57682n(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        return m58932g2(j11, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC18382h1
    /* renamed from: n1 */
    public Thread mo58903n1() {
        Thread thread = _thread;
        return thread == null ? m59202k2() : thread;
    }

    /* renamed from: n2 */
    public final synchronized boolean m59205n2() {
        if (m59204m2()) {
            return false;
        }
        debugStatus = 1;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    /* renamed from: o2 */
    public final void m59206o2() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.AbstractC18382h1
    /* renamed from: r1 */
    public void mo58947r1(long j11, AbstractC18378g1.c cVar) {
        m59206o2();
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM58927V1;
        C18462q2.f53679a.m59210d(this);
        AbstractC18196c.m58324a();
        try {
            if (!m59205n2()) {
                if (zM58927V1) {
                    return;
                } else {
                    return;
                }
            }
            long j11 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo58625Z0 = mo58625Z0();
                if (jMo58625Z0 == LongCompanionObject.MAX_VALUE) {
                    AbstractC18196c.m58324a();
                    long jNanoTime = System.nanoTime();
                    if (j11 == LongCompanionObject.MAX_VALUE) {
                        j11 = f53677i + jNanoTime;
                    }
                    long j12 = j11 - jNanoTime;
                    if (j12 <= 0) {
                        _thread = null;
                        m59201j2();
                        AbstractC18196c.m58324a();
                        if (m58927V1()) {
                            return;
                        }
                        mo58903n1();
                        return;
                    }
                    jMo58625Z0 = RangesKt.coerceAtMost(jMo58625Z0, j12);
                } else {
                    j11 = Long.MAX_VALUE;
                }
                if (jMo58625Z0 > 0) {
                    if (m59204m2()) {
                        _thread = null;
                        m59201j2();
                        AbstractC18196c.m58324a();
                        if (m58927V1()) {
                            return;
                        }
                        mo58903n1();
                        return;
                    }
                    AbstractC18196c.m58324a();
                    LockSupport.parkNanos(this, jMo58625Z0);
                }
            }
        } finally {
            _thread = null;
            m59201j2();
            AbstractC18196c.m58324a();
            if (!m58927V1()) {
                mo58903n1();
            }
        }
    }

    @Override // kotlinx.coroutines.AbstractC18378g1, kotlinx.coroutines.AbstractC18235f1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    public String toString() {
        return "DefaultExecutor";
    }
}
