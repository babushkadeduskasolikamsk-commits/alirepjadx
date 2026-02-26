package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.tb */
/* loaded from: classes6.dex */
public final class C16604tb {
    /* renamed from: a */
    public static List m55427a(Configuration configuration) {
        return AndroidUtils.isApiAchieved(24) ? AbstractC16629ub.m55477a(configuration) : CollectionsKt.listOf(AbstractC16157be.m54640a(configuration.locale));
    }
}
