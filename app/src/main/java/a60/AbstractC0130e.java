package a60;

import com.twitter.sdk.android.core.C13051p;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: a60.e */
/* loaded from: classes5.dex */
public abstract class AbstractC0130e {

    /* renamed from: a */
    public static final int f289a;

    /* renamed from: b */
    public static final int f290b;

    /* renamed from: c */
    public static final int f291c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f289a = iAvailableProcessors;
        f290b = iAvailableProcessors + 1;
        f291c = (iAvailableProcessors * 2) + 1;
    }

    /* renamed from: a */
    public static /* synthetic */ Thread m458a(String str, AtomicLong atomicLong, Runnable runnable) {
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
        threadNewThread.setName(str + atomicLong.getAndIncrement());
        return threadNewThread;
    }

    /* renamed from: b */
    public static /* synthetic */ void m459b(ExecutorService executorService, long j11, TimeUnit timeUnit, String str) {
        try {
            executorService.shutdown();
            if (executorService.awaitTermination(j11, timeUnit)) {
                return;
            }
            C13051p.m46776g().mo46667d("Twitter", str + " did not shutdown in the allocated time. Requesting immediate shutdown.");
            executorService.shutdownNow();
        } catch (InterruptedException unused) {
            C13051p.m46776g().mo46667d("Twitter", String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", str));
            executorService.shutdownNow();
        }
    }

    /* renamed from: c */
    public static void m460c(String str, ExecutorService executorService) {
        m461d(str, executorService, 1L, TimeUnit.SECONDS);
    }

    /* renamed from: d */
    public static void m461d(final String str, final ExecutorService executorService, final long j11, final TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() { // from class: a60.c
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0130e.m459b(executorService, j11, timeUnit, str);
            }
        }, "Twitter Shutdown Hook for " + str));
    }

    /* renamed from: e */
    public static ExecutorService m462e(String str) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f290b, f291c, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), m463f(str));
        m460c(str, threadPoolExecutor);
        return threadPoolExecutor;
    }

    /* renamed from: f */
    public static ThreadFactory m463f(final String str) {
        final AtomicLong atomicLong = new AtomicLong(1L);
        return new ThreadFactory() { // from class: a60.d
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AbstractC0130e.m458a(str, atomicLong, runnable);
            }
        };
    }
}
