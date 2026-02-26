package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ImmutableCollection;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import javax.annotation.CheckForNull;
import p315j$.util.Map;
import p315j$.util.Objects;

@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
/* loaded from: classes.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable, p315j$.util.Map {
    static final Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Map.Entry[0];

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableSet<Map.Entry<K, V>> entrySet;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableSet<K> keySet;

    @CheckForNull
    @LazyInit
    private transient ImmutableSetMultimap<K, V> multimapView;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableCollection<V> values;

    /* loaded from: classes5.dex */
    public static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        @Override // com.google.common.collect.ImmutableMap
        public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
            return new ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.1EntrySetImpl
                @Override // com.google.common.collect.ImmutableMapEntrySet
                public ImmutableMap<K, V> map() {
                    return IteratorBasedImmutableMap.this;
                }

                @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
                public AbstractC11593e1 iterator() {
                    return IteratorBasedImmutableMap.this.entryIterator();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableMap
        public ImmutableSet<K> createKeySet() {
            return new ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        public ImmutableCollection<V> createValues() {
            return new ImmutableMapValues(this);
        }

        public abstract AbstractC11593e1 entryIterator();

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    /* loaded from: classes5.dex */
    public final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {

        /* renamed from: com.google.common.collect.ImmutableMap$MapViewOfValuesAsSingletonSets$a */
        public class C11411a extends AbstractC11593e1 {

            /* renamed from: a */
            public final /* synthetic */ Iterator f35227a;

            /* renamed from: com.google.common.collect.ImmutableMap$MapViewOfValuesAsSingletonSets$a$a */
            public class a extends AbstractC11582b {

                /* renamed from: a */
                public final /* synthetic */ Map.Entry f35228a;

                public a(C11411a c11411a, Map.Entry entry) {
                    this.f35228a = entry;
                }

                @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public ImmutableSet getValue() {
                    return ImmutableSet.m40966of(this.f35228a.getValue());
                }

                @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
                public Object getKey() {
                    return this.f35228a.getKey();
                }
            }

            public C11411a(MapViewOfValuesAsSingletonSets mapViewOfValuesAsSingletonSets, Iterator it) {
                this.f35227a = it;
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return new a(this, (Map.Entry) this.f35227a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f35227a.hasNext();
            }
        }

        private MapViewOfValuesAsSingletonSets() {
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(@CheckForNull Object obj) {
            return ImmutableMap.this.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        public ImmutableSet<K> createKeySet() {
            return ImmutableMap.this.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        public AbstractC11593e1 entryIterator() {
            return new C11411a(this, ImmutableMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return ImmutableMap.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap
        public boolean isHashCodeFast() {
            return ImmutableMap.this.isHashCodeFast();
        }

        @Override // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return ImmutableMap.this.isPartialView();
        }

        @Override // java.util.Map
        public int size() {
            return ImmutableMap.this.size();
        }

        public /* synthetic */ MapViewOfValuesAsSingletonSets(ImmutableMap immutableMap, C11412a c11412a) {
            this();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        @CheckForNull
        public ImmutableSet<V> get(@CheckForNull Object obj) {
            Object obj2 = ImmutableMap.this.get(obj);
            if (obj2 == null) {
                return null;
            }
            return ImmutableSet.m40966of(obj2);
        }
    }

    /* loaded from: classes5.dex */
    public static class SerializedForm<K, V> implements Serializable {
        private static final boolean USE_LEGACY_SERIALIZATION = true;
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        public SerializedForm(ImmutableMap<K, V> immutableMap) {
            Object[] objArr = new Object[immutableMap.size()];
            Object[] objArr2 = new Object[immutableMap.size()];
            AbstractC11593e1 it = immutableMap.entrySet().iterator();
            int i11 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i11] = entry.getKey();
                objArr2[i11] = entry.getValue();
                i11++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        public final Object legacyReadResolve() {
            Object[] objArr = (Object[]) this.keys;
            Object[] objArr2 = (Object[]) this.values;
            C11413b c11413bMakeBuilder = makeBuilder(objArr.length);
            for (int i11 = 0; i11 < objArr.length; i11++) {
                c11413bMakeBuilder.mo40863d(objArr[i11], objArr2[i11]);
            }
            return c11413bMakeBuilder.mo40861a();
        }

        public C11413b makeBuilder(int i11) {
            return new C11413b(i11);
        }

        public final Object readResolve() {
            Object obj = this.keys;
            if (!(obj instanceof ImmutableSet)) {
                return legacyReadResolve();
            }
            ImmutableSet immutableSet = (ImmutableSet) obj;
            ImmutableCollection immutableCollection = (ImmutableCollection) this.values;
            C11413b c11413bMakeBuilder = makeBuilder(immutableSet.size());
            AbstractC11593e1 it = immutableSet.iterator();
            AbstractC11593e1 it2 = immutableCollection.iterator();
            while (it.hasNext()) {
                c11413bMakeBuilder.mo40863d(it.next(), it2.next());
            }
            return c11413bMakeBuilder.mo40861a();
        }
    }

    /* renamed from: com.google.common.collect.ImmutableMap$a */
    /* loaded from: classes5.dex */
    public class C11412a extends AbstractC11593e1 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC11593e1 f35229a;

        public C11412a(ImmutableMap immutableMap, AbstractC11593e1 abstractC11593e1) {
            this.f35229a = abstractC11593e1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35229a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return ((Map.Entry) this.f35229a.next()).getKey();
        }
    }

    /* renamed from: com.google.common.collect.ImmutableMap$b */
    /* loaded from: classes5.dex */
    public static class C11413b {

        /* renamed from: a */
        public Comparator f35230a;

        /* renamed from: b */
        public Object[] f35231b;

        /* renamed from: c */
        public int f35232c;

        /* renamed from: d */
        public boolean f35233d;

        public C11413b() {
            this(4);
        }

        /* renamed from: c */
        private void m40928c(int i11) {
            int i12 = i11 * 2;
            Object[] objArr = this.f35231b;
            if (i12 > objArr.length) {
                this.f35231b = Arrays.copyOf(objArr, ImmutableCollection.AbstractC11405b.m40882e(objArr.length, i12));
                this.f35233d = false;
            }
        }

        /* renamed from: a */
        public ImmutableMap mo40861a() {
            return mo40862b();
        }

        /* renamed from: b */
        public ImmutableMap mo40862b() {
            m40929h();
            this.f35233d = true;
            return RegularImmutableMap.create(this.f35232c, this.f35231b);
        }

        /* renamed from: d */
        public C11413b mo40863d(Object obj, Object obj2) {
            m40928c(this.f35232c + 1);
            AbstractC11609m.m41459a(obj, obj2);
            Object[] objArr = this.f35231b;
            int i11 = this.f35232c;
            objArr[i11 * 2] = obj;
            objArr[(i11 * 2) + 1] = obj2;
            this.f35232c = i11 + 1;
            return this;
        }

        /* renamed from: e */
        public C11413b mo40864e(Map.Entry entry) {
            return mo40863d(entry.getKey(), entry.getValue());
        }

        /* renamed from: f */
        public C11413b mo40865f(Iterable iterable) {
            if (iterable instanceof Collection) {
                m40928c(this.f35232c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo40864e((Map.Entry) it.next());
            }
            return this;
        }

        /* renamed from: g */
        public C11413b mo40866g(Map map) {
            return mo40865f(map.entrySet());
        }

        /* renamed from: h */
        public void m40929h() {
            int i11;
            if (this.f35230a != null) {
                if (this.f35233d) {
                    this.f35231b = Arrays.copyOf(this.f35231b, this.f35232c * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.f35232c];
                int i12 = 0;
                while (true) {
                    i11 = this.f35232c;
                    if (i12 >= i11) {
                        break;
                    }
                    int i13 = i12 * 2;
                    Object obj = this.f35231b[i13];
                    Objects.requireNonNull(obj);
                    Object obj2 = this.f35231b[i13 + 1];
                    Objects.requireNonNull(obj2);
                    entryArr[i12] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
                    i12++;
                }
                Arrays.sort(entryArr, 0, i11, Ordering.from(this.f35230a).onResultOf(Maps.m41200J()));
                for (int i14 = 0; i14 < this.f35232c; i14++) {
                    int i15 = i14 * 2;
                    this.f35231b[i15] = entryArr[i14].getKey();
                    this.f35231b[i15 + 1] = entryArr[i14].getValue();
                }
            }
        }

        public C11413b(int i11) {
            this.f35231b = new Object[i11 * 2];
            this.f35232c = 0;
            this.f35233d = false;
        }
    }

    public static <K, V> C11413b builder() {
        return new C11413b();
    }

    @Beta
    public static <K, V> C11413b builderWithExpectedSize(int i11) {
        AbstractC11609m.m41460b(i11, "expectedSize");
        return new C11413b(i11);
    }

    public static void checkNoConflict(boolean z11, String str, Map.Entry<?, ?> entry, Map.Entry<?, ?> entry2) {
        if (!z11) {
            throw conflictException(str, entry, entry2);
        }
    }

    public static IllegalArgumentException conflictException(String str, Object obj, Object obj2) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 34 + strValueOf.length() + strValueOf2.length());
        sb2.append("Multiple entries with same ");
        sb2.append(str);
        sb2.append(": ");
        sb2.append(strValueOf);
        sb2.append(" and ");
        sb2.append(strValueOf2);
        return new IllegalArgumentException(sb2.toString());
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap<K, V> immutableMap = (ImmutableMap) map;
            if (!immutableMap.isPartialView()) {
                return immutableMap;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> Map.Entry<K, V> entryOf(K k11, V v11) {
        AbstractC11609m.m41459a(k11, v11);
        return new AbstractMap.SimpleImmutableEntry(k11, v11);
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40915of() {
        return (ImmutableMap<K, V>) RegularImmutableMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf(Arrays.asList(entryArr));
    }

    public ImmutableSetMultimap<K, V> asMultimap() {
        if (isEmpty()) {
            return ImmutableSetMultimap.m40977of();
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap = this.multimapView;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap2 = new ImmutableSetMultimap<>(new MapViewOfValuesAsSingletonSets(this, null), size(), null);
        this.multimapView = immutableSetMultimap2;
        return immutableSetMultimap2;
    }

    @Override // java.util.Map
    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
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

    @Override // java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    public abstract ImmutableSet<Map.Entry<K, V>> createEntrySet();

    public abstract ImmutableSet<K> createKeySet();

    public abstract ImmutableCollection<V> createValues();

    @Override // java.util.Map
    public boolean equals(@CheckForNull Object obj) {
        return Maps.m41212i(this, obj);
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract V get(@CheckForNull Object obj);

    @Override // java.util.Map, p315j$.util.Map
    @CheckForNull
    public final V getOrDefault(@CheckForNull Object obj, @CheckForNull V v11) {
        V v12 = get(obj);
        return v12 != null ? v12 : v11;
    }

    @Override // java.util.Map
    public int hashCode() {
        return Sets.m41286b(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isHashCodeFast() {
        return false;
    }

    public abstract boolean isPartialView();

    public AbstractC11593e1 keyIterator() {
        return new C11412a(this, entrySet().iterator());
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final V put(K k11, V v11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @DoNotCall
    @Deprecated
    public final void putAll(java.util.Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ boolean remove(Object obj, Object obj2) {
        return Map.CC.$default$remove(this, obj, obj2);
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    public String toString() {
        return Maps.m41228y(this);
    }

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40916of(K k11, V v11) {
        AbstractC11609m.m41459a(k11, v11);
        return RegularImmutableMap.create(1, new Object[]{k11, v11});
    }

    @Override // java.util.Map
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<Map.Entry<K, V>> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // java.util.Map
    public ImmutableSet<K> keySet() {
        ImmutableSet<K> immutableSet = this.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<K> immutableSetCreateKeySet = createKeySet();
        this.keySet = immutableSetCreateKeySet;
        return immutableSetCreateKeySet;
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    @Deprecated
    public final V remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, p315j$.util.Map
    public /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // java.util.Map
    public ImmutableCollection<V> values() {
        ImmutableCollection<V> immutableCollection = this.values;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection<V> immutableCollectionCreateValues = createValues();
        this.values = immutableCollectionCreateValues;
        return immutableCollectionCreateValues;
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40917of(K k11, V v11, K k12, V v12) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        return RegularImmutableMap.create(2, new Object[]{k11, v11, k12, v12});
    }

    @Beta
    public static <K, V> ImmutableMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        C11413b c11413b = new C11413b(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        c11413b.mo40865f(iterable);
        return c11413b.mo40861a();
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40918of(K k11, V v11, K k12, V v12, K k13, V v13) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        return RegularImmutableMap.create(3, new Object[]{k11, v11, k12, v12, k13, v13});
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40919of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        return RegularImmutableMap.create(4, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14});
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40920of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        return RegularImmutableMap.create(5, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15});
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40921of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        return RegularImmutableMap.create(6, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16});
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40922of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        AbstractC11609m.m41459a(k17, v17);
        return RegularImmutableMap.create(7, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17});
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40923of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        AbstractC11609m.m41459a(k17, v17);
        AbstractC11609m.m41459a(k18, v18);
        return RegularImmutableMap.create(8, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18});
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40924of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18, K k19, V v19) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        AbstractC11609m.m41459a(k17, v17);
        AbstractC11609m.m41459a(k18, v18);
        AbstractC11609m.m41459a(k19, v19);
        return RegularImmutableMap.create(9, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18, k19, v19});
    }

    /* renamed from: of */
    public static <K, V> ImmutableMap<K, V> m40925of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18, K k19, V v19, K k21, V v21) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        AbstractC11609m.m41459a(k17, v17);
        AbstractC11609m.m41459a(k18, v18);
        AbstractC11609m.m41459a(k19, v19);
        AbstractC11609m.m41459a(k21, v21);
        return RegularImmutableMap.create(10, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18, k19, v19, k21, v21});
    }
}
