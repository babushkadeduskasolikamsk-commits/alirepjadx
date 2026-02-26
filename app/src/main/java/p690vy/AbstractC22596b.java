package p690vy;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;

/* renamed from: vy.b */
/* loaded from: classes.dex */
public abstract class AbstractC22596b {
    /* renamed from: a */
    public static final Object m71996a(List getOrNull, List path) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        Intrinsics.checkNotNullParameter(path, "path");
        return m71999d(getOrNull, path);
    }

    /* renamed from: b */
    public static final Object m71997b(Map getOrNull, List path) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        Intrinsics.checkNotNullParameter(path, "path");
        return m71999d(getOrNull, path);
    }

    /* renamed from: c */
    public static final Object m71998c(Object obj, Object obj2) {
        if (obj instanceof Map) {
            return ((Map) obj).get(AbstractC18807q.m60513h(obj2));
        }
        if (obj instanceof List) {
            Long lM60512g = AbstractC18807q.m60512g(obj2);
            Integer numValueOf = lM60512g != null ? Integer.valueOf((int) lM60512g.longValue()) : null;
            List list = (List) obj;
            if (numValueOf != null) {
                return CollectionsKt.getOrNull(list, numValueOf.intValue());
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final Object m71999d(Object obj, List list) {
        for (Object obj2 : list) {
            if (obj2 == null) {
                return null;
            }
            obj = m71998c(obj, obj2);
        }
        return obj;
    }
}
