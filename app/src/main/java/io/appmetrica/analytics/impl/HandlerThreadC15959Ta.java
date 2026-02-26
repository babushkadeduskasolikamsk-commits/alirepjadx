package io.appmetrica.analytics.impl;

import android.os.HandlerThread;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread;

/* renamed from: io.appmetrica.analytics.impl.Ta */
/* loaded from: classes6.dex */
public final class HandlerThreadC15959Ta extends HandlerThread implements IInterruptionSafeThread {

    /* renamed from: a */
    public volatile boolean f46887a;

    public HandlerThreadC15959Ta(@NonNull String str) {
        super(str);
        this.f46887a = true;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final synchronized boolean isRunning() {
        return this.f46887a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final synchronized void stopRunning() {
        this.f46887a = false;
        interrupt();
    }
}
