package kotlinx.coroutines;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: kotlinx.coroutines.u2 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC18509u2 {
    /* renamed from: b */
    public static final AbstractC18445m1 m59390b(final int i11, final String str) {
        if (i11 >= 1) {
            final AtomicInteger atomicInteger = new AtomicInteger();
            return AbstractC18453o1.m59191c(Executors.unconfigurableExecutorService(Executors.newScheduledThreadPool(i11, new ThreadFactory() { // from class: kotlinx.coroutines.t2
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return AbstractC18509u2.m59391c(i11, str, atomicInteger, runnable);
                }
            })));
        }
        throw new IllegalArgumentException(("Expected at least one thread, but " + i11 + " specified").toString());
    }

    /* renamed from: c */
    public static final Thread m59391c(int i11, String str, AtomicInteger atomicInteger, Runnable runnable) {
        if (i11 != 1) {
            str = str + '-' + atomicInteger.incrementAndGet();
        }
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(true);
        return thread;
    }
}
