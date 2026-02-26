package androidx.collection;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p237g2.AbstractC14688a;
import p315j$.util.Map;

/* renamed from: androidx.collection.a */
/* loaded from: classes.dex */
public class C1377a extends C1390g0 implements Map, p315j$.util.Map {

    /* renamed from: d */
    public a f4768d;

    /* renamed from: e */
    public c f4769e;

    /* renamed from: f */
    public e f4770f;

    /* renamed from: androidx.collection.a$a */
    public final class a extends AbstractSet {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C1377a.this.new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1377a.this.size();
        }
    }

    /* renamed from: androidx.collection.a$b */
    public final class b extends AbstractC1389g {
        public b() {
            super(C1377a.this.size());
        }

        @Override // androidx.collection.AbstractC1389g
        /* renamed from: a */
        public Object mo5471a(int i11) {
            return C1377a.this.m5518f(i11);
        }

        @Override // androidx.collection.AbstractC1389g
        /* renamed from: b */
        public void mo5472b(int i11) {
            C1377a.this.mo5520h(i11);
        }
    }

    /* renamed from: androidx.collection.a$d */
    public final class d implements Iterator, Map.Entry {

        /* renamed from: a */
        public int f4774a;

        /* renamed from: b */
        public int f4775b = -1;

        /* renamed from: c */
        public boolean f4776c;

        public d() {
            this.f4774a = C1377a.this.size() - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f4775b++;
            this.f4776c = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f4776c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return AbstractC14688a.m51778c(entry.getKey(), C1377a.this.m5518f(this.f4775b)) && AbstractC14688a.m51778c(entry.getValue(), C1377a.this.m5522j(this.f4775b));
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.f4776c) {
                return C1377a.this.m5518f(this.f4775b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.f4776c) {
                return C1377a.this.m5522j(this.f4775b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4775b < this.f4774a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f4776c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objM5518f = C1377a.this.m5518f(this.f4775b);
            Object objM5522j = C1377a.this.m5522j(this.f4775b);
            return (objM5518f == null ? 0 : objM5518f.hashCode()) ^ (objM5522j != null ? objM5522j.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f4776c) {
                throw new IllegalStateException();
            }
            C1377a.this.mo5520h(this.f4775b);
            this.f4775b--;
            this.f4774a--;
            this.f4776c = false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (this.f4776c) {
                return C1377a.this.mo5521i(this.f4775b, obj);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* renamed from: androidx.collection.a$f */
    public final class f extends AbstractC1389g {
        public f() {
            super(C1377a.this.size());
        }

        @Override // androidx.collection.AbstractC1389g
        /* renamed from: a */
        public Object mo5471a(int i11) {
            return C1377a.this.m5522j(i11);
        }

        @Override // androidx.collection.AbstractC1389g
        /* renamed from: b */
        public void mo5472b(int i11) {
            C1377a.this.mo5520h(i11);
        }
    }

    public C1377a() {
    }

    /* renamed from: l */
    public static boolean m5467l(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // androidx.collection.C1390g0, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // androidx.collection.C1390g0, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        a aVar = this.f4768d;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f4768d = aVar2;
        return aVar2;
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // androidx.collection.C1390g0, java.util.Map
    public Object get(Object obj) {
        return super.get(obj);
    }

    /* renamed from: k */
    public boolean m5468k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public Set keySet() {
        c cVar = this.f4769e;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f4769e = cVar2;
        return cVar2;
    }

    /* renamed from: m */
    public boolean m5469m(Collection collection) {
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    /* renamed from: n */
    public boolean m5470n(Collection collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(m5518f(size2))) {
                mo5520h(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(java.util.Map map) {
        m5514b(size() + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.collection.C1390g0, java.util.Map
    public Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.Map
    public Collection values() {
        e eVar = this.f4770f;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f4770f = eVar2;
        return eVar2;
    }

    public C1377a(int i11) {
        super(i11);
    }

    /* renamed from: androidx.collection.a$c */
    public final class c implements Set {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C1377a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C1377a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            return C1377a.this.m5468k(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C1377a.m5467l(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = C1377a.this.size() - 1; size >= 0; size--) {
                Object objM5518f = C1377a.this.m5518f(size);
                iHashCode += objM5518f == null ? 0 : objM5518f.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C1377a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C1377a.this.new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iM5516d = C1377a.this.m5516d(obj);
            if (iM5516d < 0) {
                return false;
            }
            C1377a.this.mo5520h(iM5516d);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            return C1377a.this.m5469m(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            return C1377a.this.m5470n(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C1377a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = C1377a.this.size();
            Object[] objArr = new Object[size];
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = C1377a.this.m5518f(i11);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = C1377a.this.m5518f(i11);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* renamed from: androidx.collection.a$e */
    public final class e implements Collection {
        public e() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C1377a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C1377a.this.m5513a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C1377a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C1377a.this.new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iM5513a = C1377a.this.m5513a(obj);
            if (iM5513a < 0) {
                return false;
            }
            C1377a.this.mo5520h(iM5513a);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            int size = C1377a.this.size();
            int i11 = 0;
            boolean z11 = false;
            while (i11 < size) {
                if (collection.contains(C1377a.this.m5522j(i11))) {
                    C1377a.this.mo5520h(i11);
                    i11--;
                    size--;
                    z11 = true;
                }
                i11++;
            }
            return z11;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            int size = C1377a.this.size();
            int i11 = 0;
            boolean z11 = false;
            while (i11 < size) {
                if (!collection.contains(C1377a.this.m5522j(i11))) {
                    C1377a.this.mo5520h(i11);
                    i11--;
                    size--;
                    z11 = true;
                }
                i11++;
            }
            return z11;
        }

        @Override // java.util.Collection
        public int size() {
            return C1377a.this.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = C1377a.this.size();
            Object[] objArr = new Object[size];
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = C1377a.this.m5522j(i11);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = C1377a.this.m5522j(i11);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    public C1377a(C1390g0 c1390g0) {
        super(c1390g0);
    }
}
