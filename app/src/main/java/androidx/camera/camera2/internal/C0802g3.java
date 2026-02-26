package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.AbstractC1006a;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p005a1.AbstractC0043c;
import p005a1.C0046f;
import p315j$.util.Objects;

/* renamed from: androidx.camera.camera2.internal.g3 */
/* loaded from: classes3.dex */
public final class C0802g3 {

    /* renamed from: a */
    public final C0776z f2893a;

    /* renamed from: b */
    public final C0046f f2894b;

    /* renamed from: c */
    public final boolean f2895c;

    /* renamed from: androidx.camera.camera2.internal.g3$a */
    public static final class a {
        /* renamed from: a */
        public static DynamicRange m3086a(C0776z c0776z) {
            Long l11 = (Long) c0776z.m3007a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l11 != null) {
                return AbstractC0043c.m91b(l11.longValue());
            }
            return null;
        }
    }

    public C0802g3(C0776z c0776z) {
        this.f2893a = c0776z;
        this.f2894b = C0046f.m94a(c0776z);
        int[] iArr = (int[]) c0776z.m3007a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z11 = false;
        if (iArr != null) {
            int length = iArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (iArr[i11] == 18) {
                    z11 = true;
                    break;
                }
                i11++;
            }
        }
        this.f2895c = z11;
    }

    /* renamed from: a */
    public static boolean m3076a(DynamicRange dynamicRange, DynamicRange dynamicRange2) {
        AbstractC1614i.m7171j(dynamicRange2.m3523e(), "Fully specified range is not actually fully specified.");
        if (dynamicRange.m3521b() == 2 && dynamicRange2.m3521b() == 1) {
            return false;
        }
        if (dynamicRange.m3521b() == 2 || dynamicRange.m3521b() == 0 || dynamicRange.m3521b() == dynamicRange2.m3521b()) {
            return dynamicRange.m3520a() == 0 || dynamicRange.m3520a() == dynamicRange2.m3520a();
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m3077b(DynamicRange dynamicRange, DynamicRange dynamicRange2, Set set) {
        if (set.contains(dynamicRange2)) {
            return m3076a(dynamicRange, dynamicRange2);
        }
        AbstractC0967c1.m3806a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", dynamicRange, dynamicRange2));
        return false;
    }

    /* renamed from: c */
    public static DynamicRange m3078c(DynamicRange dynamicRange, Collection collection, Set set) {
        if (dynamicRange.m3521b() == 1) {
            return null;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            DynamicRange dynamicRange2 = (DynamicRange) it.next();
            AbstractC1614i.m7169h(dynamicRange2, "Fully specified DynamicRange cannot be null.");
            int iM3521b = dynamicRange2.m3521b();
            AbstractC1614i.m7171j(dynamicRange2.m3523e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iM3521b != 1 && m3077b(dynamicRange, dynamicRange2, set)) {
                return dynamicRange2;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static boolean m3079e(DynamicRange dynamicRange) {
        return Objects.equals(dynamicRange, DynamicRange.f3304c);
    }

    /* renamed from: f */
    public static boolean m3080f(DynamicRange dynamicRange) {
        if (dynamicRange.m3521b() == 2) {
            return true;
        }
        if (dynamicRange.m3521b() == 0 || dynamicRange.m3520a() != 0) {
            return dynamicRange.m3521b() == 0 && dynamicRange.m3520a() != 0;
        }
        return true;
    }

    /* renamed from: j */
    public static void m3081j(Set set, DynamicRange dynamicRange, C0046f c0046f) {
        AbstractC1614i.m7171j(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set setM96b = c0046f.m96b(dynamicRange);
        if (setM96b.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setM96b);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", dynamicRange, TextUtils.join("\n  ", setM96b), TextUtils.join("\n  ", hashSet)));
        }
    }

    /* renamed from: d */
    public boolean m3082d() {
        return this.f2895c;
    }

    /* renamed from: g */
    public Map m3083g(List list, List list2, List list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((AbstractC1006a) it.next()).mo4039c());
        }
        Set setM97c = this.f2894b.m97c();
        HashSet hashSet = new HashSet(setM97c);
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            m3081j(hashSet, (DynamicRange) it2.next(), this.f2894b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            InterfaceC1010a3 interfaceC1010a3 = (InterfaceC1010a3) list2.get(((Integer) it3.next()).intValue());
            DynamicRange dynamicRangeMo2757C = interfaceC1010a3.mo2757C();
            if (m3079e(dynamicRangeMo2757C)) {
                arrayList3.add(interfaceC1010a3);
            } else if (m3080f(dynamicRangeMo2757C)) {
                arrayList2.add(interfaceC1010a3);
            } else {
                arrayList.add(interfaceC1010a3);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<InterfaceC1010a3> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (InterfaceC1010a3 interfaceC1010a32 : arrayList4) {
            DynamicRange dynamicRangeM3085i = m3085i(setM97c, linkedHashSet, linkedHashSet2, interfaceC1010a32, hashSet);
            map.put(interfaceC1010a32, dynamicRangeM3085i);
            if (!linkedHashSet.contains(dynamicRangeM3085i)) {
                linkedHashSet2.add(dynamicRangeM3085i);
            }
        }
        return map;
    }

    /* renamed from: h */
    public final DynamicRange m3084h(DynamicRange dynamicRange, Set set, Set set2, Set set3, String str) {
        DynamicRange dynamicRangeM3086a;
        if (dynamicRange.m3523e()) {
            if (set.contains(dynamicRange)) {
                return dynamicRange;
            }
            return null;
        }
        int iM3521b = dynamicRange.m3521b();
        int iM3520a = dynamicRange.m3520a();
        if (iM3521b == 1 && iM3520a == 0) {
            DynamicRange dynamicRange2 = DynamicRange.f3305d;
            if (set.contains(dynamicRange2)) {
                return dynamicRange2;
            }
            return null;
        }
        DynamicRange dynamicRangeM3078c = m3078c(dynamicRange, set2, set);
        if (dynamicRangeM3078c != null) {
            AbstractC0967c1.m3806a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, dynamicRange, dynamicRangeM3078c));
            return dynamicRangeM3078c;
        }
        DynamicRange dynamicRangeM3078c2 = m3078c(dynamicRange, set3, set);
        if (dynamicRangeM3078c2 != null) {
            AbstractC0967c1.m3806a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, dynamicRange, dynamicRangeM3078c2));
            return dynamicRangeM3078c2;
        }
        DynamicRange dynamicRange3 = DynamicRange.f3305d;
        if (m3077b(dynamicRange, dynamicRange3, set)) {
            AbstractC0967c1.m3806a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, dynamicRange, dynamicRange3));
            return dynamicRange3;
        }
        if (iM3521b == 2 && (iM3520a == 10 || iM3520a == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                dynamicRangeM3086a = a.m3086a(this.f2893a);
                if (dynamicRangeM3086a != null) {
                    linkedHashSet.add(dynamicRangeM3086a);
                }
            } else {
                dynamicRangeM3086a = null;
            }
            linkedHashSet.add(DynamicRange.f3307f);
            DynamicRange dynamicRangeM3078c3 = m3078c(dynamicRange, linkedHashSet, set);
            if (dynamicRangeM3078c3 != null) {
                AbstractC0967c1.m3806a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, dynamicRangeM3078c3.equals(dynamicRangeM3086a) ? "recommended" : "required", dynamicRange, dynamicRangeM3078c3));
                return dynamicRangeM3078c3;
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            DynamicRange dynamicRange4 = (DynamicRange) it.next();
            AbstractC1614i.m7171j(dynamicRange4.m3523e(), "Candidate dynamic range must be fully specified.");
            if (!dynamicRange4.equals(DynamicRange.f3305d) && m3076a(dynamicRange, dynamicRange4)) {
                AbstractC0967c1.m3806a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, dynamicRange, dynamicRange4));
                return dynamicRange4;
            }
        }
        return null;
    }

    /* renamed from: i */
    public final DynamicRange m3085i(Set set, Set set2, Set set3, InterfaceC1010a3 interfaceC1010a3, Set set4) {
        DynamicRange dynamicRangeMo2757C = interfaceC1010a3.mo2757C();
        DynamicRange dynamicRangeM3084h = m3084h(dynamicRangeMo2757C, set4, set2, set3, interfaceC1010a3.getTargetName());
        if (dynamicRangeM3084h == null) {
            throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", interfaceC1010a3.getTargetName(), dynamicRangeMo2757C, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
        }
        m3081j(set4, dynamicRangeM3084h, this.f2894b);
        return dynamicRangeM3084h;
    }
}
