package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes3.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new C4006a();
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.C4009d entrySet;
    final C4012g header;
    private LinkedHashTreeMap<K, V>.C4010e keySet;
    int modCount;
    int size;
    C4012g[] table;
    int threshold;

    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$a */
    public class C4006a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$b */
    public static final class C4007b {

        /* renamed from: a */
        public C4012g f13545a;

        /* renamed from: b */
        public int f13546b;

        /* renamed from: c */
        public int f13547c;

        /* renamed from: d */
        public int f13548d;

        /* renamed from: a */
        public void m16751a(C4012g c4012g) {
            c4012g.f13560c = null;
            c4012g.f13558a = null;
            c4012g.f13559b = null;
            c4012g.f13566i = 1;
            int i11 = this.f13546b;
            if (i11 > 0) {
                int i12 = this.f13548d;
                if ((i12 & 1) == 0) {
                    this.f13548d = i12 + 1;
                    this.f13546b = i11 - 1;
                    this.f13547c++;
                }
            }
            c4012g.f13558a = this.f13545a;
            this.f13545a = c4012g;
            int i13 = this.f13548d;
            int i14 = i13 + 1;
            this.f13548d = i14;
            int i15 = this.f13546b;
            if (i15 > 0 && (i14 & 1) == 0) {
                this.f13548d = i13 + 2;
                this.f13546b = i15 - 1;
                this.f13547c++;
            }
            int i16 = 4;
            while (true) {
                int i17 = i16 - 1;
                if ((this.f13548d & i17) != i17) {
                    return;
                }
                int i18 = this.f13547c;
                if (i18 == 0) {
                    C4012g c4012g2 = this.f13545a;
                    C4012g c4012g3 = c4012g2.f13558a;
                    C4012g c4012g4 = c4012g3.f13558a;
                    c4012g3.f13558a = c4012g4.f13558a;
                    this.f13545a = c4012g3;
                    c4012g3.f13559b = c4012g4;
                    c4012g3.f13560c = c4012g2;
                    c4012g3.f13566i = c4012g2.f13566i + 1;
                    c4012g4.f13558a = c4012g3;
                    c4012g2.f13558a = c4012g3;
                } else if (i18 == 1) {
                    C4012g c4012g5 = this.f13545a;
                    C4012g c4012g6 = c4012g5.f13558a;
                    this.f13545a = c4012g6;
                    c4012g6.f13560c = c4012g5;
                    c4012g6.f13566i = c4012g5.f13566i + 1;
                    c4012g5.f13558a = c4012g6;
                    this.f13547c = 0;
                } else if (i18 == 2) {
                    this.f13547c = 0;
                }
                i16 *= 2;
            }
        }

        /* renamed from: b */
        public void m16752b(int i11) {
            this.f13546b = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
            this.f13548d = 0;
            this.f13547c = 0;
            this.f13545a = null;
        }

        /* renamed from: c */
        public C4012g m16753c() {
            C4012g c4012g = this.f13545a;
            if (c4012g.f13558a == null) {
                return c4012g;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$c */
    public static class C4008c {

        /* renamed from: a */
        public C4012g f13549a;

        /* renamed from: a */
        public C4012g m16754a() {
            C4012g c4012g = this.f13549a;
            if (c4012g == null) {
                return null;
            }
            C4012g c4012g2 = c4012g.f13558a;
            c4012g.f13558a = null;
            C4012g c4012g3 = c4012g.f13560c;
            while (true) {
                C4012g c4012g4 = c4012g2;
                c4012g2 = c4012g3;
                if (c4012g2 == null) {
                    this.f13549a = c4012g4;
                    return c4012g;
                }
                c4012g2.f13558a = c4012g4;
                c4012g3 = c4012g2.f13559b;
            }
        }

        /* renamed from: b */
        public void m16755b(C4012g c4012g) {
            C4012g c4012g2 = null;
            while (c4012g != null) {
                c4012g.f13558a = c4012g2;
                c4012g2 = c4012g;
                c4012g = c4012g.f13559b;
            }
            this.f13549a = c4012g2;
        }
    }

    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$d */
    public final class C4009d extends AbstractSet {

        /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$d$a */
        public class a extends AbstractC4011f {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return m16757a();
            }
        }

        public C4009d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C4012g c4012gFindByEntry;
            if (!(obj instanceof Map.Entry) || (c4012gFindByEntry = LinkedHashTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.removeInternal(c4012gFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$e */
    public final class C4010e extends AbstractSet {

        /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$e$a */
        public class a extends AbstractC4011f {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return m16757a().f13563f;
            }
        }

        public C4010e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$f */
    public abstract class AbstractC4011f implements Iterator {

        /* renamed from: a */
        public C4012g f13554a;

        /* renamed from: b */
        public C4012g f13555b = null;

        /* renamed from: c */
        public int f13556c;

        public AbstractC4011f() {
            this.f13554a = LinkedHashTreeMap.this.header.f13561d;
            this.f13556c = LinkedHashTreeMap.this.modCount;
        }

        /* renamed from: a */
        public final C4012g m16757a() {
            C4012g c4012g = this.f13554a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (c4012g == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.modCount != this.f13556c) {
                throw new ConcurrentModificationException();
            }
            this.f13554a = c4012g.f13561d;
            this.f13555b = c4012g;
            return c4012g;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f13554a != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C4012g c4012g = this.f13555b;
            if (c4012g == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap.this.removeInternal(c4012g, true);
            this.f13555b = null;
            this.f13556c = LinkedHashTreeMap.this.modCount;
        }
    }

    public LinkedHashTreeMap() {
        this(null);
    }

    private void doubleCapacity() {
        C4012g[] c4012gArrDoubleCapacity = doubleCapacity(this.table);
        this.table = c4012gArrDoubleCapacity;
        this.threshold = (c4012gArrDoubleCapacity.length / 2) + (c4012gArrDoubleCapacity.length / 4);
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(C4012g c4012g, boolean z11) {
        while (c4012g != null) {
            C4012g c4012g2 = c4012g.f13559b;
            C4012g c4012g3 = c4012g.f13560c;
            int i11 = c4012g2 != null ? c4012g2.f13566i : 0;
            int i12 = c4012g3 != null ? c4012g3.f13566i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                C4012g c4012g4 = c4012g3.f13559b;
                C4012g c4012g5 = c4012g3.f13560c;
                int i14 = (c4012g4 != null ? c4012g4.f13566i : 0) - (c4012g5 != null ? c4012g5.f13566i : 0);
                if (i14 == -1 || (i14 == 0 && !z11)) {
                    rotateLeft(c4012g);
                } else {
                    rotateRight(c4012g3);
                    rotateLeft(c4012g);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                C4012g c4012g6 = c4012g2.f13559b;
                C4012g c4012g7 = c4012g2.f13560c;
                int i15 = (c4012g6 != null ? c4012g6.f13566i : 0) - (c4012g7 != null ? c4012g7.f13566i : 0);
                if (i15 == 1 || (i15 == 0 && !z11)) {
                    rotateRight(c4012g);
                } else {
                    rotateLeft(c4012g2);
                    rotateRight(c4012g);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                c4012g.f13566i = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                c4012g.f13566i = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            c4012g = c4012g.f13558a;
        }
    }

    private void replaceInParent(C4012g c4012g, C4012g c4012g2) {
        C4012g c4012g3 = c4012g.f13558a;
        c4012g.f13558a = null;
        if (c4012g2 != null) {
            c4012g2.f13558a = c4012g3;
        }
        if (c4012g3 == null) {
            int i11 = c4012g.f13564g;
            this.table[i11 & (r0.length - 1)] = c4012g2;
        } else if (c4012g3.f13559b == c4012g) {
            c4012g3.f13559b = c4012g2;
        } else {
            c4012g3.f13560c = c4012g2;
        }
    }

    private void rotateLeft(C4012g c4012g) {
        C4012g c4012g2 = c4012g.f13559b;
        C4012g c4012g3 = c4012g.f13560c;
        C4012g c4012g4 = c4012g3.f13559b;
        C4012g c4012g5 = c4012g3.f13560c;
        c4012g.f13560c = c4012g4;
        if (c4012g4 != null) {
            c4012g4.f13558a = c4012g;
        }
        replaceInParent(c4012g, c4012g3);
        c4012g3.f13559b = c4012g;
        c4012g.f13558a = c4012g3;
        int iMax = Math.max(c4012g2 != null ? c4012g2.f13566i : 0, c4012g4 != null ? c4012g4.f13566i : 0) + 1;
        c4012g.f13566i = iMax;
        c4012g3.f13566i = Math.max(iMax, c4012g5 != null ? c4012g5.f13566i : 0) + 1;
    }

    private void rotateRight(C4012g c4012g) {
        C4012g c4012g2 = c4012g.f13559b;
        C4012g c4012g3 = c4012g.f13560c;
        C4012g c4012g4 = c4012g2.f13559b;
        C4012g c4012g5 = c4012g2.f13560c;
        c4012g.f13559b = c4012g5;
        if (c4012g5 != null) {
            c4012g5.f13558a = c4012g;
        }
        replaceInParent(c4012g, c4012g2);
        c4012g2.f13560c = c4012g;
        c4012g.f13558a = c4012g2;
        int iMax = Math.max(c4012g3 != null ? c4012g3.f13566i : 0, c4012g5 != null ? c4012g5.f13566i : 0) + 1;
        c4012g.f13566i = iMax;
        c4012g2.f13566i = Math.max(iMax, c4012g4 != null ? c4012g4.f13566i : 0) + 1;
    }

    private static int secondaryHash(int i11) {
        int i12 = i11 ^ ((i11 >>> 20) ^ (i11 >>> 12));
        return (i12 >>> 4) ^ ((i12 >>> 7) ^ i12);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        C4012g c4012g = this.header;
        C4012g c4012g2 = c4012g.f13561d;
        while (c4012g2 != c4012g) {
            C4012g c4012g3 = c4012g2.f13561d;
            c4012g2.f13562e = null;
            c4012g2.f13561d = null;
            c4012g2 = c4012g3;
        }
        c4012g.f13562e = c4012g;
        c4012g.f13561d = c4012g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.C4009d c4009d = this.entrySet;
        if (c4009d != null) {
            return c4009d;
        }
        LinkedHashTreeMap<K, V>.C4009d c4009d2 = new C4009d();
        this.entrySet = c4009d2;
        return c4009d2;
    }

    public C4012g find(K k11, boolean z11) {
        int i11;
        C4012g c4012g;
        Comparator<? super K> comparator = this.comparator;
        C4012g[] c4012gArr = this.table;
        int iSecondaryHash = secondaryHash(k11.hashCode());
        int length = (c4012gArr.length - 1) & iSecondaryHash;
        C4012g c4012g2 = c4012gArr[length];
        if (c4012g2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k11 : null;
            while (true) {
                int iCompareTo = comparable != null ? comparable.compareTo(c4012g2.f13563f) : comparator.compare(k11, (Object) c4012g2.f13563f);
                if (iCompareTo == 0) {
                    return c4012g2;
                }
                C4012g c4012g3 = iCompareTo < 0 ? c4012g2.f13559b : c4012g2.f13560c;
                if (c4012g3 == null) {
                    i11 = iCompareTo;
                    break;
                }
                c4012g2 = c4012g3;
            }
        } else {
            i11 = 0;
        }
        if (!z11) {
            return null;
        }
        C4012g c4012g4 = this.header;
        if (c4012g2 != null) {
            C4012g c4012g5 = c4012g2;
            c4012g = new C4012g(c4012g5, k11, iSecondaryHash, c4012g4, c4012g4.f13562e);
            if (i11 < 0) {
                c4012g5.f13559b = c4012g;
            } else {
                c4012g5.f13560c = c4012g;
            }
            rebalance(c4012g5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            c4012g = new C4012g(c4012g2, k11, iSecondaryHash, c4012g4, c4012g4.f13562e);
            c4012gArr[length] = c4012g;
        }
        int i12 = this.size;
        this.size = i12 + 1;
        if (i12 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return c4012g;
    }

    public C4012g findByEntry(Map.Entry<?, ?> entry) {
        C4012g c4012gFindByObject = findByObject(entry.getKey());
        if (c4012gFindByObject == null || !equal(c4012gFindByObject.f13565h, entry.getValue())) {
            return null;
        }
        return c4012gFindByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4012g findByObject(Object obj) {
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
        C4012g c4012gFindByObject = findByObject(obj);
        if (c4012gFindByObject != null) {
            return (V) c4012gFindByObject.f13565h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.C4010e c4010e = this.keySet;
        if (c4010e != null) {
            return c4010e;
        }
        LinkedHashTreeMap<K, V>.C4010e c4010e2 = new C4010e();
        this.keySet = c4010e2;
        return c4010e2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        C4012g c4012gFind = find(k11, true);
        V v12 = (V) c4012gFind.f13565h;
        c4012gFind.f13565h = v11;
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C4012g c4012gRemoveInternalByKey = removeInternalByKey(obj);
        if (c4012gRemoveInternalByKey != null) {
            return (V) c4012gRemoveInternalByKey.f13565h;
        }
        return null;
    }

    public void removeInternal(C4012g c4012g, boolean z11) {
        int i11;
        if (z11) {
            C4012g c4012g2 = c4012g.f13562e;
            c4012g2.f13561d = c4012g.f13561d;
            c4012g.f13561d.f13562e = c4012g2;
            c4012g.f13562e = null;
            c4012g.f13561d = null;
        }
        C4012g c4012g3 = c4012g.f13559b;
        C4012g c4012g4 = c4012g.f13560c;
        C4012g c4012g5 = c4012g.f13558a;
        int i12 = 0;
        if (c4012g3 == null || c4012g4 == null) {
            if (c4012g3 != null) {
                replaceInParent(c4012g, c4012g3);
                c4012g.f13559b = null;
            } else if (c4012g4 != null) {
                replaceInParent(c4012g, c4012g4);
                c4012g.f13560c = null;
            } else {
                replaceInParent(c4012g, null);
            }
            rebalance(c4012g5, false);
            this.size--;
            this.modCount++;
            return;
        }
        C4012g c4012gM16759b = c4012g3.f13566i > c4012g4.f13566i ? c4012g3.m16759b() : c4012g4.m16758a();
        removeInternal(c4012gM16759b, false);
        C4012g c4012g6 = c4012g.f13559b;
        if (c4012g6 != null) {
            i11 = c4012g6.f13566i;
            c4012gM16759b.f13559b = c4012g6;
            c4012g6.f13558a = c4012gM16759b;
            c4012g.f13559b = null;
        } else {
            i11 = 0;
        }
        C4012g c4012g7 = c4012g.f13560c;
        if (c4012g7 != null) {
            i12 = c4012g7.f13566i;
            c4012gM16759b.f13560c = c4012g7;
            c4012g7.f13558a = c4012gM16759b;
            c4012g.f13560c = null;
        }
        c4012gM16759b.f13566i = Math.max(i11, i12) + 1;
        replaceInParent(c4012g, c4012gM16759b);
    }

    public C4012g removeInternalByKey(Object obj) {
        C4012g c4012gFindByObject = findByObject(obj);
        if (c4012gFindByObject != null) {
            removeInternal(c4012gFindByObject, true);
        }
        return c4012gFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.header = new C4012g();
        C4012g[] c4012gArr = new C4012g[16];
        this.table = c4012gArr;
        this.threshold = (c4012gArr.length / 2) + (c4012gArr.length / 4);
    }

    public static <K, V> C4012g[] doubleCapacity(C4012g[] c4012gArr) {
        int length = c4012gArr.length;
        C4012g[] c4012gArr2 = new C4012g[length * 2];
        C4008c c4008c = new C4008c();
        C4007b c4007b = new C4007b();
        C4007b c4007b2 = new C4007b();
        for (int i11 = 0; i11 < length; i11++) {
            C4012g c4012g = c4012gArr[i11];
            if (c4012g != null) {
                c4008c.m16755b(c4012g);
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    C4012g c4012gM16754a = c4008c.m16754a();
                    if (c4012gM16754a == null) {
                        break;
                    }
                    if ((c4012gM16754a.f13564g & length) == 0) {
                        i12++;
                    } else {
                        i13++;
                    }
                }
                c4007b.m16752b(i12);
                c4007b2.m16752b(i13);
                c4008c.m16755b(c4012g);
                while (true) {
                    C4012g c4012gM16754a2 = c4008c.m16754a();
                    if (c4012gM16754a2 == null) {
                        break;
                    }
                    if ((c4012gM16754a2.f13564g & length) == 0) {
                        c4007b.m16751a(c4012gM16754a2);
                    } else {
                        c4007b2.m16751a(c4012gM16754a2);
                    }
                }
                c4012gArr2[i11] = i12 > 0 ? c4007b.m16753c() : null;
                c4012gArr2[i11 + length] = i13 > 0 ? c4007b2.m16753c() : null;
            }
        }
        return c4012gArr2;
    }

    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$g */
    public static final class C4012g implements Map.Entry {

        /* renamed from: a */
        public C4012g f13558a;

        /* renamed from: b */
        public C4012g f13559b;

        /* renamed from: c */
        public C4012g f13560c;

        /* renamed from: d */
        public C4012g f13561d;

        /* renamed from: e */
        public C4012g f13562e;

        /* renamed from: f */
        public final Object f13563f;

        /* renamed from: g */
        public final int f13564g;

        /* renamed from: h */
        public Object f13565h;

        /* renamed from: i */
        public int f13566i;

        public C4012g() {
            this.f13563f = null;
            this.f13564g = -1;
            this.f13562e = this;
            this.f13561d = this;
        }

        /* renamed from: a */
        public C4012g m16758a() {
            C4012g c4012g = this;
            for (C4012g c4012g2 = this.f13559b; c4012g2 != null; c4012g2 = c4012g2.f13559b) {
                c4012g = c4012g2;
            }
            return c4012g;
        }

        /* renamed from: b */
        public C4012g m16759b() {
            C4012g c4012g = this;
            for (C4012g c4012g2 = this.f13560c; c4012g2 != null; c4012g2 = c4012g2.f13560c) {
                c4012g = c4012g2;
            }
            return c4012g;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f13563f;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f13565h;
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
            return this.f13563f;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f13565h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f13563f;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f13565h;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f13565h;
            this.f13565h = obj;
            return obj2;
        }

        public String toString() {
            return this.f13563f + "=" + this.f13565h;
        }

        public C4012g(C4012g c4012g, Object obj, int i11, C4012g c4012g2, C4012g c4012g3) {
            this.f13558a = c4012g;
            this.f13563f = obj;
            this.f13564g = i11;
            this.f13566i = 1;
            this.f13561d = c4012g2;
            this.f13562e = c4012g3;
            c4012g3.f13561d = this;
            c4012g2.f13562e = this;
        }
    }
}
