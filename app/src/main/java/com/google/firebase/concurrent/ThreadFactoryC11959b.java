package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.firebase.concurrent.b */
/* loaded from: classes.dex */
public class ThreadFactoryC11959b implements ThreadFactory {

    /* renamed from: e */
    public static final ThreadFactory f36144e = Executors.defaultThreadFactory();

    /* renamed from: a */
    public final AtomicLong f36145a = new AtomicLong();

    /* renamed from: b */
    public final String f36146b;

    /* renamed from: c */
    public final int f36147c;

    /* renamed from: d */
    public final StrictMode.ThreadPolicy f36148d;

    public ThreadFactoryC11959b(String str, int i11, StrictMode.ThreadPolicy threadPolicy) {
        this.f36146b = str;
        this.f36147c = i11;
        this.f36148d = threadPolicy;
    }

    /* renamed from: a */
    public static /* synthetic */ void m43094a(ThreadFactoryC11959b threadFactoryC11959b, Runnable runnable) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(threadFactoryC11959b.f36147c);
        StrictMode.ThreadPolicy threadPolicy = threadFactoryC11959b.f36148d;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f36144e.newThread(new Runnable() { // from class: com.google.firebase.concurrent.a
            @Override // java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                ThreadFactoryC11959b.m43094a(this.f36142a, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f36146b, Long.valueOf(this.f36145a.getAndIncrement())));
        return threadNewThread;
    }
}
