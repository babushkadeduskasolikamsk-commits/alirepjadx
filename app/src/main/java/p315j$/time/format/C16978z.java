package p315j$.time.format;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.format.z */
/* loaded from: classes2.dex */
public final class C16978z {

    /* renamed from: a */
    public final Map f49591a;

    /* renamed from: b */
    public final Map f49592b;

    public C16978z(Map map) {
        this.f49591a = map;
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            HashMap map3 = new HashMap();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                String str = (String) entry2.getValue();
                String str2 = (String) entry2.getValue();
                Long l11 = (Long) entry2.getKey();
                ConcurrentHashMap concurrentHashMap = C16947A.f49486a;
                map3.put(str, new AbstractMap.SimpleImmutableEntry(str2, l11));
            }
            ArrayList arrayList2 = new ArrayList(map3.values());
            Collections.sort(arrayList2, C16947A.f49487b);
            map2.put((EnumC16951E) entry.getKey(), arrayList2);
            arrayList.addAll(arrayList2);
            map2.put(null, arrayList);
        }
        Collections.sort(arrayList, C16947A.f49487b);
        this.f49592b = map2;
    }

    /* renamed from: a */
    public final String m56201a(long j11, EnumC16951E enumC16951E) {
        Map map = (Map) this.f49591a.get(enumC16951E);
        if (map != null) {
            return (String) map.get(Long.valueOf(j11));
        }
        return null;
    }
}
