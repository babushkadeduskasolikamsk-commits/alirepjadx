package io.appmetrica.analytics.coreutils.internal.cache;

/* renamed from: io.appmetrica.analytics.coreutils.internal.cache.b */
/* loaded from: classes5.dex */
public final class RunnableC15455b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ LocationDataCacheUpdateScheduler f45733a;

    public RunnableC15455b(LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler) {
        this.f45733a = locationDataCacheUpdateScheduler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f45733a.f45729c.shouldUpdate()) {
            this.f45733a.f45730d.f45732a.f45728b.updateLastKnown();
        }
    }
}
