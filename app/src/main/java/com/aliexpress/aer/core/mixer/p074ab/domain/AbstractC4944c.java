package com.aliexpress.aer.core.mixer.p074ab.domain;

import com.aliexpress.aer.core.mixer.p074ab.storage.dto.MixerAB;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.ab.domain.c */
/* loaded from: classes4.dex */
public abstract class AbstractC4944c {
    /* renamed from: b */
    public static final Map m20475b(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return MapsKt.mutableMapOf(TuplesKt.m57998to("AerABTest", m20476c(list)));
    }

    /* renamed from: c */
    public static final String m20476c(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MixerAB) obj).getBucketId().length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ".", null, null, 0, null, new Function1() { // from class: com.aliexpress.aer.core.mixer.ab.domain.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return AbstractC4944c.m20477d((MixerAB) obj2);
            }
        }, 30, null);
    }

    /* renamed from: d */
    public static final CharSequence m20477d(MixerAB abTest) {
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        return "aerabtest[" + abTest.getBucketId() + "][" + abTest.getBucketValue() + "]";
    }
}
