package io.appmetrica.analytics.coreutils.internal.services;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrier;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import io.appmetrica.analytics.coreutils.impl.RunnableC15453c;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* loaded from: classes5.dex */
public class WaitForActivationDelayBarrier implements ActivationBarrier {

    /* renamed from: a */
    private long f45761a;

    /* renamed from: b */
    private final SystemTimeProvider f45762b;

    public static class ActivationBarrierHelper {

        /* renamed from: a */
        private boolean f45763a = false;

        /* renamed from: b */
        private final C15456a f45764b;

        /* renamed from: c */
        private final WaitForActivationDelayBarrier f45765c;

        public ActivationBarrierHelper(@NonNull Runnable runnable, @NonNull WaitForActivationDelayBarrier waitForActivationDelayBarrier) {
            this.f45764b = new C15456a(this, runnable);
            this.f45765c = waitForActivationDelayBarrier;
        }

        public void subscribeIfNeeded(long j11, @NonNull ICommonExecutor iCommonExecutor) {
            if (this.f45763a) {
                iCommonExecutor.execute(new RunnableC15457b(this));
            } else {
                this.f45765c.subscribe(j11, iCommonExecutor, this.f45764b);
            }
        }
    }

    public WaitForActivationDelayBarrier() {
        this(new SystemTimeProvider());
    }

    public void activate() {
        this.f45761a = this.f45762b.currentTimeMillis();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrier
    public void subscribe(long j11, @NonNull ICommonExecutor iCommonExecutor, @NonNull ActivationBarrierCallback activationBarrierCallback) {
        iCommonExecutor.executeDelayed(new RunnableC15453c(activationBarrierCallback), Math.max(j11 - (this.f45762b.currentTimeMillis() - this.f45761a), 0L));
    }

    public WaitForActivationDelayBarrier(SystemTimeProvider systemTimeProvider) {
        this.f45762b = systemTimeProvider;
    }
}
