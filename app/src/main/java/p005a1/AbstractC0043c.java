package p005a1;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.DynamicRange;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: a1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC0043c {

    /* renamed from: a */
    public static final Map f66a;

    /* renamed from: b */
    public static final Map f67b;

    static {
        HashMap map = new HashMap();
        f66a = map;
        HashMap map2 = new HashMap();
        f67b = map2;
        DynamicRange dynamicRange = DynamicRange.f3305d;
        map.put(1L, dynamicRange);
        map2.put(dynamicRange, Collections.singletonList(1L));
        map.put(2L, DynamicRange.f3307f);
        map2.put((DynamicRange) map.get(2L), Collections.singletonList(2L));
        DynamicRange dynamicRange2 = DynamicRange.f3308g;
        map.put(4L, dynamicRange2);
        map2.put(dynamicRange2, Collections.singletonList(4L));
        DynamicRange dynamicRange3 = DynamicRange.f3309h;
        map.put(8L, dynamicRange3);
        map2.put(dynamicRange3, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            f66a.put((Long) it.next(), DynamicRange.f3310i);
        }
        f67b.put(DynamicRange.f3310i, listAsList);
        List listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f66a.put((Long) it2.next(), DynamicRange.f3311j);
        }
        f67b.put(DynamicRange.f3311j, listAsList2);
    }

    /* renamed from: a */
    public static Long m90a(DynamicRange dynamicRange, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) f67b.get(dynamicRange);
        if (list == null) {
            return null;
        }
        Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l11 : list) {
            if (supportedProfiles.contains(l11)) {
                return l11;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static DynamicRange m91b(long j11) {
        return (DynamicRange) f66a.get(Long.valueOf(j11));
    }
}
