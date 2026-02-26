package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;

/* renamed from: androidx.camera.core.impl.utils.executor.b */
/* loaded from: classes3.dex */
public final class ExecutorC1102b implements Executor {

    /* renamed from: a */
    public static volatile ExecutorC1102b f3875a;

    /* renamed from: a */
    public static Executor m4336a() {
        if (f3875a != null) {
            return f3875a;
        }
        synchronized (ExecutorC1102b.class) {
            try {
                if (f3875a == null) {
                    f3875a = new ExecutorC1102b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f3875a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
