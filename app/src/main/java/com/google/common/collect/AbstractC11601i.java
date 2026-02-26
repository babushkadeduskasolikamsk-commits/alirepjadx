package com.google.common.collect;

import com.google.common.collect.InterfaceC11581a1;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.i */
/* loaded from: classes5.dex */
public abstract class AbstractC11601i implements InterfaceC11581a1 {

    @CheckForNull
    @LazyInit
    private transient Set<InterfaceC11581a1.a> cellSet;

    @CheckForNull
    @LazyInit
    private transient Collection<Object> values;

    /* renamed from: com.google.common.collect.i$a */
    public class a extends AbstractC11587c1 {
        public a(AbstractC11601i abstractC11601i, Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.AbstractC11587c1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object mo41086a(InterfaceC11581a1.a aVar) {
            return aVar.getValue();
        }
    }

    /* renamed from: com.google.common.collect.i$b */
    public class b extends AbstractSet {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC11601i.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof InterfaceC11581a1.a) {
                InterfaceC11581a1.a aVar = (InterfaceC11581a1.a) obj;
                Map map = (Map) Maps.m41226w(AbstractC11601i.this.rowMap(), aVar.getRowKey());
                if (map != null && AbstractC11611n.m41497c(map.entrySet(), Maps.m41213j(aVar.getColumnKey(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractC11601i.this.cellIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof InterfaceC11581a1.a) {
                InterfaceC11581a1.a aVar = (InterfaceC11581a1.a) obj;
                Map map = (Map) Maps.m41226w(AbstractC11601i.this.rowMap(), aVar.getRowKey());
                if (map != null && AbstractC11611n.m41498d(map.entrySet(), Maps.m41213j(aVar.getColumnKey(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC11601i.this.size();
        }
    }

    /* renamed from: com.google.common.collect.i$c */
    public class c extends AbstractCollection {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC11601i.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC11601i.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC11601i.this.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC11601i.this.size();
        }
    }

    public abstract Iterator cellIterator();

    @Override // com.google.common.collect.InterfaceC11581a1
    public Set cellSet() {
        Set<InterfaceC11581a1.a> set = this.cellSet;
        if (set != null) {
            return set;
        }
        Set<InterfaceC11581a1.a> setCreateCellSet = createCellSet();
        this.cellSet = setCreateCellSet;
        return setCreateCellSet;
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public abstract void clear();

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean contains(Object obj, Object obj2) {
        Map map = (Map) Maps.m41226w(rowMap(), obj);
        return map != null && Maps.m41225v(map, obj2);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean containsColumn(Object obj) {
        return Maps.m41225v(columnMap(), obj);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean containsRow(Object obj) {
        return Maps.m41225v(rowMap(), obj);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean containsValue(Object obj) {
        Iterator it = rowMap().values().iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsValue(obj)) {
                return true;
            }
        }
        return false;
    }

    public Set<InterfaceC11581a1.a> createCellSet() {
        return new b();
    }

    public Collection<Object> createValues() {
        return new c();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean equals(@CheckForNull Object obj) {
        return Tables.m41338b(this, obj);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Object get(Object obj, Object obj2) {
        Map map = (Map) Maps.m41226w(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return Maps.m41226w(map, obj2);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public int hashCode() {
        return cellSet().hashCode();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public abstract Object put(Object obj, Object obj2, Object obj3);

    @Override // com.google.common.collect.InterfaceC11581a1
    public void putAll(InterfaceC11581a1 interfaceC11581a1) {
        for (InterfaceC11581a1.a aVar : interfaceC11581a1.cellSet()) {
            put(aVar.getRowKey(), aVar.getColumnKey(), aVar.getValue());
        }
    }

    public String toString() {
        return rowMap().toString();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<Object> valuesIterator() {
        return new a(this, cellSet().iterator());
    }
}
