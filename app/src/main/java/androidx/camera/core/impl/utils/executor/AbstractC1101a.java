package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: androidx.camera.core.impl.utils.executor.a */
/* loaded from: classes3.dex */
public abstract class AbstractC1101a {
    /* renamed from: a */
    public static Executor m4330a() {
        return ExecutorC1102b.m4336a();
    }

    /* renamed from: b */
    public static Executor m4331b() {
        return ExecutorC1104d.m4341a();
    }

    /* renamed from: c */
    public static Executor m4332c() {
        return ExecutorC1105e.m4342a();
    }

    /* renamed from: d */
    public static ScheduledExecutorService m4333d() {
        return AbstractC1106f.m4343a();
    }

    /* renamed from: e */
    public static ScheduledExecutorService m4334e(Handler handler) {
        return new ScheduledExecutorServiceC1103c(handler);
    }

    /* renamed from: f */
    public static Executor m4335f(Executor executor) {
        return new SequentialExecutor(executor);
    }
}
