package androidx.camera.core.impl;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.camera.core.impl.s2 */
/* loaded from: classes3.dex */
public class C1082s2 {

    /* renamed from: b */
    public static final C1082s2 f3821b = new C1082s2(new ArrayMap());

    /* renamed from: a */
    public final Map f3822a;

    public C1082s2(Map map) {
        this.f3822a = map;
    }

    /* renamed from: a */
    public static C1082s2 m4266a(Pair pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new C1082s2(arrayMap);
    }

    /* renamed from: b */
    public static C1082s2 m4267b() {
        return f3821b;
    }

    /* renamed from: c */
    public static C1082s2 m4268c(C1082s2 c1082s2) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : c1082s2.m4270e()) {
            arrayMap.put(str, c1082s2.m4269d(str));
        }
        return new C1082s2(arrayMap);
    }

    /* renamed from: d */
    public Object m4269d(String str) {
        return this.f3822a.get(str);
    }

    /* renamed from: e */
    public Set m4270e() {
        return this.f3822a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
