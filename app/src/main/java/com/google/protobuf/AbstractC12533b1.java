package com.google.protobuf;

import android.support.v4.media.AbstractC0272a;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: com.google.protobuf.b1 */
/* loaded from: classes5.dex */
public abstract class AbstractC12533b1 extends AbstractMap {

    /* renamed from: a */
    public final int f37538a;

    /* renamed from: b */
    public List f37539b;

    /* renamed from: c */
    public Map f37540c;

    /* renamed from: d */
    public boolean f37541d;

    /* renamed from: e */
    public volatile g f37542e;

    /* renamed from: f */
    public Map f37543f;

    /* renamed from: g */
    public volatile c f37544g;

    /* renamed from: com.google.protobuf.b1$a */
    public class a extends AbstractC12533b1 {
        public a(int i11) {
            super(i11, null);
        }

        @Override // com.google.protobuf.AbstractC12533b1
        /* renamed from: p */
        public void mo45283p() {
            if (!m45282o()) {
                if (m45278k() > 0) {
                    AbstractC0272a.m854a(m45277j(0).getKey());
                    throw null;
                }
                Iterator it = m45280m().iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.mo45283p();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m45284r((Comparable) obj, obj2);
        }
    }

    /* renamed from: com.google.protobuf.b1$c */
    public class c extends g {
        public c() {
            super(AbstractC12533b1.this, null);
        }

        @Override // com.google.protobuf.AbstractC12533b1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(AbstractC12533b1.this, null);
        }

        public /* synthetic */ c(AbstractC12533b1 abstractC12533b1, a aVar) {
            this();
        }
    }

    /* renamed from: com.google.protobuf.b1$d */
    public static class d {

        /* renamed from: a */
        public static final Iterator f37549a = new a();

        /* renamed from: b */
        public static final Iterable f37550b = new b();

        /* renamed from: com.google.protobuf.b1$d$a */
        public class a implements Iterator {
            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* renamed from: com.google.protobuf.b1$d$b */
        public class b implements Iterable {
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return d.f37549a;
            }
        }

        /* renamed from: b */
        public static Iterable m45289b() {
            return f37550b;
        }
    }

    /* renamed from: com.google.protobuf.b1$e */
    public class e implements Map.Entry, Comparable {

        /* renamed from: a */
        public final Comparable f37551a;

        /* renamed from: b */
        public Object f37552b;

        public e(AbstractC12533b1 abstractC12533b1, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        /* renamed from: b */
        public final boolean m45291b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f37551a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return m45291b(this.f37551a, entry.getKey()) && m45291b(this.f37552b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f37552b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f37551a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f37552b;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            AbstractC12533b1.this.m45274g();
            Object obj2 = this.f37552b;
            this.f37552b = obj;
            return obj2;
        }

        public String toString() {
            return this.f37551a + "=" + this.f37552b;
        }

        public e(Comparable comparable, Object obj) {
            this.f37551a = comparable;
            this.f37552b = obj;
        }
    }

    /* renamed from: com.google.protobuf.b1$g */
    public class g extends AbstractSet {
        public g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            AbstractC12533b1.this.m45284r((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC12533b1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = AbstractC12533b1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new f(AbstractC12533b1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            AbstractC12533b1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC12533b1.this.size();
        }

        public /* synthetic */ g(AbstractC12533b1 abstractC12533b1, a aVar) {
            this();
        }
    }

    public /* synthetic */ AbstractC12533b1(int i11, a aVar) {
        this(i11);
    }

    /* renamed from: q */
    public static AbstractC12533b1 m45272q(int i11) {
        return new a(i11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m45274g();
        if (!this.f37539b.isEmpty()) {
            this.f37539b.clear();
        }
        if (this.f37540c.isEmpty()) {
            return;
        }
        this.f37540c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m45273f(comparable) >= 0 || this.f37540c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f37542e == null) {
            this.f37542e = new g(this, null);
        }
        return this.f37542e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC12533b1)) {
            return super.equals(obj);
        }
        AbstractC12533b1 abstractC12533b1 = (AbstractC12533b1) obj;
        int size = size();
        if (size != abstractC12533b1.size()) {
            return false;
        }
        int iM45278k = m45278k();
        if (iM45278k != abstractC12533b1.m45278k()) {
            return entrySet().equals(abstractC12533b1.entrySet());
        }
        for (int i11 = 0; i11 < iM45278k; i11++) {
            if (!m45277j(i11).equals(abstractC12533b1.m45277j(i11))) {
                return false;
            }
        }
        if (iM45278k != size) {
            return this.f37540c.equals(abstractC12533b1.f37540c);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m45273f(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f37539b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List r2 = r4.f37539b
            java.lang.Object r2 = r2.get(r1)
            com.google.protobuf.b1$e r2 = (com.google.protobuf.AbstractC12533b1.e) r2
            java.lang.Comparable r2 = r2.getKey()
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L20
            int r0 = r0 + 1
        L1e:
            int r5 = -r0
            return r5
        L20:
            if (r2 != 0) goto L23
            return r1
        L23:
            r0 = 0
        L24:
            if (r0 > r1) goto L47
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List r3 = r4.f37539b
            java.lang.Object r3 = r3.get(r2)
            com.google.protobuf.b1$e r3 = (com.google.protobuf.AbstractC12533b1.e) r3
            java.lang.Comparable r3 = r3.getKey()
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L40
            int r2 = r2 + (-1)
            r1 = r2
            goto L24
        L40:
            if (r3 <= 0) goto L46
            int r2 = r2 + 1
            r0 = r2
            goto L24
        L46:
            return r2
        L47:
            int r0 = r0 + 1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.AbstractC12533b1.m45273f(java.lang.Comparable):int");
    }

    /* renamed from: g */
    public final void m45274g() {
        if (this.f37541d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM45273f = m45273f(comparable);
        return iM45273f >= 0 ? ((e) this.f37539b.get(iM45273f)).getValue() : this.f37540c.get(comparable);
    }

    /* renamed from: h */
    public Set m45275h() {
        if (this.f37544g == null) {
            this.f37544g = new c(this, null);
        }
        return this.f37544g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM45278k = m45278k();
        int iHashCode = 0;
        for (int i11 = 0; i11 < iM45278k; i11++) {
            iHashCode += ((e) this.f37539b.get(i11)).hashCode();
        }
        return m45279l() > 0 ? iHashCode + this.f37540c.hashCode() : iHashCode;
    }

    /* renamed from: i */
    public final void m45276i() {
        m45274g();
        if (!this.f37539b.isEmpty() || (this.f37539b instanceof ArrayList)) {
            return;
        }
        this.f37539b = new ArrayList(this.f37538a);
    }

    /* renamed from: j */
    public Map.Entry m45277j(int i11) {
        return (Map.Entry) this.f37539b.get(i11);
    }

    /* renamed from: k */
    public int m45278k() {
        return this.f37539b.size();
    }

    /* renamed from: l */
    public int m45279l() {
        return this.f37540c.size();
    }

    /* renamed from: m */
    public Iterable m45280m() {
        return this.f37540c.isEmpty() ? d.m45289b() : this.f37540c.entrySet();
    }

    /* renamed from: n */
    public final SortedMap m45281n() {
        m45274g();
        if (this.f37540c.isEmpty() && !(this.f37540c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f37540c = treeMap;
            this.f37543f = treeMap.descendingMap();
        }
        return (SortedMap) this.f37540c;
    }

    /* renamed from: o */
    public boolean m45282o() {
        return this.f37541d;
    }

    /* renamed from: p */
    public void mo45283p() {
        if (this.f37541d) {
            return;
        }
        this.f37540c = this.f37540c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f37540c);
        this.f37543f = this.f37543f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f37543f);
        this.f37541d = true;
    }

    /* renamed from: r */
    public Object m45284r(Comparable comparable, Object obj) {
        m45274g();
        int iM45273f = m45273f(comparable);
        if (iM45273f >= 0) {
            return ((e) this.f37539b.get(iM45273f)).setValue(obj);
        }
        m45276i();
        int i11 = -(iM45273f + 1);
        if (i11 >= this.f37538a) {
            return m45281n().put(comparable, obj);
        }
        int size = this.f37539b.size();
        int i12 = this.f37538a;
        if (size == i12) {
            e eVar = (e) this.f37539b.remove(i12 - 1);
            m45281n().put(eVar.getKey(), eVar.getValue());
        }
        this.f37539b.add(i11, new e(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m45274g();
        Comparable comparable = (Comparable) obj;
        int iM45273f = m45273f(comparable);
        if (iM45273f >= 0) {
            return m45285s(iM45273f);
        }
        if (this.f37540c.isEmpty()) {
            return null;
        }
        return this.f37540c.remove(comparable);
    }

    /* renamed from: s */
    public final Object m45285s(int i11) {
        m45274g();
        Object value = ((e) this.f37539b.remove(i11)).getValue();
        if (!this.f37540c.isEmpty()) {
            Iterator it = m45281n().entrySet().iterator();
            this.f37539b.add(new e(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f37539b.size() + this.f37540c.size();
    }

    /* renamed from: com.google.protobuf.b1$b */
    public class b implements Iterator {

        /* renamed from: a */
        public int f37545a;

        /* renamed from: b */
        public Iterator f37546b;

        public b() {
            this.f37545a = AbstractC12533b1.this.f37539b.size();
        }

        /* renamed from: a */
        public final Iterator m45286a() {
            if (this.f37546b == null) {
                this.f37546b = AbstractC12533b1.this.f37543f.entrySet().iterator();
            }
            return this.f37546b;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (m45286a().hasNext()) {
                return (Map.Entry) m45286a().next();
            }
            List list = AbstractC12533b1.this.f37539b;
            int i11 = this.f37545a - 1;
            this.f37545a = i11;
            return (Map.Entry) list.get(i11);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i11 = this.f37545a;
            return (i11 > 0 && i11 <= AbstractC12533b1.this.f37539b.size()) || m45286a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ b(AbstractC12533b1 abstractC12533b1, a aVar) {
            this();
        }
    }

    /* renamed from: com.google.protobuf.b1$f */
    public class f implements Iterator {

        /* renamed from: a */
        public int f37554a;

        /* renamed from: b */
        public boolean f37555b;

        /* renamed from: c */
        public Iterator f37556c;

        public f() {
            this.f37554a = -1;
        }

        /* renamed from: a */
        public final Iterator m45293a() {
            if (this.f37556c == null) {
                this.f37556c = AbstractC12533b1.this.f37540c.entrySet().iterator();
            }
            return this.f37556c;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f37555b = true;
            int i11 = this.f37554a + 1;
            this.f37554a = i11;
            return i11 < AbstractC12533b1.this.f37539b.size() ? (Map.Entry) AbstractC12533b1.this.f37539b.get(this.f37554a) : (Map.Entry) m45293a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f37554a + 1 < AbstractC12533b1.this.f37539b.size() || (!AbstractC12533b1.this.f37540c.isEmpty() && m45293a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f37555b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f37555b = false;
            AbstractC12533b1.this.m45274g();
            if (this.f37554a >= AbstractC12533b1.this.f37539b.size()) {
                m45293a().remove();
                return;
            }
            AbstractC12533b1 abstractC12533b1 = AbstractC12533b1.this;
            int i11 = this.f37554a;
            this.f37554a = i11 - 1;
            abstractC12533b1.m45285s(i11);
        }

        public /* synthetic */ f(AbstractC12533b1 abstractC12533b1, a aVar) {
            this();
        }
    }

    public AbstractC12533b1(int i11) {
        this.f37538a = i11;
        this.f37539b = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f37540c = map;
        this.f37543f = map;
    }
}
