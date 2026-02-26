package io.appmetrica.analytics.coreapi.internal.executors;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* loaded from: classes5.dex */
public class InterruptionSafeThread extends Thread implements IInterruptionSafeThread {

    /* renamed from: a */
    private volatile boolean f45682a;

    public InterruptionSafeThread() {
        this.f45682a = true;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public synchronized boolean isRunning() {
        return this.f45682a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public synchronized void stopRunning() {
        this.f45682a = false;
        interrupt();
    }

    public InterruptionSafeThread(@NonNull Runnable runnable, @NonNull String str) {
        super(runnable, str);
        this.f45682a = true;
    }

    public InterruptionSafeThread(@NonNull String str) {
        super(str);
        this.f45682a = true;
    }

    @VisibleForTesting
    public InterruptionSafeThread(@NonNull Runnable runnable) {
        super(runnable);
        this.f45682a = true;
    }
}
