package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.AbstractC11585c;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
abstract class AbstractMapBasedMultimap<K, V> extends AbstractC11585c implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;
    private transient Map<K, Collection<V>> map;
    private transient int totalSize;

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$a */
    public class C11346a extends AbstractC11349d {
        public C11346a(AbstractMapBasedMultimap abstractMapBasedMultimap) {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.AbstractC11349d
        /* renamed from: a */
        public Object mo40771a(Object obj, Object obj2) {
            return obj2;
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$b */
    public class C11347b extends AbstractC11349d {
        public C11347b(AbstractMapBasedMultimap abstractMapBasedMultimap) {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.AbstractC11349d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo40771a(Object obj, Object obj2) {
            return Maps.m41213j(obj, obj2);
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$c */
    public class C11348c extends Maps.AbstractC11509u {

        /* renamed from: d */
        public final transient Map f35116d;

        /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$c$a */
        public class a extends Maps.AbstractC11498j {
            public a() {
            }

            @Override // com.google.common.collect.Maps.AbstractC11498j
            /* renamed from: b */
            public Map mo40777b() {
                return C11348c.this;
            }

            @Override // com.google.common.collect.Maps.AbstractC11498j, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return AbstractC11611n.m41497c(C11348c.this.f35116d.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return C11348c.this.new b();
            }

            @Override // com.google.common.collect.Maps.AbstractC11498j, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractMapBasedMultimap.this.removeValuesForKey(entry.getKey());
                return true;
            }
        }

        /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$c$b */
        public class b implements Iterator {

            /* renamed from: a */
            public final Iterator f35119a;

            /* renamed from: b */
            public Collection f35120b;

            public b() {
                this.f35119a = C11348c.this.f35116d.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.f35119a.next();
                this.f35120b = (Collection) entry.getValue();
                return C11348c.this.m40776f(entry);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f35119a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC11267o.m40621v(this.f35120b != null, "no calls to next() since the last call to remove()");
                this.f35119a.remove();
                AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, this.f35120b.size());
                this.f35120b.clear();
                this.f35120b = null;
            }
        }

        public C11348c(Map map) {
            this.f35116d = map;
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: a */
        public Set mo40773a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f35116d == AbstractMapBasedMultimap.this.map) {
                AbstractMapBasedMultimap.this.clear();
            } else {
                Iterators.m41065d(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return Maps.m41225v(this.f35116d, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection<V> collection = (Collection) Maps.m41226w(this.f35116d, obj);
            if (collection == null) {
                return null;
            }
            return AbstractMapBasedMultimap.this.wrapCollection(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection<? extends V> collection = (Collection) this.f35116d.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection<V> collectionCreateCollection = AbstractMapBasedMultimap.this.createCollection();
            collectionCreateCollection.addAll(collection);
            AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, collection.size());
            collection.clear();
            return collectionCreateCollection;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f35116d.equals(obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        public Map.Entry m40776f(Map.Entry entry) {
            Object key = entry.getKey();
            return Maps.m41213j(key, AbstractMapBasedMultimap.this.wrapCollection(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f35116d.hashCode();
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u, java.util.AbstractMap, java.util.Map
        /* renamed from: keySet */
        public Set mo40781h() {
            return AbstractMapBasedMultimap.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f35116d.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f35116d.toString();
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$d */
    public abstract class AbstractC11349d implements Iterator {

        /* renamed from: a */
        public final Iterator f35122a;

        /* renamed from: b */
        public Object f35123b = null;

        /* renamed from: c */
        public Collection f35124c = null;

        /* renamed from: d */
        public Iterator f35125d = Iterators.m41071j();

        public AbstractC11349d() {
            this.f35122a = AbstractMapBasedMultimap.this.map.entrySet().iterator();
        }

        /* renamed from: a */
        public abstract Object mo40771a(Object obj, Object obj2);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35122a.hasNext() || this.f35125d.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f35125d.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f35122a.next();
                this.f35123b = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f35124c = collection;
                this.f35125d = collection.iterator();
            }
            return mo40771a(AbstractC11606k0.m41447a(this.f35123b), this.f35125d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f35125d.remove();
            Collection collection = this.f35124c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f35122a.remove();
            }
            AbstractMapBasedMultimap.access$210(AbstractMapBasedMultimap.this);
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$e */
    public class C11350e extends Maps.C11501m {

        /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$e$a */
        public class a implements Iterator {

            /* renamed from: a */
            public Map.Entry f35128a;

            /* renamed from: b */
            public final /* synthetic */ Iterator f35129b;

            public a(Iterator it) {
                this.f35129b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f35129b.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.f35129b.next();
                this.f35128a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC11267o.m40621v(this.f35128a != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) this.f35128a.getValue();
                this.f35129b.remove();
                AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, collection.size());
                collection.clear();
                this.f35128a = null;
            }
        }

        public C11350e(Map map) {
            super(map);
        }

        @Override // com.google.common.collect.Maps.C11501m, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterators.m41065d(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return mo41241d().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || mo41241d().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return mo41241d().keySet().hashCode();
        }

        @Override // com.google.common.collect.Maps.C11501m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a(mo41241d().entrySet().iterator());
        }

        @Override // com.google.common.collect.Maps.C11501m, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) mo41241d().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$f */
    public class C11351f extends C11354i implements NavigableMap {
        public C11351f(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry<K, V> entryCeilingEntry = mo40782i().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m40776f(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo40782i().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return new C11351f(mo40782i().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry<K, V> entryFirstEntry = mo40782i().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m40776f(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry<K, V> entryFloorEntry = mo40782i().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return m40776f(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo40782i().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry<K, V> entryHigherEntry = mo40782i().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return m40776f(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo40782i().higherKey(obj);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11354i
        /* renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet mo40780g() {
            return new C11352g(mo40782i());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11354i, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        /* renamed from: l */
        public Map.Entry m40785l(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection<V> collectionCreateCollection = AbstractMapBasedMultimap.this.createCollection();
            collectionCreateCollection.addAll((Collection) entry.getValue());
            it.remove();
            return Maps.m41213j(entry.getKey(), AbstractMapBasedMultimap.this.unmodifiableCollectionSubclass(collectionCreateCollection));
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry<K, V> entryLastEntry = mo40782i().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m40776f(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry<K, V> entryLowerEntry = mo40782i().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return m40776f(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo40782i().lowerKey(obj);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11354i
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableMap mo40782i() {
            return (NavigableMap) super.mo40782i();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11354i, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return mo40781h();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11354i, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return m40785l(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return m40785l(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z11) {
            return new C11351f(mo40782i().headMap(obj, z11));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11354i, com.google.common.collect.AbstractMapBasedMultimap.C11348c, com.google.common.collect.Maps.AbstractC11509u, java.util.AbstractMap, java.util.Map
        /* renamed from: keySet, reason: merged with bridge method [inline-methods] */
        public NavigableSet mo40781h() {
            return (NavigableSet) super.mo40781h();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z11, Object obj2, boolean z12) {
            return new C11351f(mo40782i().subMap(obj, z11, obj2, z12));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z11) {
            return new C11351f(mo40782i().tailMap(obj, z11));
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$g */
    public class C11352g extends C11355j implements NavigableSet {
        public C11352g(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo40789d().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return new C11352g(mo40789d().descendingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11355j, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo40789d().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo40789d().higherKey(obj);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11355j
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap mo40789d() {
            return (NavigableMap) super.mo40789d();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11355j, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11355j, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo40789d().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Iterators.m41078q(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Iterators.m41078q(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z11) {
            return new C11352g(mo40789d().headMap(obj, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z11, Object obj2, boolean z12) {
            return new C11352g(mo40789d().subMap(obj, z11, obj2, z12));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z11) {
            return new C11352g(mo40789d().tailMap(obj, z11));
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$h */
    public class C11353h extends C11357l implements RandomAccess {
        public C11353h(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, List list, C11356k c11356k) {
            super(obj, list, c11356k);
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$i */
    public class C11354i extends C11348c implements SortedMap {

        /* renamed from: f */
        public SortedSet f35133f;

        public C11354i(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return mo40782i().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo40782i().firstKey();
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: g */
        public SortedSet mo40780g() {
            return new C11355j(mo40782i());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11348c, com.google.common.collect.Maps.AbstractC11509u, java.util.AbstractMap, java.util.Map
        /* renamed from: h */
        public SortedSet mo40781h() {
            SortedSet sortedSet = this.f35133f;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetMo40780g = mo40780g();
            this.f35133f = sortedSetMo40780g;
            return sortedSetMo40780g;
        }

        public SortedMap headMap(Object obj) {
            return new C11354i(mo40782i().headMap(obj));
        }

        /* renamed from: i */
        public SortedMap mo40782i() {
            return (SortedMap) this.f35116d;
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo40782i().lastKey();
        }

        public SortedMap subMap(Object obj, Object obj2) {
            return new C11354i(mo40782i().subMap(obj, obj2));
        }

        public SortedMap tailMap(Object obj) {
            return new C11354i(mo40782i().tailMap(obj));
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$j */
    public class C11355j extends C11350e implements SortedSet {
        public C11355j(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo40789d().comparator();
        }

        /* renamed from: d */
        public SortedMap mo40789d() {
            return (SortedMap) super.mo41241d();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo40789d().firstKey();
        }

        public SortedSet headSet(Object obj) {
            return new C11355j(mo40789d().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo40789d().lastKey();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return new C11355j(mo40789d().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return new C11355j(mo40789d().tailMap(obj));
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$m */
    public class C11358m extends C11360o implements NavigableSet {
        public C11358m(Object obj, NavigableSet navigableSet, C11356k c11356k) {
            super(obj, navigableSet, c11356k);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo40804o().ceiling(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return new C11356k.a(mo40804o().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return m40806q(mo40804o().descendingSet());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo40804o().floor(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z11) {
            return m40806q(mo40804o().headSet(obj, z11));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo40804o().higher(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo40804o().lower(obj);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11360o
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableSet mo40804o() {
            return (NavigableSet) super.mo40804o();
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Iterators.m41078q(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Iterators.m41078q(descendingIterator());
        }

        /* renamed from: q */
        public final NavigableSet m40806q(NavigableSet navigableSet) {
            return new C11358m(this.f35136a, navigableSet, m40795d() == null ? this : m40795d());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z11, Object obj2, boolean z12) {
            return m40806q(mo40804o().subSet(obj, z11, obj2, z12));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z11) {
            return m40806q(mo40804o().tailSet(obj, z11));
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$n */
    public class C11359n extends C11356k implements Set {
        public C11359n(Object obj, Set set) {
            super(obj, set, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.C11356k, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zM41290f = Sets.m41290f((Set) this.f35137b, collection);
            if (zM41290f) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, this.f35137b.size() - size);
                m40799l();
            }
            return zM41290f;
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$o */
    public class C11360o extends C11356k implements SortedSet {
        public C11360o(Object obj, SortedSet sortedSet, C11356k c11356k) {
            super(obj, sortedSet, c11356k);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo40804o().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            m40798k();
            return mo40804o().first();
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            m40798k();
            return new C11360o(m40797i(), mo40804o().headSet(obj), m40795d() == null ? this : m40795d());
        }

        @Override // java.util.SortedSet
        public Object last() {
            m40798k();
            return mo40804o().last();
        }

        /* renamed from: o */
        public SortedSet mo40804o() {
            return (SortedSet) m40796f();
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            m40798k();
            return new C11360o(m40797i(), mo40804o().subSet(obj, obj2), m40795d() == null ? this : m40795d());
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            m40798k();
            return new C11360o(m40797i(), mo40804o().tailSet(obj), m40795d() == null ? this : m40795d());
        }
    }

    public AbstractMapBasedMultimap(Map<K, Collection<V>> map) {
        AbstractC11267o.m40603d(map.isEmpty());
        this.map = map;
    }

    public static /* synthetic */ int access$208(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i11 = abstractMapBasedMultimap.totalSize;
        abstractMapBasedMultimap.totalSize = i11 + 1;
        return i11;
    }

    public static /* synthetic */ int access$210(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i11 = abstractMapBasedMultimap.totalSize;
        abstractMapBasedMultimap.totalSize = i11 - 1;
        return i11;
    }

    public static /* synthetic */ int access$212(AbstractMapBasedMultimap abstractMapBasedMultimap, int i11) {
        int i12 = abstractMapBasedMultimap.totalSize + i11;
        abstractMapBasedMultimap.totalSize = i12;
        return i12;
    }

    public static /* synthetic */ int access$220(AbstractMapBasedMultimap abstractMapBasedMultimap, int i11) {
        int i12 = abstractMapBasedMultimap.totalSize - i11;
        abstractMapBasedMultimap.totalSize = i12;
        return i12;
    }

    private Collection<V> getOrCreateCollection(@ParametricNullness K k11) {
        Collection<V> collection = this.map.get(k11);
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateCollection = createCollection(k11);
        this.map.put(k11, collectionCreateCollection);
        return collectionCreateCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> iteratorOrListIterator(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValuesForKey(@CheckForNull Object obj) {
        Collection collection = (Collection) Maps.m41227x(this.map, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.totalSize -= size;
        }
    }

    public Map<K, Collection<V>> backingMap() {
        return this.map;
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public void clear() {
        Iterator<Collection<V>> it = this.map.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.map.clear();
        this.totalSize = 0;
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean containsKey(@CheckForNull Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractC11585c
    public Map<K, Collection<V>> createAsMap() {
        return new C11348c(this.map);
    }

    public abstract Collection<V> createCollection();

    public Collection<V> createCollection(@ParametricNullness K k11) {
        return createCollection();
    }

    @Override // com.google.common.collect.AbstractC11585c
    public Collection<Map.Entry<K, V>> createEntries() {
        return this instanceof InterfaceC11626u0 ? new AbstractC11585c.b(this) : new AbstractC11585c.a();
    }

    @Override // com.google.common.collect.AbstractC11585c
    public Set<K> createKeySet() {
        return new C11350e(this.map);
    }

    @Override // com.google.common.collect.AbstractC11585c
    public InterfaceC11604j0 createKeys() {
        return new Multimaps.C11514c(this);
    }

    public final Map<K, Collection<V>> createMaybeNavigableAsMap() {
        Map<K, Collection<V>> map = this.map;
        return map instanceof NavigableMap ? new C11351f((NavigableMap) this.map) : map instanceof SortedMap ? new C11354i((SortedMap) this.map) : new C11348c(this.map);
    }

    public final Set<K> createMaybeNavigableKeySet() {
        Map<K, Collection<V>> map = this.map;
        return map instanceof NavigableMap ? new C11352g((NavigableMap) this.map) : map instanceof SortedMap ? new C11355j((SortedMap) this.map) : new C11350e(this.map);
    }

    public Collection<V> createUnmodifiableEmptyCollection() {
        return (Collection<V>) unmodifiableCollectionSubclass(createCollection());
    }

    @Override // com.google.common.collect.AbstractC11585c
    public Collection<V> createValues() {
        return new AbstractC11585c.c();
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public Collection<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.AbstractC11585c
    public Iterator<Map.Entry<K, V>> entryIterator() {
        return new C11347b(this);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public Collection<V> get(@ParametricNullness K k11) {
        Collection<V> collectionCreateCollection = this.map.get(k11);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(k11);
        }
        return wrapCollection(k11, collectionCreateCollection);
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public boolean put(@ParametricNullness K k11, @ParametricNullness V v11) {
        Collection<V> collection = this.map.get(k11);
        if (collection != null) {
            if (!collection.add(v11)) {
                return false;
            }
            this.totalSize++;
            return true;
        }
        Collection<V> collectionCreateCollection = createCollection(k11);
        if (!collectionCreateCollection.add(v11)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.totalSize++;
        this.map.put(k11, collectionCreateCollection);
        return true;
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public Collection<V> removeAll(@CheckForNull Object obj) {
        Collection<V> collectionRemove = this.map.remove(obj);
        if (collectionRemove == null) {
            return createUnmodifiableEmptyCollection();
        }
        Collection collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(collectionRemove);
        this.totalSize -= collectionRemove.size();
        collectionRemove.clear();
        return (Collection<V>) unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public Collection<V> replaceValues(@ParametricNullness K k11, Iterable<? extends V> iterable) {
        Iterator<? extends V> it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(k11);
        }
        Collection<V> orCreateCollection = getOrCreateCollection(k11);
        Collection<V> collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(orCreateCollection);
        this.totalSize -= orCreateCollection.size();
        orCreateCollection.clear();
        while (it.hasNext()) {
            if (orCreateCollection.add(it.next())) {
                this.totalSize++;
            }
        }
        return (Collection<V>) unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    public final void setMap(Map<K, Collection<V>> map) {
        this.map = map;
        this.totalSize = 0;
        for (Collection<V> collection : map.values()) {
            AbstractC11267o.m40603d(!collection.isEmpty());
            this.totalSize += collection.size();
        }
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public int size() {
        return this.totalSize;
    }

    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    @Override // com.google.common.collect.AbstractC11585c
    public Iterator<V> valueIterator() {
        return new C11346a(this);
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public Collection<V> values() {
        return (Collection<V>) super.values();
    }

    public Collection<V> wrapCollection(@ParametricNullness K k11, Collection<V> collection) {
        return new C11356k(k11, collection, null);
    }

    public final List<V> wrapList(@ParametricNullness K k11, List<V> list, @CheckForNull AbstractMapBasedMultimap<K, V>.C11356k c11356k) {
        return list instanceof RandomAccess ? new C11353h(this, k11, list, c11356k) : new C11357l(k11, list, c11356k);
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$k */
    public class C11356k extends AbstractCollection {

        /* renamed from: a */
        public final Object f35136a;

        /* renamed from: b */
        public Collection f35137b;

        /* renamed from: c */
        public final C11356k f35138c;

        /* renamed from: d */
        public final Collection f35139d;

        public C11356k(Object obj, Collection collection, C11356k c11356k) {
            this.f35136a = obj;
            this.f35137b = collection;
            this.f35138c = c11356k;
            this.f35139d = c11356k == null ? null : c11356k.m40796f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            m40798k();
            boolean zIsEmpty = this.f35137b.isEmpty();
            boolean zAdd = this.f35137b.add(obj);
            if (zAdd) {
                AbstractMapBasedMultimap.access$208(AbstractMapBasedMultimap.this);
                if (zIsEmpty) {
                    m40794b();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f35137b.addAll(collection);
            if (zAddAll) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, this.f35137b.size() - size);
                if (size == 0) {
                    m40794b();
                }
            }
            return zAddAll;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m40794b() {
            C11356k c11356k = this.f35138c;
            if (c11356k != null) {
                c11356k.m40794b();
            } else {
                AbstractMapBasedMultimap.this.map.put(this.f35136a, this.f35137b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f35137b.clear();
            AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, size);
            m40799l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m40798k();
            return this.f35137b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            m40798k();
            return this.f35137b.containsAll(collection);
        }

        /* renamed from: d */
        public C11356k m40795d() {
            return this.f35138c;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m40798k();
            return this.f35137b.equals(obj);
        }

        /* renamed from: f */
        public Collection m40796f() {
            return this.f35137b;
        }

        @Override // java.util.Collection
        public int hashCode() {
            m40798k();
            return this.f35137b.hashCode();
        }

        /* renamed from: i */
        public Object m40797i() {
            return this.f35136a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            m40798k();
            return new a();
        }

        /* renamed from: k */
        public void m40798k() {
            Collection collection;
            C11356k c11356k = this.f35138c;
            if (c11356k != null) {
                c11356k.m40798k();
                if (this.f35138c.m40796f() != this.f35139d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f35137b.isEmpty() || (collection = (Collection) AbstractMapBasedMultimap.this.map.get(this.f35136a)) == null) {
                    return;
                }
                this.f35137b = collection;
            }
        }

        /* renamed from: l */
        public void m40799l() {
            C11356k c11356k = this.f35138c;
            if (c11356k != null) {
                c11356k.m40799l();
            } else if (this.f35137b.isEmpty()) {
                AbstractMapBasedMultimap.this.map.remove(this.f35136a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m40798k();
            boolean zRemove = this.f35137b.remove(obj);
            if (zRemove) {
                AbstractMapBasedMultimap.access$210(AbstractMapBasedMultimap.this);
                m40799l();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f35137b.removeAll(collection);
            if (zRemoveAll) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, this.f35137b.size() - size);
                m40799l();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            AbstractC11267o.m40615p(collection);
            int size = size();
            boolean zRetainAll = this.f35137b.retainAll(collection);
            if (zRetainAll) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, this.f35137b.size() - size);
                m40799l();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m40798k();
            return this.f35137b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m40798k();
            return this.f35137b.toString();
        }

        /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$k$a */
        public class a implements Iterator {

            /* renamed from: a */
            public final Iterator f35141a;

            /* renamed from: b */
            public final Collection f35142b;

            public a() {
                Collection collection = C11356k.this.f35137b;
                this.f35142b = collection;
                this.f35141a = AbstractMapBasedMultimap.iteratorOrListIterator(collection);
            }

            /* renamed from: a */
            public Iterator m40800a() {
                m40801b();
                return this.f35141a;
            }

            /* renamed from: b */
            public void m40801b() {
                C11356k.this.m40798k();
                if (C11356k.this.f35137b != this.f35142b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m40801b();
                return this.f35141a.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                m40801b();
                return this.f35141a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f35141a.remove();
                AbstractMapBasedMultimap.access$210(AbstractMapBasedMultimap.this);
                C11356k.this.m40799l();
            }

            public a(Iterator it) {
                this.f35142b = C11356k.this.f35137b;
                this.f35141a = it;
            }
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$l */
    public class C11357l extends C11356k implements List {

        /* renamed from: com.google.common.collect.AbstractMapBasedMultimap$l$a */
        public class a extends C11356k.a implements ListIterator {
            public a() {
                super();
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = C11357l.this.isEmpty();
                m40803c().add(obj);
                AbstractMapBasedMultimap.access$208(AbstractMapBasedMultimap.this);
                if (zIsEmpty) {
                    C11357l.this.m40794b();
                }
            }

            /* renamed from: c */
            public final ListIterator m40803c() {
                return (ListIterator) m40800a();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m40803c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m40803c().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return m40803c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m40803c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                m40803c().set(obj);
            }

            public a(int i11) {
                super(C11357l.this.m40802o().listIterator(i11));
            }
        }

        public C11357l(Object obj, List list, C11356k c11356k) {
            super(obj, list, c11356k);
        }

        @Override // java.util.List
        public void add(int i11, Object obj) {
            m40798k();
            boolean zIsEmpty = m40796f().isEmpty();
            m40802o().add(i11, obj);
            AbstractMapBasedMultimap.access$208(AbstractMapBasedMultimap.this);
            if (zIsEmpty) {
                m40794b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i11, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = m40802o().addAll(i11, collection);
            if (zAddAll) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, m40796f().size() - size);
                if (size == 0) {
                    m40794b();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object get(int i11) {
            m40798k();
            return m40802o().get(i11);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m40798k();
            return m40802o().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m40798k();
            return m40802o().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            m40798k();
            return new a();
        }

        /* renamed from: o */
        public List m40802o() {
            return (List) m40796f();
        }

        @Override // java.util.List
        public Object remove(int i11) {
            m40798k();
            Object objRemove = m40802o().remove(i11);
            AbstractMapBasedMultimap.access$210(AbstractMapBasedMultimap.this);
            m40799l();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i11, Object obj) {
            m40798k();
            return m40802o().set(i11, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List subList(int i11, int i12) {
            m40798k();
            return AbstractMapBasedMultimap.this.wrapList(m40797i(), m40802o().subList(i11, i12), m40795d() == null ? this : m40795d());
        }

        @Override // java.util.List
        public ListIterator listIterator(int i11) {
            m40798k();
            return new a(i11);
        }
    }
}
