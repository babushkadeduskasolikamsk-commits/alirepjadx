package mtopsdk.mtop.util;

import android.os.Process;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.C19214d;
import mtopsdk.common.util.TBSdkLog;
import ya0.AbstractC23171c;

/* renamed from: mtopsdk.mtop.util.d */
/* loaded from: classes3.dex */
public abstract class AbstractC19230d {

    /* renamed from: a */
    public static int f56165a = 10;

    /* renamed from: b */
    public static volatile ThreadPoolExecutor f56166b;

    /* renamed from: c */
    public static volatile ThreadPoolExecutor f56167c;

    /* renamed from: d */
    public static volatile ThreadPoolExecutor f56168d;

    /* renamed from: e */
    public static volatile ExecutorService[] f56169e;

    /* renamed from: a */
    public static ThreadPoolExecutor m61682a(int i11, int i12, int i13, int i14, ThreadFactory threadFactory) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i11, i12, i13, TimeUnit.SECONDS, i14 > 0 ? new LinkedBlockingQueue(i14) : new LinkedBlockingQueue(), threadFactory);
        if (i13 > 0) {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        return threadPoolExecutor;
    }

    /* renamed from: b */
    public static ExecutorService[] m61683b() {
        if (C19214d.m61582a().f56091k) {
            if (f56168d == null) {
                synchronized (AbstractC19230d.class) {
                    try {
                        if (f56168d == null) {
                            f56168d = m61682a(2, 2, 20, 0, new a(f56165a, "CallbackPool"));
                        }
                    } finally {
                    }
                }
            }
            return new ExecutorService[]{f56168d};
        }
        if (f56169e == null) {
            synchronized (AbstractC19230d.class) {
                try {
                    if (f56169e == null) {
                        ExecutorService[] executorServiceArr = new ExecutorService[2];
                        for (int i11 = 0; i11 < 2; i11++) {
                            executorServiceArr[i11] = m61682a(1, 1, 60, 0, new a(f56165a, "CallbackPool" + i11));
                        }
                        f56169e = executorServiceArr;
                    }
                } finally {
                }
            }
        }
        return f56169e;
    }

    /* renamed from: c */
    public static ThreadPoolExecutor m61684c() {
        if (f56166b == null) {
            synchronized (AbstractC19230d.class) {
                try {
                    if (f56166b == null) {
                        f56166b = m61682a(3, 3, 60, 128, new a(f56165a));
                    }
                } finally {
                }
            }
        }
        return f56166b;
    }

    /* renamed from: d */
    public static ThreadPoolExecutor m61685d() {
        if (f56167c == null) {
            synchronized (AbstractC19230d.class) {
                try {
                    if (f56167c == null) {
                        f56167c = m61682a(4, 4, 60, 0, new a(f56165a, "RequestPool"));
                    }
                } finally {
                }
            }
        }
        return f56167c;
    }

    /* renamed from: e */
    public static Future m61686e(Runnable runnable) {
        try {
            return m61684c().submit(runnable);
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[submit]submit runnable to Mtop Default ThreadPool error ---" + th2.toString());
            return null;
        }
    }

    /* renamed from: f */
    public static Future m61687f(int i11, Runnable runnable) {
        try {
            if (C19214d.m61582a().f56091k) {
                return m61683b()[0].submit(runnable);
            }
            ExecutorService[] executorServiceArrM61683b = m61683b();
            return executorServiceArrM61683b[Math.abs(i11 % executorServiceArrM61683b.length)].submit(runnable);
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[submitCallbackTask]submit runnable to Mtop Callback ThreadPool error ---" + th2.toString());
            return null;
        }
    }

    /* renamed from: g */
    public static Future m61688g(Runnable runnable) {
        try {
            return m61685d().submit(runnable);
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[submitRequestTask]submit runnable to Mtop Request ThreadPool error ---" + th2.toString());
            return null;
        }
    }

    /* renamed from: mtopsdk.mtop.util.d$a */
    public static class a implements ThreadFactory {

        /* renamed from: a */
        public int f56170a;

        /* renamed from: b */
        public final AtomicInteger f56171b;

        /* renamed from: c */
        public String f56172c;

        /* renamed from: mtopsdk.mtop.util.d$a$a, reason: collision with other inner class name */
        public class C23792a extends Thread {
            public C23792a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Process.setThreadPriority(a.this.f56170a);
                } catch (Throwable th2) {
                    TBSdkLog.m61546d("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[run]Thread set thread priority error ---" + th2.toString());
                }
                try {
                    super.run();
                } catch (Throwable th3) {
                    TBSdkLog.m61546d("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[run]Thread run error ---" + th3.toString());
                }
            }
        }

        public a(int i11) {
            this.f56170a = 10;
            this.f56171b = new AtomicInteger();
            this.f56172c = "";
            this.f56170a = i11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append("MTOPSDK ");
            if (AbstractC23171c.m73458e(this.f56172c)) {
                sb2.append(this.f56172c);
                sb2.append(" ");
            } else {
                sb2.append("DefaultPool ");
            }
            sb2.append("Thread:");
            sb2.append(this.f56171b.getAndIncrement());
            return new C23792a(runnable, sb2.toString());
        }

        public a(int i11, String str) {
            this.f56170a = 10;
            this.f56171b = new AtomicInteger();
            this.f56170a = i11;
            this.f56172c = str;
        }
    }
}
