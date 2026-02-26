package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.base.InterfaceC11271s;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.collect.Maps;
import com.google.common.collect.Multisets;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public abstract class Multimaps {

    public static class CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        transient InterfaceC11271s factory;

        public CustomListMultimap(Map<K, Collection<V>> map, InterfaceC11271s interfaceC11271s) {
            super(map);
            this.factory = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.factory = (InterfaceC11271s) objectInputStream.readObject();
            setMap((Map) objectInputStream.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public List<V> createCollection() {
            return (List) this.factory.get();
        }
    }

    public static class CustomMultimap<K, V> extends AbstractMapBasedMultimap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        transient InterfaceC11271s factory;

        public CustomMultimap(Map<K, Collection<V>> map, InterfaceC11271s interfaceC11271s) {
            super(map);
            this.factory = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.factory = (InterfaceC11271s) objectInputStream.readObject();
            setMap((Map) objectInputStream.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        public Collection<V> createCollection() {
            return (Collection) this.factory.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
            return collection instanceof NavigableSet ? Sets.m41293i((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        public Collection<V> wrapCollection(@ParametricNullness K k11, Collection<V> collection) {
            return collection instanceof List ? wrapList(k11, (List) collection, null) : collection instanceof NavigableSet ? new AbstractMapBasedMultimap.C11358m(k11, (NavigableSet) collection, null) : collection instanceof SortedSet ? new AbstractMapBasedMultimap.C11360o(k11, (SortedSet) collection, null) : collection instanceof Set ? new AbstractMapBasedMultimap.C11359n(k11, (Set) collection) : new AbstractMapBasedMultimap.C11356k(k11, collection, null);
        }
    }

    public static class CustomSetMultimap<K, V> extends AbstractSetMultimap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        transient InterfaceC11271s factory;

        public CustomSetMultimap(Map<K, Collection<V>> map, InterfaceC11271s interfaceC11271s) {
            super(map);
            this.factory = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.factory = (InterfaceC11271s) objectInputStream.readObject();
            setMap((Map) objectInputStream.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
            return collection instanceof NavigableSet ? Sets.m41293i((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public Collection<V> wrapCollection(@ParametricNullness K k11, Collection<V> collection) {
            return collection instanceof NavigableSet ? new AbstractMapBasedMultimap.C11358m(k11, (NavigableSet) collection, null) : collection instanceof SortedSet ? new AbstractMapBasedMultimap.C11360o(k11, (SortedSet) collection, null) : new AbstractMapBasedMultimap.C11359n(k11, (Set) collection);
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public Set<V> createCollection() {
            return (Set) this.factory.get();
        }
    }

    public static class MapMultimap<K, V> extends AbstractC11585c implements InterfaceC11626u0, Serializable {
        private static final long serialVersionUID = 7845222491160860175L;
        final Map<K, V> map;

        /* renamed from: com.google.common.collect.Multimaps$MapMultimap$a */
        public class C11510a extends Sets.AbstractC11534b {

            /* renamed from: a */
            public final /* synthetic */ Object f35400a;

            /* renamed from: com.google.common.collect.Multimaps$MapMultimap$a$a */
            public class a implements Iterator {

                /* renamed from: a */
                public int f35402a;

                public a() {
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.f35402a != 0) {
                        return false;
                    }
                    C11510a c11510a = C11510a.this;
                    return MapMultimap.this.map.containsKey(c11510a.f35400a);
                }

                @Override // java.util.Iterator
                public Object next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    this.f35402a++;
                    C11510a c11510a = C11510a.this;
                    return AbstractC11606k0.m41447a(MapMultimap.this.map.get(c11510a.f35400a));
                }

                @Override // java.util.Iterator
                public void remove() {
                    AbstractC11609m.m41463e(this.f35402a == 1);
                    this.f35402a = -1;
                    C11510a c11510a = C11510a.this;
                    MapMultimap.this.map.remove(c11510a.f35400a);
                }
            }

            public C11510a(Object obj) {
                this.f35400a = obj;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new a();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return MapMultimap.this.map.containsKey(this.f35400a) ? 1 : 0;
            }
        }

        public MapMultimap(Map<K, V> map) {
            this.map = (Map) AbstractC11267o.m40615p(map);
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public void clear() {
            this.map.clear();
        }

        @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
        public boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
            return this.map.entrySet().contains(Maps.m41213j(obj, obj2));
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean containsKey(@CheckForNull Object obj) {
            return this.map.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
        public boolean containsValue(@CheckForNull Object obj) {
            return this.map.containsValue(obj);
        }

        @Override // com.google.common.collect.AbstractC11585c
        public Map<K, Collection<V>> createAsMap() {
            return new C11512a(this);
        }

        @Override // com.google.common.collect.AbstractC11585c
        public Collection<Map.Entry<K, V>> createEntries() {
            throw new AssertionError("unreachable");
        }

        @Override // com.google.common.collect.AbstractC11585c
        public Set<K> createKeySet() {
            return this.map.keySet();
        }

        @Override // com.google.common.collect.AbstractC11585c
        public InterfaceC11604j0 createKeys() {
            return new C11514c(this);
        }

        @Override // com.google.common.collect.AbstractC11585c
        public Collection<V> createValues() {
            return this.map.values();
        }

        @Override // com.google.common.collect.AbstractC11585c
        public Iterator<Map.Entry<K, V>> entryIterator() {
            return this.map.entrySet().iterator();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object obj) {
            return get((MapMultimap<K, V>) obj);
        }

        @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
        public int hashCode() {
            return this.map.hashCode();
        }

        @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
        public boolean put(@ParametricNullness K k11, @ParametricNullness V v11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
        public boolean putAll(@ParametricNullness K k11, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
        public boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
            return this.map.entrySet().remove(Maps.m41213j(obj, obj2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object obj, Iterable iterable) {
            return replaceValues((MapMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public int size() {
            return this.map.size();
        }

        @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
        public Set<Map.Entry<K, V>> entries() {
            return this.map.entrySet();
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Set<V> get(@ParametricNullness K k11) {
            return new C11510a(k11);
        }

        @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
        public boolean putAll(InterfaceC11602i0 interfaceC11602i0) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Set<V> removeAll(@CheckForNull Object obj) {
            HashSet hashSet = new HashSet(2);
            if (!this.map.containsKey(obj)) {
                return hashSet;
            }
            hashSet.add(this.map.remove(obj));
            return hashSet;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Set<V> replaceValues(@ParametricNullness K k11, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }
    }

    public static class UnmodifiableListMultimap<K, V> extends UnmodifiableMultimap<K, V> implements InterfaceC11600h0 {
        private static final long serialVersionUID = 0;

        public UnmodifiableListMultimap(InterfaceC11600h0 interfaceC11600h0) {
            super(interfaceC11600h0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object obj) {
            return get((UnmodifiableListMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object obj, Iterable iterable) {
            return replaceValues((UnmodifiableListMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public List<V> get(@ParametricNullness K k11) {
            return Collections.unmodifiableList(delegate().get((Object) k11));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public List<V> removeAll(@CheckForNull Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public List<V> replaceValues(@ParametricNullness K k11, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.AbstractC11635z
        public InterfaceC11600h0 delegate() {
            return (InterfaceC11600h0) super.delegate();
        }
    }

    public static class UnmodifiableMultimap<K, V> extends AbstractC11631x implements Serializable {
        private static final long serialVersionUID = 0;
        final InterfaceC11602i0 delegate;

        @CheckForNull
        @LazyInit
        transient Collection<Map.Entry<K, V>> entries;

        @CheckForNull
        @LazyInit
        transient Set<K> keySet;

        @CheckForNull
        @LazyInit
        transient InterfaceC11604j0 keys;

        @CheckForNull
        @LazyInit
        transient Map<K, Collection<V>> map;

        @CheckForNull
        @LazyInit
        transient Collection<V> values;

        /* renamed from: com.google.common.collect.Multimaps$UnmodifiableMultimap$a */
        public class C11511a implements InterfaceC11259g {
            public C11511a(UnmodifiableMultimap unmodifiableMultimap) {
            }

            @Override // com.google.common.base.InterfaceC11259g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection apply(Collection collection) {
                return Multimaps.m41250e(collection);
            }
        }

        public UnmodifiableMultimap(InterfaceC11602i0 interfaceC11602i0) {
            this.delegate = (InterfaceC11602i0) AbstractC11267o.m40615p(interfaceC11602i0);
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Map<K, Collection<V>> asMap() {
            Map<K, Collection<V>> map = this.map;
            if (map != null) {
                return map;
            }
            Map<K, Collection<V>> mapUnmodifiableMap = Collections.unmodifiableMap(Maps.m41193C(this.delegate.asMap(), new C11511a(this)));
            this.map = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection = this.entries;
            if (collection != null) {
                return collection;
            }
            Collection<Map.Entry<K, V>> collectionM41249d = Multimaps.m41249d(this.delegate.entries());
            this.entries = collectionM41249d;
            return collectionM41249d;
        }

        public Collection<V> get(@ParametricNullness K k11) {
            return Multimaps.m41250e(this.delegate.get(k11));
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Set<K> keySet() {
            Set<K> set = this.keySet;
            if (set != null) {
                return set;
            }
            Set<K> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.keySet());
            this.keySet = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public InterfaceC11604j0 keys() {
            InterfaceC11604j0 interfaceC11604j0 = this.keys;
            if (interfaceC11604j0 != null) {
                return interfaceC11604j0;
            }
            InterfaceC11604j0 interfaceC11604j0M41273o = Multisets.m41273o(this.delegate.keys());
            this.keys = interfaceC11604j0M41273o;
            return interfaceC11604j0M41273o;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean put(@ParametricNullness K k11, @ParametricNullness V v11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean putAll(@ParametricNullness K k11, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
            throw new UnsupportedOperationException();
        }

        public Collection<V> removeAll(@CheckForNull Object obj) {
            throw new UnsupportedOperationException();
        }

        public Collection<V> replaceValues(@ParametricNullness K k11, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Collection<V> values() {
            Collection<V> collection = this.values;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.delegate.values());
            this.values = collectionUnmodifiableCollection;
            return collectionUnmodifiableCollection;
        }

        @Override // com.google.common.collect.AbstractC11635z
        public InterfaceC11602i0 delegate() {
            return this.delegate;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean putAll(InterfaceC11602i0 interfaceC11602i0) {
            throw new UnsupportedOperationException();
        }
    }

    public static class UnmodifiableSetMultimap<K, V> extends UnmodifiableMultimap<K, V> implements InterfaceC11626u0 {
        private static final long serialVersionUID = 0;

        public UnmodifiableSetMultimap(InterfaceC11626u0 interfaceC11626u0) {
            super(interfaceC11626u0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object obj) {
            return get((UnmodifiableSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object obj, Iterable iterable) {
            return replaceValues((UnmodifiableSetMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public Set<Map.Entry<K, V>> entries() {
            return Maps.m41197G(delegate().entries());
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public Set<V> get(@ParametricNullness K k11) {
            return Collections.unmodifiableSet(delegate().get((Object) k11));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public Set<V> removeAll(@CheckForNull Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public Set<V> replaceValues(@ParametricNullness K k11, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.AbstractC11635z
        public InterfaceC11626u0 delegate() {
            return (InterfaceC11626u0) super.delegate();
        }
    }

    public static class UnmodifiableSortedSetMultimap<K, V> extends UnmodifiableSetMultimap<K, V> implements InterfaceC11636z0 {
        private static final long serialVersionUID = 0;

        public UnmodifiableSortedSetMultimap(InterfaceC11636z0 interfaceC11636z0) {
            super(interfaceC11636z0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object obj) {
            return get((UnmodifiableSortedSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object obj, Iterable iterable) {
            return replaceValues((UnmodifiableSortedSetMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.InterfaceC11636z0
        @CheckForNull
        public Comparator<? super V> valueComparator() {
            return delegate().valueComparator();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Set get(@ParametricNullness Object obj) {
            return get((UnmodifiableSortedSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Set replaceValues(@ParametricNullness Object obj, Iterable iterable) {
            return replaceValues((UnmodifiableSortedSetMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public SortedSet<V> get(@ParametricNullness K k11) {
            return Collections.unmodifiableSortedSet(delegate().get((Object) k11));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public SortedSet<V> removeAll(@CheckForNull Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.InterfaceC11602i0
        public SortedSet<V> replaceValues(@ParametricNullness K k11, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.AbstractC11635z
        public InterfaceC11636z0 delegate() {
            return (InterfaceC11636z0) super.delegate();
        }
    }

    /* renamed from: com.google.common.collect.Multimaps$a */
    public static final class C11512a extends Maps.AbstractC11509u {

        /* renamed from: d */
        public final InterfaceC11602i0 f35404d;

        /* renamed from: com.google.common.collect.Multimaps$a$a */
        public class a extends Maps.AbstractC11498j {

            /* renamed from: com.google.common.collect.Multimaps$a$a$a, reason: collision with other inner class name */
            public class C23694a implements InterfaceC11259g {
                public C23694a() {
                }

                @Override // com.google.common.base.InterfaceC11259g
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Collection apply(Object obj) {
                    return C11512a.this.f35404d.get(obj);
                }
            }

            public a() {
            }

            @Override // com.google.common.collect.Maps.AbstractC11498j
            /* renamed from: b */
            public Map mo40777b() {
                return C11512a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return Maps.m41207d(C11512a.this.f35404d.keySet(), new C23694a());
            }

            @Override // com.google.common.collect.Maps.AbstractC11498j, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                C11512a.this.m41255g(entry.getKey());
                return true;
            }
        }

        public C11512a(InterfaceC11602i0 interfaceC11602i0) {
            this.f35404d = (InterfaceC11602i0) AbstractC11267o.m40615p(interfaceC11602i0);
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: a */
        public Set mo40773a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f35404d.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f35404d.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            if (containsKey(obj)) {
                return this.f35404d.get(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            if (containsKey(obj)) {
                return this.f35404d.removeAll(obj);
            }
            return null;
        }

        /* renamed from: g */
        public void m41255g(Object obj) {
            this.f35404d.keySet().remove(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f35404d.isEmpty();
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u, java.util.AbstractMap, java.util.Map
        /* renamed from: keySet */
        public Set mo40781h() {
            return this.f35404d.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f35404d.keySet().size();
        }
    }

    /* renamed from: com.google.common.collect.Multimaps$b */
    public static abstract class AbstractC11513b extends AbstractCollection {
        /* renamed from: b */
        public abstract InterfaceC11602i0 mo41257b();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo41257b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo41257b().containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo41257b().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo41257b().size();
        }
    }

    /* renamed from: com.google.common.collect.Multimaps$c */
    public static class C11514c extends AbstractC11588d {

        /* renamed from: a */
        public final InterfaceC11602i0 f35407a;

        /* renamed from: com.google.common.collect.Multimaps$c$a */
        public class a extends AbstractC11587c1 {

            /* renamed from: com.google.common.collect.Multimaps$c$a$a, reason: collision with other inner class name */
            public class C23695a extends Multisets.AbstractC11516b {

                /* renamed from: a */
                public final /* synthetic */ Map.Entry f35408a;

                public C23695a(a aVar, Map.Entry entry) {
                    this.f35408a = entry;
                }

                @Override // com.google.common.collect.InterfaceC11604j0.a
                public int getCount() {
                    return ((Collection) this.f35408a.getValue()).size();
                }

                @Override // com.google.common.collect.InterfaceC11604j0.a
                public Object getElement() {
                    return this.f35408a.getKey();
                }
            }

            public a(C11514c c11514c, Iterator it) {
                super(it);
            }

            @Override // com.google.common.collect.AbstractC11587c1
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public InterfaceC11604j0.a mo41086a(Map.Entry entry) {
                return new C23695a(this, entry);
            }
        }

        public C11514c(InterfaceC11602i0 interfaceC11602i0) {
            this.f35407a = interfaceC11602i0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f35407a.clear();
        }

        @Override // com.google.common.collect.AbstractC11588d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
        public boolean contains(Object obj) {
            return this.f35407a.containsKey(obj);
        }

        @Override // com.google.common.collect.InterfaceC11604j0
        public int count(Object obj) {
            Collection collection = (Collection) Maps.m41226w(this.f35407a.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.AbstractC11588d
        public int distinctElements() {
            return this.f35407a.asMap().size();
        }

        @Override // com.google.common.collect.AbstractC11588d
        public Iterator elementIterator() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
        public Set elementSet() {
            return this.f35407a.keySet();
        }

        @Override // com.google.common.collect.AbstractC11588d
        public Iterator entryIterator() {
            return new a(this, this.f35407a.asMap().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.InterfaceC11604j0
        public Iterator iterator() {
            return Maps.m41216m(this.f35407a.entries().iterator());
        }

        @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
        public int remove(Object obj, int i11) {
            AbstractC11609m.m41460b(i11, "occurrences");
            if (i11 == 0) {
                return count(obj);
            }
            Collection collection = (Collection) Maps.m41226w(this.f35407a.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i11 >= size) {
                collection.clear();
                return size;
            }
            Iterator it = collection.iterator();
            for (int i12 = 0; i12 < i11; i12++) {
                it.next();
                it.remove();
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
        public int size() {
            return this.f35407a.size();
        }
    }

    /* renamed from: c */
    public static boolean m41248c(InterfaceC11602i0 interfaceC11602i0, Object obj) {
        if (obj == interfaceC11602i0) {
            return true;
        }
        if (obj instanceof InterfaceC11602i0) {
            return interfaceC11602i0.asMap().equals(((InterfaceC11602i0) obj).asMap());
        }
        return false;
    }

    /* renamed from: d */
    public static Collection m41249d(Collection collection) {
        return collection instanceof Set ? Maps.m41197G((Set) collection) : new Maps.C11506r(Collections.unmodifiableCollection(collection));
    }

    /* renamed from: e */
    public static Collection m41250e(Collection collection) {
        return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }

    public static class CustomSortedSetMultimap<K, V> extends AbstractSortedSetMultimap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        transient InterfaceC11271s factory;

        @CheckForNull
        transient Comparator<? super V> valueComparator;

        public CustomSortedSetMultimap(Map<K, Collection<V>> map, InterfaceC11271s interfaceC11271s) {
            super(map);
            this.factory = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
            this.valueComparator = ((SortedSet) interfaceC11271s.get()).comparator();
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            InterfaceC11271s interfaceC11271s = (InterfaceC11271s) objectInputStream.readObject();
            this.factory = interfaceC11271s;
            this.valueComparator = ((SortedSet) interfaceC11271s.get()).comparator();
            setMap((Map) objectInputStream.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.InterfaceC11636z0
        @CheckForNull
        public Comparator<? super V> valueComparator() {
            return this.valueComparator;
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public SortedSet<V> createCollection() {
            return (SortedSet) this.factory.get();
        }
    }
}
