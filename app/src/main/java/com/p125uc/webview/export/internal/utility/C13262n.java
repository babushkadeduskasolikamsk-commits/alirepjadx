package com.p125uc.webview.export.internal.utility;

import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13152ae;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.uc.webview.export.internal.utility.n */
/* loaded from: classes5.dex */
public class C13262n {

    /* renamed from: a */
    private static final String f39556a = "n";

    /* renamed from: b */
    private static ThreadPoolExecutor f39557b;

    /* renamed from: c */
    private static LinkedBlockingQueue<Runnable> f39558c;

    /* renamed from: com.uc.webview.export.internal.utility.n$a */
    public static class a extends ThreadPoolExecutor {
        public a(TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
            super(2, 5, 30L, timeUnit, blockingQueue, threadFactory);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void afterExecute(Runnable runnable, Throwable th2) {
            super.afterExecute(runnable, th2);
            C13152ae.m47002a().m47010b(runnable);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            C13152ae.m47002a().m47007a(runnable);
        }
    }

    /* renamed from: com.uc.webview.export.internal.utility.n$b */
    public static class b implements ThreadFactory {

        /* renamed from: a */
        private static volatile int f39559a;

        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            int i11 = f39559a + 1;
            f39559a = i11;
            String str = String.format("%s-%d", "UCCoreThread", Integer.valueOf(i11));
            Thread thread = new Thread(runnable, str);
            thread.setUncaughtExceptionHandler(new C13263o(this, str));
            if (f39559a > 1) {
                Log.m47241d(C13262n.f39556a, "threadName " + str);
            }
            return thread;
        }

        public /* synthetic */ b(byte b11) {
            this();
        }
    }

    /* renamed from: a */
    public static void m47367a() {
        if (2 != m47372d().getCorePoolSize()) {
            m47372d().setCorePoolSize(2);
        }
    }

    /* renamed from: b */
    public static int m47369b() {
        return b.f39559a;
    }

    /* renamed from: d */
    private static ThreadPoolExecutor m47372d() {
        synchronized (C13262n.class) {
            try {
                ThreadPoolExecutor threadPoolExecutor = f39557b;
                if (threadPoolExecutor != null) {
                    return threadPoolExecutor;
                }
                C13233b.m47169a(SecExceptionCode.SEC_ERROR_DYN_STORE_GET_DATA_FILE_KEY_FAILED);
                f39558c = new LinkedBlockingQueue<>(32);
                a aVar = new a(TimeUnit.SECONDS, f39558c, new b((byte) 0));
                f39557b = aVar;
                aVar.allowCoreThreadTimeOut(true);
                C13233b.m47169a(SecExceptionCode.SEC_ERROR_DYN_STORE_GET_ENCRYPT_KEY_FAILED);
                return f39557b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static final void m47370b(Runnable runnable) {
        new Thread(runnable, String.format("%s-%d", "UCCoreThread", Integer.valueOf(runnable.hashCode()))).start();
    }

    /* renamed from: a */
    public static final void m47368a(Runnable runnable) {
        if (runnable != null) {
            m47372d().execute(runnable);
        }
    }

    /* renamed from: a */
    public static final <T> Future<T> m47366a(Callable<T> callable) {
        return m47372d().submit(callable);
    }
}
