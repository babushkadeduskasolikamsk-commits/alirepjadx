package androidx.camera.core;

import androidx.camera.core.impl.InterfaceC1134z;
import androidx.core.util.AbstractC1614i;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: androidx.camera.core.n */
/* loaded from: classes3.dex */
public class ExecutorC1153n implements Executor {

    /* renamed from: c */
    public static final ThreadFactory f4016c = new a();

    /* renamed from: a */
    public final Object f4017a = new Object();

    /* renamed from: b */
    public ThreadPoolExecutor f4018b = m4611b();

    /* renamed from: androidx.camera.core.n$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f4019a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f4019a.getAndIncrement())));
            return thread;
        }
    }

    /* renamed from: b */
    public static ThreadPoolExecutor m4611b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f4016c);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: androidx.camera.core.m
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                AbstractC0967c1.m3808c("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
            }
        });
        return threadPoolExecutor;
    }

    /* renamed from: d */
    public void m4612d(InterfaceC1134z interfaceC1134z) {
        ThreadPoolExecutor threadPoolExecutor;
        AbstractC1614i.m7168g(interfaceC1134z);
        synchronized (this.f4017a) {
            try {
                if (this.f4018b.isShutdown()) {
                    this.f4018b = m4611b();
                }
                threadPoolExecutor = this.f4018b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iMax = Math.max(1, interfaceC1134z.mo3406b().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        AbstractC1614i.m7168g(runnable);
        synchronized (this.f4017a) {
            this.f4018b.execute(runnable);
        }
    }
}
