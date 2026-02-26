package com.aliexpress.aer.core.analytics;

import android.app.Activity;
import android.os.Bundle;
import com.aliexpress.framework.inject.traffic.TrafficService;
import kotlin.jvm.internal.Intrinsics;
import p548r9.AbstractC20694c;
import pd0.AbstractC20154c;

/* renamed from: com.aliexpress.aer.core.analytics.c0 */
/* loaded from: classes.dex */
public final class C4771c0 extends AbstractC20154c {
    /* renamed from: a */
    public final void m19925a() {
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        if (trafficService != null) {
            trafficService.trackActiveEvent();
        }
    }

    /* renamed from: b */
    public final void m19926b() {
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        if (trafficService != null) {
            trafficService.trackEvent("open");
        }
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m19926b();
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m19925a();
    }
}
