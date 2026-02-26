package io.appmetrica.analytics.coreutils.internal.services;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionConditionService;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionDelayedTask;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* loaded from: classes5.dex */
public class FirstExecutionConditionServiceImpl implements FirstExecutionConditionService {

    /* renamed from: a */
    private final ArrayList f45744a = new ArrayList();

    /* renamed from: b */
    private UtilityServiceConfiguration f45745b;

    /* renamed from: c */
    final UtilityServiceProvider f45746c;

    public static class FirstExecutionConditionChecker {

        /* renamed from: a */
        private boolean f45747a = false;

        /* renamed from: b */
        private long f45748b;

        /* renamed from: c */
        private long f45749c;

        /* renamed from: d */
        private long f45750d;

        /* renamed from: e */
        private final FirstExecutionDelayChecker f45751e;
        public final String tag;

        public FirstExecutionConditionChecker(@Nullable UtilityServiceConfiguration utilityServiceConfiguration, @NonNull FirstExecutionDelayChecker firstExecutionDelayChecker, @NonNull String str) {
            this.f45751e = firstExecutionDelayChecker;
            this.f45749c = utilityServiceConfiguration == null ? 0L : utilityServiceConfiguration.getInitialConfigTime();
            this.f45748b = utilityServiceConfiguration != null ? utilityServiceConfiguration.getLastUpdateConfigTime() : 0L;
            this.f45750d = LongCompanionObject.MAX_VALUE;
            this.tag = str;
        }

        /* renamed from: a */
        public final void m53595a(long j11) {
            this.f45750d = TimeUnit.SECONDS.toMillis(j11);
        }

        /* renamed from: b */
        public final boolean m53597b() {
            if (this.f45747a) {
                return true;
            }
            return this.f45751e.delaySinceFirstStartupWasPassed(this.f45749c, this.f45748b, this.f45750d);
        }

        /* renamed from: a */
        public final void m53594a() {
            this.f45747a = true;
        }

        /* renamed from: a */
        public final void m53596a(UtilityServiceConfiguration utilityServiceConfiguration) {
            this.f45749c = utilityServiceConfiguration.getInitialConfigTime();
            this.f45748b = utilityServiceConfiguration.getLastUpdateConfigTime();
        }
    }

    public static class FirstExecutionDelayChecker {
        public boolean delaySinceFirstStartupWasPassed(long j11, long j12, long j13) {
            return j12 - j11 >= j13;
        }
    }

    public static class FirstExecutionHandler implements FirstExecutionDelayedTask {

        /* renamed from: a */
        private final FirstExecutionConditionChecker f45752a;

        /* renamed from: b */
        private final WaitForActivationDelayBarrier.ActivationBarrierHelper f45753b;

        /* renamed from: c */
        private final ICommonExecutor f45754c;

        public /* synthetic */ FirstExecutionHandler(ICommonExecutor iCommonExecutor, WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, FirstExecutionConditionChecker firstExecutionConditionChecker, int i11) {
            this(iCommonExecutor, activationBarrierHelper, firstExecutionConditionChecker);
        }

        public boolean canExecute() {
            boolean zM53597b = this.f45752a.m53597b();
            if (zM53597b) {
                this.f45752a.m53594a();
            }
            return zM53597b;
        }

        @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionDelayedTask
        public void setInitialDelaySeconds(long j11) {
            this.f45752a.m53595a(j11);
        }

        @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionDelayedTask
        public boolean tryExecute(long j11) {
            if (!this.f45752a.m53597b()) {
                return false;
            }
            this.f45753b.subscribeIfNeeded(TimeUnit.SECONDS.toMillis(j11), this.f45754c);
            this.f45752a.m53594a();
            return true;
        }

        public void updateConfig(@NonNull UtilityServiceConfiguration utilityServiceConfiguration) {
            this.f45752a.m53596a(utilityServiceConfiguration);
        }

        private FirstExecutionHandler(ICommonExecutor iCommonExecutor, WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, FirstExecutionConditionChecker firstExecutionConditionChecker) {
            this.f45753b = activationBarrierHelper;
            this.f45752a = firstExecutionConditionChecker;
            this.f45754c = iCommonExecutor;
        }
    }

    public FirstExecutionConditionServiceImpl(@NonNull UtilityServiceProvider utilityServiceProvider) {
        this.f45746c = utilityServiceProvider;
    }

    /* renamed from: a */
    public final synchronized FirstExecutionHandler m53593a(ICommonExecutor iCommonExecutor, WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, FirstExecutionConditionChecker firstExecutionConditionChecker) {
        FirstExecutionHandler firstExecutionHandler;
        firstExecutionHandler = new FirstExecutionHandler(iCommonExecutor, activationBarrierHelper, firstExecutionConditionChecker, 0);
        this.f45744a.add(firstExecutionHandler);
        return firstExecutionHandler;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionConditionService
    @NonNull
    public synchronized FirstExecutionDelayedTask createDelayedTask(@NonNull String str, @NonNull ICommonExecutor iCommonExecutor, @NonNull Runnable runnable) {
        return m53593a(iCommonExecutor, new WaitForActivationDelayBarrier.ActivationBarrierHelper(runnable, this.f45746c.getActivationBarrier()), new FirstExecutionConditionChecker(this.f45745b, new FirstExecutionDelayChecker(), str));
    }

    public void updateConfig(@NonNull UtilityServiceConfiguration utilityServiceConfiguration) {
        ArrayList arrayList;
        synchronized (this) {
            this.f45745b = utilityServiceConfiguration;
            arrayList = new ArrayList(this.f45744a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((FirstExecutionHandler) it.next()).updateConfig(utilityServiceConfiguration);
        }
    }
}
