package io.appmetrica.analytics.coreutils.internal.cache;

/* renamed from: io.appmetrica.analytics.coreutils.internal.cache.a */
/* loaded from: classes5.dex */
public final class RunnableC15454a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ LocationDataCacheUpdateScheduler f45732a;

    public RunnableC15454a(LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler) {
        this.f45732a = locationDataCacheUpdateScheduler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f45732a.f45728b.updateLastKnown();
    }
}
