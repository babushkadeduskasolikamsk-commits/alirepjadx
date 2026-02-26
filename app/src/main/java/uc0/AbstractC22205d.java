package uc0;

import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.spdy.spduLog;

/* renamed from: uc0.d */
/* loaded from: classes6.dex */
public abstract class AbstractC22205d {

    /* renamed from: a */
    public static volatile ScheduledThreadPoolExecutor f65898a;

    /* renamed from: b */
    public static final AtomicInteger f65899b = new AtomicInteger();

    /* renamed from: c */
    public static ThreadPoolExecutor f65900c;

    /* renamed from: uc0.d$a */
    public static class a implements ThreadFactory {

        /* renamed from: a */
        public String f65901a;

        public a(String str) {
            this.f65901a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f65901a + AbstractC22205d.f65899b.getAndIncrement());
            thread.setPriority(5);
            return thread;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("tnet-thread"));
        f65900c = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* renamed from: b */
    public static void m70836b(Runnable runnable) {
        try {
            m70837c().execute(runnable);
        } catch (Throwable th2) {
            spduLog.Tloge("adapter.ThreadPoolExecutorFactory", "execute fail", th2.toString(), new Object[0]);
        }
    }

    /* renamed from: c */
    public static ScheduledThreadPoolExecutor m70837c() {
        if (f65898a == null) {
            synchronized (AbstractC22205d.class) {
                try {
                    if (f65898a == null) {
                        f65898a = new ScheduledThreadPoolExecutor(1, new a("TNET"));
                        f65898a.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        f65898a.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f65898a;
    }

    /* renamed from: d */
    public static Future m70838d(Runnable runnable) {
        return f65900c.submit(runnable);
    }
}
