package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.CacheArguments;

/* renamed from: io.appmetrica.analytics.location.impl.j */
/* loaded from: classes6.dex */
public final class RunnableC16780j implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C16779i f48966a;

    /* renamed from: b */
    public final /* synthetic */ C16781k f48967b;

    public RunnableC16780j(C16781k c16781k, C16779i c16779i) {
        this.f48967b = c16781k;
        this.f48966a = c16779i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16786p c16786p = this.f48967b.f48970c;
        C16779i c16779i = this.f48966a;
        c16786p.f48986a = c16779i;
        CacheArguments cacheArguments = c16779i.f48965b;
        c16786p.f48987b.updateCacheControl(cacheArguments.getRefreshPeriod(), cacheArguments.getOutdatedTimeInterval());
    }
}
