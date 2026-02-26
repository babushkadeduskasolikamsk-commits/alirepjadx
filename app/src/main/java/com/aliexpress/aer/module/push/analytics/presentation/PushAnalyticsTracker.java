package com.aliexpress.aer.module.push.analytics.presentation;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl;
import com.aliexpress.aer.module.push.analytics.presentation.model.pojo.MobilePushTrack;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import p523ql.AbstractC20492a;

/* loaded from: classes4.dex */
public final class PushAnalyticsTracker {

    /* renamed from: a */
    public static final PushAnalyticsTracker f22192a = new PushAnalyticsTracker();

    /* renamed from: b */
    public static final PushAnalyticsRepositoryImpl f22193b = new PushAnalyticsRepositoryImpl(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);

    /* renamed from: b */
    public static final void m26894b(String eventName, Map backendConfig) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(backendConfig, "backendConfig");
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new PushAnalyticsTracker$trackEvent$1(new MobilePushTrack(eventName, AbstractC20492a.m65495a(), TrackUtil.advertId, AbstractC20492a.m65496b(), backendConfig), null), 3, null);
    }
}
