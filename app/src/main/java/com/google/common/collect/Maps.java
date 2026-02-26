package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.Converter;
import com.google.common.base.InterfaceC11259g;
import com.google.common.base.InterfaceC11268p;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.RetainedWith;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Maps {

    public static final class BiMapConverter<A, B> extends Converter implements Serializable {
        private static final long serialVersionUID = 0;
        private final InterfaceC11605k bimap;

        public BiMapConverter(InterfaceC11605k interfaceC11605k) {
            this.bimap = (InterfaceC11605k) AbstractC11267o.m40615p(interfaceC11605k);
        }

        private static <X, Y> Y convert(InterfaceC11605k interfaceC11605k, X x11) {
            Y y11 = (Y) interfaceC11605k.get(x11);
            AbstractC11267o.m40610k(y11 != null, "No non-null mapping present for input: %s", x11);
            return y11;
        }

        @Override // com.google.common.base.Converter
        public A doBackward(B b11) {
            return (A) convert(this.bimap.inverse(), b11);
        }

        @Override // com.google.common.base.Converter
        public B doForward(A a11) {
            return (B) convert(this.bimap, a11);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.InterfaceC11259g
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof BiMapConverter) {
                return this.bimap.equals(((BiMapConverter) obj).bimap);
            }
            return false;
        }

        public int hashCode() {
            return this.bimap.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.bimap);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18);
            sb2.append("Maps.asConverter(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public enum EntryFunction implements InterfaceC11259g {
        KEY { // from class: com.google.common.collect.Maps.EntryFunction.1
            @Override // com.google.common.collect.Maps.EntryFunction, com.google.common.base.InterfaceC11259g
            @CheckForNull
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        },
        VALUE { // from class: com.google.common.collect.Maps.EntryFunction.2
            @Override // com.google.common.collect.Maps.EntryFunction, com.google.common.base.InterfaceC11259g
            @CheckForNull
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        };

        @Override // com.google.common.base.InterfaceC11259g
        @CanIgnoreReturnValue
        @com.google.common.base.ParametricNullness
        public abstract /* synthetic */ Object apply(@com.google.common.base.ParametricNullness Object obj);

        /* synthetic */ EntryFunction(C11491c c11491c) {
            this();
        }
    }

    public static class UnmodifiableBiMap<K, V> extends AbstractC11627v implements InterfaceC11605k, Serializable {
        private static final long serialVersionUID = 0;
        final InterfaceC11605k delegate;

        @RetainedWith
        @CheckForNull
        InterfaceC11605k inverse;
        final Map<K, V> unmodifiableMap;

        @CheckForNull
        transient Set<V> values;

        public UnmodifiableBiMap(InterfaceC11605k interfaceC11605k, @CheckForNull InterfaceC11605k interfaceC11605k2) {
            this.unmodifiableMap = Collections.unmodifiableMap(interfaceC11605k);
            this.delegate = interfaceC11605k;
            this.inverse = interfaceC11605k2;
        }

        @Override // com.google.common.collect.InterfaceC11605k
        @CheckForNull
        public V forcePut(@ParametricNullness K k11, @ParametricNullness V v11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.InterfaceC11605k
        public InterfaceC11605k inverse() {
            InterfaceC11605k interfaceC11605k = this.inverse;
            if (interfaceC11605k != null) {
                return interfaceC11605k;
            }
            UnmodifiableBiMap unmodifiableBiMap = new UnmodifiableBiMap(this.delegate.inverse(), this);
            this.inverse = unmodifiableBiMap;
            return unmodifiableBiMap;
        }

        @Override // com.google.common.collect.AbstractC11635z
        public Map<K, V> delegate() {
            return this.unmodifiableMap;
        }

        @Override // com.google.common.collect.AbstractC11627v, java.util.Map
        public Set<V> values() {
            Set<V> set = this.values;
            if (set != null) {
                return set;
            }
            Set<V> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.values());
            this.values = setUnmodifiableSet;
            return setUnmodifiableSet;
        }
    }

    @GwtIncompatible
    public static class UnmodifiableNavigableMap<K, V> extends AbstractC11586c0 implements NavigableMap<K, V>, Serializable {
        private final NavigableMap<K, ? extends V> delegate;

        @CheckForNull
        private transient UnmodifiableNavigableMap<K, V> descendingMap;

        public UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap) {
            this.delegate = navigableMap;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> ceilingEntry(@ParametricNullness K k11) {
            return Maps.m41199I(this.delegate.ceilingEntry(k11));
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K ceilingKey(@ParametricNullness K k11) {
            return this.delegate.ceilingKey(k11);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return Sets.m41293i(this.delegate.descendingKeySet());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            UnmodifiableNavigableMap<K, V> unmodifiableNavigableMap = this.descendingMap;
            if (unmodifiableNavigableMap != null) {
                return unmodifiableNavigableMap;
            }
            UnmodifiableNavigableMap<K, V> unmodifiableNavigableMap2 = new UnmodifiableNavigableMap<>(this.delegate.descendingMap(), this);
            this.descendingMap = unmodifiableNavigableMap2;
            return unmodifiableNavigableMap2;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> firstEntry() {
            return Maps.m41199I(this.delegate.firstEntry());
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> floorEntry(@ParametricNullness K k11) {
            return Maps.m41199I(this.delegate.floorEntry(k11));
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K floorKey(@ParametricNullness K k11) {
            return this.delegate.floorKey(k11);
        }

        @Override // java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(@ParametricNullness K k11) {
            return headMap(k11, false);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> higherEntry(@ParametricNullness K k11) {
            return Maps.m41199I(this.delegate.higherEntry(k11));
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K higherKey(@ParametricNullness K k11) {
            return this.delegate.higherKey(k11);
        }

        @Override // com.google.common.collect.AbstractC11627v, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lastEntry() {
            return Maps.m41199I(this.delegate.lastEntry());
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lowerEntry(@ParametricNullness K k11) {
            return Maps.m41199I(this.delegate.lowerEntry(k11));
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K lowerKey(@ParametricNullness K k11) {
            return this.delegate.lowerKey(k11);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return Sets.m41293i(this.delegate.navigableKeySet());
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, V> pollFirstEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, V> pollLastEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(@ParametricNullness K k11, @ParametricNullness K k12) {
            return subMap(k11, true, k12, false);
        }

        @Override // com.google.common.collect.AbstractC11586c0, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(@ParametricNullness K k11) {
            return tailMap(k11, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@ParametricNullness K k11, boolean z11) {
            return Maps.m41198H(this.delegate.headMap(k11, z11));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@ParametricNullness K k11, boolean z11, @ParametricNullness K k12, boolean z12) {
            return Maps.m41198H(this.delegate.subMap(k11, z11, k12, z12));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@ParametricNullness K k11, boolean z11) {
            return Maps.m41198H(this.delegate.tailMap(k11, z11));
        }

        public UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap, UnmodifiableNavigableMap<K, V> unmodifiableNavigableMap) {
            this.delegate = navigableMap;
            this.descendingMap = unmodifiableNavigableMap;
        }

        @Override // com.google.common.collect.AbstractC11627v, com.google.common.collect.AbstractC11635z
        public SortedMap<K, V> delegate() {
            return Collections.unmodifiableSortedMap(this.delegate);
        }
    }

    /* renamed from: com.google.common.collect.Maps$a */
    public class C11489a extends AbstractC11582b {

        /* renamed from: a */
        public final /* synthetic */ Map.Entry f35380a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC11499k f35381b;

        public C11489a(Map.Entry entry, InterfaceC11499k interfaceC11499k) {
            this.f35380a = entry;
            this.f35381b = interfaceC11499k;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getKey() {
            return this.f35380a.getKey();
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getValue() {
            return this.f35381b.mo41235a(this.f35380a.getKey(), this.f35380a.getValue());
        }
    }

    /* renamed from: com.google.common.collect.Maps$b */
    public class C11490b implements InterfaceC11259g {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC11499k f35382a;

        public C11490b(InterfaceC11499k interfaceC11499k) {
            this.f35382a = interfaceC11499k;
        }

        @Override // com.google.common.base.InterfaceC11259g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry apply(Map.Entry entry) {
            return Maps.m41192B(this.f35382a, entry);
        }
    }

    /* renamed from: com.google.common.collect.Maps$c */
    public class C11491c extends AbstractC11587c1 {
        public C11491c(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.AbstractC11587c1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object mo41086a(Map.Entry entry) {
            return entry.getKey();
        }
    }

    /* renamed from: com.google.common.collect.Maps$d */
    public class C11492d extends AbstractC11587c1 {
        public C11492d(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.AbstractC11587c1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object mo41086a(Map.Entry entry) {
            return entry.getValue();
        }
    }

    /* renamed from: com.google.common.collect.Maps$e */
    public class C11493e extends AbstractC11587c1 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC11259g f35383b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11493e(Iterator it, InterfaceC11259g interfaceC11259g) {
            super(it);
            this.f35383b = interfaceC11259g;
        }

        @Override // com.google.common.collect.AbstractC11587c1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo41086a(Object obj) {
            return Maps.m41213j(obj, this.f35383b.apply(obj));
        }
    }

    /* renamed from: com.google.common.collect.Maps$f */
    public class C11494f extends AbstractC11582b {

        /* renamed from: a */
        public final /* synthetic */ Map.Entry f35384a;

        public C11494f(Map.Entry entry) {
            this.f35384a = entry;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getKey() {
            return this.f35384a.getKey();
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getValue() {
            return this.f35384a.getValue();
        }
    }

    /* renamed from: com.google.common.collect.Maps$g */
    public class C11495g extends AbstractC11593e1 {

        /* renamed from: a */
        public final /* synthetic */ Iterator f35385a;

        public C11495g(Iterator it) {
            this.f35385a = it;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            return Maps.m41195E((Map.Entry) this.f35385a.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35385a.hasNext();
        }
    }

    /* renamed from: com.google.common.collect.Maps$h */
    public class C11496h implements InterfaceC11499k {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC11259g f35386a;

        public C11496h(InterfaceC11259g interfaceC11259g) {
            this.f35386a = interfaceC11259g;
        }

        @Override // com.google.common.collect.Maps.InterfaceC11499k
        /* renamed from: a */
        public Object mo41235a(Object obj, Object obj2) {
            return this.f35386a.apply(obj2);
        }
    }

    /* renamed from: com.google.common.collect.Maps$i */
    public static abstract class AbstractC11497i extends AbstractC11627v implements NavigableMap {

        /* renamed from: a */
        public transient Comparator f35387a;

        /* renamed from: b */
        public transient Set f35388b;

        /* renamed from: c */
        public transient NavigableSet f35389c;

        /* renamed from: com.google.common.collect.Maps$i$a */
        public class a extends AbstractC11498j {
            public a() {
            }

            @Override // com.google.common.collect.Maps.AbstractC11498j
            /* renamed from: b */
            public Map mo40777b() {
                return AbstractC11497i.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return AbstractC11497i.this.mo41238d();
            }
        }

        /* renamed from: i */
        public static Ordering m41236i(Comparator comparator) {
            return Ordering.from(comparator).reverse();
        }

        /* renamed from: b */
        public Set m41237b() {
            return new a();
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            return mo41239f().floorEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo41239f().floorKey(obj);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            Comparator comparator = this.f35387a;
            if (comparator != null) {
                return comparator;
            }
            Comparator comparator2 = mo41239f().comparator();
            if (comparator2 == null) {
                comparator2 = Ordering.natural();
            }
            Ordering orderingM41236i = m41236i(comparator2);
            this.f35387a = orderingM41236i;
            return orderingM41236i;
        }

        /* renamed from: d */
        public abstract Iterator mo41238d();

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return mo41239f().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return mo41239f();
        }

        @Override // com.google.common.collect.AbstractC11627v, java.util.Map
        public Set entrySet() {
            Set set = this.f35388b;
            if (set != null) {
                return set;
            }
            Set setM41237b = m41237b();
            this.f35388b = setM41237b;
            return setM41237b;
        }

        /* renamed from: f */
        public abstract NavigableMap mo41239f();

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            return mo41239f().lastEntry();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo41239f().lastKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            return mo41239f().ceilingEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo41239f().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z11) {
            return mo41239f().tailMap(obj, z11).descendingMap();
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            return mo41239f().lowerEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo41239f().lowerKey(obj);
        }

        @Override // com.google.common.collect.AbstractC11627v, java.util.Map
        public Set keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            return mo41239f().firstEntry();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo41239f().firstKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            return mo41239f().higherEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo41239f().higherKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            NavigableSet navigableSet = this.f35389c;
            if (navigableSet != null) {
                return navigableSet;
            }
            C11502n c11502n = new C11502n(this);
            this.f35389c = c11502n;
            return c11502n;
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return mo41239f().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return mo41239f().pollFirstEntry();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z11, Object obj2, boolean z12) {
            return mo41239f().subMap(obj2, z12, obj, z11).descendingMap();
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z11) {
            return mo41239f().headMap(obj, z11).descendingMap();
        }

        @Override // com.google.common.collect.AbstractC11635z
        public String toString() {
            return standardToString();
        }

        @Override // com.google.common.collect.AbstractC11627v, java.util.Map
        public Collection values() {
            return new C11508t(this);
        }

        @Override // com.google.common.collect.AbstractC11635z
        public final Map delegate() {
            return mo41239f();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }
    }

    /* renamed from: com.google.common.collect.Maps$j */
    public static abstract class AbstractC11498j extends Sets.AbstractC11534b {
        /* renamed from: b */
        public abstract Map mo40777b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo40777b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object objM41226w = Maps.m41226w(mo40777b(), key);
                if (AbstractC11264l.m40589a(objM41226w, entry.getValue()) && (objM41226w != null || mo40777b().containsKey(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo40777b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return mo40777b().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.Sets.AbstractC11534b, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) AbstractC11267o.m40615p(collection));
            } catch (UnsupportedOperationException unused) {
                return Sets.m41291g(this, collection.iterator());
            }
        }

        @Override // com.google.common.collect.Sets.AbstractC11534b, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) AbstractC11267o.m40615p(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM41288d = Sets.m41288d(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetM41288d.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo40777b().keySet().retainAll(hashSetM41288d);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo40777b().size();
        }
    }

    /* renamed from: com.google.common.collect.Maps$k */
    public interface InterfaceC11499k {
        /* renamed from: a */
        Object mo41235a(Object obj, Object obj2);
    }

    /* renamed from: com.google.common.collect.Maps$l */
    public static abstract class AbstractC11500l extends AbstractMap {

        /* renamed from: com.google.common.collect.Maps$l$a */
        public class a extends AbstractC11498j {
            public a() {
            }

            @Override // com.google.common.collect.Maps.AbstractC11498j
            /* renamed from: b */
            public Map mo40777b() {
                return AbstractC11500l.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return AbstractC11500l.this.mo40813a();
            }
        }

        /* renamed from: a */
        public abstract Iterator mo40813a();

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            Iterators.m41065d(mo40813a());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new a();
        }
    }

    /* renamed from: com.google.common.collect.Maps$m */
    public static class C11501m extends Sets.AbstractC11534b {

        /* renamed from: a */
        public final Map f35392a;

        public C11501m(Map map) {
            this.f35392a = (Map) AbstractC11267o.m40615p(map);
        }

        /* renamed from: b */
        public Map mo41241d() {
            return this.f35392a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo41241d().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return mo41241d().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo41241d().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.m41216m(mo41241d().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            mo41241d().remove(obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo41241d().size();
        }
    }

    /* renamed from: com.google.common.collect.Maps$n */
    public static class C11502n extends C11503o implements NavigableSet {
        public C11502n(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo41240b().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return mo41240b().descendingKeySet();
        }

        @Override // com.google.common.collect.Maps.C11503o
        /* renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap mo41241d() {
            return (NavigableMap) this.f35392a;
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo41240b().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z11) {
            return mo41240b().headMap(obj, z11).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo41240b().higherKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo41240b().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Maps.m41217n(mo41240b().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Maps.m41217n(mo41240b().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z11, Object obj2, boolean z12) {
            return mo41240b().subMap(obj, z11, obj2, z12).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z11) {
            return mo41240b().tailMap(obj, z11).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.C11503o, java.util.SortedSet, java.util.NavigableSet
        public SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // com.google.common.collect.Maps.C11503o, java.util.SortedSet, java.util.NavigableSet
        public SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.Maps.C11503o, java.util.SortedSet, java.util.NavigableSet
        public SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }
    }

    /* renamed from: com.google.common.collect.Maps$o */
    public static class C11503o extends C11501m implements SortedSet {
        public C11503o(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo41241d().comparator();
        }

        @Override // com.google.common.collect.Maps.C11501m
        /* renamed from: d */
        public SortedMap mo41241d() {
            return (SortedMap) super.mo41241d();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo41241d().firstKey();
        }

        public SortedSet headSet(Object obj) {
            return new C11503o(mo41241d().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo41241d().lastKey();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return new C11503o(mo41241d().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return new C11503o(mo41241d().tailMap(obj));
        }
    }

    /* renamed from: com.google.common.collect.Maps$p */
    public static class C11504p extends AbstractC11500l {

        /* renamed from: a */
        public final Map f35393a;

        /* renamed from: b */
        public final InterfaceC11499k f35394b;

        public C11504p(Map map, InterfaceC11499k interfaceC11499k) {
            this.f35393a = (Map) AbstractC11267o.m40615p(map);
            this.f35394b = (InterfaceC11499k) AbstractC11267o.m40615p(interfaceC11499k);
        }

        @Override // com.google.common.collect.Maps.AbstractC11500l
        /* renamed from: a */
        public Iterator mo40813a() {
            return Iterators.m41084w(this.f35393a.entrySet().iterator(), Maps.m41205b(this.f35394b));
        }

        @Override // com.google.common.collect.Maps.AbstractC11500l, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f35393a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f35393a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Object obj2 = this.f35393a.get(obj);
            if (obj2 != null || this.f35393a.containsKey(obj)) {
                return this.f35394b.mo41235a(obj, AbstractC11606k0.m41447a(obj2));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f35393a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            if (this.f35393a.containsKey(obj)) {
                return this.f35394b.mo41235a(obj, AbstractC11606k0.m41447a(this.f35393a.remove(obj)));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f35393a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            return new C11508t(this);
        }
    }

    /* renamed from: com.google.common.collect.Maps$q */
    public static class C11505q extends C11504p implements SortedMap {
        public C11505q(SortedMap sortedMap, InterfaceC11499k interfaceC11499k) {
            super(sortedMap, interfaceC11499k);
        }

        /* renamed from: b */
        public SortedMap m41243b() {
            return (SortedMap) this.f35393a;
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return m41243b().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return m41243b().firstKey();
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return Maps.m41191A(m41243b().headMap(obj), this.f35394b);
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return m41243b().lastKey();
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return Maps.m41191A(m41243b().subMap(obj, obj2), this.f35394b);
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return Maps.m41191A(m41243b().tailMap(obj), this.f35394b);
        }
    }

    /* renamed from: com.google.common.collect.Maps$r */
    public static class C11506r extends AbstractC11621s {

        /* renamed from: a */
        public final Collection f35395a;

        public C11506r(Collection collection) {
            this.f35395a = collection;
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.m41196F(this.f35395a.iterator());
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.AbstractC11635z
        public Collection delegate() {
            return this.f35395a;
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return standardToArray(objArr);
        }
    }

    /* renamed from: com.google.common.collect.Maps$s */
    public static class C11507s extends C11506r implements Set {
        public C11507s(Set set) {
            super(set);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.m41285a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.m41286b(this);
        }
    }

    /* renamed from: com.google.common.collect.Maps$t */
    public static class C11508t extends AbstractCollection {

        /* renamed from: a */
        public final Map f35396a;

        public C11508t(Map map) {
            this.f35396a = (Map) AbstractC11267o.m40615p(map);
        }

        /* renamed from: b */
        public final Map m41244b() {
            return this.f35396a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m41244b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return m41244b().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m41244b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return Maps.m41201K(m41244b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry entry : m41244b().entrySet()) {
                    if (AbstractC11264l.m40589a(obj, entry.getValue())) {
                        m41244b().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) AbstractC11267o.m40615p(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM41287c = Sets.m41287c();
                for (Map.Entry entry : m41244b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM41287c.add(entry.getKey());
                    }
                }
                return m41244b().keySet().removeAll(hashSetM41287c);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) AbstractC11267o.m40615p(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM41287c = Sets.m41287c();
                for (Map.Entry entry : m41244b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM41287c.add(entry.getKey());
                    }
                }
                return m41244b().keySet().retainAll(hashSetM41287c);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m41244b().size();
        }
    }

    /* renamed from: com.google.common.collect.Maps$u */
    public static abstract class AbstractC11509u extends AbstractMap {

        /* renamed from: a */
        public transient Set f35397a;

        /* renamed from: b */
        public transient Set f35398b;

        /* renamed from: c */
        public transient Collection f35399c;

        /* renamed from: a */
        public abstract Set mo40773a();

        /* renamed from: b */
        public Set mo40780g() {
            return new C11501m(this);
        }

        /* renamed from: c */
        public Collection mo41245c() {
            return new C11508t(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.f35397a;
            if (set != null) {
                return set;
            }
            Set setMo40773a = mo40773a();
            this.f35397a = setMo40773a;
            return setMo40773a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: keySet */
        public Set mo40781h() {
            Set set = this.f35398b;
            if (set != null) {
                return set;
            }
            Set setMo40780g = mo40780g();
            this.f35398b = setMo40780g;
            return setMo40780g;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            Collection collection = this.f35399c;
            if (collection != null) {
                return collection;
            }
            Collection collectionMo41245c = mo41245c();
            this.f35399c = collectionMo41245c;
            return collectionMo41245c;
        }
    }

    /* renamed from: A */
    public static SortedMap m41191A(SortedMap sortedMap, InterfaceC11499k interfaceC11499k) {
        return new C11505q(sortedMap, interfaceC11499k);
    }

    /* renamed from: B */
    public static Map.Entry m41192B(InterfaceC11499k interfaceC11499k, Map.Entry entry) {
        AbstractC11267o.m40615p(interfaceC11499k);
        AbstractC11267o.m40615p(entry);
        return new C11489a(entry, interfaceC11499k);
    }

    /* renamed from: C */
    public static Map m41193C(Map map, InterfaceC11259g interfaceC11259g) {
        return m41229z(map, m41206c(interfaceC11259g));
    }

    /* renamed from: D */
    public static SortedMap m41194D(SortedMap sortedMap, InterfaceC11259g interfaceC11259g) {
        return m41191A(sortedMap, m41206c(interfaceC11259g));
    }

    /* renamed from: E */
    public static Map.Entry m41195E(Map.Entry entry) {
        AbstractC11267o.m40615p(entry);
        return new C11494f(entry);
    }

    /* renamed from: F */
    public static AbstractC11593e1 m41196F(Iterator it) {
        return new C11495g(it);
    }

    /* renamed from: G */
    public static Set m41197G(Set set) {
        return new C11507s(Collections.unmodifiableSet(set));
    }

    /* renamed from: H */
    public static NavigableMap m41198H(NavigableMap navigableMap) {
        AbstractC11267o.m40615p(navigableMap);
        return navigableMap instanceof UnmodifiableNavigableMap ? navigableMap : new UnmodifiableNavigableMap(navigableMap);
    }

    /* renamed from: I */
    public static Map.Entry m41199I(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return m41195E(entry);
    }

    /* renamed from: J */
    public static InterfaceC11259g m41200J() {
        return EntryFunction.VALUE;
    }

    /* renamed from: K */
    public static Iterator m41201K(Iterator it) {
        return new C11492d(it);
    }

    /* renamed from: L */
    public static Object m41202L(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    /* renamed from: M */
    public static InterfaceC11268p m41203M(InterfaceC11268p interfaceC11268p) {
        return Predicates.m40544c(interfaceC11268p, m41200J());
    }

    /* renamed from: b */
    public static InterfaceC11259g m41205b(InterfaceC11499k interfaceC11499k) {
        AbstractC11267o.m40615p(interfaceC11499k);
        return new C11490b(interfaceC11499k);
    }

    /* renamed from: c */
    public static InterfaceC11499k m41206c(InterfaceC11259g interfaceC11259g) {
        AbstractC11267o.m40615p(interfaceC11259g);
        return new C11496h(interfaceC11259g);
    }

    /* renamed from: d */
    public static Iterator m41207d(Set set, InterfaceC11259g interfaceC11259g) {
        return new C11493e(set.iterator(), interfaceC11259g);
    }

    /* renamed from: e */
    public static int m41208e(int i11) {
        if (i11 < 3) {
            AbstractC11609m.m41460b(i11, "expectedSize");
            return i11 + 1;
        }
        if (i11 < 1073741824) {
            return (int) ((i11 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: f */
    public static boolean m41209f(Collection collection, Object obj) {
        if (obj instanceof Map.Entry) {
            return collection.contains(m41195E((Map.Entry) obj));
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m41210g(Map map, Object obj) {
        return Iterators.m41067f(m41216m(map.entrySet().iterator()), obj);
    }

    /* renamed from: h */
    public static boolean m41211h(Map map, Object obj) {
        return Iterators.m41067f(m41201K(map.entrySet().iterator()), obj);
    }

    /* renamed from: i */
    public static boolean m41212i(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* renamed from: j */
    public static Map.Entry m41213j(Object obj, Object obj2) {
        return new ImmutableEntry(obj, obj2);
    }

    /* renamed from: k */
    public static ImmutableMap m41214k(Collection collection) {
        ImmutableMap.C11413b c11413b = new ImmutableMap.C11413b(collection.size());
        Iterator it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            c11413b.mo40863d(it.next(), Integer.valueOf(i11));
            i11++;
        }
        return c11413b.mo40861a();
    }

    /* renamed from: l */
    public static InterfaceC11259g m41215l() {
        return EntryFunction.KEY;
    }

    /* renamed from: m */
    public static Iterator m41216m(Iterator it) {
        return new C11491c(it);
    }

    /* renamed from: n */
    public static Object m41217n(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    /* renamed from: o */
    public static InterfaceC11268p m41218o(InterfaceC11268p interfaceC11268p) {
        return Predicates.m40544c(interfaceC11268p, m41215l());
    }

    /* renamed from: p */
    public static HashMap m41219p() {
        return new HashMap();
    }

    /* renamed from: q */
    public static HashMap m41220q(int i11) {
        return new HashMap(m41208e(i11));
    }

    /* renamed from: r */
    public static LinkedHashMap m41221r() {
        return new LinkedHashMap();
    }

    /* renamed from: s */
    public static LinkedHashMap m41222s(int i11) {
        return new LinkedHashMap(m41208e(i11));
    }

    /* renamed from: t */
    public static void m41223t(Map map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: u */
    public static boolean m41224u(Collection collection, Object obj) {
        if (obj instanceof Map.Entry) {
            return collection.remove(m41195E((Map.Entry) obj));
        }
        return false;
    }

    /* renamed from: v */
    public static boolean m41225v(Map map, Object obj) {
        AbstractC11267o.m40615p(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: w */
    public static Object m41226w(Map map, Object obj) {
        AbstractC11267o.m40615p(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: x */
    public static Object m41227x(Map map, Object obj) {
        AbstractC11267o.m40615p(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: y */
    public static String m41228y(Map map) {
        StringBuilder sbM41496b = AbstractC11611n.m41496b(map.size());
        sbM41496b.append('{');
        boolean z11 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z11) {
                sbM41496b.append(AVFSCacheConstants.COMMA_SEP);
            }
            sbM41496b.append(entry.getKey());
            sbM41496b.append('=');
            sbM41496b.append(entry.getValue());
            z11 = false;
        }
        sbM41496b.append('}');
        return sbM41496b.toString();
    }

    /* renamed from: z */
    public static Map m41229z(Map map, InterfaceC11499k interfaceC11499k) {
        return new C11504p(map, interfaceC11499k);
    }
}
