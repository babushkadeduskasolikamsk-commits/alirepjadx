package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.camera.core.impl.g2 */
/* loaded from: classes3.dex */
public class C1034g2 {

    /* renamed from: a */
    public final List f3705a;

    public C1034g2(List list) {
        this.f3705a = new ArrayList(list);
    }

    /* renamed from: d */
    public static String m4098d(C1034g2 c1034g2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = c1034g2.f3705a.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1018c2) it.next()).getClass().getSimpleName());
        }
        return AbstractC1030f2.m4094a(" | ", arrayList);
    }

    /* renamed from: a */
    public boolean m4099a(Class cls) {
        Iterator it = this.f3705a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((InterfaceC1018c2) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public InterfaceC1018c2 m4100b(Class cls) {
        for (InterfaceC1018c2 interfaceC1018c2 : this.f3705a) {
            if (interfaceC1018c2.getClass() == cls) {
                return interfaceC1018c2;
            }
        }
        return null;
    }

    /* renamed from: c */
    public List m4101c(Class cls) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1018c2 interfaceC1018c2 : this.f3705a) {
            if (cls.isAssignableFrom(interfaceC1018c2.getClass())) {
                arrayList.add(interfaceC1018c2);
            }
        }
        return arrayList;
    }
}
