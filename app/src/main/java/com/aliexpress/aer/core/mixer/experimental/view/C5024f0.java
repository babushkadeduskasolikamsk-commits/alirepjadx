package com.aliexpress.aer.core.mixer.experimental.view;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.f0 */
/* loaded from: classes4.dex */
public final class C5024f0 {

    /* renamed from: a */
    public static final C5024f0 f17742a;

    /* renamed from: b */
    public static final Map f17743b;

    static {
        C5024f0 c5024f0 = new C5024f0();
        f17742a = c5024f0;
        f17743b = new LinkedHashMap();
        c5024f0.m20845b(c5024f0.m20847d("order-list-v3", "order-list-v2"));
    }

    /* renamed from: a */
    public final List m20844a(List list) {
        List<Pair> list2 = list;
        for (Pair pair : list2) {
            f17743b.put(pair.getFirst(), pair.getSecond());
        }
        return list2;
    }

    /* renamed from: b */
    public final List m20845b(Pair... pairArr) {
        return m20844a(CollectionsKt.listOf(Arrays.copyOf(pairArr, pairArr.length)));
    }

    /* renamed from: c */
    public final boolean m20846c(String str, String str2) {
        List list = (List) f17743b.get(str);
        if (list != null) {
            return CollectionsKt.contains(list, str2);
        }
        return false;
    }

    /* renamed from: d */
    public final Pair m20847d(String str, String... strArr) {
        return TuplesKt.m57998to(str, ArraysKt.asList(strArr));
    }
}
