package p544r5;

import anet.channel.util.ALog;
import com.alibaba.analytics.core.model.Log;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: r5.b */
/* loaded from: classes.dex */
public abstract class AbstractC20664b {

    /* renamed from: a */
    public static ScheduledThreadPoolExecutor f60833a = new ScheduledThreadPoolExecutor(1, new b("AWCN Scheduler"));

    /* renamed from: b */
    public static ThreadPoolExecutor f60834b;

    /* renamed from: c */
    public static ThreadPoolExecutor f60835c;

    /* renamed from: d */
    public static ThreadPoolExecutor f60836d;

    /* renamed from: e */
    public static ThreadPoolExecutor f60837e;

    /* renamed from: f */
    public static ThreadPoolExecutor f60838f;

    /* renamed from: g */
    public static ThreadPoolExecutor f60839g;

    /* renamed from: r5.b$a */
    /* loaded from: classes3.dex */
    public static class a implements Runnable, Comparable {

        /* renamed from: a */
        public Runnable f60840a;

        /* renamed from: b */
        public int f60841b;

        /* renamed from: c */
        public long f60842c;

        public a(Runnable runnable, int i11) {
            this.f60840a = null;
            this.f60841b = 0;
            this.f60842c = System.currentTimeMillis();
            this.f60840a = runnable;
            this.f60841b = i11;
            this.f60842c = System.currentTimeMillis();
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int i11 = this.f60841b;
            int i12 = aVar.f60841b;
            return i11 != i12 ? i11 - i12 : (int) (aVar.f60842c - this.f60842c);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f60840a.run();
        }
    }

    /* renamed from: r5.b$b */
    public static class b implements ThreadFactory {

        /* renamed from: a */
        public AtomicInteger f60843a = new AtomicInteger(0);

        /* renamed from: b */
        public String f60844b;

        public b(String str) {
            this.f60844b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f60844b + this.f60843a.incrementAndGet());
            ALog.m14360f("awcn.ThreadPoolExecutorFactory", "thread created!", null, "name", thread.getName());
            thread.setPriority(5);
            return thread;
        }
    }

    /* renamed from: r5.b$c */
    public static class c {

        /* renamed from: a */
        public static int f60845a = 0;

        /* renamed from: b */
        public static int f60846b = 1;

        /* renamed from: c */
        public static int f60847c = 9;
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f60834b = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new b("AWCN Worker(H)"));
        f60835c = new C20663a(16, 16, 60L, timeUnit, new PriorityBlockingQueue(), new b("AWCN Worker(M)"));
        f60836d = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new b("AWCN Worker(L)"));
        f60837e = new ThreadPoolExecutor(32, 32, 60L, timeUnit, new LinkedBlockingDeque(), new b("AWCN Worker(Backup)"));
        f60838f = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new b("AWCN Detector"));
        f60839g = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new b("AWCN HR"));
        f60834b.allowCoreThreadTimeOut(true);
        f60835c.allowCoreThreadTimeOut(true);
        f60836d.allowCoreThreadTimeOut(true);
        f60837e.allowCoreThreadTimeOut(true);
        f60838f.allowCoreThreadTimeOut(true);
        f60839g.allowCoreThreadTimeOut(true);
    }

    /* renamed from: a */
    public static void m66105a(Runnable runnable) {
        f60833a.remove(runnable);
    }

    /* renamed from: b */
    public static synchronized void m66106b(int i11) {
        if (i11 < 6) {
            i11 = 6;
        }
        f60835c.setCorePoolSize(i11);
        f60835c.setMaximumPoolSize(i11);
    }

    /* renamed from: c */
    public static Future m66107c(Runnable runnable) {
        return f60837e.submit(runnable);
    }

    /* renamed from: d */
    public static Future m66108d(Runnable runnable) {
        return f60838f.submit(runnable);
    }

    /* renamed from: e */
    public static Future m66109e(Runnable runnable) {
        return f60839g.submit(runnable);
    }

    /* renamed from: f */
    public static Future m66110f(Runnable runnable, int i11) {
        if (ALog.m14361g(1)) {
            ALog.m14357c("awcn.ThreadPoolExecutorFactory", "submit priority task", null, Log.FIELD_NAME_PRIORITY, Integer.valueOf(i11));
        }
        if (i11 < c.f60845a || i11 > c.f60847c) {
            i11 = c.f60847c;
        }
        return i11 == c.f60845a ? f60834b.submit(runnable) : i11 == c.f60847c ? f60836d.submit(runnable) : f60835c.submit(new a(runnable, i11));
    }

    /* renamed from: g */
    public static Future m66111g(Runnable runnable) {
        return f60833a.submit(runnable);
    }

    /* renamed from: h */
    public static Future m66112h(Runnable runnable, long j11, TimeUnit timeUnit) {
        return f60833a.schedule(runnable, j11, timeUnit);
    }
}
