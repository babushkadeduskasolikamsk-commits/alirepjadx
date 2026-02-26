package ru.aliexpress.mobile.performance;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mobile.performance.r */
/* loaded from: classes3.dex */
public abstract class AbstractC21010r {
    /* renamed from: a */
    public static final Map m67326a(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C21009q c21009q = (C21009q) it.next();
            map.put(c21009q.m67322a(), c21009q.m67323b());
        }
        return map;
    }
}
