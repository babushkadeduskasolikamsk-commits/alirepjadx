package o00;

import d00.AbstractC13910m;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: o00.c */
/* loaded from: classes5.dex */
public class ThreadFactoryC19537c implements ThreadFactory {

    /* renamed from: a */
    public final String f57407a;

    /* renamed from: b */
    public final AtomicInteger f57408b = new AtomicInteger();

    /* renamed from: c */
    public final ThreadFactory f57409c = Executors.defaultThreadFactory();

    public ThreadFactoryC19537c(String str) {
        AbstractC13910m.m49336m(str, "Name must not be null");
        this.f57407a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f57409c.newThread(new RunnableC19538d(runnable, 0));
        int andIncrement = this.f57408b.getAndIncrement();
        int length = String.valueOf(andIncrement).length();
        String str = this.f57407a;
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + length + 1);
        sb2.append(str);
        sb2.append("[");
        sb2.append(andIncrement);
        sb2.append("]");
        threadNewThread.setName(sb2.toString());
        return threadNewThread;
    }
}
