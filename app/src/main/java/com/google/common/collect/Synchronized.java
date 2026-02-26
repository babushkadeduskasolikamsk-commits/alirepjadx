package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.collect.InterfaceC11581a1;
import com.google.common.collect.InterfaceC11604j0;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Synchronized {

    public static class SynchronizedAsMap<K, V> extends SynchronizedMap<K, Collection<V>> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Set<Map.Entry<K, Collection<V>>> asMapEntrySet;

        @CheckForNull
        transient Collection<Collection<V>> asMapValues;

        public SynchronizedAsMap(Map<K, Collection<V>> map, @CheckForNull Object obj) {
            super(map, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public boolean containsValue(@CheckForNull Object obj) {
            return values().contains(obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<Map.Entry<K, Collection<V>>> entrySet() {
            Set<Map.Entry<K, Collection<V>>> set;
            synchronized (this.mutex) {
                try {
                    if (this.asMapEntrySet == null) {
                        this.asMapEntrySet = new SynchronizedAsMapEntries(delegate().entrySet(), this.mutex);
                    }
                    set = this.asMapEntrySet;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection<Collection<V>> values() {
            Collection<Collection<V>> collection;
            synchronized (this.mutex) {
                try {
                    if (this.asMapValues == null) {
                        this.asMapValues = new SynchronizedAsMapValues(delegate().values(), this.mutex);
                    }
                    collection = this.asMapValues;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        @CheckForNull
        public Collection<V> get(@CheckForNull Object obj) {
            Collection<V> collectionM41330q;
            synchronized (this.mutex) {
                Collection collection = (Collection) super.get(obj);
                collectionM41330q = collection == null ? null : Synchronized.m41330q(collection, this.mutex);
            }
            return collectionM41330q;
        }
    }

    public static class SynchronizedAsMapValues<V> extends SynchronizedCollection<Collection<V>> {
        private static final long serialVersionUID = 0;

        /* renamed from: com.google.common.collect.Synchronized$SynchronizedAsMapValues$a */
        public class C11557a extends AbstractC11587c1 {
            public C11557a(Iterator it) {
                super(it);
            }

            @Override // com.google.common.collect.AbstractC11587c1
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Collection mo41086a(Collection collection) {
                return Synchronized.m41330q(collection, SynchronizedAsMapValues.this.mutex);
            }
        }

        public SynchronizedAsMapValues(Collection<Collection<V>> collection, @CheckForNull Object obj) {
            super(collection, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Collection<V>> iterator() {
            return new C11557a(super.iterator());
        }
    }

    @VisibleForTesting
    public static class SynchronizedBiMap<K, V> extends SynchronizedMap<K, V> implements InterfaceC11605k, Serializable {
        private static final long serialVersionUID = 0;

        @RetainedWith
        @CheckForNull
        private transient InterfaceC11605k inverse;

        @CheckForNull
        private transient Set<V> valueSet;

        @Override // com.google.common.collect.InterfaceC11605k
        @CheckForNull
        public V forcePut(K k11, V v11) {
            V v12;
            synchronized (this.mutex) {
                v12 = (V) delegate().forcePut(k11, v11);
            }
            return v12;
        }

        @Override // com.google.common.collect.InterfaceC11605k
        public InterfaceC11605k inverse() {
            InterfaceC11605k interfaceC11605k;
            synchronized (this.mutex) {
                try {
                    if (this.inverse == null) {
                        this.inverse = new SynchronizedBiMap(delegate().inverse(), this.mutex, this);
                    }
                    interfaceC11605k = this.inverse;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return interfaceC11605k;
        }

        private SynchronizedBiMap(InterfaceC11605k interfaceC11605k, @CheckForNull Object obj, @CheckForNull InterfaceC11605k interfaceC11605k2) {
            super(interfaceC11605k, obj);
            this.inverse = interfaceC11605k2;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<V> values() {
            Set<V> set;
            synchronized (this.mutex) {
                try {
                    if (this.valueSet == null) {
                        this.valueSet = Synchronized.m41327n(delegate().values(), this.mutex);
                    }
                    set = this.valueSet;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        public InterfaceC11605k delegate() {
            return (InterfaceC11605k) super.delegate();
        }
    }

    @VisibleForTesting
    public static class SynchronizedCollection<E> extends SynchronizedObject implements Collection<E> {
        private static final long serialVersionUID = 0;

        @Override // java.util.Collection
        public boolean add(E e11) {
            boolean zAdd;
            synchronized (this.mutex) {
                zAdd = delegate().add(e11);
            }
            return zAdd;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            boolean zAddAll;
            synchronized (this.mutex) {
                zAddAll = delegate().addAll(collection);
            }
            return zAddAll;
        }

        @Override // java.util.Collection
        public void clear() {
            synchronized (this.mutex) {
                delegate().clear();
            }
        }

        public boolean contains(@CheckForNull Object obj) {
            boolean zContains;
            synchronized (this.mutex) {
                zContains = delegate().contains(obj);
            }
            return zContains;
        }

        public boolean containsAll(Collection<?> collection) {
            boolean zContainsAll;
            synchronized (this.mutex) {
                zContainsAll = delegate().containsAll(collection);
            }
            return zContainsAll;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.mutex) {
                zIsEmpty = delegate().isEmpty();
            }
            return zIsEmpty;
        }

        public Iterator<E> iterator() {
            return delegate().iterator();
        }

        public boolean remove(@CheckForNull Object obj) {
            boolean zRemove;
            synchronized (this.mutex) {
                zRemove = delegate().remove(obj);
            }
            return zRemove;
        }

        public boolean removeAll(Collection<?> collection) {
            boolean zRemoveAll;
            synchronized (this.mutex) {
                zRemoveAll = delegate().removeAll(collection);
            }
            return zRemoveAll;
        }

        public boolean retainAll(Collection<?> collection) {
            boolean zRetainAll;
            synchronized (this.mutex) {
                zRetainAll = delegate().retainAll(collection);
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public int size() {
            int size;
            synchronized (this.mutex) {
                size = delegate().size();
            }
            return size;
        }

        public Object[] toArray() {
            Object[] array;
            synchronized (this.mutex) {
                array = delegate().toArray();
            }
            return array;
        }

        private SynchronizedCollection(Collection<E> collection, @CheckForNull Object obj) {
            super(collection, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        public Collection<E> delegate() {
            return (Collection) super.delegate();
        }

        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.mutex) {
                tArr2 = (T[]) delegate().toArray(tArr);
            }
            return tArr2;
        }
    }

    @GwtIncompatible
    public static class SynchronizedEntry<K, V> extends SynchronizedObject implements Map.Entry<K, V> {
        private static final long serialVersionUID = 0;

        public SynchronizedEntry(Map.Entry<K, V> entry, @CheckForNull Object obj) {
            super(entry, obj);
        }

        @Override // java.util.Map.Entry
        public boolean equals(@CheckForNull Object obj) {
            boolean zEquals;
            synchronized (this.mutex) {
                zEquals = delegate().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            K key;
            synchronized (this.mutex) {
                key = delegate().getKey();
            }
            return key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            V value;
            synchronized (this.mutex) {
                value = delegate().getValue();
            }
            return value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = delegate().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V value;
            synchronized (this.mutex) {
                value = delegate().setValue(v11);
            }
            return value;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        public Map.Entry<K, V> delegate() {
            return (Map.Entry) super.delegate();
        }
    }

    public static class SynchronizedList<E> extends SynchronizedCollection<E> implements List<E> {
        private static final long serialVersionUID = 0;

        public SynchronizedList(List<E> list, @CheckForNull Object obj) {
            super(list, obj);
        }

        @Override // java.util.List
        public void add(int i11, E e11) {
            synchronized (this.mutex) {
                delegate().add(i11, e11);
            }
        }

        @Override // java.util.List
        public boolean addAll(int i11, Collection<? extends E> collection) {
            boolean zAddAll;
            synchronized (this.mutex) {
                zAddAll = delegate().addAll(i11, collection);
            }
            return zAddAll;
        }

        @Override // java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = delegate().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.List
        public E get(int i11) {
            E e11;
            synchronized (this.mutex) {
                e11 = delegate().get(i11);
            }
            return e11;
        }

        @Override // java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = delegate().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.List
        public int indexOf(@CheckForNull Object obj) {
            int iIndexOf;
            synchronized (this.mutex) {
                iIndexOf = delegate().indexOf(obj);
            }
            return iIndexOf;
        }

        @Override // java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            int iLastIndexOf;
            synchronized (this.mutex) {
                iLastIndexOf = delegate().lastIndexOf(obj);
            }
            return iLastIndexOf;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator() {
            return delegate().listIterator();
        }

        @Override // java.util.List
        public E remove(int i11) {
            E eRemove;
            synchronized (this.mutex) {
                eRemove = delegate().remove(i11);
            }
            return eRemove;
        }

        @Override // java.util.List
        public E set(int i11, E e11) {
            E e12;
            synchronized (this.mutex) {
                e12 = delegate().set(i11, e11);
            }
            return e12;
        }

        @Override // java.util.List
        public List<E> subList(int i11, int i12) {
            List<E> listM41321h;
            synchronized (this.mutex) {
                listM41321h = Synchronized.m41321h(delegate().subList(i11, i12), this.mutex);
            }
            return listM41321h;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator(int i11) {
            return delegate().listIterator(i11);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        public List<E> delegate() {
            return (List) super.delegate();
        }
    }

    public static class SynchronizedListMultimap<K, V> extends SynchronizedMultimap<K, V> implements InterfaceC11600h0 {
        private static final long serialVersionUID = 0;

        public SynchronizedListMultimap(InterfaceC11600h0 interfaceC11600h0, @CheckForNull Object obj) {
            super(interfaceC11600h0, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection get(Object obj) {
            return get((SynchronizedListMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
            return replaceValues((SynchronizedListMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public List<V> get(K k11) {
            List<V> listM41321h;
            synchronized (this.mutex) {
                listM41321h = Synchronized.m41321h(delegate().get((Object) k11), this.mutex);
            }
            return listM41321h;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public List<V> removeAll(@CheckForNull Object obj) {
            List<V> listRemoveAll;
            synchronized (this.mutex) {
                listRemoveAll = delegate().removeAll(obj);
            }
            return listRemoveAll;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public List<V> replaceValues(K k11, Iterable<? extends V> iterable) {
            List<V> listReplaceValues;
            synchronized (this.mutex) {
                listReplaceValues = delegate().replaceValues((Object) k11, (Iterable) iterable);
            }
            return listReplaceValues;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        public InterfaceC11600h0 delegate() {
            return (InterfaceC11600h0) super.delegate();
        }
    }

    public static class SynchronizedMap<K, V> extends SynchronizedObject implements Map<K, V> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Set<Map.Entry<K, V>> entrySet;

        @CheckForNull
        transient Set<K> keySet;

        @CheckForNull
        transient Collection<V> values;

        public SynchronizedMap(Map<K, V> map, @CheckForNull Object obj) {
            super(map, obj);
        }

        @Override // java.util.Map
        public void clear() {
            synchronized (this.mutex) {
                delegate().clear();
            }
        }

        @Override // java.util.Map
        public boolean containsKey(@CheckForNull Object obj) {
            boolean zContainsKey;
            synchronized (this.mutex) {
                zContainsKey = delegate().containsKey(obj);
            }
            return zContainsKey;
        }

        public boolean containsValue(@CheckForNull Object obj) {
            boolean zContainsValue;
            synchronized (this.mutex) {
                zContainsValue = delegate().containsValue(obj);
            }
            return zContainsValue;
        }

        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.mutex) {
                try {
                    if (this.entrySet == null) {
                        this.entrySet = Synchronized.m41327n(delegate().entrySet(), this.mutex);
                    }
                    set = this.entrySet;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public boolean equals(@CheckForNull Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = delegate().equals(obj);
            }
            return zEquals;
        }

        @CheckForNull
        public V get(@CheckForNull Object obj) {
            V v11;
            synchronized (this.mutex) {
                v11 = delegate().get(obj);
            }
            return v11;
        }

        @Override // java.util.Map
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = delegate().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.mutex) {
                zIsEmpty = delegate().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // java.util.Map
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.mutex) {
                try {
                    if (this.keySet == null) {
                        this.keySet = Synchronized.m41327n(delegate().keySet(), this.mutex);
                    }
                    set = this.keySet;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return set;
        }

        @Override // java.util.Map
        @CheckForNull
        public V put(K k11, V v11) {
            V vPut;
            synchronized (this.mutex) {
                vPut = delegate().put(k11, v11);
            }
            return vPut;
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            synchronized (this.mutex) {
                delegate().putAll(map);
            }
        }

        @Override // java.util.Map
        @CheckForNull
        public V remove(@CheckForNull Object obj) {
            V vRemove;
            synchronized (this.mutex) {
                vRemove = delegate().remove(obj);
            }
            return vRemove;
        }

        @Override // java.util.Map
        public int size() {
            int size;
            synchronized (this.mutex) {
                size = delegate().size();
            }
            return size;
        }

        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.mutex) {
                try {
                    if (this.values == null) {
                        this.values = Synchronized.m41320g(delegate().values(), this.mutex);
                    }
                    collection = this.values;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        public Map<K, V> delegate() {
            return (Map) super.delegate();
        }
    }

    public static class SynchronizedMultimap<K, V> extends SynchronizedObject implements InterfaceC11602i0 {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Map<K, Collection<V>> asMap;

        @CheckForNull
        transient Collection<Map.Entry<K, V>> entries;

        @CheckForNull
        transient Set<K> keySet;

        @CheckForNull
        transient InterfaceC11604j0 keys;

        @CheckForNull
        transient Collection<V> valuesCollection;

        public SynchronizedMultimap(InterfaceC11602i0 interfaceC11602i0, @CheckForNull Object obj) {
            super(interfaceC11602i0, obj);
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Map<K, Collection<V>> asMap() {
            Map<K, Collection<V>> map;
            synchronized (this.mutex) {
                try {
                    if (this.asMap == null) {
                        this.asMap = new SynchronizedAsMap(delegate().asMap(), this.mutex);
                    }
                    map = this.asMap;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return map;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public void clear() {
            synchronized (this.mutex) {
                delegate().clear();
            }
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
            boolean zContainsEntry;
            synchronized (this.mutex) {
                zContainsEntry = delegate().containsEntry(obj, obj2);
            }
            return zContainsEntry;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean containsKey(@CheckForNull Object obj) {
            boolean zContainsKey;
            synchronized (this.mutex) {
                zContainsKey = delegate().containsKey(obj);
            }
            return zContainsKey;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean containsValue(@CheckForNull Object obj) {
            boolean zContainsValue;
            synchronized (this.mutex) {
                zContainsValue = delegate().containsValue(obj);
            }
            return zContainsValue;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection;
            synchronized (this.mutex) {
                try {
                    if (this.entries == null) {
                        this.entries = Synchronized.m41330q(delegate().entries(), this.mutex);
                    }
                    collection = this.entries;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean equals(@CheckForNull Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = delegate().equals(obj);
            }
            return zEquals;
        }

        public Collection<V> get(K k11) {
            Collection<V> collectionM41330q;
            synchronized (this.mutex) {
                collectionM41330q = Synchronized.m41330q(delegate().get(k11), this.mutex);
            }
            return collectionM41330q;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = delegate().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.mutex) {
                zIsEmpty = delegate().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.mutex) {
                try {
                    if (this.keySet == null) {
                        this.keySet = Synchronized.m41331r(delegate().keySet(), this.mutex);
                    }
                    set = this.keySet;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public InterfaceC11604j0 keys() {
            InterfaceC11604j0 interfaceC11604j0;
            synchronized (this.mutex) {
                try {
                    if (this.keys == null) {
                        this.keys = Synchronized.m41323j(delegate().keys(), this.mutex);
                    }
                    interfaceC11604j0 = this.keys;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return interfaceC11604j0;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean put(K k11, V v11) {
            boolean zPut;
            synchronized (this.mutex) {
                zPut = delegate().put(k11, v11);
            }
            return zPut;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean putAll(K k11, Iterable<? extends V> iterable) {
            boolean zPutAll;
            synchronized (this.mutex) {
                zPutAll = delegate().putAll(k11, iterable);
            }
            return zPutAll;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
            boolean zRemove;
            synchronized (this.mutex) {
                zRemove = delegate().remove(obj, obj2);
            }
            return zRemove;
        }

        public Collection<V> removeAll(@CheckForNull Object obj) {
            Collection<V> collectionRemoveAll;
            synchronized (this.mutex) {
                collectionRemoveAll = delegate().removeAll(obj);
            }
            return collectionRemoveAll;
        }

        public Collection<V> replaceValues(K k11, Iterable<? extends V> iterable) {
            Collection<V> collectionReplaceValues;
            synchronized (this.mutex) {
                collectionReplaceValues = delegate().replaceValues(k11, iterable);
            }
            return collectionReplaceValues;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public int size() {
            int size;
            synchronized (this.mutex) {
                size = delegate().size();
            }
            return size;
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.mutex) {
                try {
                    if (this.valuesCollection == null) {
                        this.valuesCollection = Synchronized.m41320g(delegate().values(), this.mutex);
                    }
                    collection = this.valuesCollection;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        public InterfaceC11602i0 delegate() {
            return (InterfaceC11602i0) super.delegate();
        }

        @Override // com.google.common.collect.InterfaceC11602i0
        public boolean putAll(InterfaceC11602i0 interfaceC11602i0) {
            boolean zPutAll;
            synchronized (this.mutex) {
                zPutAll = delegate().putAll(interfaceC11602i0);
            }
            return zPutAll;
        }
    }

    public static class SynchronizedObject implements Serializable {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        final Object delegate;
        final Object mutex;

        public SynchronizedObject(Object obj, @CheckForNull Object obj2) {
            this.delegate = AbstractC11267o.m40615p(obj);
            this.mutex = obj2 == null ? this : obj2;
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            synchronized (this.mutex) {
                objectOutputStream.defaultWriteObject();
            }
        }

        public Object delegate() {
            return this.delegate;
        }

        public String toString() {
            String string;
            synchronized (this.mutex) {
                string = this.delegate.toString();
            }
            return string;
        }
    }

    public static class SynchronizedRandomAccessList<E> extends SynchronizedList<E> implements RandomAccess {
        private static final long serialVersionUID = 0;

        public SynchronizedRandomAccessList(List<E> list, @CheckForNull Object obj) {
            super(list, obj);
        }
    }

    public static class SynchronizedSetMultimap<K, V> extends SynchronizedMultimap<K, V> implements InterfaceC11626u0 {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Set<Map.Entry<K, V>> entrySet;

        public SynchronizedSetMultimap(InterfaceC11626u0 interfaceC11626u0, @CheckForNull Object obj) {
            super(interfaceC11626u0, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection get(Object obj) {
            return get((SynchronizedSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
            return replaceValues((SynchronizedSetMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public Set<Map.Entry<K, V>> entries() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.mutex) {
                try {
                    if (this.entrySet == null) {
                        this.entrySet = Synchronized.m41327n(delegate().entries(), this.mutex);
                    }
                    set = this.entrySet;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public Set<V> get(K k11) {
            Set<V> setM41327n;
            synchronized (this.mutex) {
                setM41327n = Synchronized.m41327n(delegate().get((Object) k11), this.mutex);
            }
            return setM41327n;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public Set<V> removeAll(@CheckForNull Object obj) {
            Set<V> setRemoveAll;
            synchronized (this.mutex) {
                setRemoveAll = delegate().removeAll(obj);
            }
            return setRemoveAll;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public Set<V> replaceValues(K k11, Iterable<? extends V> iterable) {
            Set<V> setReplaceValues;
            synchronized (this.mutex) {
                setReplaceValues = delegate().replaceValues((Object) k11, (Iterable) iterable);
            }
            return setReplaceValues;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        public InterfaceC11626u0 delegate() {
            return (InterfaceC11626u0) super.delegate();
        }
    }

    public static class SynchronizedSortedSetMultimap<K, V> extends SynchronizedSetMultimap<K, V> implements InterfaceC11636z0 {
        private static final long serialVersionUID = 0;

        public SynchronizedSortedSetMultimap(InterfaceC11636z0 interfaceC11636z0, @CheckForNull Object obj) {
            super(interfaceC11636z0, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection get(Object obj) {
            return get((SynchronizedSortedSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
            return replaceValues((SynchronizedSortedSetMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.InterfaceC11636z0
        @CheckForNull
        public Comparator<? super V> valueComparator() {
            Comparator<? super V> comparatorValueComparator;
            synchronized (this.mutex) {
                comparatorValueComparator = delegate().valueComparator();
            }
            return comparatorValueComparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Set get(Object obj) {
            return get((SynchronizedSortedSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public /* bridge */ /* synthetic */ Set replaceValues(Object obj, Iterable iterable) {
            return replaceValues((SynchronizedSortedSetMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public SortedSet<V> get(K k11) {
            SortedSet<V> sortedSetM41329p;
            synchronized (this.mutex) {
                sortedSetM41329p = Synchronized.m41329p(delegate().get((Object) k11), this.mutex);
            }
            return sortedSetM41329p;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public SortedSet<V> removeAll(@CheckForNull Object obj) {
            SortedSet<V> sortedSetRemoveAll;
            synchronized (this.mutex) {
                sortedSetRemoveAll = delegate().removeAll(obj);
            }
            return sortedSetRemoveAll;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.InterfaceC11602i0
        public SortedSet<V> replaceValues(K k11, Iterable<? extends V> iterable) {
            SortedSet<V> sortedSetReplaceValues;
            synchronized (this.mutex) {
                sortedSetReplaceValues = delegate().replaceValues((Object) k11, (Iterable) iterable);
            }
            return sortedSetReplaceValues;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        public InterfaceC11636z0 delegate() {
            return (InterfaceC11636z0) super.delegate();
        }
    }

    public static final class SynchronizedTable<R, C, V> extends SynchronizedObject implements InterfaceC11581a1 {

        /* renamed from: com.google.common.collect.Synchronized$SynchronizedTable$a */
        public class C11558a implements InterfaceC11259g {
            public C11558a() {
            }

            @Override // com.google.common.base.InterfaceC11259g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map apply(Map map) {
                return Synchronized.m41322i(map, SynchronizedTable.this.mutex);
            }
        }

        /* renamed from: com.google.common.collect.Synchronized$SynchronizedTable$b */
        public class C11559b implements InterfaceC11259g {
            public C11559b() {
            }

            @Override // com.google.common.base.InterfaceC11259g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map apply(Map map) {
                return Synchronized.m41322i(map, SynchronizedTable.this.mutex);
            }
        }

        public SynchronizedTable(InterfaceC11581a1 interfaceC11581a1, @CheckForNull Object obj) {
            super(interfaceC11581a1, obj);
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public Set<InterfaceC11581a1.a> cellSet() {
            Set<InterfaceC11581a1.a> setM41327n;
            synchronized (this.mutex) {
                setM41327n = Synchronized.m41327n(delegate().cellSet(), this.mutex);
            }
            return setM41327n;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public void clear() {
            synchronized (this.mutex) {
                delegate().clear();
            }
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public Map<R, V> column(C c11) {
            Map<R, V> mapM41322i;
            synchronized (this.mutex) {
                mapM41322i = Synchronized.m41322i(delegate().column(c11), this.mutex);
            }
            return mapM41322i;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public Set<C> columnKeySet() {
            Set<C> setM41327n;
            synchronized (this.mutex) {
                setM41327n = Synchronized.m41327n(delegate().columnKeySet(), this.mutex);
            }
            return setM41327n;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public Map<C, Map<R, V>> columnMap() {
            Map<C, Map<R, V>> mapM41322i;
            synchronized (this.mutex) {
                mapM41322i = Synchronized.m41322i(Maps.m41193C(delegate().columnMap(), new C11559b()), this.mutex);
            }
            return mapM41322i;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public boolean contains(@CheckForNull Object obj, @CheckForNull Object obj2) {
            boolean zContains;
            synchronized (this.mutex) {
                zContains = delegate().contains(obj, obj2);
            }
            return zContains;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public boolean containsColumn(@CheckForNull Object obj) {
            boolean zContainsColumn;
            synchronized (this.mutex) {
                zContainsColumn = delegate().containsColumn(obj);
            }
            return zContainsColumn;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public boolean containsRow(@CheckForNull Object obj) {
            boolean zContainsRow;
            synchronized (this.mutex) {
                zContainsRow = delegate().containsRow(obj);
            }
            return zContainsRow;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public boolean containsValue(@CheckForNull Object obj) {
            boolean zContainsValue;
            synchronized (this.mutex) {
                zContainsValue = delegate().containsValue(obj);
            }
            return zContainsValue;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public boolean equals(@CheckForNull Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = delegate().equals(obj);
            }
            return zEquals;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        @CheckForNull
        public V get(@CheckForNull Object obj, @CheckForNull Object obj2) {
            V v11;
            synchronized (this.mutex) {
                v11 = (V) delegate().get(obj, obj2);
            }
            return v11;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = delegate().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.mutex) {
                zIsEmpty = delegate().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        @CheckForNull
        public V put(R r11, C c11, V v11) {
            V v12;
            synchronized (this.mutex) {
                v12 = (V) delegate().put(r11, c11, v11);
            }
            return v12;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public void putAll(InterfaceC11581a1 interfaceC11581a1) {
            synchronized (this.mutex) {
                delegate().putAll(interfaceC11581a1);
            }
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        @CheckForNull
        public V remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
            V v11;
            synchronized (this.mutex) {
                v11 = (V) delegate().remove(obj, obj2);
            }
            return v11;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public Map<C, V> row(R r11) {
            Map<C, V> mapM41322i;
            synchronized (this.mutex) {
                mapM41322i = Synchronized.m41322i(delegate().row(r11), this.mutex);
            }
            return mapM41322i;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public Set<R> rowKeySet() {
            Set<R> setM41327n;
            synchronized (this.mutex) {
                setM41327n = Synchronized.m41327n(delegate().rowKeySet(), this.mutex);
            }
            return setM41327n;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public Map<R, Map<C, V>> rowMap() {
            Map<R, Map<C, V>> mapM41322i;
            synchronized (this.mutex) {
                mapM41322i = Synchronized.m41322i(Maps.m41193C(delegate().rowMap(), new C11558a()), this.mutex);
            }
            return mapM41322i;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public int size() {
            int size;
            synchronized (this.mutex) {
                size = delegate().size();
            }
            return size;
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public Collection<V> values() {
            Collection<V> collectionM41320g;
            synchronized (this.mutex) {
                collectionM41320g = Synchronized.m41320g(delegate().values(), this.mutex);
            }
            return collectionM41320g;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        public InterfaceC11581a1 delegate() {
            return (InterfaceC11581a1) super.delegate();
        }
    }

    /* renamed from: g */
    public static Collection m41320g(Collection collection, Object obj) {
        return new SynchronizedCollection(collection, obj);
    }

    /* renamed from: h */
    public static List m41321h(List list, Object obj) {
        return list instanceof RandomAccess ? new SynchronizedRandomAccessList(list, obj) : new SynchronizedList(list, obj);
    }

    /* renamed from: i */
    public static Map m41322i(Map map, Object obj) {
        return new SynchronizedMap(map, obj);
    }

    /* renamed from: j */
    public static InterfaceC11604j0 m41323j(InterfaceC11604j0 interfaceC11604j0, Object obj) {
        return ((interfaceC11604j0 instanceof SynchronizedMultiset) || (interfaceC11604j0 instanceof ImmutableMultiset)) ? interfaceC11604j0 : new SynchronizedMultiset(interfaceC11604j0, obj);
    }

    /* renamed from: k */
    public static NavigableMap m41324k(NavigableMap navigableMap, Object obj) {
        return new SynchronizedNavigableMap(navigableMap, obj);
    }

    /* renamed from: l */
    public static NavigableSet m41325l(NavigableSet navigableSet, Object obj) {
        return new SynchronizedNavigableSet(navigableSet, obj);
    }

    /* renamed from: m */
    public static Map.Entry m41326m(Map.Entry entry, Object obj) {
        if (entry == null) {
            return null;
        }
        return new SynchronizedEntry(entry, obj);
    }

    /* renamed from: n */
    public static Set m41327n(Set set, Object obj) {
        return new SynchronizedSet(set, obj);
    }

    /* renamed from: o */
    public static SortedMap m41328o(SortedMap sortedMap, Object obj) {
        return new SynchronizedSortedMap(sortedMap, obj);
    }

    /* renamed from: p */
    public static SortedSet m41329p(SortedSet sortedSet, Object obj) {
        return new SynchronizedSortedSet(sortedSet, obj);
    }

    /* renamed from: q */
    public static Collection m41330q(Collection collection, Object obj) {
        return collection instanceof SortedSet ? m41329p((SortedSet) collection, obj) : collection instanceof Set ? m41327n((Set) collection, obj) : collection instanceof List ? m41321h((List) collection, obj) : m41320g(collection, obj);
    }

    /* renamed from: r */
    public static Set m41331r(Set set, Object obj) {
        return set instanceof SortedSet ? m41329p((SortedSet) set, obj) : m41327n(set, obj);
    }

    public static class SynchronizedMultiset<E> extends SynchronizedCollection<E> implements InterfaceC11604j0 {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Set<E> elementSet;

        @CheckForNull
        transient Set<InterfaceC11604j0.a> entrySet;

        public SynchronizedMultiset(InterfaceC11604j0 interfaceC11604j0, @CheckForNull Object obj) {
            super(interfaceC11604j0, obj);
        }

        @Override // com.google.common.collect.InterfaceC11604j0
        public int add(E e11, int i11) {
            int iAdd;
            synchronized (this.mutex) {
                iAdd = delegate().add(e11, i11);
            }
            return iAdd;
        }

        @Override // com.google.common.collect.InterfaceC11604j0
        public int count(@CheckForNull Object obj) {
            int iCount;
            synchronized (this.mutex) {
                iCount = delegate().count(obj);
            }
            return iCount;
        }

        @Override // com.google.common.collect.InterfaceC11604j0
        public Set<E> elementSet() {
            Set<E> set;
            synchronized (this.mutex) {
                try {
                    if (this.elementSet == null) {
                        this.elementSet = Synchronized.m41331r(delegate().elementSet(), this.mutex);
                    }
                    set = this.elementSet;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.InterfaceC11604j0
        public Set<InterfaceC11604j0.a> entrySet() {
            Set<InterfaceC11604j0.a> set;
            synchronized (this.mutex) {
                try {
                    if (this.entrySet == null) {
                        this.entrySet = Synchronized.m41331r(delegate().entrySet(), this.mutex);
                    }
                    set = this.entrySet;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return set;
        }

        @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
        public boolean equals(@CheckForNull Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = delegate().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = delegate().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.InterfaceC11604j0
        public int remove(@CheckForNull Object obj, int i11) {
            int iRemove;
            synchronized (this.mutex) {
                iRemove = delegate().remove(obj, i11);
            }
            return iRemove;
        }

        @Override // com.google.common.collect.InterfaceC11604j0
        public int setCount(E e11, int i11) {
            int count;
            synchronized (this.mutex) {
                count = delegate().setCount(e11, i11);
            }
            return count;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        public InterfaceC11604j0 delegate() {
            return (InterfaceC11604j0) super.delegate();
        }

        @Override // com.google.common.collect.InterfaceC11604j0
        public boolean setCount(E e11, int i11, int i12) {
            boolean count;
            synchronized (this.mutex) {
                count = delegate().setCount(e11, i11, i12);
            }
            return count;
        }
    }

    public static class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
        private static final long serialVersionUID = 0;

        public SynchronizedQueue(Queue<E> queue, @CheckForNull Object obj) {
            super(queue, obj);
        }

        @Override // java.util.Queue
        public E element() {
            E eElement;
            synchronized (this.mutex) {
                eElement = delegate().element();
            }
            return eElement;
        }

        @Override // java.util.Queue
        public boolean offer(E e11) {
            boolean zOffer;
            synchronized (this.mutex) {
                zOffer = delegate().offer(e11);
            }
            return zOffer;
        }

        @Override // java.util.Queue
        @CheckForNull
        public E peek() {
            E ePeek;
            synchronized (this.mutex) {
                ePeek = delegate().peek();
            }
            return ePeek;
        }

        @Override // java.util.Queue
        @CheckForNull
        public E poll() {
            E ePoll;
            synchronized (this.mutex) {
                ePoll = delegate().poll();
            }
            return ePoll;
        }

        @Override // java.util.Queue
        public E remove() {
            E eRemove;
            synchronized (this.mutex) {
                eRemove = delegate().remove();
            }
            return eRemove;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        public Queue<E> delegate() {
            return (Queue) super.delegate();
        }
    }

    public static class SynchronizedSet<E> extends SynchronizedCollection<E> implements Set<E> {
        private static final long serialVersionUID = 0;

        public SynchronizedSet(Set<E> set, @CheckForNull Object obj) {
            super(set, obj);
        }

        public boolean equals(@CheckForNull Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = delegate().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = delegate().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        public Set<E> delegate() {
            return (Set) super.delegate();
        }
    }

    public static class SynchronizedSortedMap<K, V> extends SynchronizedMap<K, V> implements SortedMap<K, V> {
        private static final long serialVersionUID = 0;

        public SynchronizedSortedMap(SortedMap<K, V> sortedMap, @CheckForNull Object obj) {
            super(sortedMap, obj);
        }

        @Override // java.util.SortedMap
        @CheckForNull
        public Comparator<? super K> comparator() {
            Comparator<? super K> comparator;
            synchronized (this.mutex) {
                comparator = delegate().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            K kFirstKey;
            synchronized (this.mutex) {
                kFirstKey = delegate().firstKey();
            }
            return kFirstKey;
        }

        public SortedMap<K, V> headMap(K k11) {
            SortedMap<K, V> sortedMapM41328o;
            synchronized (this.mutex) {
                sortedMapM41328o = Synchronized.m41328o(delegate().headMap(k11), this.mutex);
            }
            return sortedMapM41328o;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            K kLastKey;
            synchronized (this.mutex) {
                kLastKey = delegate().lastKey();
            }
            return kLastKey;
        }

        public SortedMap<K, V> subMap(K k11, K k12) {
            SortedMap<K, V> sortedMapM41328o;
            synchronized (this.mutex) {
                sortedMapM41328o = Synchronized.m41328o(delegate().subMap(k11, k12), this.mutex);
            }
            return sortedMapM41328o;
        }

        public SortedMap<K, V> tailMap(K k11) {
            SortedMap<K, V> sortedMapM41328o;
            synchronized (this.mutex) {
                sortedMapM41328o = Synchronized.m41328o(delegate().tailMap(k11), this.mutex);
            }
            return sortedMapM41328o;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        public SortedMap<K, V> delegate() {
            return (SortedMap) super.delegate();
        }
    }

    public static final class SynchronizedDeque<E> extends SynchronizedQueue<E> implements Deque<E> {
        private static final long serialVersionUID = 0;

        public SynchronizedDeque(Deque<E> deque, @CheckForNull Object obj) {
            super(deque, obj);
        }

        @Override // java.util.Deque
        public void addFirst(E e11) {
            synchronized (this.mutex) {
                delegate().addFirst(e11);
            }
        }

        @Override // java.util.Deque
        public void addLast(E e11) {
            synchronized (this.mutex) {
                delegate().addLast(e11);
            }
        }

        @Override // java.util.Deque
        public Iterator<E> descendingIterator() {
            Iterator<E> itDescendingIterator;
            synchronized (this.mutex) {
                itDescendingIterator = delegate().descendingIterator();
            }
            return itDescendingIterator;
        }

        @Override // java.util.Deque
        public E getFirst() {
            E first;
            synchronized (this.mutex) {
                first = delegate().getFirst();
            }
            return first;
        }

        @Override // java.util.Deque
        public E getLast() {
            E last;
            synchronized (this.mutex) {
                last = delegate().getLast();
            }
            return last;
        }

        @Override // java.util.Deque
        public boolean offerFirst(E e11) {
            boolean zOfferFirst;
            synchronized (this.mutex) {
                zOfferFirst = delegate().offerFirst(e11);
            }
            return zOfferFirst;
        }

        @Override // java.util.Deque
        public boolean offerLast(E e11) {
            boolean zOfferLast;
            synchronized (this.mutex) {
                zOfferLast = delegate().offerLast(e11);
            }
            return zOfferLast;
        }

        @Override // java.util.Deque
        @CheckForNull
        public E peekFirst() {
            E ePeekFirst;
            synchronized (this.mutex) {
                ePeekFirst = delegate().peekFirst();
            }
            return ePeekFirst;
        }

        @Override // java.util.Deque
        @CheckForNull
        public E peekLast() {
            E ePeekLast;
            synchronized (this.mutex) {
                ePeekLast = delegate().peekLast();
            }
            return ePeekLast;
        }

        @Override // java.util.Deque
        @CheckForNull
        public E pollFirst() {
            E ePollFirst;
            synchronized (this.mutex) {
                ePollFirst = delegate().pollFirst();
            }
            return ePollFirst;
        }

        @Override // java.util.Deque
        @CheckForNull
        public E pollLast() {
            E ePollLast;
            synchronized (this.mutex) {
                ePollLast = delegate().pollLast();
            }
            return ePollLast;
        }

        @Override // java.util.Deque
        public E pop() {
            E ePop;
            synchronized (this.mutex) {
                ePop = delegate().pop();
            }
            return ePop;
        }

        @Override // java.util.Deque
        public void push(E e11) {
            synchronized (this.mutex) {
                delegate().push(e11);
            }
        }

        @Override // java.util.Deque
        public E removeFirst() {
            E eRemoveFirst;
            synchronized (this.mutex) {
                eRemoveFirst = delegate().removeFirst();
            }
            return eRemoveFirst;
        }

        @Override // java.util.Deque
        public boolean removeFirstOccurrence(@CheckForNull Object obj) {
            boolean zRemoveFirstOccurrence;
            synchronized (this.mutex) {
                zRemoveFirstOccurrence = delegate().removeFirstOccurrence(obj);
            }
            return zRemoveFirstOccurrence;
        }

        @Override // java.util.Deque
        public E removeLast() {
            E eRemoveLast;
            synchronized (this.mutex) {
                eRemoveLast = delegate().removeLast();
            }
            return eRemoveLast;
        }

        @Override // java.util.Deque
        public boolean removeLastOccurrence(@CheckForNull Object obj) {
            boolean zRemoveLastOccurrence;
            synchronized (this.mutex) {
                zRemoveLastOccurrence = delegate().removeLastOccurrence(obj);
            }
            return zRemoveLastOccurrence;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedQueue, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        public Deque<E> delegate() {
            return (Deque) super.delegate();
        }
    }

    @GwtIncompatible
    @VisibleForTesting
    public static class SynchronizedNavigableMap<K, V> extends SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient NavigableSet<K> descendingKeySet;

        @CheckForNull
        transient NavigableMap<K, V> descendingMap;

        @CheckForNull
        transient NavigableSet<K> navigableKeySet;

        public SynchronizedNavigableMap(NavigableMap<K, V> navigableMap, @CheckForNull Object obj) {
            super(navigableMap, obj);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> ceilingEntry(K k11) {
            Map.Entry<K, V> entryM41326m;
            synchronized (this.mutex) {
                entryM41326m = Synchronized.m41326m(delegate().ceilingEntry(k11), this.mutex);
            }
            return entryM41326m;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K ceilingKey(K k11) {
            K kCeilingKey;
            synchronized (this.mutex) {
                kCeilingKey = delegate().ceilingKey(k11);
            }
            return kCeilingKey;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            synchronized (this.mutex) {
                try {
                    NavigableSet<K> navigableSet = this.descendingKeySet;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet<K> navigableSetM41325l = Synchronized.m41325l(delegate().descendingKeySet(), this.mutex);
                    this.descendingKeySet = navigableSetM41325l;
                    return navigableSetM41325l;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            synchronized (this.mutex) {
                try {
                    NavigableMap<K, V> navigableMap = this.descendingMap;
                    if (navigableMap != null) {
                        return navigableMap;
                    }
                    NavigableMap<K, V> navigableMapM41324k = Synchronized.m41324k(delegate().descendingMap(), this.mutex);
                    this.descendingMap = navigableMapM41324k;
                    return navigableMapM41324k;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> firstEntry() {
            Map.Entry<K, V> entryM41326m;
            synchronized (this.mutex) {
                entryM41326m = Synchronized.m41326m(delegate().firstEntry(), this.mutex);
            }
            return entryM41326m;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> floorEntry(K k11) {
            Map.Entry<K, V> entryM41326m;
            synchronized (this.mutex) {
                entryM41326m = Synchronized.m41326m(delegate().floorEntry(k11), this.mutex);
            }
            return entryM41326m;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K floorKey(K k11) {
            K kFloorKey;
            synchronized (this.mutex) {
                kFloorKey = delegate().floorKey(k11);
            }
            return kFloorKey;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K k11, boolean z11) {
            NavigableMap<K, V> navigableMapM41324k;
            synchronized (this.mutex) {
                navigableMapM41324k = Synchronized.m41324k(delegate().headMap(k11, z11), this.mutex);
            }
            return navigableMapM41324k;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> higherEntry(K k11) {
            Map.Entry<K, V> entryM41326m;
            synchronized (this.mutex) {
                entryM41326m = Synchronized.m41326m(delegate().higherEntry(k11), this.mutex);
            }
            return entryM41326m;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K higherKey(K k11) {
            K kHigherKey;
            synchronized (this.mutex) {
                kHigherKey = delegate().higherKey(k11);
            }
            return kHigherKey;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lastEntry() {
            Map.Entry<K, V> entryM41326m;
            synchronized (this.mutex) {
                entryM41326m = Synchronized.m41326m(delegate().lastEntry(), this.mutex);
            }
            return entryM41326m;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lowerEntry(K k11) {
            Map.Entry<K, V> entryM41326m;
            synchronized (this.mutex) {
                entryM41326m = Synchronized.m41326m(delegate().lowerEntry(k11), this.mutex);
            }
            return entryM41326m;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K lowerKey(K k11) {
            K kLowerKey;
            synchronized (this.mutex) {
                kLowerKey = delegate().lowerKey(k11);
            }
            return kLowerKey;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            synchronized (this.mutex) {
                try {
                    NavigableSet<K> navigableSet = this.navigableKeySet;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet<K> navigableSetM41325l = Synchronized.m41325l(delegate().navigableKeySet(), this.mutex);
                    this.navigableKeySet = navigableSetM41325l;
                    return navigableSetM41325l;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> pollFirstEntry() {
            Map.Entry<K, V> entryM41326m;
            synchronized (this.mutex) {
                entryM41326m = Synchronized.m41326m(delegate().pollFirstEntry(), this.mutex);
            }
            return entryM41326m;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> pollLastEntry() {
            Map.Entry<K, V> entryM41326m;
            synchronized (this.mutex) {
                entryM41326m = Synchronized.m41326m(delegate().pollLastEntry(), this.mutex);
            }
            return entryM41326m;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K k11, boolean z11, K k12, boolean z12) {
            NavigableMap<K, V> navigableMapM41324k;
            synchronized (this.mutex) {
                navigableMapM41324k = Synchronized.m41324k(delegate().subMap(k11, z11, k12, z12), this.mutex);
            }
            return navigableMapM41324k;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K k11, boolean z11) {
            NavigableMap<K, V> navigableMapM41324k;
            synchronized (this.mutex) {
                navigableMapM41324k = Synchronized.m41324k(delegate().tailMap(k11, z11), this.mutex);
            }
            return navigableMapM41324k;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        public NavigableMap<K, V> delegate() {
            return (NavigableMap) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(K k11) {
            return headMap(k11, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(K k11, K k12) {
            return subMap(k11, true, k12, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(K k11) {
            return tailMap(k11, true);
        }
    }

    @GwtIncompatible
    @VisibleForTesting
    public static class SynchronizedNavigableSet<E> extends SynchronizedSortedSet<E> implements NavigableSet<E> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient NavigableSet<E> descendingSet;

        public SynchronizedNavigableSet(NavigableSet<E> navigableSet, @CheckForNull Object obj) {
            super(navigableSet, obj);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E ceiling(E e11) {
            E eCeiling;
            synchronized (this.mutex) {
                eCeiling = delegate().ceiling(e11);
            }
            return eCeiling;
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return delegate().descendingIterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            synchronized (this.mutex) {
                try {
                    NavigableSet<E> navigableSet = this.descendingSet;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet<E> navigableSetM41325l = Synchronized.m41325l(delegate().descendingSet(), this.mutex);
                    this.descendingSet = navigableSetM41325l;
                    return navigableSetM41325l;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E floor(E e11) {
            E eFloor;
            synchronized (this.mutex) {
                eFloor = delegate().floor(e11);
            }
            return eFloor;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E e11, boolean z11) {
            NavigableSet<E> navigableSetM41325l;
            synchronized (this.mutex) {
                navigableSetM41325l = Synchronized.m41325l(delegate().headSet(e11, z11), this.mutex);
            }
            return navigableSetM41325l;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E higher(E e11) {
            E eHigher;
            synchronized (this.mutex) {
                eHigher = delegate().higher(e11);
            }
            return eHigher;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E lower(E e11) {
            E eLower;
            synchronized (this.mutex) {
                eLower = delegate().lower(e11);
            }
            return eLower;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollFirst() {
            E ePollFirst;
            synchronized (this.mutex) {
                ePollFirst = delegate().pollFirst();
            }
            return ePollFirst;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollLast() {
            E ePollLast;
            synchronized (this.mutex) {
                ePollLast = delegate().pollLast();
            }
            return ePollLast;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E e11, boolean z11, E e12, boolean z12) {
            NavigableSet<E> navigableSetM41325l;
            synchronized (this.mutex) {
                navigableSetM41325l = Synchronized.m41325l(delegate().subSet(e11, z11, e12, z12), this.mutex);
            }
            return navigableSetM41325l;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E e11, boolean z11) {
            NavigableSet<E> navigableSetM41325l;
            synchronized (this.mutex) {
                navigableSetM41325l = Synchronized.m41325l(delegate().tailSet(e11, z11), this.mutex);
            }
            return navigableSetM41325l;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> headSet(E e11) {
            return headSet(e11, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> tailSet(E e11) {
            return tailSet(e11, true);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        public NavigableSet<E> delegate() {
            return (NavigableSet) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> subSet(E e11, E e12) {
            return subSet(e11, true, e12, false);
        }
    }

    public static class SynchronizedSortedSet<E> extends SynchronizedSet<E> implements SortedSet<E> {
        private static final long serialVersionUID = 0;

        public SynchronizedSortedSet(SortedSet<E> sortedSet, @CheckForNull Object obj) {
            super(sortedSet, obj);
        }

        @Override // java.util.SortedSet
        @CheckForNull
        public Comparator<? super E> comparator() {
            Comparator<? super E> comparator;
            synchronized (this.mutex) {
                comparator = delegate().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedSet
        public E first() {
            E eFirst;
            synchronized (this.mutex) {
                eFirst = delegate().first();
            }
            return eFirst;
        }

        public SortedSet<E> headSet(E e11) {
            SortedSet<E> sortedSetM41329p;
            synchronized (this.mutex) {
                sortedSetM41329p = Synchronized.m41329p(delegate().headSet(e11), this.mutex);
            }
            return sortedSetM41329p;
        }

        @Override // java.util.SortedSet
        public E last() {
            E eLast;
            synchronized (this.mutex) {
                eLast = delegate().last();
            }
            return eLast;
        }

        public SortedSet<E> subSet(E e11, E e12) {
            SortedSet<E> sortedSetM41329p;
            synchronized (this.mutex) {
                sortedSetM41329p = Synchronized.m41329p(delegate().subSet(e11, e12), this.mutex);
            }
            return sortedSetM41329p;
        }

        public SortedSet<E> tailSet(E e11) {
            SortedSet<E> sortedSetM41329p;
            synchronized (this.mutex) {
                sortedSetM41329p = Synchronized.m41329p(delegate().tailSet(e11), this.mutex);
            }
            return sortedSetM41329p;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        public SortedSet<E> delegate() {
            return (SortedSet) super.delegate();
        }
    }

    public static class SynchronizedAsMapEntries<K, V> extends SynchronizedSet<Map.Entry<K, Collection<V>>> {
        private static final long serialVersionUID = 0;

        /* renamed from: com.google.common.collect.Synchronized$SynchronizedAsMapEntries$a */
        public class C11556a extends AbstractC11587c1 {

            /* renamed from: com.google.common.collect.Synchronized$SynchronizedAsMapEntries$a$a */
            public class a extends AbstractC11629w {

                /* renamed from: a */
                public final /* synthetic */ Map.Entry f35468a;

                public a(Map.Entry entry) {
                    this.f35468a = entry;
                }

                @Override // com.google.common.collect.AbstractC11635z
                /* renamed from: b */
                public Map.Entry delegate() {
                    return this.f35468a;
                }

                @Override // com.google.common.collect.AbstractC11629w, java.util.Map.Entry
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Collection getValue() {
                    return Synchronized.m41330q((Collection) this.f35468a.getValue(), SynchronizedAsMapEntries.this.mutex);
                }
            }

            public C11556a(Iterator it) {
                super(it);
            }

            @Override // com.google.common.collect.AbstractC11587c1
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo41086a(Map.Entry entry) {
                return new a(entry);
            }
        }

        public SynchronizedAsMapEntries(Set<Map.Entry<K, Collection<V>>> set, @CheckForNull Object obj) {
            super(set, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            boolean zM41209f;
            synchronized (this.mutex) {
                zM41209f = Maps.m41209f(delegate(), obj);
            }
            return zM41209f;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            boolean zM41495a;
            synchronized (this.mutex) {
                zM41495a = AbstractC11611n.m41495a(delegate(), collection);
            }
            return zM41495a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, java.util.Collection, java.util.Set
        public boolean equals(@CheckForNull Object obj) {
            boolean zM41285a;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zM41285a = Sets.m41285a(delegate(), obj);
            }
            return zM41285a;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, Collection<V>>> iterator() {
            return new C11556a(super.iterator());
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            boolean zM41224u;
            synchronized (this.mutex) {
                zM41224u = Maps.m41224u(delegate(), obj);
            }
            return zM41224u;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            boolean zM41079r;
            synchronized (this.mutex) {
                zM41079r = Iterators.m41079r(delegate().iterator(), collection);
            }
            return zM41079r;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            boolean zM41080s;
            synchronized (this.mutex) {
                zM41080s = Iterators.m41080s(delegate().iterator(), collection);
            }
            return zM41080s;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            Object[] objArrM41456f;
            synchronized (this.mutex) {
                objArrM41456f = AbstractC11608l0.m41456f(delegate());
            }
            return objArrM41456f;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.mutex) {
                tArr2 = (T[]) AbstractC11608l0.m41457g(delegate(), tArr);
            }
            return tArr2;
        }
    }
}
