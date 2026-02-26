package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.AbstractC18389a;

/* renamed from: kotlinx.coroutines.n1 */
/* loaded from: classes3.dex */
public final class C18449n1 extends AbstractC18445m1 implements InterfaceC18507u0 {

    /* renamed from: c */
    public final Executor f53668c;

    public C18449n1(Executor executor) {
        this.f53668c = executor;
        AbstractC18389a.m58974a(mo59138w0());
    }

    /* renamed from: D0 */
    public final ScheduledFuture m59141D0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j11) {
        try {
            return scheduledExecutorService.schedule(runnable, j11, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            m59142x0(coroutineContext, e11);
            return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorMo59138w0 = mo59138w0();
        ExecutorService executorService = executorMo59138w0 instanceof ExecutorService ? (ExecutorService) executorMo59138w0 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: e */
    public void mo57681e(long j11, InterfaceC18443m interfaceC18443m) {
        long j12;
        Executor executorMo59138w0 = mo59138w0();
        ScheduledFuture scheduledFutureM59141D0 = null;
        ScheduledExecutorService scheduledExecutorService = executorMo59138w0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorMo59138w0 : null;
        if (scheduledExecutorService != null) {
            j12 = j11;
            scheduledFutureM59141D0 = m59141D0(scheduledExecutorService, new RunnableC18438k2(this, interfaceC18443m), interfaceC18443m.get$context(), j12);
        } else {
            j12 = j11;
        }
        if (scheduledFutureM59141D0 != null) {
            AbstractC18459q.m59200c(interfaceC18443m, new C18435k(scheduledFutureM59141D0));
        } else {
            RunnableC18460q0.f53676h.mo57681e(j12, interfaceC18443m);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18449n1) && ((C18449n1) obj).mo59138w0() == mo59138w0();
    }

    public int hashCode() {
        return System.identityHashCode(mo59138w0());
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public void mo10332i0(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            Executor executorMo59138w0 = mo59138w0();
            AbstractC18196c.m58324a();
            executorMo59138w0.execute(runnable);
        } catch (RejectedExecutionException e11) {
            AbstractC18196c.m58324a();
            m59142x0(coroutineContext, e11);
            C18527z0.m59437b().mo10332i0(coroutineContext, runnable);
        }
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: n */
    public InterfaceC18193b1 mo57682n(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        long j12;
        Runnable runnable2;
        CoroutineContext coroutineContext2;
        Executor executorMo59138w0 = mo59138w0();
        ScheduledFuture scheduledFutureM59141D0 = null;
        ScheduledExecutorService scheduledExecutorService = executorMo59138w0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorMo59138w0 : null;
        if (scheduledExecutorService != null) {
            j12 = j11;
            runnable2 = runnable;
            coroutineContext2 = coroutineContext;
            scheduledFutureM59141D0 = m59141D0(scheduledExecutorService, runnable2, coroutineContext2, j12);
        } else {
            j12 = j11;
            runnable2 = runnable;
            coroutineContext2 = coroutineContext;
        }
        return scheduledFutureM59141D0 != null ? new C18188a1(scheduledFutureM59141D0) : RunnableC18460q0.f53676h.mo57682n(j12, runnable2, coroutineContext2);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    public String toString() {
        return mo59138w0().toString();
    }

    @Override // kotlinx.coroutines.AbstractC18445m1
    /* renamed from: w0 */
    public Executor mo59138w0() {
        return this.f53668c;
    }

    /* renamed from: x0 */
    public final void m59142x0(CoroutineContext coroutineContext, RejectedExecutionException rejectedExecutionException) {
        AbstractC18520x1.m59416c(coroutineContext, AbstractC18437k1.m59124a("The task was rejected", rejectedExecutionException));
    }
}
