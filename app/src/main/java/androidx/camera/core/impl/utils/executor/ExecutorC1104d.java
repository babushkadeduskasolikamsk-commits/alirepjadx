package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: androidx.camera.core.impl.utils.executor.d */
/* loaded from: classes3.dex */
public final class ExecutorC1104d implements Executor {

    /* renamed from: b */
    public static volatile Executor f3888b;

    /* renamed from: a */
    public final ExecutorService f3889a = Executors.newSingleThreadExecutor(new a());

    /* renamed from: androidx.camera.core.impl.utils.executor.d$a */
    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    /* renamed from: a */
    public static Executor m4341a() {
        if (f3888b != null) {
            return f3888b;
        }
        synchronized (ExecutorC1104d.class) {
            try {
                if (f3888b == null) {
                    f3888b = new ExecutorC1104d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f3888b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f3889a.execute(runnable);
    }
}
