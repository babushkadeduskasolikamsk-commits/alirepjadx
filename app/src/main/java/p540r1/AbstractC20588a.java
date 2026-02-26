package p540r1;

import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.InterfaceC1010a3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: r1.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20588a {
    /* renamed from: a */
    public static DynamicRange m65801a(List list) {
        if (list.isEmpty()) {
            return null;
        }
        DynamicRange dynamicRange = (DynamicRange) list.get(0);
        Integer numValueOf = Integer.valueOf(dynamicRange.m3521b());
        Integer numValueOf2 = Integer.valueOf(dynamicRange.m3520a());
        for (int i11 = 1; i11 < list.size(); i11++) {
            DynamicRange dynamicRange2 = (DynamicRange) list.get(i11);
            numValueOf = m65803c(numValueOf, Integer.valueOf(dynamicRange2.m3521b()));
            numValueOf2 = m65802b(numValueOf2, Integer.valueOf(dynamicRange2.m3520a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new DynamicRange(numValueOf.intValue(), numValueOf2.intValue());
    }

    /* renamed from: b */
    public static Integer m65802b(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    /* renamed from: c */
    public static Integer m65803c(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (!num2.equals(0)) {
            if (num.equals(2) && !num2.equals(1)) {
                return num2;
            }
            if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
                return null;
            }
        }
        return num;
    }

    /* renamed from: d */
    public static DynamicRange m65804d(Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1010a3) it.next()).mo2757C());
        }
        return m65801a(arrayList);
    }
}
