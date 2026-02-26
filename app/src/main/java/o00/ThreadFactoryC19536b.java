package o00;

import d00.AbstractC13910m;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: o00.b */
/* loaded from: classes.dex */
public class ThreadFactoryC19536b implements ThreadFactory {

    /* renamed from: a */
    public final String f57405a;

    /* renamed from: b */
    public final ThreadFactory f57406b = Executors.defaultThreadFactory();

    public ThreadFactoryC19536b(String str) {
        AbstractC13910m.m49336m(str, "Name must not be null");
        this.f57405a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f57406b.newThread(new RunnableC19538d(runnable, 0));
        threadNewThread.setName(this.f57405a);
        return threadNewThread;
    }
}
