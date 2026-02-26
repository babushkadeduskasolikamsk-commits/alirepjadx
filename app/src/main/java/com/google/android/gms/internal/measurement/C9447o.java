package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.o */
/* loaded from: classes5.dex */
public class C9447o implements InterfaceC9498r, InterfaceC9430n {

    /* renamed from: a */
    public final Map f29211a = new HashMap();

    /* renamed from: a */
    public final List m35269a() {
        return new ArrayList(this.f29211a.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9430n
    /* renamed from: b */
    public final InterfaceC9498r mo34913b(String str) {
        Map map = this.f29211a;
        return map.containsKey(str) ? (InterfaceC9498r) map.get(str) : InterfaceC9498r.f29284U;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: c */
    public final String mo34914c() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: d */
    public final Double mo34915d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: e */
    public final Boolean mo34916e() {
        return Boolean.TRUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9447o) {
            return this.f29211a.equals(((C9447o) obj).f29211a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: f */
    public final Iterator mo34917f() {
        return AbstractC9413m.m35152b(this.f29211a);
    }

    public final int hashCode() {
        return this.f29211a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9430n
    /* renamed from: i */
    public final void mo34918i(String str, InterfaceC9498r interfaceC9498r) {
        if (interfaceC9498r == null) {
            this.f29211a.remove(str);
        } else {
            this.f29211a.put(str, interfaceC9498r);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: k */
    public final InterfaceC9498r mo34919k() {
        C9447o c9447o = new C9447o();
        for (Map.Entry entry : this.f29211a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC9430n) {
                c9447o.f29211a.put((String) entry.getKey(), (InterfaceC9498r) entry.getValue());
            } else {
                c9447o.f29211a.put((String) entry.getKey(), ((InterfaceC9498r) entry.getValue()).mo34919k());
            }
        }
        return c9447o;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: l */
    public InterfaceC9498r mo34920l(String str, C9486q4 c9486q4, List list) {
        return "toString".equals(str) ? new C9565v(toString()) : AbstractC9413m.m35151a(this, new C9565v(str), c9486q4, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9430n
    /* renamed from: o */
    public final boolean mo34921o(String str) {
        return this.f29211a.containsKey(str);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        Map map = this.f29211a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb2.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb2.deleteCharAt(sb2.lastIndexOf(","));
        }
        sb2.append("}");
        return sb2.toString();
    }
}
