package p278hv;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: hv.a */
/* loaded from: classes.dex */
public final class ExecutorServiceC15209a implements ExecutorService {

    /* renamed from: b */
    public static final long f45016b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: c */
    public static volatile int f45017c;

    /* renamed from: a */
    public final ExecutorService f45018a;

    /* renamed from: hv.a$b */
    public static final class b {

        /* renamed from: a */
        public final boolean f45019a;

        /* renamed from: b */
        public int f45020b;

        /* renamed from: c */
        public int f45021c;

        /* renamed from: d */
        public ThreadFactory f45022d = new c();

        /* renamed from: e */
        public e f45023e = e.f45037d;

        /* renamed from: f */
        public String f45024f;

        /* renamed from: g */
        public long f45025g;

        public b(boolean z11) {
            this.f45019a = z11;
        }

        /* renamed from: a */
        public ExecutorServiceC15209a m53046a() {
            if (TextUtils.isEmpty(this.f45024f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f45024f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f45020b, this.f45021c, this.f45025g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f45022d, this.f45024f, this.f45023e, this.f45019a));
            if (this.f45025g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new ExecutorServiceC15209a(threadPoolExecutor);
        }

        /* renamed from: b */
        public b m53047b(String str) {
            this.f45024f = str;
            return this;
        }

        /* renamed from: c */
        public b m53048c(int i11) {
            this.f45020b = i11;
            this.f45021c = i11;
            return this;
        }
    }

    /* renamed from: hv.a$c */
    public static final class c implements ThreadFactory {

        /* renamed from: hv.a$c$a */
        public class a extends Thread {
            public a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        public c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new a(runnable);
        }
    }

    /* renamed from: hv.a$d */
    public static final class d implements ThreadFactory {

        /* renamed from: a */
        public final ThreadFactory f45027a;

        /* renamed from: b */
        public final String f45028b;

        /* renamed from: c */
        public final e f45029c;

        /* renamed from: d */
        public final boolean f45030d;

        /* renamed from: e */
        public final AtomicInteger f45031e = new AtomicInteger();

        /* renamed from: hv.a$d$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ Runnable f45032a;

            public a(Runnable runnable) {
                this.f45032a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f45030d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f45032a.run();
                } catch (Throwable th2) {
                    d.this.f45029c.mo53049a(th2);
                }
            }
        }

        public d(ThreadFactory threadFactory, String str, e eVar, boolean z11) {
            this.f45027a = threadFactory;
            this.f45028b = str;
            this.f45029c = eVar;
            this.f45030d = z11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f45027a.newThread(new a(runnable));
            threadNewThread.setName("glide-" + this.f45028b + "-thread-" + this.f45031e.getAndIncrement());
            return threadNewThread;
        }
    }

    public ExecutorServiceC15209a(ExecutorService executorService) {
        this.f45018a = executorService;
    }

    /* renamed from: a */
    public static int m53037a() {
        return m53038b() >= 4 ? 2 : 1;
    }

    /* renamed from: b */
    public static int m53038b() {
        if (f45017c == 0) {
            f45017c = Math.min(4, AbstractC15210b.m53050a());
        }
        return f45017c;
    }

    /* renamed from: d */
    public static b m53039d() {
        return new b(true).m53048c(m53037a()).m53047b("animation");
    }

    /* renamed from: e */
    public static ExecutorServiceC15209a m53040e() {
        return m53039d().m53046a();
    }

    /* renamed from: f */
    public static b m53041f() {
        return new b(true).m53048c(1).m53047b("disk-cache");
    }

    /* renamed from: g */
    public static ExecutorServiceC15209a m53042g() {
        return m53041f().m53046a();
    }

    /* renamed from: h */
    public static b m53043h() {
        return new b(false).m53048c(m53038b()).m53047b("source");
    }

    /* renamed from: i */
    public static ExecutorServiceC15209a m53044i() {
        return m53043h().m53046a();
    }

    /* renamed from: j */
    public static ExecutorServiceC15209a m53045j() {
        return new ExecutorServiceC15209a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f45016b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f45037d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j11, TimeUnit timeUnit) {
        return this.f45018a.awaitTermination(j11, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f45018a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f45018a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f45018a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f45018a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f45018a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f45018a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f45018a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f45018a.submit(runnable);
    }

    public String toString() {
        return this.f45018a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j11, TimeUnit timeUnit) {
        return this.f45018a.invokeAll(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j11, TimeUnit timeUnit) {
        return this.f45018a.invokeAny(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f45018a.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f45018a.submit(callable);
    }

    /* renamed from: hv.a$e */
    public interface e {

        /* renamed from: a */
        public static final e f45034a = new a();

        /* renamed from: b */
        public static final e f45035b;

        /* renamed from: c */
        public static final e f45036c;

        /* renamed from: d */
        public static final e f45037d;

        /* renamed from: hv.a$e$b */
        public class b implements e {
            @Override // p278hv.ExecutorServiceC15209a.e
            /* renamed from: a */
            public void mo53049a(Throwable th2) {
                if (th2 == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th2);
            }
        }

        /* renamed from: hv.a$e$c */
        public class c implements e {
            @Override // p278hv.ExecutorServiceC15209a.e
            /* renamed from: a */
            public void mo53049a(Throwable th2) {
                if (th2 != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th2);
                }
            }
        }

        static {
            b bVar = new b();
            f45035b = bVar;
            f45036c = new c();
            f45037d = bVar;
        }

        /* renamed from: a */
        void mo53049a(Throwable th2);

        /* renamed from: hv.a$e$a */
        public class a implements e {
            @Override // p278hv.ExecutorServiceC15209a.e
            /* renamed from: a */
            public void mo53049a(Throwable th2) {
            }
        }
    }
}
