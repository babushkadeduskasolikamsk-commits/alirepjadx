package io.appmetrica.analytics.impl;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.z5 */
/* loaded from: classes6.dex */
public interface InterfaceC16748z5 {

    /* renamed from: a */
    public static final List f48921a = CollectionUtils.createSortedListWithoutRepetitions(ExperimentGroupDO.COLUMN_KEY, "value", "type");
}
