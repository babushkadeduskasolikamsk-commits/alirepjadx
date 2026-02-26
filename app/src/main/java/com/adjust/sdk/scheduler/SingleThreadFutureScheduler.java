package com.adjust.sdk.scheduler;

import com.adjust.sdk.AdjustFactory;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class SingleThreadFutureScheduler implements FutureScheduler {
    private ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;

    /* renamed from: com.adjust.sdk.scheduler.SingleThreadFutureScheduler$a */
    public class RejectedExecutionHandlerC3952a implements RejectedExecutionHandler {

        /* renamed from: a */
        public final /* synthetic */ String f13331a;

        public RejectedExecutionHandlerC3952a(String str) {
            this.f13331a = str;
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            AdjustFactory.getLogger().warn("Runnable [%s] rejected from [%s] ", runnable.toString(), this.f13331a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V] */
    /* renamed from: com.adjust.sdk.scheduler.SingleThreadFutureScheduler$b */
    /* loaded from: classes3.dex */
    public class CallableC3953b<V> implements Callable<V> {

        /* renamed from: a */
        public final /* synthetic */ Callable f13332a;

        public CallableC3953b(Callable callable) {
            this.f13332a = callable;
        }

        @Override // java.util.concurrent.Callable
        public final V call() {
            try {
                return (V) this.f13332a.call();
            } catch (Throwable th2) {
                AdjustFactory.getLogger().error("Callable error [%s] of type [%s]", th2.getMessage(), th2.getClass().getCanonicalName());
                return null;
            }
        }
    }

    public SingleThreadFutureScheduler(String str, boolean z11) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryWrapper(str), new RejectedExecutionHandlerC3952a(str));
        this.scheduledThreadPoolExecutor = scheduledThreadPoolExecutor;
        if (z11) {
            return;
        }
        scheduledThreadPoolExecutor.setKeepAliveTime(10L, TimeUnit.MILLISECONDS);
        this.scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    @Override // com.adjust.sdk.scheduler.FutureScheduler
    public ScheduledFuture<?> scheduleFuture(Runnable runnable, long j11) {
        return this.scheduledThreadPoolExecutor.schedule(new RunnableWrapper(runnable), j11, TimeUnit.MILLISECONDS);
    }

    @Override // com.adjust.sdk.scheduler.FutureScheduler
    public ScheduledFuture<?> scheduleFutureWithFixedDelay(Runnable runnable, long j11, long j12) {
        return this.scheduledThreadPoolExecutor.scheduleWithFixedDelay(new RunnableWrapper(runnable), j11, j12, TimeUnit.MILLISECONDS);
    }

    @Override // com.adjust.sdk.scheduler.FutureScheduler
    public <V> ScheduledFuture<V> scheduleFutureWithReturn(Callable<V> callable, long j11) {
        return this.scheduledThreadPoolExecutor.schedule(new CallableC3953b(callable), j11, TimeUnit.MILLISECONDS);
    }

    @Override // com.adjust.sdk.scheduler.FutureScheduler
    public void teardown() {
        this.scheduledThreadPoolExecutor.shutdownNow();
    }
}
