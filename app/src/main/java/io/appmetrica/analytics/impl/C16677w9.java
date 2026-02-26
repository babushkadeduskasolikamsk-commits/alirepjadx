package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.w9 */
/* loaded from: classes6.dex */
public final class C16677w9 implements IHandlerExecutor {

    /* renamed from: a */
    public final Looper f48812a;

    /* renamed from: b */
    public final Handler f48813b;

    /* renamed from: c */
    public final HandlerThreadC15959Ta f48814c;

    public C16677w9(@NonNull String str) {
        this(m55542a(str));
    }

    /* renamed from: a */
    public static HandlerThreadC15959Ta m55542a(String str) {
        HandlerThreadC15959Ta handlerThreadC15959Ta = new HandlerThreadC15959Ta(str + "-" + ThreadFactoryC16181cd.f47471a.incrementAndGet());
        handlerThreadC15959Ta.start();
        return handlerThreadC15959Ta;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor, java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f48813b.post(runnable);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void executeDelayed(@NonNull Runnable runnable, long j11) {
        this.f48813b.postDelayed(runnable, TimeUnit.MILLISECONDS.toMillis(j11));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor
    @NonNull
    public final Handler getHandler() {
        return this.f48813b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor
    @NonNull
    public final Looper getLooper() {
        return this.f48812a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final boolean isRunning() {
        boolean z11;
        HandlerThreadC15959Ta handlerThreadC15959Ta = this.f48814c;
        synchronized (handlerThreadC15959Ta) {
            z11 = handlerThreadC15959Ta.f46887a;
        }
        return z11;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void remove(@NonNull Runnable runnable) {
        this.f48813b.removeCallbacks(runnable);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void removeAll() {
        this.f48813b.removeCallbacksAndMessages(null);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final void stopRunning() {
        HandlerThreadC15959Ta handlerThreadC15959Ta = this.f48814c;
        synchronized (handlerThreadC15959Ta) {
            handlerThreadC15959Ta.f46887a = false;
            handlerThreadC15959Ta.interrupt();
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final <T> Future<T> submit(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        this.f48813b.post(futureTask);
        return futureTask;
    }

    public C16677w9(HandlerThreadC15959Ta handlerThreadC15959Ta) {
        this(handlerThreadC15959Ta, handlerThreadC15959Ta.getLooper(), new Handler(handlerThreadC15959Ta.getLooper()));
    }

    @VisibleForTesting
    public C16677w9(@NonNull HandlerThreadC15959Ta handlerThreadC15959Ta, @NonNull Looper looper, @NonNull Handler handler) {
        this.f48814c = handlerThreadC15959Ta;
        this.f48812a = looper;
        this.f48813b = handler;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void executeDelayed(@NonNull Runnable runnable, long j11, @NonNull TimeUnit timeUnit) {
        this.f48813b.postDelayed(runnable, timeUnit.toMillis(j11));
    }
}
