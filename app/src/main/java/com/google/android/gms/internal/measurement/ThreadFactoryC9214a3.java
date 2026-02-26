package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.a3 */
/* loaded from: classes.dex */
public final class ThreadFactoryC9214a3 implements ThreadFactory {

    /* renamed from: a */
    public final ThreadFactory f28932a;

    public ThreadFactoryC9214a3(C9502r3 c9502r3) {
        Objects.requireNonNull(c9502r3);
        this.f28932a = Executors.defaultThreadFactory();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f28932a.newThread(runnable);
        threadNewThread.setName("ScionFrontendApi");
        return threadNewThread;
    }
}
