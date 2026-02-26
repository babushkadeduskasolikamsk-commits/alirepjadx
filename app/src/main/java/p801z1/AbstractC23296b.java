package p801z1;

import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.core.util.AbstractC1614i;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p315j$.util.Objects;

/* renamed from: z1.b */
/* loaded from: classes3.dex */
public abstract class AbstractC23296b {

    /* renamed from: a */
    public static final Map f69338a;

    /* renamed from: b */
    public static final Map f69339b;

    /* renamed from: c */
    public static final Map f69340c;

    /* renamed from: d */
    public static final Map f69341d;

    /* renamed from: e */
    public static final Map f69342e;

    static {
        HashMap map = new HashMap();
        f69338a = map;
        HashMap map2 = new HashMap();
        f69339b = map2;
        HashMap map3 = new HashMap();
        f69340c = map3;
        HashMap map4 = new HashMap();
        f69341d = map4;
        HashMap map5 = new HashMap();
        f69342e = map5;
        map.put(8, new HashSet(Collections.singletonList(8)));
        map.put(10, new HashSet(Collections.singletonList(10)));
        map.put(0, new HashSet(Arrays.asList(8, 10)));
        map2.put(0, new HashSet(Arrays.asList(0, 1, 2, 3, 4)));
        map2.put(1, new HashSet(Collections.singletonList(0)));
        map2.put(2, new HashSet(Arrays.asList(1, 2, 3, 4)));
        map2.put(3, new HashSet(Collections.singletonList(1)));
        map2.put(4, new HashSet(Collections.singletonList(2)));
        map2.put(5, new HashSet(Collections.singletonList(3)));
        map2.put(6, new HashSet(Collections.singletonList(4)));
        map3.put(8, 8);
        map3.put(10, 10);
        map4.put(0, 1);
        map4.put(1, 3);
        map4.put(2, 4);
        map4.put(3, 5);
        map4.put(4, 6);
        HashMap map6 = new HashMap();
        DynamicRange dynamicRange = DynamicRange.f3305d;
        map6.put(dynamicRange, 1);
        DynamicRange dynamicRange2 = DynamicRange.f3307f;
        map6.put(dynamicRange2, 2);
        DynamicRange dynamicRange3 = DynamicRange.f3308g;
        map6.put(dynamicRange3, 4096);
        DynamicRange dynamicRange4 = DynamicRange.f3309h;
        map6.put(dynamicRange4, 8192);
        HashMap map7 = new HashMap();
        map7.put(dynamicRange, 1);
        map7.put(dynamicRange2, 2);
        map7.put(dynamicRange3, 4096);
        map7.put(dynamicRange4, 8192);
        HashMap map8 = new HashMap();
        map8.put(dynamicRange, 1);
        map8.put(dynamicRange2, 4);
        map8.put(dynamicRange3, 4096);
        map8.put(dynamicRange4, 16384);
        HashMap map9 = new HashMap();
        map9.put(DynamicRange.f3310i, 256);
        map9.put(DynamicRange.f3311j, 512);
        map5.put("video/hevc", map6);
        map5.put("video/av01", map7);
        map5.put("video/x-vnd.on2.vp9", map8);
        map5.put("video/dolby-vision", map9);
    }

    /* renamed from: a */
    public static int m73684a(String str, DynamicRange dynamicRange) {
        Integer num;
        Map map = (Map) f69342e.get(str);
        if (map == null || (num = (Integer) map.get(dynamicRange)) == null) {
            return -1;
        }
        return num.intValue();
    }

    /* renamed from: b */
    public static Set m73685b(DynamicRange dynamicRange) {
        Set set = (Set) f69338a.get(Integer.valueOf(dynamicRange.m3520a()));
        return set == null ? Collections.EMPTY_SET : set;
    }

    /* renamed from: c */
    public static Set m73686c(DynamicRange dynamicRange) {
        Set set = (Set) f69339b.get(Integer.valueOf(dynamicRange.m3521b()));
        return set == null ? Collections.EMPTY_SET : set;
    }

    /* renamed from: d */
    public static boolean m73687d(int i11, DynamicRange dynamicRange) {
        Set set = (Set) f69338a.get(Integer.valueOf(dynamicRange.m3520a()));
        return set != null && set.contains(Integer.valueOf(i11));
    }

    /* renamed from: e */
    public static boolean m73688e(int i11, DynamicRange dynamicRange) {
        Set set = (Set) f69339b.get(Integer.valueOf(dynamicRange.m3521b()));
        return set != null && set.contains(Integer.valueOf(i11));
    }

    /* renamed from: f */
    public static boolean m73689f(EncoderProfilesProxy.VideoProfileProxy videoProfileProxy, DynamicRange dynamicRange) {
        return m73687d(videoProfileProxy.mo3933b(), dynamicRange) && m73688e(videoProfileProxy.mo3938g(), dynamicRange);
    }

    /* renamed from: g */
    public static int m73690g(int i11) {
        Map map = f69340c;
        AbstractC1614i.m7162a(map.containsKey(Integer.valueOf(i11)));
        Integer num = (Integer) map.get(Integer.valueOf(i11));
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* renamed from: h */
    public static int m73691h(int i11) {
        Map map = f69341d;
        AbstractC1614i.m7162a(map.containsKey(Integer.valueOf(i11)));
        Integer num = (Integer) map.get(Integer.valueOf(i11));
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
