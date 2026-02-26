package s20;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: s20.e */
/* loaded from: classes.dex */
public abstract class AbstractC21389e {

    /* renamed from: a */
    public static ThreadPoolExecutor f63354a;

    /* renamed from: a */
    public static Executor m68683a() {
        if (f63354a == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC21388d());
            f63354a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        return f63354a;
    }
}
