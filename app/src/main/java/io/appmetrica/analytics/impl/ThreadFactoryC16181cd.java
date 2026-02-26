package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.appmetrica.analytics.impl.cd */
/* loaded from: classes6.dex */
public final class ThreadFactoryC16181cd implements ThreadFactory {

    /* renamed from: a */
    public static final AtomicInteger f47471a = new AtomicInteger(0);

    /* renamed from: a */
    public static int m54675a() {
        return f47471a.incrementAndGet();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new InterruptionSafeThread(runnable, ((String) null) + "-" + f47471a.incrementAndGet());
    }
}
