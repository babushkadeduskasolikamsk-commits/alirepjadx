package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.s6 */
/* loaded from: classes5.dex */
public abstract class AbstractC9522s6 {
    /* renamed from: a */
    public static InterfaceC9498r m35581a(Object obj) {
        if (obj == null) {
            return InterfaceC9498r.f29285a0;
        }
        if (obj instanceof String) {
            return new C9565v((String) obj);
        }
        if (obj instanceof Double) {
            return new C9362j((Double) obj);
        }
        if (obj instanceof Long) {
            return new C9362j(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C9362j(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C9312g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C9295f c9295f = new C9295f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c9295f.m34927u(c9295f.m34924r(), m35581a(it.next()));
            }
            return c9295f;
        }
        C9447o c9447o = new C9447o();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            InterfaceC9498r interfaceC9498rM35581a = m35581a(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c9447o.mo34918i((String) string, interfaceC9498rM35581a);
            }
        }
        return c9447o;
    }

    /* renamed from: b */
    public static InterfaceC9498r m35582b(C9605x7 c9605x7) {
        if (c9605x7 == null) {
            return InterfaceC9498r.f29284U;
        }
        int iM36159L = c9605x7.m36159L() - 1;
        if (iM36159L == 1) {
            return c9605x7.m36153E() ? new C9565v(c9605x7.m36154F()) : InterfaceC9498r.f29291h0;
        }
        if (iM36159L == 2) {
            return c9605x7.m36157I() ? new C9362j(Double.valueOf(c9605x7.m36158J())) : new C9362j(null);
        }
        if (iM36159L == 3) {
            return c9605x7.m36155G() ? new C9312g(Boolean.valueOf(c9605x7.m36156H())) : new C9312g(null);
        }
        if (iM36159L != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listM36151C = c9605x7.m36151C();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM36151C.iterator();
        while (it.hasNext()) {
            arrayList.add(m35582b((C9605x7) it.next()));
        }
        return new C9515s(c9605x7.m36152D(), arrayList);
    }
}
