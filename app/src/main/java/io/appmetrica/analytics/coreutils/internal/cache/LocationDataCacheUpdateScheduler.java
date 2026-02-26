package io.appmetrica.analytics.coreutils.internal.cache;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler;
import io.appmetrica.analytics.coreapi.internal.cache.UpdateConditionsChecker;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public class LocationDataCacheUpdateScheduler implements CacheUpdateScheduler {

    /* renamed from: a */
    private final ICommonExecutor f45727a;

    /* renamed from: b */
    private final ILastKnownUpdater f45728b;

    /* renamed from: c */
    private final UpdateConditionsChecker f45729c;

    /* renamed from: d */
    private final RunnableC15454a f45730d = new RunnableC15454a(this);

    /* renamed from: e */
    private final RunnableC15455b f45731e = new RunnableC15455b(this);

    public LocationDataCacheUpdateScheduler(@NonNull ICommonExecutor iCommonExecutor, @NonNull ILastKnownUpdater iLastKnownUpdater, @NonNull UpdateConditionsChecker updateConditionsChecker, @NonNull String str) {
        this.f45727a = iCommonExecutor;
        this.f45728b = iLastKnownUpdater;
        this.f45729c = updateConditionsChecker;
        String.format("[LocationDataCacheUpdateScheduler-%s]", str);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler
    public void onStateUpdated() {
        this.f45727a.remove(this.f45730d);
        this.f45727a.executeDelayed(this.f45730d, 90L, TimeUnit.SECONDS);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler
    public void scheduleUpdateIfNeededNow() {
        this.f45727a.execute(this.f45731e);
    }

    public void startUpdates() {
        onStateUpdated();
    }

    public void stopUpdates() {
        this.f45727a.remove(this.f45730d);
        this.f45727a.remove(this.f45731e);
    }
}
