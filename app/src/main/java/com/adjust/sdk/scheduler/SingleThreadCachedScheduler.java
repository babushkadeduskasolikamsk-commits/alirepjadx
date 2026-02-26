package com.adjust.sdk.scheduler;

import com.adjust.sdk.AdjustFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class SingleThreadCachedScheduler implements ThreadScheduler {
    private ThreadPoolExecutor threadPoolExecutor;
    private final List<Runnable> queue = new ArrayList();
    private boolean isThreadProcessing = false;
    private boolean isTeardown = false;

    /* renamed from: com.adjust.sdk.scheduler.SingleThreadCachedScheduler$a */
    public class RejectedExecutionHandlerC3949a implements RejectedExecutionHandler {

        /* renamed from: a */
        public final /* synthetic */ String f13325a;

        public RejectedExecutionHandlerC3949a(String str) {
            this.f13325a = str;
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            AdjustFactory.getLogger().warn("Runnable [%s] rejected from [%s] ", runnable.toString(), this.f13325a);
        }
    }

    /* renamed from: com.adjust.sdk.scheduler.SingleThreadCachedScheduler$b */
    /* loaded from: classes3.dex */
    public class RunnableC3950b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ long f13326a;

        /* renamed from: b */
        public final /* synthetic */ Runnable f13327b;

        public RunnableC3950b(long j11, Runnable runnable) {
            this.f13326a = j11;
            this.f13327b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            try {
                Thread.sleep(this.f13326a);
            } catch (InterruptedException e11) {
                AdjustFactory.getLogger().warn("Sleep delay exception: %s", e11.getMessage());
            }
            SingleThreadCachedScheduler.this.submit(this.f13327b);
        }
    }

    /* renamed from: com.adjust.sdk.scheduler.SingleThreadCachedScheduler$c */
    public class RunnableC3951c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Runnable f13329a;

        public RunnableC3951c(Runnable runnable) {
            this.f13329a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SingleThreadCachedScheduler singleThreadCachedScheduler = SingleThreadCachedScheduler.this;
            Runnable runnable = this.f13329a;
            while (true) {
                singleThreadCachedScheduler.tryExecuteRunnable(runnable);
                synchronized (SingleThreadCachedScheduler.this.queue) {
                    try {
                        if (SingleThreadCachedScheduler.this.isTeardown) {
                            break;
                        }
                        if (SingleThreadCachedScheduler.this.queue.isEmpty()) {
                            SingleThreadCachedScheduler.this.isThreadProcessing = false;
                            break;
                        } else {
                            runnable = (Runnable) SingleThreadCachedScheduler.this.queue.get(0);
                            SingleThreadCachedScheduler.this.queue.remove(0);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                singleThreadCachedScheduler = SingleThreadCachedScheduler.this;
            }
        }
    }

    public SingleThreadCachedScheduler(String str) {
        this.threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryWrapper(str), new RejectedExecutionHandlerC3949a(str));
    }

    private void processQueue(Runnable runnable) {
        this.threadPoolExecutor.submit(new RunnableC3951c(runnable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryExecuteRunnable(Runnable runnable) {
        try {
            if (this.isTeardown) {
                return;
            }
            runnable.run();
        } catch (Throwable th2) {
            AdjustFactory.getLogger().warn("Execution failed: %s", th2.getMessage());
        }
    }

    @Override // com.adjust.sdk.scheduler.ThreadScheduler
    public void schedule(Runnable runnable, long j11) {
        synchronized (this.queue) {
            try {
                if (!this.isTeardown) {
                    this.threadPoolExecutor.submit(new RunnableC3950b(j11, runnable));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.adjust.sdk.scheduler.ThreadExecutor
    public void submit(Runnable runnable) {
        synchronized (this.queue) {
            try {
                if (!this.isTeardown) {
                    if (this.isThreadProcessing) {
                        this.queue.add(runnable);
                    } else {
                        this.isThreadProcessing = true;
                        processQueue(runnable);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.adjust.sdk.scheduler.ThreadExecutor
    public void teardown() {
        synchronized (this.queue) {
            this.isTeardown = true;
            this.queue.clear();
            this.threadPoolExecutor.shutdown();
        }
    }
}
