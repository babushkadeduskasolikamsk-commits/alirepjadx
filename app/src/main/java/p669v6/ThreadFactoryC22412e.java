package p669v6;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: v6.e */
/* loaded from: classes3.dex */
public class ThreadFactoryC22412e implements ThreadFactory {

    /* renamed from: d */
    public static final AtomicInteger f66591d = new AtomicInteger(1);

    /* renamed from: a */
    public final ThreadGroup f66592a;

    /* renamed from: b */
    public final AtomicInteger f66593b = new AtomicInteger(1);

    /* renamed from: c */
    public final String f66594c;

    public ThreadFactoryC22412e() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f66592a = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f66594c = "lottie-" + f66591d.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f66592a, runnable, this.f66594c + this.f66593b.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
