package androidx.datastore.preferences.protobuf;

import android.support.v4.media.AbstractC0272a;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: androidx.datastore.preferences.protobuf.d1 */
/* loaded from: classes3.dex */
public abstract class AbstractC1890d1 extends AbstractMap {

    /* renamed from: a */
    public List f6713a;

    /* renamed from: b */
    public Map f6714b;

    /* renamed from: c */
    public boolean f6715c;

    /* renamed from: d */
    public volatile f f6716d;

    /* renamed from: e */
    public Map f6717e;

    /* renamed from: f */
    public volatile c f6718f;

    /* renamed from: androidx.datastore.preferences.protobuf.d1$a */
    public class a extends AbstractC1890d1 {
        public a() {
            super(null);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1890d1
        /* renamed from: p */
        public void mo8536p() {
            if (!m8535o()) {
                if (m8531k() > 0) {
                    AbstractC0272a.m854a(m8530j(0).getKey());
                    throw null;
                }
                Iterator it = m8533m().iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.mo8536p();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m8537r((Comparable) obj, obj2);
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.d1$c */
    public class c extends f {
        public c() {
            super(AbstractC1890d1.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1890d1.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(AbstractC1890d1.this, null);
        }

        public /* synthetic */ c(AbstractC1890d1 abstractC1890d1, a aVar) {
            this();
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.d1$d */
    public class d implements Map.Entry, Comparable {

        /* renamed from: a */
        public final Comparable f6723a;

        /* renamed from: b */
        public Object f6724b;

        public d(AbstractC1890d1 abstractC1890d1, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        /* renamed from: b */
        public final boolean m8542b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f6723a;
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
            return m8542b(this.f6723a, entry.getKey()) && m8542b(this.f6724b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f6724b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f6723a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f6724b;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            AbstractC1890d1.this.m8527g();
            Object obj2 = this.f6724b;
            this.f6724b = obj;
            return obj2;
        }

        public String toString() {
            return this.f6723a + "=" + this.f6724b;
        }

        public d(Comparable comparable, Object obj) {
            this.f6723a = comparable;
            this.f6724b = obj;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.d1$f */
    public class f extends AbstractSet {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            AbstractC1890d1.this.m8537r((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC1890d1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = AbstractC1890d1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new e(AbstractC1890d1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            AbstractC1890d1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC1890d1.this.size();
        }

        public /* synthetic */ f(AbstractC1890d1 abstractC1890d1, a aVar) {
            this();
        }
    }

    public /* synthetic */ AbstractC1890d1(a aVar) {
        this();
    }

    /* renamed from: q */
    public static AbstractC1890d1 m8525q() {
        return new a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m8527g();
        if (!this.f6713a.isEmpty()) {
            this.f6713a.clear();
        }
        if (this.f6714b.isEmpty()) {
            return;
        }
        this.f6714b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m8526f(comparable) >= 0 || this.f6714b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f6716d == null) {
            this.f6716d = new f(this, null);
        }
        return this.f6716d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC1890d1)) {
            return super.equals(obj);
        }
        AbstractC1890d1 abstractC1890d1 = (AbstractC1890d1) obj;
        int size = size();
        if (size != abstractC1890d1.size()) {
            return false;
        }
        int iM8531k = m8531k();
        if (iM8531k != abstractC1890d1.m8531k()) {
            return entrySet().equals(abstractC1890d1.entrySet());
        }
        for (int i11 = 0; i11 < iM8531k; i11++) {
            if (!m8530j(i11).equals(abstractC1890d1.m8530j(i11))) {
                return false;
            }
        }
        if (iM8531k != size) {
            return this.f6714b.equals(abstractC1890d1.f6714b);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m8526f(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f6713a
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List r2 = r4.f6713a
            java.lang.Object r2 = r2.get(r1)
            androidx.datastore.preferences.protobuf.d1$d r2 = (androidx.datastore.preferences.protobuf.AbstractC1890d1.d) r2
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
            java.util.List r3 = r4.f6713a
            java.lang.Object r3 = r3.get(r2)
            androidx.datastore.preferences.protobuf.d1$d r3 = (androidx.datastore.preferences.protobuf.AbstractC1890d1.d) r3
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.AbstractC1890d1.m8526f(java.lang.Comparable):int");
    }

    /* renamed from: g */
    public final void m8527g() {
        if (this.f6715c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM8526f = m8526f(comparable);
        return iM8526f >= 0 ? ((d) this.f6713a.get(iM8526f)).getValue() : this.f6714b.get(comparable);
    }

    /* renamed from: h */
    public Set m8528h() {
        if (this.f6718f == null) {
            this.f6718f = new c(this, null);
        }
        return this.f6718f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM8531k = m8531k();
        int iHashCode = 0;
        for (int i11 = 0; i11 < iM8531k; i11++) {
            iHashCode += ((d) this.f6713a.get(i11)).hashCode();
        }
        return m8532l() > 0 ? iHashCode + this.f6714b.hashCode() : iHashCode;
    }

    /* renamed from: i */
    public final void m8529i() {
        m8527g();
        if (!this.f6713a.isEmpty() || (this.f6713a instanceof ArrayList)) {
            return;
        }
        this.f6713a = new ArrayList(16);
    }

    /* renamed from: j */
    public Map.Entry m8530j(int i11) {
        return (Map.Entry) this.f6713a.get(i11);
    }

    /* renamed from: k */
    public int m8531k() {
        return this.f6713a.size();
    }

    /* renamed from: l */
    public int m8532l() {
        return this.f6714b.size();
    }

    /* renamed from: m */
    public Iterable m8533m() {
        return this.f6714b.isEmpty() ? Collections.EMPTY_SET : this.f6714b.entrySet();
    }

    /* renamed from: n */
    public final SortedMap m8534n() {
        m8527g();
        if (this.f6714b.isEmpty() && !(this.f6714b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f6714b = treeMap;
            this.f6717e = treeMap.descendingMap();
        }
        return (SortedMap) this.f6714b;
    }

    /* renamed from: o */
    public boolean m8535o() {
        return this.f6715c;
    }

    /* renamed from: p */
    public void mo8536p() {
        if (this.f6715c) {
            return;
        }
        this.f6714b = this.f6714b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f6714b);
        this.f6717e = this.f6717e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f6717e);
        this.f6715c = true;
    }

    /* renamed from: r */
    public Object m8537r(Comparable comparable, Object obj) {
        m8527g();
        int iM8526f = m8526f(comparable);
        if (iM8526f >= 0) {
            return ((d) this.f6713a.get(iM8526f)).setValue(obj);
        }
        m8529i();
        int i11 = -(iM8526f + 1);
        if (i11 >= 16) {
            return m8534n().put(comparable, obj);
        }
        if (this.f6713a.size() == 16) {
            d dVar = (d) this.f6713a.remove(15);
            m8534n().put(dVar.getKey(), dVar.getValue());
        }
        this.f6713a.add(i11, new d(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m8527g();
        Comparable comparable = (Comparable) obj;
        int iM8526f = m8526f(comparable);
        if (iM8526f >= 0) {
            return m8538s(iM8526f);
        }
        if (this.f6714b.isEmpty()) {
            return null;
        }
        return this.f6714b.remove(comparable);
    }

    /* renamed from: s */
    public final Object m8538s(int i11) {
        m8527g();
        Object value = ((d) this.f6713a.remove(i11)).getValue();
        if (!this.f6714b.isEmpty()) {
            Iterator it = m8534n().entrySet().iterator();
            this.f6713a.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f6713a.size() + this.f6714b.size();
    }

    /* renamed from: androidx.datastore.preferences.protobuf.d1$b */
    public class b implements Iterator {

        /* renamed from: a */
        public int f6719a;

        /* renamed from: b */
        public Iterator f6720b;

        public b() {
            this.f6719a = AbstractC1890d1.this.f6713a.size();
        }

        /* renamed from: a */
        public final Iterator m8539a() {
            if (this.f6720b == null) {
                this.f6720b = AbstractC1890d1.this.f6717e.entrySet().iterator();
            }
            return this.f6720b;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (m8539a().hasNext()) {
                return (Map.Entry) m8539a().next();
            }
            List list = AbstractC1890d1.this.f6713a;
            int i11 = this.f6719a - 1;
            this.f6719a = i11;
            return (Map.Entry) list.get(i11);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i11 = this.f6719a;
            return (i11 > 0 && i11 <= AbstractC1890d1.this.f6713a.size()) || m8539a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ b(AbstractC1890d1 abstractC1890d1, a aVar) {
            this();
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.d1$e */
    public class e implements Iterator {

        /* renamed from: a */
        public int f6726a;

        /* renamed from: b */
        public boolean f6727b;

        /* renamed from: c */
        public Iterator f6728c;

        public e() {
            this.f6726a = -1;
        }

        /* renamed from: a */
        public final Iterator m8544a() {
            if (this.f6728c == null) {
                this.f6728c = AbstractC1890d1.this.f6714b.entrySet().iterator();
            }
            return this.f6728c;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f6727b = true;
            int i11 = this.f6726a + 1;
            this.f6726a = i11;
            return i11 < AbstractC1890d1.this.f6713a.size() ? (Map.Entry) AbstractC1890d1.this.f6713a.get(this.f6726a) : (Map.Entry) m8544a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6726a + 1 < AbstractC1890d1.this.f6713a.size() || (!AbstractC1890d1.this.f6714b.isEmpty() && m8544a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f6727b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f6727b = false;
            AbstractC1890d1.this.m8527g();
            if (this.f6726a >= AbstractC1890d1.this.f6713a.size()) {
                m8544a().remove();
                return;
            }
            AbstractC1890d1 abstractC1890d1 = AbstractC1890d1.this;
            int i11 = this.f6726a;
            this.f6726a = i11 - 1;
            abstractC1890d1.m8538s(i11);
        }

        public /* synthetic */ e(AbstractC1890d1 abstractC1890d1, a aVar) {
            this();
        }
    }

    public AbstractC1890d1() {
        this.f6713a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f6714b = map;
        this.f6717e = map;
    }
}
