package com.google.gson.internal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p315j$.util.Objects;

/* loaded from: classes.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new C12375a();
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.C12376b entrySet;
    final C12379e header;
    private LinkedTreeMap<K, V>.C12377c keySet;
    int modCount;
    C12379e root;
    int size;

    /* renamed from: com.google.gson.internal.LinkedTreeMap$a */
    public class C12375a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$b */
    public class C12376b extends AbstractSet {

        /* renamed from: com.google.gson.internal.LinkedTreeMap$b$a */
        public class a extends AbstractC12378d {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return m44685a();
            }
        }

        public C12376b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C12379e c12379eFindByEntry;
            if (!(obj instanceof Map.Entry) || (c12379eFindByEntry = LinkedTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.removeInternal(c12379eFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$c */
    /* loaded from: classes5.dex */
    public final class C12377c extends AbstractSet {

        /* renamed from: com.google.gson.internal.LinkedTreeMap$c$a */
        public class a extends AbstractC12378d {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return m44685a().f37206f;
            }
        }

        public C12377c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$d */
    public abstract class AbstractC12378d implements Iterator {

        /* renamed from: a */
        public C12379e f37197a;

        /* renamed from: b */
        public C12379e f37198b = null;

        /* renamed from: c */
        public int f37199c;

        public AbstractC12378d() {
            this.f37197a = LinkedTreeMap.this.header.f37204d;
            this.f37199c = LinkedTreeMap.this.modCount;
        }

        /* renamed from: a */
        public final C12379e m44685a() {
            C12379e c12379e = this.f37197a;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (c12379e == linkedTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedTreeMap.modCount != this.f37199c) {
                throw new ConcurrentModificationException();
            }
            this.f37197a = c12379e.f37204d;
            this.f37198b = c12379e;
            return c12379e;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f37197a != LinkedTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C12379e c12379e = this.f37198b;
            if (c12379e == null) {
                throw new IllegalStateException();
            }
            LinkedTreeMap.this.removeInternal(c12379e, true);
            this.f37198b = null;
            this.f37199c = LinkedTreeMap.this.modCount;
        }
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER, true);
    }

    private boolean equal(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(C12379e c12379e, boolean z11) {
        while (c12379e != null) {
            C12379e c12379e2 = c12379e.f37202b;
            C12379e c12379e3 = c12379e.f37203c;
            int i11 = c12379e2 != null ? c12379e2.f37209i : 0;
            int i12 = c12379e3 != null ? c12379e3.f37209i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                C12379e c12379e4 = c12379e3.f37202b;
                C12379e c12379e5 = c12379e3.f37203c;
                int i14 = (c12379e4 != null ? c12379e4.f37209i : 0) - (c12379e5 != null ? c12379e5.f37209i : 0);
                if (i14 == -1 || (i14 == 0 && !z11)) {
                    rotateLeft(c12379e);
                } else {
                    rotateRight(c12379e3);
                    rotateLeft(c12379e);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                C12379e c12379e6 = c12379e2.f37202b;
                C12379e c12379e7 = c12379e2.f37203c;
                int i15 = (c12379e6 != null ? c12379e6.f37209i : 0) - (c12379e7 != null ? c12379e7.f37209i : 0);
                if (i15 == 1 || (i15 == 0 && !z11)) {
                    rotateRight(c12379e);
                } else {
                    rotateLeft(c12379e2);
                    rotateRight(c12379e);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                c12379e.f37209i = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                c12379e.f37209i = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            c12379e = c12379e.f37201a;
        }
    }

    private void replaceInParent(C12379e c12379e, C12379e c12379e2) {
        C12379e c12379e3 = c12379e.f37201a;
        c12379e.f37201a = null;
        if (c12379e2 != null) {
            c12379e2.f37201a = c12379e3;
        }
        if (c12379e3 == null) {
            this.root = c12379e2;
        } else if (c12379e3.f37202b == c12379e) {
            c12379e3.f37202b = c12379e2;
        } else {
            c12379e3.f37203c = c12379e2;
        }
    }

    private void rotateLeft(C12379e c12379e) {
        C12379e c12379e2 = c12379e.f37202b;
        C12379e c12379e3 = c12379e.f37203c;
        C12379e c12379e4 = c12379e3.f37202b;
        C12379e c12379e5 = c12379e3.f37203c;
        c12379e.f37203c = c12379e4;
        if (c12379e4 != null) {
            c12379e4.f37201a = c12379e;
        }
        replaceInParent(c12379e, c12379e3);
        c12379e3.f37202b = c12379e;
        c12379e.f37201a = c12379e3;
        int iMax = Math.max(c12379e2 != null ? c12379e2.f37209i : 0, c12379e4 != null ? c12379e4.f37209i : 0) + 1;
        c12379e.f37209i = iMax;
        c12379e3.f37209i = Math.max(iMax, c12379e5 != null ? c12379e5.f37209i : 0) + 1;
    }

    private void rotateRight(C12379e c12379e) {
        C12379e c12379e2 = c12379e.f37202b;
        C12379e c12379e3 = c12379e.f37203c;
        C12379e c12379e4 = c12379e2.f37202b;
        C12379e c12379e5 = c12379e2.f37203c;
        c12379e.f37202b = c12379e5;
        if (c12379e5 != null) {
            c12379e5.f37201a = c12379e;
        }
        replaceInParent(c12379e, c12379e2);
        c12379e2.f37203c = c12379e;
        c12379e.f37201a = c12379e2;
        int iMax = Math.max(c12379e3 != null ? c12379e3.f37209i : 0, c12379e5 != null ? c12379e5.f37209i : 0) + 1;
        c12379e.f37209i = iMax;
        c12379e2.f37209i = Math.max(iMax, c12379e4 != null ? c12379e4.f37209i : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        C12379e c12379e = this.header;
        c12379e.f37205e = c12379e;
        c12379e.f37204d = c12379e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.C12376b c12376b = this.entrySet;
        if (c12376b != null) {
            return c12376b;
        }
        LinkedTreeMap<K, V>.C12376b c12376b2 = new C12376b();
        this.entrySet = c12376b2;
        return c12376b2;
    }

    public C12379e find(K k11, boolean z11) {
        int iCompareTo;
        C12379e c12379e;
        Comparator<? super K> comparator = this.comparator;
        C12379e c12379e2 = this.root;
        if (c12379e2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k11 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(c12379e2.f37206f) : comparator.compare(k11, (Object) c12379e2.f37206f);
                if (iCompareTo == 0) {
                    return c12379e2;
                }
                C12379e c12379e3 = iCompareTo < 0 ? c12379e2.f37202b : c12379e2.f37203c;
                if (c12379e3 == null) {
                    break;
                }
                c12379e2 = c12379e3;
            }
        } else {
            iCompareTo = 0;
        }
        C12379e c12379e4 = c12379e2;
        if (!z11) {
            return null;
        }
        C12379e c12379e5 = this.header;
        if (c12379e4 != null) {
            c12379e = new C12379e(this.allowNullValues, c12379e4, k11, c12379e5, c12379e5.f37205e);
            if (iCompareTo < 0) {
                c12379e4.f37202b = c12379e;
            } else {
                c12379e4.f37203c = c12379e;
            }
            rebalance(c12379e4, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            c12379e = new C12379e(this.allowNullValues, c12379e4, k11, c12379e5, c12379e5.f37205e);
            this.root = c12379e;
        }
        this.size++;
        this.modCount++;
        return c12379e;
    }

    public C12379e findByEntry(Map.Entry<?, ?> entry) {
        C12379e c12379eFindByObject = findByObject(entry.getKey());
        if (c12379eFindByObject == null || !equal(c12379eFindByObject.f37208h, entry.getValue())) {
            return null;
        }
        return c12379eFindByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12379e findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C12379e c12379eFindByObject = findByObject(obj);
        if (c12379eFindByObject != null) {
            return (V) c12379eFindByObject.f37208h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.C12377c c12377c = this.keySet;
        if (c12377c != null) {
            return c12377c;
        }
        LinkedTreeMap<K, V>.C12377c c12377c2 = new C12377c();
        this.keySet = c12377c2;
        return c12377c2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        if (v11 == null && !this.allowNullValues) {
            throw new NullPointerException("value == null");
        }
        C12379e c12379eFind = find(k11, true);
        V v12 = (V) c12379eFind.f37208h;
        c12379eFind.f37208h = v11;
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C12379e c12379eRemoveInternalByKey = removeInternalByKey(obj);
        if (c12379eRemoveInternalByKey != null) {
            return (V) c12379eRemoveInternalByKey.f37208h;
        }
        return null;
    }

    public void removeInternal(C12379e c12379e, boolean z11) {
        int i11;
        if (z11) {
            C12379e c12379e2 = c12379e.f37205e;
            c12379e2.f37204d = c12379e.f37204d;
            c12379e.f37204d.f37205e = c12379e2;
        }
        C12379e c12379e3 = c12379e.f37202b;
        C12379e c12379e4 = c12379e.f37203c;
        C12379e c12379e5 = c12379e.f37201a;
        int i12 = 0;
        if (c12379e3 == null || c12379e4 == null) {
            if (c12379e3 != null) {
                replaceInParent(c12379e, c12379e3);
                c12379e.f37202b = null;
            } else if (c12379e4 != null) {
                replaceInParent(c12379e, c12379e4);
                c12379e.f37203c = null;
            } else {
                replaceInParent(c12379e, null);
            }
            rebalance(c12379e5, false);
            this.size--;
            this.modCount++;
            return;
        }
        C12379e c12379eM44687b = c12379e3.f37209i > c12379e4.f37209i ? c12379e3.m44687b() : c12379e4.m44686a();
        removeInternal(c12379eM44687b, false);
        C12379e c12379e6 = c12379e.f37202b;
        if (c12379e6 != null) {
            i11 = c12379e6.f37209i;
            c12379eM44687b.f37202b = c12379e6;
            c12379e6.f37201a = c12379eM44687b;
            c12379e.f37202b = null;
        } else {
            i11 = 0;
        }
        C12379e c12379e7 = c12379e.f37203c;
        if (c12379e7 != null) {
            i12 = c12379e7.f37209i;
            c12379eM44687b.f37203c = c12379e7;
            c12379e7.f37201a = c12379eM44687b;
            c12379e.f37203c = null;
        }
        c12379eM44687b.f37209i = Math.max(i11, i12) + 1;
        replaceInParent(c12379e, c12379eM44687b);
    }

    public C12379e removeInternalByKey(Object obj) {
        C12379e c12379eFindByObject = findByObject(obj);
        if (c12379eFindByObject != null) {
            removeInternal(c12379eFindByObject, true);
        }
        return c12379eFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(boolean z11) {
        this(NATURAL_ORDER, z11);
    }

    public LinkedTreeMap(Comparator<? super K> comparator, boolean z11) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.allowNullValues = z11;
        this.header = new C12379e(z11);
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$e */
    public static final class C12379e implements Map.Entry {

        /* renamed from: a */
        public C12379e f37201a;

        /* renamed from: b */
        public C12379e f37202b;

        /* renamed from: c */
        public C12379e f37203c;

        /* renamed from: d */
        public C12379e f37204d;

        /* renamed from: e */
        public C12379e f37205e;

        /* renamed from: f */
        public final Object f37206f;

        /* renamed from: g */
        public final boolean f37207g;

        /* renamed from: h */
        public Object f37208h;

        /* renamed from: i */
        public int f37209i;

        public C12379e(boolean z11) {
            this.f37206f = null;
            this.f37207g = z11;
            this.f37205e = this;
            this.f37204d = this;
        }

        /* renamed from: a */
        public C12379e m44686a() {
            C12379e c12379e = this;
            for (C12379e c12379e2 = this.f37202b; c12379e2 != null; c12379e2 = c12379e2.f37202b) {
                c12379e = c12379e2;
            }
            return c12379e;
        }

        /* renamed from: b */
        public C12379e m44687b() {
            C12379e c12379e = this;
            for (C12379e c12379e2 = this.f37203c; c12379e2 != null; c12379e2 = c12379e2.f37203c) {
                c12379e = c12379e2;
            }
            return c12379e;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f37206f;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f37208h;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f37206f;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f37208h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f37206f;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f37208h;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.f37207g) {
                throw new NullPointerException("value == null");
            }
            Object obj2 = this.f37208h;
            this.f37208h = obj;
            return obj2;
        }

        public String toString() {
            return this.f37206f + "=" + this.f37208h;
        }

        public C12379e(boolean z11, C12379e c12379e, Object obj, C12379e c12379e2, C12379e c12379e3) {
            this.f37201a = c12379e;
            this.f37206f = obj;
            this.f37207g = z11;
            this.f37209i = 1;
            this.f37204d = c12379e2;
            this.f37205e = c12379e3;
            c12379e3.f37204d = this;
            c12379e2.f37205e = this;
        }
    }
}
