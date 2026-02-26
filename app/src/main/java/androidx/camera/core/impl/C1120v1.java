package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Map;

/* renamed from: androidx.camera.core.impl.v1 */
/* loaded from: classes3.dex */
public class C1120v1 extends C1082s2 {
    public C1120v1(Map map) {
        super(map);
    }

    /* renamed from: g */
    public static C1120v1 m4427g() {
        return new C1120v1(new ArrayMap());
    }

    /* renamed from: h */
    public static C1120v1 m4428h(C1082s2 c1082s2) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : c1082s2.m4270e()) {
            arrayMap.put(str, c1082s2.m4269d(str));
        }
        return new C1120v1(arrayMap);
    }

    /* renamed from: f */
    public void m4429f(C1082s2 c1082s2) {
        Map map;
        Map map2 = this.f3822a;
        if (map2 == null || (map = c1082s2.f3822a) == null) {
            return;
        }
        map2.putAll(map);
    }

    /* renamed from: i */
    public void m4430i(String str, Object obj) {
        this.f3822a.put(str, obj);
    }
}
