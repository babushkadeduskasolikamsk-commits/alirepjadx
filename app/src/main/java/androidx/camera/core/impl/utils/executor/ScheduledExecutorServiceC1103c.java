package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p254h1.AbstractC15002n;

/* renamed from: androidx.camera.core.impl.utils.executor.c */
/* loaded from: classes3.dex */
public final class ScheduledExecutorServiceC1103c extends AbstractExecutorService implements ScheduledExecutorService {

    /* renamed from: b */
    public static ThreadLocal f3876b = new a();

    /* renamed from: a */
    public final Handler f3877a;

    /* renamed from: androidx.camera.core.impl.utils.executor.c$a */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return AbstractC1101a.m4333d();
            }
            if (Looper.myLooper() != null) {
                return new ScheduledExecutorServiceC1103c(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.executor.c$b */
    public class b implements Callable {

        /* renamed from: a */
        public final /* synthetic */ Runnable f3878a;

        public b(Runnable runnable) {
            this.f3878a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            this.f3878a.run();
            return null;
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.executor.c$c */
    public static class c implements RunnableScheduledFuture {

        /* renamed from: a */
        public final AtomicReference f3880a = new AtomicReference(null);

        /* renamed from: b */
        public final long f3881b;

        /* renamed from: c */
        public final Callable f3882c;

        /* renamed from: d */
        public final InterfaceFutureC11769o f3883d;

        /* renamed from: androidx.camera.core.impl.utils.executor.c$c$a */
        public class a implements CallbackToFutureAdapter.InterfaceC1422b {

            /* renamed from: a */
            public final /* synthetic */ Handler f3884a;

            /* renamed from: b */
            public final /* synthetic */ Callable f3885b;

            /* renamed from: androidx.camera.core.impl.utils.executor.c$c$a$a, reason: collision with other inner class name */
            public class RunnableC23493a implements Runnable {
                public RunnableC23493a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f3880a.getAndSet(null) != null) {
                        a aVar = a.this;
                        aVar.f3884a.removeCallbacks(c.this);
                    }
                }
            }

            public a(Handler handler, Callable callable) {
                this.f3884a = handler;
                this.f3885b = callable;
            }

            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                c1421a.m5630a(new RunnableC23493a(), AbstractC1101a.m4330a());
                c.this.f3880a.set(c1421a);
                return "HandlerScheduledFuture-" + this.f3885b.toString();
            }
        }

        public c(Handler handler, long j11, Callable callable) {
            this.f3881b = j11;
            this.f3882c = callable;
            this.f3883d = CallbackToFutureAdapter.m5629a(new a(handler, callable));
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            return this.f3883d.cancel(z11);
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f3883d.get();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f3881b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f3883d.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f3883d.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            CallbackToFutureAdapter.C1421a c1421a = (CallbackToFutureAdapter.C1421a) this.f3880a.getAndSet(null);
            if (c1421a != null) {
                try {
                    c1421a.m5632c(this.f3882c.call());
                } catch (Exception e11) {
                    c1421a.m5635f(e11);
                }
            }
        }

        @Override // java.util.concurrent.Future
        public Object get(long j11, TimeUnit timeUnit) {
            return this.f3883d.get(j11, timeUnit);
        }
    }

    public ScheduledExecutorServiceC1103c(Handler handler) {
        this.f3877a = handler;
    }

    /* renamed from: a */
    public final RejectedExecutionException m4337a() {
        return new RejectedExecutionException(this.f3877a + " is shutting down");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC1103c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.f3877a.post(runnable)) {
            throw m4337a();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(Runnable runnable, long j11, TimeUnit timeUnit) {
        return schedule(new b(runnable), j11, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC1103c.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC1103c.class.getSimpleName() + " does not yet support fixed-delay scheduling.");
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC1103c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC1103c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(Callable callable, long j11, TimeUnit timeUnit) {
        long jUptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j11, timeUnit);
        c cVar = new c(this.f3877a, jUptimeMillis, callable);
        return this.f3877a.postAtTime(cVar, jUptimeMillis) ? cVar : AbstractC15002n.m52419o(m4337a());
    }
}
