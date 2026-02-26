package w90;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;

/* renamed from: w90.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22714a {
    /* renamed from: a */
    public static Function2 m72324a(Function2 parsePalette) {
        Intrinsics.checkNotNullParameter(parsePalette, "parsePalette");
        return parsePalette;
    }

    /* renamed from: b */
    public static final List m72325b(Function2 function2, Object obj) {
        Object objM72326c;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Map map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map != null && (objM72326c = m72326c(function2, map)) != null) {
                arrayList.add(objM72326c);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final Object m72326c(Function2 function2, Map map) {
        Long lM60512g = AbstractC18807q.m60512g(CollectionsKt.firstOrNull(map.keySet()));
        if (lM60512g == null) {
            return null;
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull(map.values());
        Map map2 = objFirstOrNull instanceof Map ? (Map) objFirstOrNull : null;
        if (map2 == null) {
            return null;
        }
        return function2.invoke(lM60512g, map2);
    }
}
