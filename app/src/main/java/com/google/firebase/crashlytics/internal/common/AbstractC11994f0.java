package com.google.firebase.crashlytics.internal.common;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import t30.C21734g;

/* renamed from: com.google.firebase.crashlytics.internal.common.f0 */
/* loaded from: classes.dex */
public abstract class AbstractC11994f0 {

    /* renamed from: com.google.firebase.crashlytics.internal.common.f0$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        public final /* synthetic */ String f36236a;

        /* renamed from: b */
        public final /* synthetic */ AtomicLong f36237b;

        /* renamed from: com.google.firebase.crashlytics.internal.common.f0$a$a, reason: collision with other inner class name */
        public class C23698a extends AbstractRunnableC11989d {

            /* renamed from: a */
            public final /* synthetic */ Runnable f36238a;

            public C23698a(Runnable runnable) {
                this.f36238a = runnable;
            }

            @Override // com.google.firebase.crashlytics.internal.common.AbstractRunnableC11989d
            /* renamed from: a */
            public void mo43181a() {
                this.f36238a.run();
            }
        }

        public a(String str, AtomicLong atomicLong) {
            this.f36236a = str;
            this.f36237b = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C23698a(runnable));
            threadNewThread.setName(this.f36236a + this.f36237b.getAndIncrement());
            return threadNewThread;
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.common.f0$b */
    public class b extends AbstractRunnableC11989d {

        /* renamed from: a */
        public final /* synthetic */ String f36240a;

        /* renamed from: b */
        public final /* synthetic */ ExecutorService f36241b;

        /* renamed from: c */
        public final /* synthetic */ long f36242c;

        /* renamed from: d */
        public final /* synthetic */ TimeUnit f36243d;

        public b(String str, ExecutorService executorService, long j11, TimeUnit timeUnit) {
            this.f36240a = str;
            this.f36241b = executorService;
            this.f36242c = j11;
            this.f36243d = timeUnit;
        }

        @Override // com.google.firebase.crashlytics.internal.common.AbstractRunnableC11989d
        /* renamed from: a */
        public void mo43181a() {
            try {
                C21734g.m69545f().m69547b("Executing shutdown hook for " + this.f36240a);
                this.f36241b.shutdown();
                if (this.f36241b.awaitTermination(this.f36242c, this.f36243d)) {
                    return;
                }
                C21734g.m69545f().m69547b(this.f36240a + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f36241b.shutdownNow();
            } catch (InterruptedException unused) {
                C21734g.m69545f().m69547b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f36240a));
                this.f36241b.shutdownNow();
            }
        }
    }

    /* renamed from: a */
    public static void m43202a(String str, ExecutorService executorService) {
        m43203b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    /* renamed from: b */
    public static void m43203b(String str, ExecutorService executorService, long j11, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j11, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    /* renamed from: c */
    public static ExecutorService m43204c(String str) {
        ExecutorService executorServiceM43206e = m43206e(m43205d(str), new ThreadPoolExecutor.DiscardPolicy());
        m43202a(str, executorServiceM43206e);
        return executorServiceM43206e;
    }

    /* renamed from: d */
    public static ThreadFactory m43205d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    /* renamed from: e */
    public static ExecutorService m43206e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
