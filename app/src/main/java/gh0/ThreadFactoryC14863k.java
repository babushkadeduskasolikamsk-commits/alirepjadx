package gh0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: gh0.k */
/* loaded from: classes6.dex */
public final class ThreadFactoryC14863k implements ThreadFactory {

    /* renamed from: a */
    public final AtomicInteger f43955a = new AtomicInteger(0);

    /* renamed from: b */
    public final /* synthetic */ C14864l f43956b;

    public ThreadFactoryC14863k(C14864l c14864l) {
        this.f43956b = c14864l;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("notify_core_background_worker" + this.f43955a.incrementAndGet());
        thread.setPriority(8);
        thread.setUncaughtExceptionHandler(this.f43956b.f43960c);
        return thread;
    }
}
