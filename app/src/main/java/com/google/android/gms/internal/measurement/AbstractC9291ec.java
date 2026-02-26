package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.ec */
/* loaded from: classes.dex */
public abstract class AbstractC9291ec extends AbstractMap {

    /* renamed from: a */
    public Object[] f29022a;

    /* renamed from: b */
    public int f29023b;

    /* renamed from: c */
    public Map f29024c;

    /* renamed from: d */
    public boolean f29025d;

    /* renamed from: e */
    public volatile C9274dc f29026e;

    /* renamed from: f */
    public Map f29027f;

    public /* synthetic */ AbstractC9291ec(byte[] bArr) {
        Map map = Collections.EMPTY_MAP;
        this.f29024c = map;
        this.f29027f = map;
    }

    /* renamed from: a */
    public void mo34895a() {
        if (this.f29025d) {
            return;
        }
        this.f29024c = this.f29024c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f29024c);
        this.f29027f = this.f29027f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f29027f);
        this.f29025d = true;
    }

    /* renamed from: b */
    public final boolean m34896b() {
        return this.f29025d;
    }

    /* renamed from: c */
    public final int m34897c() {
        return this.f29023b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m34902h();
        if (this.f29023b != 0) {
            this.f29022a = null;
            this.f29023b = 0;
        }
        if (this.f29024c.isEmpty()) {
            return;
        }
        this.f29024c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m34907m(comparable) >= 0 || this.f29024c.containsKey(comparable);
    }

    /* renamed from: d */
    public final Map.Entry m34898d(int i11) {
        if (i11 < this.f29023b) {
            return (C9240bc) this.f29022a[i11];
        }
        throw new ArrayIndexOutOfBoundsException(i11);
    }

    /* renamed from: e */
    public final Iterable m34899e() {
        return this.f29024c.isEmpty() ? Collections.EMPTY_SET : this.f29024c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f29026e == null) {
            this.f29026e = new C9274dc(this, null);
        }
        return this.f29026e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC9291ec)) {
            return super.equals(obj);
        }
        AbstractC9291ec abstractC9291ec = (AbstractC9291ec) obj;
        int size = size();
        if (size != abstractC9291ec.size()) {
            return false;
        }
        int i11 = this.f29023b;
        if (i11 != abstractC9291ec.f29023b) {
            return entrySet().equals(abstractC9291ec.entrySet());
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!m34898d(i12).equals(abstractC9291ec.m34898d(i12))) {
                return false;
            }
        }
        if (i11 != size) {
            return this.f29024c.equals(abstractC9291ec.f29024c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m34902h();
        int iM34907m = m34907m(comparable);
        if (iM34907m >= 0) {
            return ((C9240bc) this.f29022a[iM34907m]).setValue(obj);
        }
        m34902h();
        if (this.f29022a == null) {
            this.f29022a = new Object[16];
        }
        int i11 = -(iM34907m + 1);
        if (i11 >= 16) {
            return m34909o().put(comparable, obj);
        }
        if (this.f29023b == 16) {
            C9240bc c9240bc = (C9240bc) this.f29022a[15];
            this.f29023b = 15;
            m34909o().put(c9240bc.m34788a(), c9240bc.getValue());
        }
        Object[] objArr = this.f29022a;
        int length = objArr.length;
        System.arraycopy(objArr, i11, objArr, i11 + 1, 15 - i11);
        this.f29022a[i11] = new C9240bc(this, comparable, obj);
        this.f29023b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM34907m = m34907m(comparable);
        return iM34907m >= 0 ? ((C9240bc) this.f29022a[iM34907m]).getValue() : this.f29024c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i11 = this.f29023b;
        int iHashCode = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode += this.f29022a[i12].hashCode();
        }
        return this.f29024c.size() > 0 ? iHashCode + this.f29024c.hashCode() : iHashCode;
    }

    /* renamed from: i */
    public final /* synthetic */ Object[] m34903i() {
        return this.f29022a;
    }

    /* renamed from: j */
    public final /* synthetic */ int m34904j() {
        return this.f29023b;
    }

    /* renamed from: k */
    public final /* synthetic */ Map m34905k() {
        return this.f29024c;
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final Object m34901g(int i11) {
        m34902h();
        Object value = ((C9240bc) this.f29022a[i11]).getValue();
        Object[] objArr = this.f29022a;
        System.arraycopy(objArr, i11 + 1, objArr, i11, (this.f29023b - i11) - 1);
        this.f29023b--;
        if (!this.f29024c.isEmpty()) {
            Iterator it = m34909o().entrySet().iterator();
            Object[] objArr2 = this.f29022a;
            int i12 = this.f29023b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i12] = new C9240bc(this, (Comparable) entry.getKey(), entry.getValue());
            this.f29023b++;
            it.remove();
        }
        return value;
    }

    /* renamed from: m */
    public final int m34907m(Comparable comparable) {
        int i11 = this.f29023b;
        int i12 = i11 - 1;
        int i13 = 0;
        if (i12 >= 0) {
            int iCompareTo = comparable.compareTo(((C9240bc) this.f29022a[i12]).m34788a());
            if (iCompareTo > 0) {
                return -(i11 + 1);
            }
            if (iCompareTo == 0) {
                return i12;
            }
        }
        while (i13 <= i12) {
            int i14 = (i13 + i12) / 2;
            int iCompareTo2 = comparable.compareTo(((C9240bc) this.f29022a[i14]).m34788a());
            if (iCompareTo2 < 0) {
                i12 = i14 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i14;
                }
                i13 = i14 + 1;
            }
        }
        return -(i13 + 1);
    }

    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void m34902h() {
        if (this.f29025d) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: o */
    public final SortedMap m34909o() {
        m34902h();
        if (this.f29024c.isEmpty() && !(this.f29024c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f29024c = treeMap;
            this.f29027f = treeMap.descendingMap();
        }
        return (SortedMap) this.f29024c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m34902h();
        Comparable comparable = (Comparable) obj;
        int iM34907m = m34907m(comparable);
        if (iM34907m >= 0) {
            return m34901g(iM34907m);
        }
        if (this.f29024c.isEmpty()) {
            return null;
        }
        return this.f29024c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f29023b + this.f29024c.size();
    }
}
