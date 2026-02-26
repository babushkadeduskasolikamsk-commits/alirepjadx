package androidx.camera.core.impl.utils.executor;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: androidx.camera.core.impl.utils.executor.e */
/* loaded from: classes3.dex */
public final class ExecutorC1105e implements Executor {

    /* renamed from: b */
    public static volatile Executor f3891b;

    /* renamed from: a */
    public final ExecutorService f3892a = Executors.newFixedThreadPool(2, new a());

    /* renamed from: androidx.camera.core.impl.utils.executor.e$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f3893a = new AtomicInteger(0);

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f3893a.getAndIncrement())));
            return thread;
        }
    }

    /* renamed from: a */
    public static Executor m4342a() {
        if (f3891b != null) {
            return f3891b;
        }
        synchronized (ExecutorC1105e.class) {
            try {
                if (f3891b == null) {
                    f3891b = new ExecutorC1105e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f3891b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f3892a.execute(runnable);
    }
}
