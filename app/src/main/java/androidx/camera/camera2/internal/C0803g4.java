package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.C0751m0;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.workaround.TargetAspectRatio;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.AbstractC1006a;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.AbstractC1078r2;
import androidx.camera.core.impl.C1074q2;
import androidx.camera.core.impl.CameraMode;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.utils.AbstractC1094a;
import androidx.camera.core.impl.utils.C1097d;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p047c1.C3506f;
import p047c1.C3521u;
import p405m1.AbstractC19013c;

/* renamed from: androidx.camera.camera2.internal.g4 */
/* loaded from: classes3.dex */
public final class C0803g4 {

    /* renamed from: i */
    public final String f2904i;

    /* renamed from: j */
    public final InterfaceC0791f f2905j;

    /* renamed from: k */
    public final C0776z f2906k;

    /* renamed from: l */
    public final C3506f f2907l;

    /* renamed from: m */
    public final int f2908m;

    /* renamed from: n */
    public boolean f2909n;

    /* renamed from: o */
    public boolean f2910o;

    /* renamed from: p */
    public boolean f2911p;

    /* renamed from: q */
    public boolean f2912q;

    /* renamed from: r */
    public boolean f2913r;

    /* renamed from: s */
    public boolean f2914s;

    /* renamed from: t */
    public AbstractC1078r2 f2915t;

    /* renamed from: v */
    public final C0795f3 f2917v;

    /* renamed from: y */
    public final C0802g3 f2920y;

    /* renamed from: a */
    public final List f2896a = new ArrayList();

    /* renamed from: b */
    public final List f2897b = new ArrayList();

    /* renamed from: c */
    public final List f2898c = new ArrayList();

    /* renamed from: d */
    public final List f2899d = new ArrayList();

    /* renamed from: e */
    public final Map f2900e = new HashMap();

    /* renamed from: f */
    public final List f2901f = new ArrayList();

    /* renamed from: g */
    public final List f2902g = new ArrayList();

    /* renamed from: h */
    public final List f2903h = new ArrayList();

    /* renamed from: u */
    public List f2916u = new ArrayList();

    /* renamed from: w */
    public final TargetAspectRatio f2918w = new TargetAspectRatio();

    /* renamed from: x */
    public final C3521u f2919x = new C3521u();

    /* renamed from: androidx.camera.camera2.internal.g4$a */
    public static class a {
        /* renamed from: a */
        public static Size[] m3129a(StreamConfigurationMap streamConfigurationMap, int i11) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i11);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.g4$b */
    public static abstract class b {
        /* renamed from: e */
        public static b m3130e(int i11, int i12, boolean z11, boolean z12) {
            return new C0784e(i11, i12, z11, z12);
        }

        /* renamed from: a */
        public abstract int mo3036a();

        /* renamed from: b */
        public abstract int mo3037b();

        /* renamed from: c */
        public abstract boolean mo3038c();

        /* renamed from: d */
        public abstract boolean mo3039d();
    }

    public C0803g4(Context context, String str, C0751m0 c0751m0, InterfaceC0791f interfaceC0791f) throws CameraUnavailableException, NumberFormatException {
        this.f2909n = false;
        this.f2910o = false;
        this.f2911p = false;
        this.f2912q = false;
        this.f2913r = false;
        this.f2914s = false;
        String str2 = (String) AbstractC1614i.m7168g(str);
        this.f2904i = str2;
        this.f2905j = (InterfaceC0791f) AbstractC1614i.m7168g(interfaceC0791f);
        this.f2907l = new C3506f();
        this.f2917v = C0795f3.m3066c(context);
        try {
            C0776z c0776zM2824c = c0751m0.m2824c(str2);
            this.f2906k = c0776zM2824c;
            Integer num = (Integer) c0776zM2824c.m3007a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f2908m = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) c0776zM2824c.m3007a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i11 : iArr) {
                    if (i11 == 3) {
                        this.f2909n = true;
                    } else if (i11 == 6) {
                        this.f2910o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i11 == 16) {
                        this.f2913r = true;
                    }
                }
            }
            C0802g3 c0802g3 = new C0802g3(this.f2906k);
            this.f2920y = c0802g3;
            m3117k();
            if (this.f2913r) {
                m3120n();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f2911p = zHasSystemFeature;
            if (zHasSystemFeature) {
                m3114h();
            }
            if (c0802g3.m3082d()) {
                m3113g();
            }
            if (m3101J()) {
                m3119m();
            }
            boolean zM3052h = AbstractC0789e4.m3052h(this.f2906k);
            this.f2912q = zM3052h;
            if (zM3052h) {
                m3116j();
            }
            boolean zM3433a = AbstractC0922y4.m3433a(this.f2906k);
            this.f2914s = zM3433a;
            if (zM3433a) {
                m3115i();
            }
            m3118l();
            m3109b();
        } catch (CameraAccessExceptionCompat e11) {
            throw AbstractC0857o2.m3227a(e11);
        }
    }

    /* renamed from: H */
    public static List m3087H(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iMo2780y = ((InterfaceC1010a3) it.next()).mo2780y(0);
            if (!arrayList2.contains(Integer.valueOf(iMo2780y))) {
                arrayList2.add(Integer.valueOf(iMo2780y));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                InterfaceC1010a3 interfaceC1010a3 = (InterfaceC1010a3) it3.next();
                if (iIntValue == interfaceC1010a3.mo2780y(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(interfaceC1010a3)));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: I */
    public static boolean m3088I(List list, Map map) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((AbstractC1006a) it.next()).mo4040d() == 4101) {
                return true;
            }
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (((InterfaceC1010a3) it2.next()).mo2770i() == 4101) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static Range m3089d(Range range, Range range2, Range range3) {
        double dM3092v = m3092v(range2.intersect(range));
        double dM3092v2 = m3092v(range3.intersect(range));
        double dM3092v3 = dM3092v2 / m3092v(range3);
        double dM3092v4 = dM3092v / m3092v(range2);
        return (dM3092v2 <= dM3092v ? dM3092v2 != dM3092v ? dM3092v4 >= 0.5d || dM3092v3 <= dM3092v4 : dM3092v3 <= dM3092v4 && (dM3092v3 != dM3092v4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dM3092v3 < 0.5d && dM3092v3 < dM3092v4) ? range2 : range3;
    }

    /* renamed from: q */
    public static int m3090q(C0776z c0776z, int i11, Size size) {
        try {
            return (int) (1.0E9d / ((StreamConfigurationMap) c0776z.m3007a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i11, size));
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: u */
    public static int m3091u(Range range, Range range2) {
        AbstractC1614i.m7171j((range.contains((Range) range2.getUpper()) || range.contains((Range) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    /* renamed from: v */
    public static int m3092v(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    /* renamed from: z */
    public static int m3093z(Map map) {
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            if (((DynamicRange) it.next()).m3520a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    /* renamed from: A */
    public Pair m3094A(int i11, List list, Map map, boolean z11, boolean z12) throws NumberFormatException {
        int i12;
        Map map2;
        Map map3;
        HashMap map4;
        List list2;
        Map map5;
        List list3;
        String str;
        String str2;
        int i13;
        Map map6;
        List list4;
        List list5;
        HashMap map7;
        boolean z13;
        m3103L();
        List<InterfaceC1010a3> arrayList = new ArrayList(map.keySet());
        List listM3087H = m3087H(arrayList);
        Map mapM3083g = this.f2920y.m3083g(list, arrayList, listM3087H);
        b bVarM3111e = m3111e(i11, mapM3083g, z11, m3088I(list, map));
        boolean zM3102K = m3102K(bVarM3111e, list, map);
        String str3 = " New configs: ";
        String str4 = "No supported surface combination is found for camera device - Id : ";
        if (!zM3102K) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f2904i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList);
        }
        Range rangeM3097D = m3097D(list, arrayList, listM3087H);
        Map mapM3112f = m3112f(map, bVarM3111e, rangeM3097D);
        List arrayList2 = new ArrayList();
        Iterator it = listM3087H.iterator();
        while (it.hasNext()) {
            InterfaceC1010a3 interfaceC1010a3 = (InterfaceC1010a3) arrayList.get(((Integer) it.next()).intValue());
            arrayList2.add(m3108a((List) mapM3112f.get(interfaceC1010a3), interfaceC1010a3.mo2770i()));
            mapM3112f = mapM3112f;
        }
        List listM3121o = m3121o(arrayList2);
        HashMap map8 = new HashMap();
        HashMap map9 = new HashMap();
        Map map10 = new HashMap();
        Map map11 = new HashMap();
        boolean zM3048d = AbstractC0789e4.m3048d(list, arrayList);
        int iM3124s = m3124s(list);
        if (!this.f2912q || zM3048d) {
            i12 = iM3124s;
            map2 = map10;
            map3 = map11;
            map4 = map9;
            list2 = null;
        } else {
            Iterator it2 = listM3121o.iterator();
            List listM3125t = null;
            while (true) {
                if (!it2.hasNext()) {
                    Map map12 = map11;
                    i12 = iM3124s;
                    map2 = map10;
                    map3 = map12;
                    z13 = zM3102K;
                    map4 = map9;
                    break;
                }
                z13 = zM3102K;
                map4 = map9;
                Pair pairM3096C = m3096C(i11, list, (List) it2.next(), arrayList, listM3087H, iM3124s, map10, map11);
                Map map13 = map11;
                i12 = iM3124s;
                map2 = map10;
                map3 = map13;
                listM3125t = m3125t(bVarM3111e, (List) pairM3096C.first);
                if (listM3125t != null && !AbstractC0789e4.m3045a(map2, map3, listM3125t)) {
                    listM3125t = null;
                }
                if (listM3125t != null) {
                    if (AbstractC0789e4.m3047c(this.f2906k, listM3125t)) {
                        break;
                    }
                    listM3125t = null;
                }
                map2.clear();
                map3.clear();
                map10 = map2;
                iM3124s = i12;
                map11 = map3;
                map9 = map4;
                zM3102K = z13;
            }
            if (listM3125t == null && !z13) {
                throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f2904i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList);
            }
            list2 = listM3125t;
        }
        Iterator it3 = listM3121o.iterator();
        List list6 = null;
        List list7 = null;
        int i14 = Integer.MAX_VALUE;
        boolean z14 = false;
        boolean z15 = false;
        int i15 = Integer.MAX_VALUE;
        while (true) {
            if (!it3.hasNext()) {
                map5 = map3;
                list3 = list2;
                str = str3;
                str2 = str4;
                i13 = i15;
                map6 = map2;
                list4 = list6;
                break;
            }
            List list8 = (List) it3.next();
            Map map14 = map2;
            int i16 = i12;
            str = str3;
            map5 = map3;
            int i17 = i14;
            list3 = list2;
            str2 = str4;
            map6 = map14;
            Pair pairM3096C2 = m3096C(i11, list, list8, arrayList, listM3087H, i16, null, null);
            List list9 = (List) pairM3096C2.first;
            int iIntValue = ((Integer) pairM3096C2.second).intValue();
            boolean z16 = rangeM3097D == null || i16 <= iIntValue || iIntValue >= ((Integer) rangeM3097D.getLower()).intValue();
            if (!z14 && m3110c(bVarM3111e, list9)) {
                if (i17 == Integer.MAX_VALUE || i17 < iIntValue) {
                    list6 = list8;
                    i17 = iIntValue;
                }
                if (z16) {
                    if (z15) {
                        list4 = list8;
                        i14 = iIntValue;
                        i13 = i15;
                        break;
                    }
                    list6 = list8;
                    i17 = iIntValue;
                    z14 = true;
                }
            }
            if (list3 == null || z15 || m3125t(bVarM3111e, list9) == null) {
                i15 = i15;
            } else {
                int i18 = i15;
                if (i18 != Integer.MAX_VALUE && i18 >= iIntValue) {
                    i15 = i18;
                } else {
                    list7 = list8;
                    i15 = iIntValue;
                }
                if (!z16) {
                    continue;
                } else {
                    if (z14) {
                        i13 = iIntValue;
                        list4 = list6;
                        list5 = list8;
                        i14 = i17;
                        break;
                    }
                    list7 = list8;
                    i15 = iIntValue;
                    z15 = true;
                }
            }
            i12 = i16;
            i14 = i17;
            map2 = map6;
            str4 = str2;
            list2 = list3;
            map3 = map5;
            str3 = str;
        }
        list5 = list7;
        if (list4 == null) {
            throw new IllegalArgumentException(str2 + this.f2904i + " and Hardware level: " + this.f2908m + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + str + arrayList);
        }
        Range rangeM3122p = rangeM3097D != null ? m3122p(rangeM3097D, i14) : null;
        for (InterfaceC1010a3 interfaceC1010a32 : arrayList) {
            AbstractC1070p2.a aVarMo4157f = AbstractC1070p2.m4234a((Size) list4.get(listM3087H.indexOf(Integer.valueOf(arrayList.indexOf(interfaceC1010a32))))).mo4153b((DynamicRange) AbstractC1614i.m7168g((DynamicRange) mapM3083g.get(interfaceC1010a32))).mo4155d(AbstractC0789e4.m3049e(interfaceC1010a32)).mo4157f(z12);
            if (rangeM3122p != null) {
                aVarMo4157f.mo4154c(rangeM3122p);
            }
            map4.put(interfaceC1010a32, aVarMo4157f.mo4152a());
        }
        if (list3 == null || i14 != i13 || list4.size() != list5.size()) {
            map7 = map8;
            break;
        }
        for (int i19 = 0; i19 < list4.size(); i19++) {
            if (!((Size) list4.get(i19)).equals(list5.get(i19))) {
                map7 = map8;
                break;
            }
        }
        map7 = map8;
        if (!AbstractC0789e4.m3055k(this.f2906k, list, map4, map7)) {
            AbstractC0789e4.m3056l(map4, map7, map6, map5, list3);
        }
        return new Pair(map4, map7);
    }

    /* renamed from: B */
    public final List m3095B(b bVar) {
        if (this.f2900e.containsKey(bVar)) {
            return (List) this.f2900e.get(bVar);
        }
        List arrayList = new ArrayList();
        if (bVar.mo3039d()) {
            if (bVar.mo3036a() == 0) {
                arrayList.addAll(this.f2902g);
            }
        } else if (bVar.mo3037b() == 8) {
            int iMo3036a = bVar.mo3036a();
            if (iMo3036a == 1) {
                arrayList = this.f2898c;
            } else if (iMo3036a != 2) {
                arrayList.addAll(bVar.mo3038c() ? this.f2899d : this.f2896a);
            } else {
                arrayList.addAll(this.f2897b);
                arrayList.addAll(this.f2896a);
            }
        } else if (bVar.mo3037b() == 10 && bVar.mo3036a() == 0) {
            arrayList.addAll(this.f2901f);
        }
        this.f2900e.put(bVar, arrayList);
        return arrayList;
    }

    /* renamed from: C */
    public final Pair m3096C(int i11, List list, List list2, List list3, List list4, int i12, Map map, Map map2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1006a abstractC1006a = (AbstractC1006a) it.next();
            arrayList.add(abstractC1006a.mo4043g());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), abstractC1006a);
            }
        }
        for (int i13 = 0; i13 < list2.size(); i13++) {
            Size size = (Size) list2.get(i13);
            InterfaceC1010a3 interfaceC1010a3 = (InterfaceC1010a3) list3.get(((Integer) list4.get(i13)).intValue());
            int iMo2770i = interfaceC1010a3.mo2770i();
            arrayList.add(SurfaceConfig.m4031h(i11, iMo2770i, size, m3099F(iMo2770i)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), interfaceC1010a3);
            }
            i12 = m3098E(i12, interfaceC1010a3.mo2770i(), size);
        }
        return new Pair(arrayList, Integer.valueOf(i12));
    }

    /* renamed from: D */
    public final Range m3097D(List list, List list2, List list3) {
        Iterator it = list.iterator();
        Range rangeM3100G = null;
        while (it.hasNext()) {
            rangeM3100G = m3100G(((AbstractC1006a) it.next()).mo4044h(), rangeM3100G);
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            rangeM3100G = m3100G(((InterfaceC1010a3) list2.get(((Integer) it2.next()).intValue())).mo2779w(null), rangeM3100G);
        }
        return rangeM3100G;
    }

    /* renamed from: E */
    public final int m3098E(int i11, int i12, Size size) {
        return Math.min(i11, m3090q(this.f2906k, i12, size));
    }

    /* renamed from: F */
    public AbstractC1078r2 m3099F(int i11) {
        if (!this.f2916u.contains(Integer.valueOf(i11))) {
            m3106O(this.f2915t.mo4203j(), AbstractC19013c.f55387e, i11);
            m3106O(this.f2915t.mo4202h(), AbstractC19013c.f55389g, i11);
            m3105N(this.f2915t.mo4199d(), i11);
            m3107P(this.f2915t.mo4204l(), i11);
            this.f2916u.add(Integer.valueOf(i11));
        }
        return this.f2915t;
    }

    /* renamed from: G */
    public final Range m3100G(Range range, Range range2) {
        if (range2 == null) {
            return range;
        }
        if (range != null) {
            try {
                return range2.intersect(range);
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    /* renamed from: J */
    public final boolean m3101J() {
        int[] iArrM2994b = this.f2906k.m3008b().m2994b();
        if (iArrM2994b == null) {
            return false;
        }
        for (int i11 : iArrM2994b) {
            if (i11 == 4101) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: K */
    public final boolean m3102K(b bVar, List list, Map map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC1006a) it.next()).mo4043g());
        }
        C1097d c1097d = new C1097d();
        for (InterfaceC1010a3 interfaceC1010a3 : map.keySet()) {
            List list2 = (List) map.get(interfaceC1010a3);
            AbstractC1614i.m7163b((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + interfaceC1010a3 + ".");
            Size size = (Size) Collections.min(list2, c1097d);
            int iMo2770i = interfaceC1010a3.mo2770i();
            arrayList.add(SurfaceConfig.m4031h(bVar.mo3036a(), iMo2770i, size, m3099F(iMo2770i)));
        }
        return m3110c(bVar, arrayList);
    }

    /* renamed from: L */
    public final void m3103L() throws NumberFormatException {
        this.f2917v.m3072g();
        if (this.f2915t == null) {
            m3118l();
        } else {
            this.f2915t = AbstractC1078r2.m4254a(this.f2915t.mo4198b(), this.f2915t.mo4203j(), this.f2917v.m3071f(), this.f2915t.mo4202h(), this.f2915t.mo4201f(), this.f2915t.mo4199d(), this.f2915t.mo4204l());
        }
    }

    /* renamed from: M */
    public SurfaceConfig m3104M(int i11, int i12, Size size) {
        return SurfaceConfig.m4031h(i11, i12, size, m3099F(i12));
    }

    /* renamed from: N */
    public final void m3105N(Map map, int i11) {
        Size sizeM3123r = m3123r(this.f2906k.m3008b().m2996d(), i11, true);
        if (sizeM3123r != null) {
            map.put(Integer.valueOf(i11), sizeM3123r);
        }
    }

    /* renamed from: O */
    public final void m3106O(Map map, Size size, int i11) {
        if (this.f2911p) {
            Size sizeM3123r = m3123r(this.f2906k.m3008b().m2996d(), i11, false);
            Integer numValueOf = Integer.valueOf(i11);
            if (sizeM3123r != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeM3123r), new C1097d());
            }
            map.put(numValueOf, size);
        }
    }

    /* renamed from: P */
    public final void m3107P(Map map, int i11) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f2913r || (streamConfigurationMap = (StreamConfigurationMap) this.f2906k.m3007a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i11), m3123r(streamConfigurationMap, i11, true));
    }

    /* renamed from: a */
    public List m3108a(List list, int i11) {
        Rational rational;
        int iM3003a = this.f2918w.m3003a(this.f2904i, this.f2906k);
        if (iM3003a == 0) {
            rational = AbstractC1094a.f3857a;
        } else if (iM3003a == 1) {
            rational = AbstractC1094a.f3859c;
        } else if (iM3003a != 2) {
            rational = null;
        } else {
            Size sizeM4255c = m3099F(256).m4255c(256);
            rational = new Rational(sizeM4255c.getWidth(), sizeM4255c.getHeight());
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Size size = (Size) it.next();
                if (AbstractC1094a.m4305a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.f2919x.m15500a(SurfaceConfig.m4030e(i11), list);
    }

    /* renamed from: b */
    public final void m3109b() {
    }

    /* renamed from: c */
    public boolean m3110c(b bVar, List list) {
        Iterator it = m3095B(bVar).iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            z11 = ((C1074q2) it.next()).m4240d(list) != null;
            if (z11) {
                break;
            }
        }
        return z11;
    }

    /* renamed from: e */
    public final b m3111e(int i11, Map map, boolean z11, boolean z12) {
        int iM3093z = m3093z(map);
        if (i11 != 0 && z12) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.f2904i, CameraMode.m3897a(i11)));
        }
        if (i11 == 0 || iM3093z != 10) {
            return b.m3130e(i11, iM3093z, z11, z12);
        }
        throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f2904i, CameraMode.m3897a(i11)));
    }

    /* renamed from: f */
    public final Map m3112f(Map map, b bVar, Range range) {
        HashMap map2 = new HashMap();
        for (InterfaceC1010a3 interfaceC1010a3 : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            for (Size size : (List) map.get(interfaceC1010a3)) {
                int iMo2770i = interfaceC1010a3.mo2770i();
                SurfaceConfig.ConfigSize configSizeMo4032c = SurfaceConfig.m4031h(bVar.mo3036a(), iMo2770i, size, m3099F(iMo2770i)).mo4032c();
                int iM3090q = range != null ? m3090q(this.f2906k, iMo2770i, size) : Integer.MAX_VALUE;
                Set hashSet = (Set) map3.get(configSizeMo4032c);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map3.put(configSizeMo4032c, hashSet);
                }
                if (!hashSet.contains(Integer.valueOf(iM3090q))) {
                    arrayList.add(size);
                    hashSet.add(Integer.valueOf(iM3090q));
                }
            }
            map2.put(interfaceC1010a3, arrayList);
        }
        return map2;
    }

    /* renamed from: g */
    public final void m3113g() {
        this.f2901f.addAll(AbstractC0915x3.m3413b());
    }

    /* renamed from: h */
    public final void m3114h() {
        this.f2898c.addAll(AbstractC0915x3.m3415d());
    }

    /* renamed from: i */
    public final void m3115i() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f2899d.addAll(AbstractC0915x3.m3420i());
        }
    }

    /* renamed from: j */
    public final void m3116j() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f2903h.addAll(AbstractC0915x3.m3422k());
        }
    }

    /* renamed from: k */
    public final void m3117k() {
        this.f2896a.addAll(AbstractC0915x3.m3412a(this.f2908m, this.f2909n, this.f2910o));
        this.f2896a.addAll(this.f2907l.m15470a(this.f2904i));
    }

    /* renamed from: l */
    public final void m3118l() throws NumberFormatException {
        this.f2915t = AbstractC1078r2.m4254a(AbstractC19013c.f55385c, new HashMap(), this.f2917v.m3071f(), new HashMap(), m3126w(), new HashMap(), new HashMap());
    }

    /* renamed from: m */
    public final void m3119m() {
        this.f2902g.addAll(AbstractC0915x3.m3423l());
    }

    /* renamed from: n */
    public final void m3120n() {
        this.f2897b.addAll(AbstractC0915x3.m3424m());
    }

    /* renamed from: o */
    public final List m3121o(List list) {
        Iterator it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= ((List) it.next()).size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / ((List) list.get(0)).size();
        int i12 = size;
        for (int i13 = 0; i13 < list.size(); i13++) {
            List list2 = (List) list.get(i13);
            for (int i14 = 0; i14 < size; i14++) {
                ((List) arrayList.get(i14)).add((Size) list2.get((i14 % i12) / size2));
            }
            if (i13 < list.size() - 1) {
                i12 = size2;
                size2 /= ((List) list.get(i13 + 1)).size();
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public final Range m3122p(Range range, int i11) {
        if (range != null) {
            Range rangeM3089d = AbstractC1070p2.f3804a;
            if (!range.equals(rangeM3089d)) {
                Range[] rangeArr = (Range[]) this.f2906k.m3007a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                if (rangeArr == null) {
                    return rangeM3089d;
                }
                Range range2 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i11)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i11)));
                int iM3092v = 0;
                for (Range range3 : rangeArr) {
                    if (i11 >= ((Integer) range3.getLower()).intValue()) {
                        if (rangeM3089d.equals(AbstractC1070p2.f3804a)) {
                            rangeM3089d = range3;
                        }
                        if (range3.equals(range2)) {
                            return range3;
                        }
                        try {
                            int iM3092v2 = m3092v(range3.intersect(range2));
                            if (iM3092v == 0) {
                                iM3092v = iM3092v2;
                            } else {
                                if (iM3092v2 >= iM3092v) {
                                    rangeM3089d = m3089d(range2, rangeM3089d, range3);
                                    iM3092v = m3092v(range2.intersect(rangeM3089d));
                                }
                                range3 = rangeM3089d;
                            }
                        } catch (IllegalArgumentException unused) {
                            if (iM3092v != 0 || (m3091u(range3, range2) >= m3091u(rangeM3089d, range2) && (m3091u(range3, range2) != m3091u(rangeM3089d, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeM3089d.getUpper()).intValue() && m3092v(range3) >= m3092v(rangeM3089d))))) {
                            }
                        }
                        rangeM3089d = range3;
                    }
                }
                return rangeM3089d;
            }
        }
        return AbstractC1070p2.f3804a;
    }

    /* renamed from: r */
    public final Size m3123r(StreamConfigurationMap streamConfigurationMap, int i11, boolean z11) {
        Size[] sizeArrM3129a;
        Size[] outputSizes = i11 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i11);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        C1097d c1097d = new C1097d();
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), c1097d);
        Size size2 = AbstractC19013c.f55383a;
        if (Build.VERSION.SDK_INT >= 23 && z11 && (sizeArrM3129a = a.m3129a(streamConfigurationMap, i11)) != null && sizeArrM3129a.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrM3129a), c1097d);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), c1097d);
    }

    /* renamed from: s */
    public final int m3124s(List list) {
        Iterator it = list.iterator();
        int iM3098E = Integer.MAX_VALUE;
        while (it.hasNext()) {
            AbstractC1006a abstractC1006a = (AbstractC1006a) it.next();
            iM3098E = m3098E(iM3098E, abstractC1006a.mo4040d(), abstractC1006a.mo4042f());
        }
        return iM3098E;
    }

    /* renamed from: t */
    public List m3125t(b bVar, List list) {
        if (!AbstractC0789e4.m3058n(bVar)) {
            return null;
        }
        Iterator it = this.f2903h.iterator();
        while (it.hasNext()) {
            List listM4240d = ((C1074q2) it.next()).m4240d(list);
            if (listM4240d != null) {
                return listM4240d;
            }
        }
        return null;
    }

    /* renamed from: w */
    public final Size m3126w() throws NumberFormatException {
        try {
            int i11 = Integer.parseInt(this.f2904i);
            CamcorderProfile camcorderProfileMo2657a = this.f2905j.mo2658b(i11, 1) ? this.f2905j.mo2657a(i11, 1) : null;
            return camcorderProfileMo2657a != null ? new Size(camcorderProfileMo2657a.videoFrameWidth, camcorderProfileMo2657a.videoFrameHeight) : m3127x(i11);
        } catch (NumberFormatException unused) {
            return m3128y();
        }
    }

    /* renamed from: x */
    public final Size m3127x(int i11) {
        Size size = AbstractC19013c.f55386d;
        CamcorderProfile camcorderProfileMo2657a = this.f2905j.mo2658b(i11, 10) ? this.f2905j.mo2657a(i11, 10) : this.f2905j.mo2658b(i11, 8) ? this.f2905j.mo2657a(i11, 8) : this.f2905j.mo2658b(i11, 12) ? this.f2905j.mo2657a(i11, 12) : this.f2905j.mo2658b(i11, 6) ? this.f2905j.mo2657a(i11, 6) : this.f2905j.mo2658b(i11, 5) ? this.f2905j.mo2657a(i11, 5) : this.f2905j.mo2658b(i11, 4) ? this.f2905j.mo2657a(i11, 4) : null;
        return camcorderProfileMo2657a != null ? new Size(camcorderProfileMo2657a.videoFrameWidth, camcorderProfileMo2657a.videoFrameHeight) : size;
    }

    /* renamed from: y */
    public final Size m3128y() {
        Size[] outputSizes = this.f2906k.m3008b().m2996d().getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return AbstractC19013c.f55386d;
        }
        Arrays.sort(outputSizes, new C1097d(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = AbstractC19013c.f55388f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return AbstractC19013c.f55386d;
    }
}
