package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableCollection;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements InterfaceC11605k, Serializable {
    private static final int ABSENT = -1;
    private static final int ENDPOINT = -2;
    private transient Set<Map.Entry<K, V>> entrySet;
    private transient int firstInInsertionOrder;
    private transient int[] hashTableKToV;
    private transient int[] hashTableVToK;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient InterfaceC11605k inverse;
    private transient Set<K> keySet;
    transient K[] keys;
    private transient int lastInInsertionOrder;
    transient int modCount;
    private transient int[] nextInBucketKToV;
    private transient int[] nextInBucketVToK;
    private transient int[] nextInInsertionOrder;
    private transient int[] prevInInsertionOrder;
    transient int size;
    private transient Set<V> valueSet;
    transient V[] values;

    public static class Inverse<K, V> extends AbstractMap<V, K> implements InterfaceC11605k, Serializable {
        private final HashBiMap<K, V> forward;
        private transient Set<Map.Entry<V, K>> inverseEntrySet;

        public Inverse(HashBiMap<K, V> hashBiMap) {
            this.forward = hashBiMap;
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            ((HashBiMap) this.forward).inverse = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object obj) {
            return this.forward.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(@CheckForNull Object obj) {
            return this.forward.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.inverseEntrySet;
            if (set != null) {
                return set;
            }
            C11397d c11397d = new C11397d(this.forward);
            this.inverseEntrySet = c11397d;
            return c11397d;
        }

        @Override // com.google.common.collect.InterfaceC11605k
        @CanIgnoreReturnValue
        @CheckForNull
        public K forcePut(@ParametricNullness V v11, @ParametricNullness K k11) {
            return this.forward.putInverse(v11, k11, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public K get(@CheckForNull Object obj) {
            return this.forward.getInverse(obj);
        }

        @Override // com.google.common.collect.InterfaceC11605k
        public InterfaceC11605k inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CanIgnoreReturnValue
        @CheckForNull
        public K put(@ParametricNullness V v11, @ParametricNullness K k11) {
            return this.forward.putInverse(v11, k11, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CanIgnoreReturnValue
        @CheckForNull
        public K remove(@CheckForNull Object obj) {
            return this.forward.removeInverse(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> values() {
            return this.forward.keySet();
        }
    }

    /* renamed from: com.google.common.collect.HashBiMap$a */
    public final class C11394a extends AbstractC11582b {

        /* renamed from: a */
        public final Object f35207a;

        /* renamed from: b */
        public int f35208b;

        public C11394a(int i11) {
            this.f35207a = AbstractC11606k0.m41447a(HashBiMap.this.keys[i11]);
            this.f35208b = i11;
        }

        /* renamed from: a */
        public void m40844a() {
            int i11 = this.f35208b;
            if (i11 != -1) {
                HashBiMap hashBiMap = HashBiMap.this;
                if (i11 <= hashBiMap.size && AbstractC11264l.m40589a(hashBiMap.keys[i11], this.f35207a)) {
                    return;
                }
            }
            this.f35208b = HashBiMap.this.findEntryByKey(this.f35207a);
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getKey() {
            return this.f35207a;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getValue() {
            m40844a();
            int i11 = this.f35208b;
            return i11 == -1 ? AbstractC11606k0.m41448b() : AbstractC11606k0.m41447a(HashBiMap.this.values[i11]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object setValue(Object obj) {
            m40844a();
            int i11 = this.f35208b;
            if (i11 == -1) {
                HashBiMap.this.put(this.f35207a, obj);
                return AbstractC11606k0.m41448b();
            }
            Object objM41447a = AbstractC11606k0.m41447a(HashBiMap.this.values[i11]);
            if (AbstractC11264l.m40589a(objM41447a, obj)) {
                return obj;
            }
            HashBiMap.this.replaceValueInEntry(this.f35208b, obj, false);
            return objM41447a;
        }
    }

    /* renamed from: com.google.common.collect.HashBiMap$b */
    public static final class C11395b extends AbstractC11582b {

        /* renamed from: a */
        public final HashBiMap f35210a;

        /* renamed from: b */
        public final Object f35211b;

        /* renamed from: c */
        public int f35212c;

        public C11395b(HashBiMap hashBiMap, int i11) {
            this.f35210a = hashBiMap;
            this.f35211b = AbstractC11606k0.m41447a(hashBiMap.values[i11]);
            this.f35212c = i11;
        }

        /* renamed from: a */
        private void m40845a() {
            int i11 = this.f35212c;
            if (i11 != -1) {
                HashBiMap hashBiMap = this.f35210a;
                if (i11 <= hashBiMap.size && AbstractC11264l.m40589a(this.f35211b, hashBiMap.values[i11])) {
                    return;
                }
            }
            this.f35212c = this.f35210a.findEntryByValue(this.f35211b);
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getKey() {
            return this.f35211b;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getValue() {
            m40845a();
            int i11 = this.f35212c;
            return i11 == -1 ? AbstractC11606k0.m41448b() : AbstractC11606k0.m41447a(this.f35210a.keys[i11]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object setValue(Object obj) {
            m40845a();
            int i11 = this.f35212c;
            if (i11 == -1) {
                this.f35210a.putInverse(this.f35211b, obj, false);
                return AbstractC11606k0.m41448b();
            }
            Object objM41447a = AbstractC11606k0.m41447a(this.f35210a.keys[i11]);
            if (AbstractC11264l.m40589a(objM41447a, obj)) {
                return obj;
            }
            this.f35210a.replaceKeyInEntry(this.f35212c, obj, false);
            return objM41447a;
        }
    }

    /* renamed from: com.google.common.collect.HashBiMap$c */
    public final class C11396c extends AbstractC11400g {
        public C11396c() {
            super(HashBiMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iFindEntryByKey = HashBiMap.this.findEntryByKey(key);
                if (iFindEntryByKey != -1 && AbstractC11264l.m40589a(value, HashBiMap.this.values[iFindEntryByKey])) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.HashBiMap.AbstractC11400g
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo40846b(int i11) {
            return new C11394a(i11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iM41429d = AbstractC11595f0.m41429d(key);
            int iFindEntryByKey = HashBiMap.this.findEntryByKey(key, iM41429d);
            if (iFindEntryByKey == -1 || !AbstractC11264l.m40589a(value, HashBiMap.this.values[iFindEntryByKey])) {
                return false;
            }
            HashBiMap.this.removeEntryKeyHashKnown(iFindEntryByKey, iM41429d);
            return true;
        }
    }

    /* renamed from: com.google.common.collect.HashBiMap$d */
    public static class C11397d extends AbstractC11400g {
        public C11397d(HashBiMap hashBiMap) {
            super(hashBiMap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iFindEntryByValue = this.f35216a.findEntryByValue(key);
                if (iFindEntryByValue != -1 && AbstractC11264l.m40589a(this.f35216a.keys[iFindEntryByValue], value)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.HashBiMap.AbstractC11400g
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo40846b(int i11) {
            return new C11395b(this.f35216a, i11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iM41429d = AbstractC11595f0.m41429d(key);
            int iFindEntryByValue = this.f35216a.findEntryByValue(key, iM41429d);
            if (iFindEntryByValue == -1 || !AbstractC11264l.m40589a(this.f35216a.keys[iFindEntryByValue], value)) {
                return false;
            }
            this.f35216a.removeEntryValueHashKnown(iFindEntryByValue, iM41429d);
            return true;
        }
    }

    /* renamed from: com.google.common.collect.HashBiMap$e */
    public final class C11398e extends AbstractC11400g {
        public C11398e() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.AbstractC11400g
        /* renamed from: b */
        public Object mo40846b(int i11) {
            return AbstractC11606k0.m41447a(HashBiMap.this.keys[i11]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM41429d = AbstractC11595f0.m41429d(obj);
            int iFindEntryByKey = HashBiMap.this.findEntryByKey(obj, iM41429d);
            if (iFindEntryByKey == -1) {
                return false;
            }
            HashBiMap.this.removeEntryKeyHashKnown(iFindEntryByKey, iM41429d);
            return true;
        }
    }

    /* renamed from: com.google.common.collect.HashBiMap$f */
    public final class C11399f extends AbstractC11400g {
        public C11399f() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.AbstractC11400g
        /* renamed from: b */
        public Object mo40846b(int i11) {
            return AbstractC11606k0.m41447a(HashBiMap.this.values[i11]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM41429d = AbstractC11595f0.m41429d(obj);
            int iFindEntryByValue = HashBiMap.this.findEntryByValue(obj, iM41429d);
            if (iFindEntryByValue == -1) {
                return false;
            }
            HashBiMap.this.removeEntryValueHashKnown(iFindEntryByValue, iM41429d);
            return true;
        }
    }

    /* renamed from: com.google.common.collect.HashBiMap$g */
    public static abstract class AbstractC11400g extends AbstractSet {

        /* renamed from: a */
        public final HashBiMap f35216a;

        /* renamed from: com.google.common.collect.HashBiMap$g$a */
        public class a implements Iterator {

            /* renamed from: a */
            public int f35217a;

            /* renamed from: b */
            public int f35218b = -1;

            /* renamed from: c */
            public int f35219c;

            /* renamed from: d */
            public int f35220d;

            public a() {
                this.f35217a = AbstractC11400g.this.f35216a.firstInInsertionOrder;
                HashBiMap hashBiMap = AbstractC11400g.this.f35216a;
                this.f35219c = hashBiMap.modCount;
                this.f35220d = hashBiMap.size;
            }

            /* renamed from: a */
            public final void m40849a() {
                if (AbstractC11400g.this.f35216a.modCount != this.f35219c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m40849a();
                return this.f35217a != -2 && this.f35220d > 0;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object objMo40846b = AbstractC11400g.this.mo40846b(this.f35217a);
                this.f35218b = this.f35217a;
                this.f35217a = AbstractC11400g.this.f35216a.nextInInsertionOrder[this.f35217a];
                this.f35220d--;
                return objMo40846b;
            }

            @Override // java.util.Iterator
            public void remove() {
                m40849a();
                AbstractC11609m.m41463e(this.f35218b != -1);
                AbstractC11400g.this.f35216a.removeEntry(this.f35218b);
                int i11 = this.f35217a;
                HashBiMap hashBiMap = AbstractC11400g.this.f35216a;
                if (i11 == hashBiMap.size) {
                    this.f35217a = this.f35218b;
                }
                this.f35218b = -1;
                this.f35219c = hashBiMap.modCount;
            }
        }

        public AbstractC11400g(HashBiMap hashBiMap) {
            this.f35216a = hashBiMap;
        }

        /* renamed from: b */
        public abstract Object mo40846b(int i11);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f35216a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f35216a.size;
        }
    }

    private HashBiMap(int i11) {
        init(i11);
    }

    private int bucket(int i11) {
        return i11 & (this.hashTableKToV.length - 1);
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    private static int[] createFilledWithAbsent(int i11) {
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void deleteFromTableKToV(int i11, int i12) {
        AbstractC11267o.m40603d(i11 != -1);
        int iBucket = bucket(i12);
        int[] iArr = this.hashTableKToV;
        int i13 = iArr[iBucket];
        if (i13 == i11) {
            int[] iArr2 = this.nextInBucketKToV;
            iArr[iBucket] = iArr2[i11];
            iArr2[i11] = -1;
            return;
        }
        int i14 = this.nextInBucketKToV[i13];
        while (true) {
            int i15 = i13;
            i13 = i14;
            if (i13 == -1) {
                String strValueOf = String.valueOf(this.keys[i11]);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 32);
                sb2.append("Expected to find entry with key ");
                sb2.append(strValueOf);
                throw new AssertionError(sb2.toString());
            }
            if (i13 == i11) {
                int[] iArr3 = this.nextInBucketKToV;
                iArr3[i15] = iArr3[i11];
                iArr3[i11] = -1;
                return;
            }
            i14 = this.nextInBucketKToV[i13];
        }
    }

    private void deleteFromTableVToK(int i11, int i12) {
        AbstractC11267o.m40603d(i11 != -1);
        int iBucket = bucket(i12);
        int[] iArr = this.hashTableVToK;
        int i13 = iArr[iBucket];
        if (i13 == i11) {
            int[] iArr2 = this.nextInBucketVToK;
            iArr[iBucket] = iArr2[i11];
            iArr2[i11] = -1;
            return;
        }
        int i14 = this.nextInBucketVToK[i13];
        while (true) {
            int i15 = i13;
            i13 = i14;
            if (i13 == -1) {
                String strValueOf = String.valueOf(this.values[i11]);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 34);
                sb2.append("Expected to find entry with value ");
                sb2.append(strValueOf);
                throw new AssertionError(sb2.toString());
            }
            if (i13 == i11) {
                int[] iArr3 = this.nextInBucketVToK;
                iArr3[i15] = iArr3[i11];
                iArr3[i11] = -1;
                return;
            }
            i14 = this.nextInBucketVToK[i13];
        }
    }

    private void ensureCapacity(int i11) {
        int[] iArr = this.nextInBucketKToV;
        if (iArr.length < i11) {
            int iM40882e = ImmutableCollection.AbstractC11405b.m40882e(iArr.length, i11);
            this.keys = (K[]) Arrays.copyOf(this.keys, iM40882e);
            this.values = (V[]) Arrays.copyOf(this.values, iM40882e);
            this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, iM40882e);
            this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, iM40882e);
            this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, iM40882e);
            this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, iM40882e);
        }
        if (this.hashTableKToV.length < i11) {
            int iM41426a = AbstractC11595f0.m41426a(i11, 1.0d);
            this.hashTableKToV = createFilledWithAbsent(iM41426a);
            this.hashTableVToK = createFilledWithAbsent(iM41426a);
            for (int i12 = 0; i12 < this.size; i12++) {
                int iBucket = bucket(AbstractC11595f0.m41429d(this.keys[i12]));
                int[] iArr2 = this.nextInBucketKToV;
                int[] iArr3 = this.hashTableKToV;
                iArr2[i12] = iArr3[iBucket];
                iArr3[iBucket] = i12;
                int iBucket2 = bucket(AbstractC11595f0.m41429d(this.values[i12]));
                int[] iArr4 = this.nextInBucketVToK;
                int[] iArr5 = this.hashTableVToK;
                iArr4[i12] = iArr5[iBucket2];
                iArr5[iBucket2] = i12;
            }
        }
    }

    private static int[] expandAndFillWithAbsent(int[] iArr, int i11) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
        Arrays.fill(iArrCopyOf, length, i11, -1);
        return iArrCopyOf;
    }

    private void insertIntoTableKToV(int i11, int i12) {
        AbstractC11267o.m40603d(i11 != -1);
        int iBucket = bucket(i12);
        int[] iArr = this.nextInBucketKToV;
        int[] iArr2 = this.hashTableKToV;
        iArr[i11] = iArr2[iBucket];
        iArr2[iBucket] = i11;
    }

    private void insertIntoTableVToK(int i11, int i12) {
        AbstractC11267o.m40603d(i11 != -1);
        int iBucket = bucket(i12);
        int[] iArr = this.nextInBucketVToK;
        int[] iArr2 = this.hashTableVToK;
        iArr[i11] = iArr2[iBucket];
        iArr2[iBucket] = i11;
    }

    private void moveEntryToIndex(int i11, int i12) {
        int i13;
        int i14;
        if (i11 == i12) {
            return;
        }
        int i15 = this.prevInInsertionOrder[i11];
        int i16 = this.nextInInsertionOrder[i11];
        setSucceeds(i15, i12);
        setSucceeds(i12, i16);
        K[] kArr = this.keys;
        K k11 = kArr[i11];
        V[] vArr = this.values;
        V v11 = vArr[i11];
        kArr[i12] = k11;
        vArr[i12] = v11;
        int iBucket = bucket(AbstractC11595f0.m41429d(k11));
        int[] iArr = this.hashTableKToV;
        int i17 = iArr[iBucket];
        if (i17 == i11) {
            iArr[iBucket] = i12;
        } else {
            int i18 = this.nextInBucketKToV[i17];
            while (true) {
                i13 = i17;
                i17 = i18;
                if (i17 == i11) {
                    break;
                } else {
                    i18 = this.nextInBucketKToV[i17];
                }
            }
            this.nextInBucketKToV[i13] = i12;
        }
        int[] iArr2 = this.nextInBucketKToV;
        iArr2[i12] = iArr2[i11];
        iArr2[i11] = -1;
        int iBucket2 = bucket(AbstractC11595f0.m41429d(v11));
        int[] iArr3 = this.hashTableVToK;
        int i19 = iArr3[iBucket2];
        if (i19 == i11) {
            iArr3[iBucket2] = i12;
        } else {
            int i21 = this.nextInBucketVToK[i19];
            while (true) {
                i14 = i19;
                i19 = i21;
                if (i19 == i11) {
                    break;
                } else {
                    i21 = this.nextInBucketVToK[i19];
                }
            }
            this.nextInBucketVToK[i14] = i12;
        }
        int[] iArr4 = this.nextInBucketVToK;
        iArr4[i12] = iArr4[i11];
        iArr4[i11] = -1;
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iM41546h = AbstractC11624t0.m41546h(objectInputStream);
        init(16);
        AbstractC11624t0.m41541c(this, objectInputStream, iM41546h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceKeyInEntry(int i11, @ParametricNullness K k11, boolean z11) {
        int i12;
        AbstractC11267o.m40603d(i11 != -1);
        int iM41429d = AbstractC11595f0.m41429d(k11);
        int iFindEntryByKey = findEntryByKey(k11, iM41429d);
        int i13 = this.lastInInsertionOrder;
        if (iFindEntryByKey == -1) {
            i12 = -2;
        } else {
            if (!z11) {
                String strValueOf = String.valueOf(k11);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 28);
                sb2.append("Key already present in map: ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
            i13 = this.prevInInsertionOrder[iFindEntryByKey];
            i12 = this.nextInInsertionOrder[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iM41429d);
            if (i11 == this.size) {
                i11 = iFindEntryByKey;
            }
        }
        if (i13 == i11) {
            i13 = this.prevInInsertionOrder[i11];
        } else if (i13 == this.size) {
            i13 = iFindEntryByKey;
        }
        if (i12 == i11) {
            iFindEntryByKey = this.nextInInsertionOrder[i11];
        } else if (i12 != this.size) {
            iFindEntryByKey = i12;
        }
        setSucceeds(this.prevInInsertionOrder[i11], this.nextInInsertionOrder[i11]);
        deleteFromTableKToV(i11, AbstractC11595f0.m41429d(this.keys[i11]));
        this.keys[i11] = k11;
        insertIntoTableKToV(i11, AbstractC11595f0.m41429d(k11));
        setSucceeds(i13, i11);
        setSucceeds(i11, iFindEntryByKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceValueInEntry(int i11, @ParametricNullness V v11, boolean z11) {
        AbstractC11267o.m40603d(i11 != -1);
        int iM41429d = AbstractC11595f0.m41429d(v11);
        int iFindEntryByValue = findEntryByValue(v11, iM41429d);
        if (iFindEntryByValue != -1) {
            if (!z11) {
                String strValueOf = String.valueOf(v11);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 30);
                sb2.append("Value already present in map: ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
            removeEntryValueHashKnown(iFindEntryByValue, iM41429d);
            if (i11 == this.size) {
                i11 = iFindEntryByValue;
            }
        }
        deleteFromTableVToK(i11, AbstractC11595f0.m41429d(this.values[i11]));
        this.values[i11] = v11;
        insertIntoTableVToK(i11, iM41429d);
    }

    private void setSucceeds(int i11, int i12) {
        if (i11 == -2) {
            this.firstInInsertionOrder = i12;
        } else {
            this.nextInInsertionOrder[i11] = i12;
        }
        if (i12 == -2) {
            this.lastInInsertionOrder = i11;
        } else {
            this.prevInInsertionOrder[i12] = i11;
        }
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        AbstractC11624t0.m41547i(this, objectOutputStream);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.hashTableKToV, -1);
        Arrays.fill(this.hashTableVToK, -1);
        Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        return findEntryByKey(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        return findEntryByValue(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C11396c c11396c = new C11396c();
        this.entrySet = c11396c;
        return c11396c;
    }

    public int findEntry(@CheckForNull Object obj, int i11, int[] iArr, int[] iArr2, Object[] objArr) {
        int i12 = iArr[bucket(i11)];
        while (i12 != -1) {
            if (AbstractC11264l.m40589a(objArr[i12], obj)) {
                return i12;
            }
            i12 = iArr2[i12];
        }
        return -1;
    }

    public int findEntryByKey(@CheckForNull Object obj) {
        return findEntryByKey(obj, AbstractC11595f0.m41429d(obj));
    }

    public int findEntryByValue(@CheckForNull Object obj) {
        return findEntryByValue(obj, AbstractC11595f0.m41429d(obj));
    }

    @Override // com.google.common.collect.InterfaceC11605k
    @CanIgnoreReturnValue
    @CheckForNull
    public V forcePut(@ParametricNullness K k11, @ParametricNullness V v11) {
        return put(k11, v11, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object obj) {
        int iFindEntryByKey = findEntryByKey(obj);
        if (iFindEntryByKey == -1) {
            return null;
        }
        return this.values[iFindEntryByKey];
    }

    @CheckForNull
    public K getInverse(@CheckForNull Object obj) {
        int iFindEntryByValue = findEntryByValue(obj);
        if (iFindEntryByValue == -1) {
            return null;
        }
        return this.keys[iFindEntryByValue];
    }

    public void init(int i11) {
        AbstractC11609m.m41460b(i11, "expectedSize");
        int iM41426a = AbstractC11595f0.m41426a(i11, 1.0d);
        this.size = 0;
        this.keys = (K[]) new Object[i11];
        this.values = (V[]) new Object[i11];
        this.hashTableKToV = createFilledWithAbsent(iM41426a);
        this.hashTableVToK = createFilledWithAbsent(iM41426a);
        this.nextInBucketKToV = createFilledWithAbsent(i11);
        this.nextInBucketVToK = createFilledWithAbsent(i11);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = createFilledWithAbsent(i11);
        this.nextInInsertionOrder = createFilledWithAbsent(i11);
    }

    @Override // com.google.common.collect.InterfaceC11605k
    public InterfaceC11605k inverse() {
        InterfaceC11605k interfaceC11605k = this.inverse;
        if (interfaceC11605k != null) {
            return interfaceC11605k;
        }
        Inverse inverse = new Inverse(this);
        this.inverse = inverse;
        return inverse;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        C11398e c11398e = new C11398e();
        this.keySet = c11398e;
        return c11398e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K k11, @ParametricNullness V v11) {
        return put(k11, v11, false);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public K putInverse(@ParametricNullness V v11, @ParametricNullness K k11, boolean z11) {
        int iM41429d = AbstractC11595f0.m41429d(v11);
        int iFindEntryByValue = findEntryByValue(v11, iM41429d);
        if (iFindEntryByValue != -1) {
            K k12 = this.keys[iFindEntryByValue];
            if (AbstractC11264l.m40589a(k12, k11)) {
                return k11;
            }
            replaceKeyInEntry(iFindEntryByValue, k11, z11);
            return k12;
        }
        int i11 = this.lastInInsertionOrder;
        int iM41429d2 = AbstractC11595f0.m41429d(k11);
        int iFindEntryByKey = findEntryByKey(k11, iM41429d2);
        if (!z11) {
            AbstractC11267o.m40610k(iFindEntryByKey == -1, "Key already present: %s", k11);
        } else if (iFindEntryByKey != -1) {
            i11 = this.prevInInsertionOrder[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iM41429d2);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i12 = this.size;
        kArr[i12] = k11;
        this.values[i12] = v11;
        insertIntoTableKToV(i12, iM41429d2);
        insertIntoTableVToK(this.size, iM41429d);
        int i13 = i11 == -2 ? this.firstInInsertionOrder : this.nextInInsertionOrder[i11];
        setSucceeds(i11, this.size);
        setSucceeds(this.size, i13);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object obj) {
        int iM41429d = AbstractC11595f0.m41429d(obj);
        int iFindEntryByKey = findEntryByKey(obj, iM41429d);
        if (iFindEntryByKey == -1) {
            return null;
        }
        V v11 = this.values[iFindEntryByKey];
        removeEntryKeyHashKnown(iFindEntryByKey, iM41429d);
        return v11;
    }

    public void removeEntry(int i11) {
        removeEntryKeyHashKnown(i11, AbstractC11595f0.m41429d(this.keys[i11]));
    }

    public void removeEntryKeyHashKnown(int i11, int i12) {
        removeEntry(i11, i12, AbstractC11595f0.m41429d(this.values[i11]));
    }

    public void removeEntryValueHashKnown(int i11, int i12) {
        removeEntry(i11, AbstractC11595f0.m41429d(this.keys[i11]), i12);
    }

    @CheckForNull
    public K removeInverse(@CheckForNull Object obj) {
        int iM41429d = AbstractC11595f0.m41429d(obj);
        int iFindEntryByValue = findEntryByValue(obj, iM41429d);
        if (iFindEntryByValue == -1) {
            return null;
        }
        K k11 = this.keys[iFindEntryByValue];
        removeEntryValueHashKnown(iFindEntryByValue, iM41429d);
        return k11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public static <K, V> HashBiMap<K, V> create(int i11) {
        return new HashBiMap<>(i11);
    }

    private void removeEntry(int i11, int i12, int i13) {
        AbstractC11267o.m40603d(i11 != -1);
        deleteFromTableKToV(i11, i12);
        deleteFromTableVToK(i11, i13);
        setSucceeds(this.prevInInsertionOrder[i11], this.nextInInsertionOrder[i11]);
        moveEntryToIndex(this.size - 1, i11);
        K[] kArr = this.keys;
        int i14 = this.size;
        kArr[i14 - 1] = null;
        this.values[i14 - 1] = null;
        this.size = i14 - 1;
        this.modCount++;
    }

    public int findEntryByKey(@CheckForNull Object obj, int i11) {
        return findEntry(obj, i11, this.hashTableKToV, this.nextInBucketKToV, this.keys);
    }

    public int findEntryByValue(@CheckForNull Object obj, int i11) {
        return findEntry(obj, i11, this.hashTableVToK, this.nextInBucketVToK, this.values);
    }

    @CheckForNull
    public V put(@ParametricNullness K k11, @ParametricNullness V v11, boolean z11) {
        int iM41429d = AbstractC11595f0.m41429d(k11);
        int iFindEntryByKey = findEntryByKey(k11, iM41429d);
        if (iFindEntryByKey != -1) {
            V v12 = this.values[iFindEntryByKey];
            if (AbstractC11264l.m40589a(v12, v11)) {
                return v11;
            }
            replaceValueInEntry(iFindEntryByKey, v11, z11);
            return v12;
        }
        int iM41429d2 = AbstractC11595f0.m41429d(v11);
        int iFindEntryByValue = findEntryByValue(v11, iM41429d2);
        if (!z11) {
            AbstractC11267o.m40610k(iFindEntryByValue == -1, "Value already present: %s", v11);
        } else if (iFindEntryByValue != -1) {
            removeEntryValueHashKnown(iFindEntryByValue, iM41429d2);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i11 = this.size;
        kArr[i11] = k11;
        this.values[i11] = v11;
        insertIntoTableKToV(i11, iM41429d);
        insertIntoTableVToK(this.size, iM41429d2);
        setSucceeds(this.lastInInsertionOrder, this.size);
        setSucceeds(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        C11399f c11399f = new C11399f();
        this.valueSet = c11399f;
        return c11399f;
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> hashBiMapCreate = create(map.size());
        hashBiMapCreate.putAll(map);
        return hashBiMapCreate;
    }
}
