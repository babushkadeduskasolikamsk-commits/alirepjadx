package androidx.room.util;

import androidx.room.C2663d;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.util.g */
/* loaded from: classes3.dex */
public abstract class AbstractC2749g {
    /* renamed from: a */
    public static final boolean m13033a(RoomDatabase.C2631d c2631d, int i11, int i12) {
        Intrinsics.checkNotNullParameter(c2631d, "<this>");
        Map mapM12668e = c2631d.m12668e();
        if (!mapM12668e.containsKey(Integer.valueOf(i11))) {
            return false;
        }
        Map mapEmptyMap = (Map) mapM12668e.get(Integer.valueOf(i11));
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return mapEmptyMap.containsKey(Integer.valueOf(i12));
    }

    /* renamed from: b */
    public static final List m13034b(RoomDatabase.C2631d c2631d, int i11, int i12) {
        Intrinsics.checkNotNullParameter(c2631d, "<this>");
        if (i11 == i12) {
            return CollectionsKt.emptyList();
        }
        return m13035c(c2631d, new ArrayList(), i12 > i11, i11, i12);
    }

    /* renamed from: c */
    public static final List m13035c(RoomDatabase.C2631d c2631d, List list, boolean z11, int i11, int i12) {
        int iIntValue;
        boolean z12;
        while (true) {
            if (z11) {
                if (i11 >= i12) {
                    return list;
                }
            } else if (i11 <= i12) {
                return list;
            }
            Pair pairM12669f = z11 ? c2631d.m12669f(i11) : c2631d.m12670g(i11);
            if (pairM12669f == null) {
                return null;
            }
            Map map = (Map) pairM12669f.component1();
            Iterator it = ((Iterable) pairM12669f.component2()).iterator();
            while (it.hasNext()) {
                iIntValue = ((Number) it.next()).intValue();
                if (!z11) {
                    if (i12 <= iIntValue && iIntValue < i11) {
                        Object obj = map.get(Integer.valueOf(iIntValue));
                        Intrinsics.checkNotNull(obj);
                        list.add(obj);
                        z12 = true;
                        break;
                    }
                } else if (i11 + 1 <= iIntValue && iIntValue <= i12) {
                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                    Intrinsics.checkNotNull(obj2);
                    list.add(obj2);
                    z12 = true;
                    break;
                }
            }
            iIntValue = i11;
            z12 = false;
            if (!z12) {
                return null;
            }
            i11 = iIntValue;
        }
    }

    /* renamed from: d */
    public static final boolean m13036d(C2663d c2663d, int i11, int i12) {
        Intrinsics.checkNotNullParameter(c2663d, "<this>");
        if (i11 > i12 && c2663d.f9761l) {
            return false;
        }
        Set setM12830c = c2663d.m12830c();
        return c2663d.f9760k && (setM12830c == null || !setM12830c.contains(Integer.valueOf(i11)));
    }
}
