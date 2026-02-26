package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import com.google.common.collect.Multimaps;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.c */
/* loaded from: classes5.dex */
public abstract class AbstractC11585c implements InterfaceC11602i0 {

    @CheckForNull
    @LazyInit
    private transient Map<Object, Collection<Object>> asMap;

    @CheckForNull
    @LazyInit
    private transient Collection<Map.Entry<Object, Object>> entries;

    @CheckForNull
    @LazyInit
    private transient Set<Object> keySet;

    @CheckForNull
    @LazyInit
    private transient InterfaceC11604j0 keys;

    @CheckForNull
    @LazyInit
    private transient Collection<Object> values;

    /* renamed from: com.google.common.collect.c$a */
    public class a extends Multimaps.AbstractC11513b {
        public a() {
        }

        @Override // com.google.common.collect.Multimaps.AbstractC11513b
        /* renamed from: b */
        public InterfaceC11602i0 mo41257b() {
            return AbstractC11585c.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC11585c.this.entryIterator();
        }
    }

    /* renamed from: com.google.common.collect.c$b */
    public class b extends a implements Set {
        public b(AbstractC11585c abstractC11585c) {
            super();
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

    /* renamed from: com.google.common.collect.c$c */
    public class c extends AbstractCollection {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC11585c.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC11585c.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC11585c.this.valueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC11585c.this.size();
        }
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public Map<Object, Collection<Object>> asMap() {
        Map<Object, Collection<Object>> map = this.asMap;
        if (map != null) {
            return map;
        }
        Map<Object, Collection<Object>> mapCreateAsMap = createAsMap();
        this.asMap = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean containsValue(@CheckForNull Object obj) {
        Iterator<Collection<Object>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map createAsMap();

    public abstract Collection createEntries();

    public abstract Set createKeySet();

    public abstract InterfaceC11604j0 createKeys();

    public abstract Collection createValues();

    @Override // com.google.common.collect.InterfaceC11602i0
    public Collection entries() {
        Collection<Map.Entry<Object, Object>> collection = this.entries;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<Object, Object>> collectionCreateEntries = createEntries();
        this.entries = collectionCreateEntries;
        return collectionCreateEntries;
    }

    public abstract Iterator entryIterator();

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean equals(@CheckForNull Object obj) {
        return Multimaps.m41248c(this, obj);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public Set<Object> keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.keySet = setCreateKeySet;
        return setCreateKeySet;
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public InterfaceC11604j0 keys() {
        InterfaceC11604j0 interfaceC11604j0 = this.keys;
        if (interfaceC11604j0 != null) {
            return interfaceC11604j0;
        }
        InterfaceC11604j0 interfaceC11604j0CreateKeys = createKeys();
        this.keys = interfaceC11604j0CreateKeys;
        return interfaceC11604j0CreateKeys;
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public abstract boolean put(Object obj, Object obj2);

    @Override // com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public boolean putAll(@ParametricNullness Object obj, Iterable<Object> iterable) {
        AbstractC11267o.m40615p(iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator<Object> it = iterable.iterator();
        return it.hasNext() && Iterators.m41062a(get(obj), it);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    public Iterator<Object> valueIterator() {
        return Maps.m41201K(entries().iterator());
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public Collection<Object> values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public boolean putAll(InterfaceC11602i0 interfaceC11602i0) {
        boolean zPut = false;
        for (Map.Entry entry : interfaceC11602i0.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }
}
