package p326j9;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: j9.y */
/* loaded from: classes.dex */
public class C17475y {

    /* renamed from: a */
    public static ScheduledExecutorService f50525a = null;

    /* renamed from: b */
    public static int f50526b = 1;

    /* renamed from: c */
    public static C17475y f50527c;

    /* renamed from: d */
    public static final AtomicInteger f50528d = new AtomicInteger();

    /* renamed from: j9.y$a */
    public static class a implements ThreadFactory {

        /* renamed from: a */
        public int f50529a;

        public a(int i11) {
            this.f50529a = i11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppMonitor:" + C17475y.f50528d.getAndIncrement());
            thread.setPriority(this.f50529a);
            return thread;
        }
    }

    /* renamed from: b */
    public static synchronized ScheduledExecutorService m57106b() {
        try {
            if (f50525a == null) {
                f50525a = Executors.newScheduledThreadPool(4, new a(f50526b));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f50525a;
    }

    /* renamed from: c */
    public static synchronized C17475y m57107c() {
        try {
            if (f50527c == null) {
                f50527c = new C17475y();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f50527c;
    }

    /* renamed from: d */
    public final ScheduledFuture m57108d(ScheduledFuture scheduledFuture, Runnable runnable, long j11) {
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(true);
        }
        return m57106b().schedule(runnable, j11, TimeUnit.MILLISECONDS);
    }

    /* renamed from: e */
    public final ScheduledFuture m57109e(ScheduledFuture scheduledFuture, Runnable runnable, long j11) {
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(false);
        }
        return m57106b().scheduleAtFixedRate(runnable, 1000L, j11, TimeUnit.MILLISECONDS);
    }

    /* renamed from: f */
    public void m57110f(Runnable runnable) {
        try {
            m57106b().submit(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
