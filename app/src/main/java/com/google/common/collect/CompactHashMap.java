package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {

    @VisibleForTesting
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    private static final Object NOT_FOUND = new Object();

    @VisibleForTesting
    @CheckForNull
    transient int[] entries;

    @CheckForNull
    private transient Set<Map.Entry<K, V>> entrySetView;

    @CheckForNull
    private transient Set<K> keySetView;

    @VisibleForTesting
    @CheckForNull
    transient Object[] keys;
    private transient int metadata;
    private transient int size;

    @CheckForNull
    private transient Object table;

    @VisibleForTesting
    @CheckForNull
    transient Object[] values;

    @CheckForNull
    private transient Collection<V> valuesView;

    /* renamed from: com.google.common.collect.CompactHashMap$a */
    public class C11372a extends AbstractC11376e {
        public C11372a() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.AbstractC11376e
        /* renamed from: b */
        public Object mo40826b(int i11) {
            return CompactHashMap.this.key(i11);
        }
    }

    /* renamed from: com.google.common.collect.CompactHashMap$b */
    public class C11373b extends AbstractC11376e {
        public C11373b() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.AbstractC11376e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo40826b(int i11) {
            return new C11378g(i11);
        }
    }

    /* renamed from: com.google.common.collect.CompactHashMap$c */
    public class C11374c extends AbstractC11376e {
        public C11374c() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.AbstractC11376e
        /* renamed from: b */
        public Object mo40826b(int i11) {
            return CompactHashMap.this.value(i11);
        }
    }

    /* renamed from: com.google.common.collect.CompactHashMap$d */
    public class C11375d extends AbstractSet {
        public C11375d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iIndexOf = CompactHashMap.this.indexOf(entry.getKey());
                if (iIndexOf != -1 && AbstractC11264l.m40589a(CompactHashMap.this.value(iIndexOf), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return CompactHashMap.this.entrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iHashTableMask;
            int iM41510f;
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (CompactHashMap.this.needsAllocArrays() || (iM41510f = AbstractC11613o.m41510f(entry.getKey(), entry.getValue(), (iHashTableMask = CompactHashMap.this.hashTableMask()), CompactHashMap.this.requireTable(), CompactHashMap.this.requireEntries(), CompactHashMap.this.requireKeys(), CompactHashMap.this.requireValues())) == -1) {
                return false;
            }
            CompactHashMap.this.moveLastEntry(iM41510f, iHashTableMask);
            CompactHashMap.access$1210(CompactHashMap.this);
            CompactHashMap.this.incrementModCount();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    /* renamed from: com.google.common.collect.CompactHashMap$f */
    public class C11377f extends AbstractSet {
        public C11377f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return CompactHashMap.this.keySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().remove(obj) : CompactHashMap.this.removeHelper(obj) != CompactHashMap.NOT_FOUND;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    /* renamed from: com.google.common.collect.CompactHashMap$g */
    public final class C11378g extends AbstractC11582b {

        /* renamed from: a */
        public final Object f35180a;

        /* renamed from: b */
        public int f35181b;

        public C11378g(int i11) {
            this.f35180a = CompactHashMap.this.key(i11);
            this.f35181b = i11;
        }

        /* renamed from: a */
        public final void m40830a() {
            int i11 = this.f35181b;
            if (i11 == -1 || i11 >= CompactHashMap.this.size() || !AbstractC11264l.m40589a(this.f35180a, CompactHashMap.this.key(this.f35181b))) {
                this.f35181b = CompactHashMap.this.indexOf(this.f35180a);
            }
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getKey() {
            return this.f35180a;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getValue() {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return AbstractC11606k0.m41447a(mapDelegateOrNull.get(this.f35180a));
            }
            m40830a();
            int i11 = this.f35181b;
            return i11 == -1 ? AbstractC11606k0.m41448b() : CompactHashMap.this.value(i11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object setValue(Object obj) {
            Map mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != 0) {
                return AbstractC11606k0.m41447a(mapDelegateOrNull.put(this.f35180a, obj));
            }
            m40830a();
            int i11 = this.f35181b;
            if (i11 == -1) {
                CompactHashMap.this.put(this.f35180a, obj);
                return AbstractC11606k0.m41448b();
            }
            Object objValue = CompactHashMap.this.value(i11);
            CompactHashMap.this.setValue(this.f35181b, obj);
            return objValue;
        }
    }

    /* renamed from: com.google.common.collect.CompactHashMap$h */
    public class C11379h extends AbstractCollection {
        public C11379h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return CompactHashMap.this.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    public CompactHashMap() {
        init(3);
    }

    public static /* synthetic */ int access$1210(CompactHashMap compactHashMap) {
        int i11 = compactHashMap.size;
        compactHashMap.size = i11 - 1;
        return i11;
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i11) {
        return new CompactHashMap<>(i11);
    }

    private int entry(int i11) {
        return requireEntries()[i11];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int indexOf(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iM41429d = AbstractC11595f0.m41429d(obj);
        int iHashTableMask = hashTableMask();
        int iM41512h = AbstractC11613o.m41512h(requireTable(), iM41429d & iHashTableMask);
        if (iM41512h == 0) {
            return -1;
        }
        int iM41506b = AbstractC11613o.m41506b(iM41429d, iHashTableMask);
        do {
            int i11 = iM41512h - 1;
            int iEntry = entry(i11);
            if (AbstractC11613o.m41506b(iEntry, iHashTableMask) == iM41506b && AbstractC11264l.m40589a(obj, key(i11))) {
                return i11;
            }
            iM41512h = AbstractC11613o.m41507c(iEntry, iHashTableMask);
        } while (iM41512h != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K key(int i11) {
        return (K) requireKeys()[i11];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i11 = objectInputStream.readInt();
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(25);
            sb2.append("Invalid size: ");
            sb2.append(i11);
            throw new InvalidObjectException(sb2.toString());
        }
        init(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object removeHelper(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return NOT_FOUND;
        }
        int iHashTableMask = hashTableMask();
        int iM41510f = AbstractC11613o.m41510f(obj, null, iHashTableMask, requireTable(), requireEntries(), requireKeys(), null);
        if (iM41510f == -1) {
            return NOT_FOUND;
        }
        V vValue = value(iM41510f);
        moveLastEntry(iM41510f, iHashTableMask);
        this.size--;
        incrementModCount();
        return vValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] requireKeys() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object requireTable() {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] requireValues() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void resizeMeMaybe(int i11) {
        int iMin;
        int length = requireEntries().length;
        if (i11 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        resizeEntries(iMin);
    }

    @CanIgnoreReturnValue
    private int resizeTable(int i11, int i12, int i13, int i14) {
        Object objM41505a = AbstractC11613o.m41505a(i12);
        int i15 = i12 - 1;
        if (i14 != 0) {
            AbstractC11613o.m41513i(objM41505a, i13 & i15, i14 + 1);
        }
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        for (int i16 = 0; i16 <= i11; i16++) {
            int iM41512h = AbstractC11613o.m41512h(objRequireTable, i16);
            while (iM41512h != 0) {
                int i17 = iM41512h - 1;
                int i18 = iArrRequireEntries[i17];
                int iM41506b = AbstractC11613o.m41506b(i18, i11) | i16;
                int i19 = iM41506b & i15;
                int iM41512h2 = AbstractC11613o.m41512h(objM41505a, i19);
                AbstractC11613o.m41513i(objM41505a, i19, iM41512h);
                iArrRequireEntries[i17] = AbstractC11613o.m41508d(iM41506b, iM41512h2, i15);
                iM41512h = AbstractC11613o.m41507c(i18, i11);
            }
        }
        this.table = objM41505a;
        setHashTableMask(i15);
        return i15;
    }

    private void setEntry(int i11, int i12) {
        requireEntries()[i11] = i12;
    }

    private void setHashTableMask(int i11) {
        this.metadata = AbstractC11613o.m41508d(this.metadata, 32 - Integer.numberOfLeadingZeros(i11), 31);
    }

    private void setKey(int i11, K k11) {
        requireKeys()[i11] = k11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(int i11, V v11) {
        requireValues()[i11] = v11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V value(int i11) {
        return (V) requireValues()[i11];
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map.Entry<K, V> next = itEntrySetIterator.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public void accessEntry(int i11) {
    }

    public int adjustAfterRemove(int i11, int i12) {
        return i11 - 1;
    }

    @CanIgnoreReturnValue
    public int allocArrays() {
        AbstractC11267o.m40621v(needsAllocArrays(), "Arrays already allocated");
        int i11 = this.metadata;
        int iM41514j = AbstractC11613o.m41514j(i11);
        this.table = AbstractC11613o.m41505a(iM41514j);
        setHashTableMask(iM41514j - 1);
        this.entries = new int[i11];
        this.keys = new Object[i11];
        this.values = new Object[i11];
        return i11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.metadata = Ints.m41721e(size(), 3, 1073741823);
            mapDelegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireKeys(), 0, this.size, (Object) null);
        Arrays.fill(requireValues(), 0, this.size, (Object) null);
        AbstractC11613o.m41511g(requireTable());
        Arrays.fill(requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.containsKey(obj) : indexOf(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i11 = 0; i11 < this.size; i11++) {
            if (AbstractC11264l.m40589a(obj, value(i11))) {
                return true;
            }
        }
        return false;
    }

    @VisibleForTesting
    @CanIgnoreReturnValue
    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(key(iFirstEntryIndex), value(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    public Set<Map.Entry<K, V>> createEntrySet() {
        return new C11375d();
    }

    public Map<K, V> createHashFloodingResistantDelegate(int i11) {
        return new LinkedHashMap(i11, 1.0f);
    }

    public Set<K> createKeySet() {
        return new C11377f();
    }

    public Collection<V> createValues() {
        return new C11379h();
    }

    @VisibleForTesting
    @CheckForNull
    public Map<K, V> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySetView;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
        this.entrySetView = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new C11373b();
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        accessEntry(iIndexOf);
        return value(iIndexOf);
    }

    public int getSuccessor(int i11) {
        int i12 = i11 + 1;
        if (i12 < this.size) {
            return i12;
        }
        return -1;
    }

    public void incrementModCount() {
        this.metadata += 32;
    }

    public void init(int i11) {
        AbstractC11267o.m40604e(i11 >= 0, "Expected size must be >= 0");
        this.metadata = Ints.m41721e(i11, 1, 1073741823);
    }

    public void insertEntry(int i11, @ParametricNullness K k11, @ParametricNullness V v11, int i12, int i13) {
        setEntry(i11, AbstractC11613o.m41508d(i12, 0, i13));
        setKey(i11, k11);
        setValue(i11, v11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySetView;
        if (set != null) {
            return set;
        }
        Set<K> setCreateKeySet = createKeySet();
        this.keySetView = setCreateKeySet;
        return setCreateKeySet;
    }

    public Iterator<K> keySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new C11372a();
    }

    public void moveLastEntry(int i11, int i12) {
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int size = size();
        int i13 = size - 1;
        if (i11 >= i13) {
            objArrRequireKeys[i11] = null;
            objArrRequireValues[i11] = null;
            iArrRequireEntries[i11] = 0;
            return;
        }
        Object obj = objArrRequireKeys[i13];
        objArrRequireKeys[i11] = obj;
        objArrRequireValues[i11] = objArrRequireValues[i13];
        objArrRequireKeys[i13] = null;
        objArrRequireValues[i13] = null;
        iArrRequireEntries[i11] = iArrRequireEntries[i13];
        iArrRequireEntries[i13] = 0;
        int iM41429d = AbstractC11595f0.m41429d(obj) & i12;
        int iM41512h = AbstractC11613o.m41512h(objRequireTable, iM41429d);
        if (iM41512h == size) {
            AbstractC11613o.m41513i(objRequireTable, iM41429d, i11 + 1);
            return;
        }
        while (true) {
            int i14 = iM41512h - 1;
            int i15 = iArrRequireEntries[i14];
            int iM41507c = AbstractC11613o.m41507c(i15, i12);
            if (iM41507c == size) {
                iArrRequireEntries[i14] = AbstractC11613o.m41508d(i15, i11 + 1, i12);
                return;
            }
            iM41512h = iM41507c;
        }
    }

    @VisibleForTesting
    public boolean needsAllocArrays() {
        return this.table == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K k11, @ParametricNullness V v11) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(k11, v11);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int i11 = this.size;
        int i12 = i11 + 1;
        int iM41429d = AbstractC11595f0.m41429d(k11);
        int iHashTableMask = hashTableMask();
        int i13 = iM41429d & iHashTableMask;
        int iM41512h = AbstractC11613o.m41512h(requireTable(), i13);
        if (iM41512h != 0) {
            int iM41506b = AbstractC11613o.m41506b(iM41429d, iHashTableMask);
            int i14 = 0;
            while (true) {
                int i15 = iM41512h - 1;
                int i16 = iArrRequireEntries[i15];
                if (AbstractC11613o.m41506b(i16, iHashTableMask) == iM41506b && AbstractC11264l.m40589a(k11, objArrRequireKeys[i15])) {
                    V v12 = (V) objArrRequireValues[i15];
                    objArrRequireValues[i15] = v11;
                    accessEntry(i15);
                    return v12;
                }
                int iM41507c = AbstractC11613o.m41507c(i16, iHashTableMask);
                i14++;
                if (iM41507c != 0) {
                    k11 = k11;
                    v11 = v11;
                    iM41512h = iM41507c;
                } else {
                    if (i14 >= 9) {
                        return convertToHashFloodingResistantImplementation().put(k11, v11);
                    }
                    if (i12 > iHashTableMask) {
                        iHashTableMask = resizeTable(iHashTableMask, AbstractC11613o.m41509e(iHashTableMask), iM41429d, i11);
                    } else {
                        iArrRequireEntries[i15] = AbstractC11613o.m41508d(i16, i12, iHashTableMask);
                    }
                }
            }
        } else if (i12 > iHashTableMask) {
            iHashTableMask = resizeTable(iHashTableMask, AbstractC11613o.m41509e(iHashTableMask), iM41429d, i11);
        } else {
            AbstractC11613o.m41513i(requireTable(), i13, i12);
        }
        int i17 = iHashTableMask;
        resizeMeMaybe(i12);
        insertEntry(i11, k11, v11, iM41429d, i17);
        this.size = i12;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        V v11 = (V) removeHelper(obj);
        if (v11 == NOT_FOUND) {
            return null;
        }
        return v11;
    }

    public void resizeEntries(int i11) {
        this.entries = Arrays.copyOf(requireEntries(), i11);
        this.keys = Arrays.copyOf(requireKeys(), i11);
        this.values = Arrays.copyOf(requireValues(), i11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.size;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.table = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i11 = this.size;
        if (i11 < requireEntries().length) {
            resizeEntries(i11);
        }
        int iM41514j = AbstractC11613o.m41514j(i11);
        int iHashTableMask = hashTableMask();
        if (iM41514j < iHashTableMask) {
            resizeTable(iHashTableMask, iM41514j, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.valuesView;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.valuesView = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<V> valuesIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new C11374c();
    }

    public CompactHashMap(int i11) {
        init(i11);
    }

    /* renamed from: com.google.common.collect.CompactHashMap$e */
    public abstract class AbstractC11376e implements Iterator {

        /* renamed from: a */
        public int f35175a;

        /* renamed from: b */
        public int f35176b;

        /* renamed from: c */
        public int f35177c;

        public AbstractC11376e() {
            this.f35175a = CompactHashMap.this.metadata;
            this.f35176b = CompactHashMap.this.firstEntryIndex();
            this.f35177c = -1;
        }

        /* renamed from: a */
        public final void m40828a() {
            if (CompactHashMap.this.metadata != this.f35175a) {
                throw new ConcurrentModificationException();
            }
        }

        /* renamed from: b */
        public abstract Object mo40826b(int i11);

        /* renamed from: c */
        public void m40829c() {
            this.f35175a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35176b >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            m40828a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i11 = this.f35176b;
            this.f35177c = i11;
            Object objMo40826b = mo40826b(i11);
            this.f35176b = CompactHashMap.this.getSuccessor(this.f35176b);
            return objMo40826b;
        }

        @Override // java.util.Iterator
        public void remove() {
            m40828a();
            AbstractC11609m.m41463e(this.f35177c >= 0);
            m40829c();
            CompactHashMap compactHashMap = CompactHashMap.this;
            compactHashMap.remove(compactHashMap.key(this.f35177c));
            this.f35176b = CompactHashMap.this.adjustAfterRemove(this.f35176b, this.f35177c);
            this.f35177c = -1;
        }

        public /* synthetic */ AbstractC11376e(CompactHashMap compactHashMap, C11372a c11372a) {
            this();
        }
    }
}
