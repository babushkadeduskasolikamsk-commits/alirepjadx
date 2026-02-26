package p254h1;

import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: h1.b */
/* loaded from: classes3.dex */
public class RunnableC14990b extends C14992d implements Runnable {

    /* renamed from: c */
    public InterfaceC14989a f44289c;

    /* renamed from: d */
    public final BlockingQueue f44290d = new LinkedBlockingQueue(1);

    /* renamed from: e */
    public final CountDownLatch f44291e = new CountDownLatch(1);

    /* renamed from: f */
    public InterfaceFutureC11769o f44292f;

    /* renamed from: g */
    public volatile InterfaceFutureC11769o f44293g;

    /* renamed from: h1.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceFutureC11769o f44294a;

        public a(InterfaceFutureC11769o interfaceFutureC11769o) {
            this.f44294a = interfaceFutureC11769o;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        RunnableC14990b.this.m52401c(AbstractC15002n.m52417m(this.f44294a));
                    } catch (ExecutionException e11) {
                        RunnableC14990b.this.m52402d(e11.getCause());
                    }
                } catch (CancellationException unused) {
                    RunnableC14990b.this.cancel(false);
                }
            } finally {
                RunnableC14990b.this.f44293g = null;
            }
        }
    }

    public RunnableC14990b(InterfaceC14989a interfaceC14989a, InterfaceFutureC11769o interfaceFutureC11769o) {
        this.f44289c = (InterfaceC14989a) AbstractC1614i.m7168g(interfaceC14989a);
        this.f44292f = (InterfaceFutureC11769o) AbstractC1614i.m7168g(interfaceFutureC11769o);
    }

    @Override // p254h1.C14992d, java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        if (!super.cancel(z11)) {
            return false;
        }
        m52398h(this.f44290d, Boolean.valueOf(z11));
        m52397g(this.f44292f, z11);
        m52397g(this.f44293g, z11);
        return true;
    }

    /* renamed from: g */
    public final void m52397g(Future future, boolean z11) {
        if (future != null) {
            future.cancel(z11);
        }
    }

    @Override // p254h1.C14992d, java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            InterfaceFutureC11769o interfaceFutureC11769o = this.f44292f;
            if (interfaceFutureC11769o != null) {
                interfaceFutureC11769o.get();
            }
            this.f44291e.await();
            InterfaceFutureC11769o interfaceFutureC11769o2 = this.f44293g;
            if (interfaceFutureC11769o2 != null) {
                interfaceFutureC11769o2.get();
            }
        }
        return super.get();
    }

    /* renamed from: h */
    public final void m52398h(BlockingQueue blockingQueue, Object obj) {
        boolean z11 = false;
        while (true) {
            try {
                blockingQueue.put(obj);
                break;
            } catch (InterruptedException unused) {
                z11 = true;
            } catch (Throwable th2) {
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: i */
    public final Object m52399i(BlockingQueue blockingQueue) {
        Object objTake;
        boolean z11 = false;
        while (true) {
            try {
                objTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z11 = true;
            } catch (Throwable th2) {
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        return objTake;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.common.util.concurrent.o, h1.a] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.common.util.concurrent.o, h1.a] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.common.util.concurrent.o, h1.a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r02;
        ?? r03 = 0;
        r03 = 0;
        r03 = 0;
        r03 = 0;
        r03 = 0;
        try {
            try {
                try {
                    try {
                        try {
                            InterfaceFutureC11769o interfaceFutureC11769oApply = this.f44289c.apply(AbstractC15002n.m52417m(this.f44292f));
                            this.f44293g = interfaceFutureC11769oApply;
                            if (isCancelled()) {
                                interfaceFutureC11769oApply.cancel(((Boolean) m52399i(this.f44290d)).booleanValue());
                                this.f44293g = null;
                            } else {
                                interfaceFutureC11769oApply.mo5612b(new a(interfaceFutureC11769oApply), AbstractC1101a.m4330a());
                            }
                        } catch (CancellationException unused) {
                            cancel(false);
                        } catch (ExecutionException e11) {
                            m52402d(e11.getCause());
                        }
                    } catch (Error e12) {
                        m52402d(e12);
                        r02 = r03;
                    }
                } catch (Exception e13) {
                    m52402d(e13);
                    r02 = r03;
                }
            } finally {
                this.f44289c = r03;
                this.f44292f = r03;
                this.f44291e.countDown();
            }
        } catch (UndeclaredThrowableException e14) {
            m52402d(e14.getCause());
            r02 = r03;
        }
    }

    @Override // p254h1.C14992d, java.util.concurrent.Future
    public Object get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j11 = timeUnit2.convert(j11, timeUnit);
                timeUnit = timeUnit2;
            }
            InterfaceFutureC11769o interfaceFutureC11769o = this.f44292f;
            if (interfaceFutureC11769o != null) {
                long jNanoTime = System.nanoTime();
                interfaceFutureC11769o.get(j11, timeUnit);
                j11 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.f44291e.await(j11, timeUnit)) {
                j11 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                InterfaceFutureC11769o interfaceFutureC11769o2 = this.f44293g;
                if (interfaceFutureC11769o2 != null) {
                    interfaceFutureC11769o2.get(j11, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return super.get(j11, timeUnit);
    }
}
