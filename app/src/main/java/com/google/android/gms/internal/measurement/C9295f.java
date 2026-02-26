package com.google.android.gms.internal.measurement;

import com.adjust.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.f */
/* loaded from: classes5.dex */
public final class C9295f implements Iterable, InterfaceC9498r, InterfaceC9430n {

    /* renamed from: a */
    public final SortedMap f29032a;

    /* renamed from: b */
    public final Map f29033b;

    public C9295f() {
        this.f29032a = new TreeMap();
        this.f29033b = new TreeMap();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9430n
    /* renamed from: b */
    public final InterfaceC9498r mo34913b(String str) {
        InterfaceC9498r interfaceC9498r;
        return "length".equals(str) ? new C9362j(Double.valueOf(m34924r())) : (!mo34921o(str) || (interfaceC9498r = (InterfaceC9498r) this.f29033b.get(str)) == null) ? InterfaceC9498r.f29284U : interfaceC9498r;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: c */
    public final String mo34914c() {
        return m34932z(",");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: d */
    public final Double mo34915d() {
        SortedMap sortedMap = this.f29032a;
        return sortedMap.size() == 1 ? m34926t(0).mo34915d() : sortedMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: e */
    public final Boolean mo34916e() {
        return Boolean.TRUE;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9295f)) {
            return false;
        }
        C9295f c9295f = (C9295f) obj;
        if (m34924r() != c9295f.m34924r()) {
            return false;
        }
        SortedMap sortedMap = this.f29032a;
        if (sortedMap.isEmpty()) {
            return c9295f.f29032a.isEmpty();
        }
        for (int iIntValue = ((Integer) sortedMap.firstKey()).intValue(); iIntValue <= ((Integer) sortedMap.lastKey()).intValue(); iIntValue++) {
            if (!m34926t(iIntValue).equals(c9295f.m34926t(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: f */
    public final Iterator mo34917f() {
        return new C9261d(this, this.f29032a.keySet().iterator(), this.f29033b.keySet().iterator());
    }

    public final int hashCode() {
        return this.f29032a.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9430n
    /* renamed from: i */
    public final void mo34918i(String str, InterfaceC9498r interfaceC9498r) {
        if (interfaceC9498r == null) {
            this.f29033b.remove(str);
        } else {
            this.f29033b.put(str, interfaceC9498r);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C9278e(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: k */
    public final InterfaceC9498r mo34919k() {
        C9295f c9295f = new C9295f();
        for (Map.Entry entry : this.f29032a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC9430n) {
                c9295f.f29032a.put((Integer) entry.getKey(), (InterfaceC9498r) entry.getValue());
            } else {
                c9295f.f29032a.put((Integer) entry.getKey(), ((InterfaceC9498r) entry.getValue()).mo34919k());
            }
        }
        return c9295f;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: l */
    public final InterfaceC9498r mo34920l(String str, C9486q4 c9486q4, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || Constants.PUSH.equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? AbstractC9279e0.m34874a(str, this, c9486q4, list) : AbstractC9413m.m35151a(this, new C9565v(str), c9486q4, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9430n
    /* renamed from: o */
    public final boolean mo34921o(String str) {
        return "length".equals(str) || this.f29033b.containsKey(str);
    }

    /* renamed from: p */
    public final List m34922p() {
        ArrayList arrayList = new ArrayList(m34924r());
        for (int i11 = 0; i11 < m34924r(); i11++) {
            arrayList.add(m34926t(i11));
        }
        return arrayList;
    }

    /* renamed from: q */
    public final Iterator m34923q() {
        return this.f29032a.keySet().iterator();
    }

    /* renamed from: r */
    public final int m34924r() {
        SortedMap sortedMap = this.f29032a;
        if (sortedMap.isEmpty()) {
            return 0;
        }
        return ((Integer) sortedMap.lastKey()).intValue() + 1;
    }

    /* renamed from: s */
    public final int m34925s() {
        return this.f29032a.size();
    }

    /* renamed from: t */
    public final InterfaceC9498r m34926t(int i11) {
        InterfaceC9498r interfaceC9498r;
        if (i11 < m34924r()) {
            return (!m34928v(i11) || (interfaceC9498r = (InterfaceC9498r) this.f29032a.get(Integer.valueOf(i11))) == null) ? InterfaceC9498r.f29284U : interfaceC9498r;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final String toString() {
        return m34932z(",");
    }

    /* renamed from: u */
    public final void m34927u(int i11, InterfaceC9498r interfaceC9498r) {
        if (i11 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 21);
            sb2.append("Out of bounds index: ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (interfaceC9498r == null) {
            this.f29032a.remove(Integer.valueOf(i11));
        } else {
            this.f29032a.put(Integer.valueOf(i11), interfaceC9498r);
        }
    }

    /* renamed from: v */
    public final boolean m34928v(int i11) {
        if (i11 >= 0) {
            SortedMap sortedMap = this.f29032a;
            if (i11 <= ((Integer) sortedMap.lastKey()).intValue()) {
                return sortedMap.containsKey(Integer.valueOf(i11));
            }
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 21);
        sb2.append("Out of bounds index: ");
        sb2.append(i11);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    /* renamed from: w */
    public final void m34929w() {
        this.f29032a.clear();
    }

    /* renamed from: x */
    public final void m34930x(int i11, InterfaceC9498r interfaceC9498r) {
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 21);
            sb2.append("Invalid value index: ");
            sb2.append(i11);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 >= m34924r()) {
            m34927u(i11, interfaceC9498r);
            return;
        }
        SortedMap sortedMap = this.f29032a;
        for (int iIntValue = ((Integer) sortedMap.lastKey()).intValue(); iIntValue >= i11; iIntValue--) {
            Integer numValueOf = Integer.valueOf(iIntValue);
            InterfaceC9498r interfaceC9498r2 = (InterfaceC9498r) sortedMap.get(numValueOf);
            if (interfaceC9498r2 != null) {
                m34927u(iIntValue + 1, interfaceC9498r2);
                sortedMap.remove(numValueOf);
            }
        }
        m34927u(i11, interfaceC9498r);
    }

    /* renamed from: y */
    public final void m34931y(int i11) {
        SortedMap sortedMap = this.f29032a;
        int iIntValue = ((Integer) sortedMap.lastKey()).intValue();
        if (i11 > iIntValue || i11 < 0) {
            return;
        }
        sortedMap.remove(Integer.valueOf(i11));
        if (i11 == iIntValue) {
            int i12 = i11 - 1;
            Integer numValueOf = Integer.valueOf(i12);
            if (sortedMap.containsKey(numValueOf) || i12 < 0) {
                return;
            }
            sortedMap.put(numValueOf, InterfaceC9498r.f29284U);
            return;
        }
        while (true) {
            i11++;
            if (i11 > ((Integer) sortedMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i11);
            InterfaceC9498r interfaceC9498r = (InterfaceC9498r) sortedMap.get(numValueOf2);
            if (interfaceC9498r != null) {
                sortedMap.put(Integer.valueOf(i11 - 1), interfaceC9498r);
                sortedMap.remove(numValueOf2);
            }
        }
    }

    /* renamed from: z */
    public final String m34932z(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (!this.f29032a.isEmpty()) {
            int i11 = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i11 >= m34924r()) {
                    break;
                }
                InterfaceC9498r interfaceC9498rM34926t = m34926t(i11);
                sb2.append(str2);
                if (!(interfaceC9498rM34926t instanceof C9581w) && !(interfaceC9498rM34926t instanceof C9464p)) {
                    sb2.append(interfaceC9498rM34926t.mo34914c());
                }
                i11++;
            }
            sb2.delete(0, str2.length());
        }
        return sb2.toString();
    }

    public C9295f(List list) {
        this();
        if (list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                m34927u(i11, (InterfaceC9498r) list.get(i11));
            }
        }
    }
}
