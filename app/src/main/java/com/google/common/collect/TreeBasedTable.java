package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.base.InterfaceC11271s;
import com.google.common.collect.Maps;
import com.google.common.collect.StandardTable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public class TreeBasedTable<R, C, V> extends StandardRowSortedTable<R, C, V> {
    private static final long serialVersionUID = 0;
    private final Comparator<? super C> columnComparator;

    public static class Factory<C, V> implements InterfaceC11271s, Serializable {
        private static final long serialVersionUID = 0;
        final Comparator<? super C> comparator;

        public Factory(Comparator<? super C> comparator) {
            this.comparator = comparator;
        }

        @Override // com.google.common.base.InterfaceC11271s
        public TreeMap<C, V> get() {
            return new TreeMap<>(this.comparator);
        }
    }

    /* renamed from: com.google.common.collect.TreeBasedTable$a */
    public class C11563a implements InterfaceC11259g {
        public C11563a(TreeBasedTable treeBasedTable) {
        }

        @Override // com.google.common.base.InterfaceC11259g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Iterator apply(Map map) {
            return map.keySet().iterator();
        }
    }

    /* renamed from: com.google.common.collect.TreeBasedTable$b */
    public class C11564b extends AbstractIterator {

        /* renamed from: c */
        public Object f35474c;

        /* renamed from: d */
        public final /* synthetic */ Iterator f35475d;

        /* renamed from: e */
        public final /* synthetic */ Comparator f35476e;

        public C11564b(TreeBasedTable treeBasedTable, Iterator it, Comparator comparator) {
            this.f35475d = it;
            this.f35476e = comparator;
        }

        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: a */
        public Object mo40768a() {
            while (this.f35475d.hasNext()) {
                Object next = this.f35475d.next();
                Object obj = this.f35474c;
                if (obj == null || this.f35476e.compare(next, obj) != 0) {
                    this.f35474c = next;
                    return next;
                }
            }
            this.f35474c = null;
            return m40769b();
        }
    }

    /* renamed from: com.google.common.collect.TreeBasedTable$c */
    public class C11565c extends StandardTable.C11553g implements SortedMap {

        /* renamed from: d */
        public final Object f35477d;

        /* renamed from: e */
        public final Object f35478e;

        /* renamed from: f */
        public transient SortedMap f35479f;

        public C11565c(TreeBasedTable treeBasedTable, Object obj) {
            this(obj, null, null);
        }

        @Override // com.google.common.collect.StandardTable.C11553g
        /* renamed from: c */
        public void mo41307c() {
            m41347j();
            SortedMap sortedMap = this.f35479f;
            if (sortedMap == null || !sortedMap.isEmpty()) {
                return;
            }
            TreeBasedTable.this.backingMap.remove(this.f35457a);
            this.f35479f = null;
            this.f35458b = null;
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return TreeBasedTable.this.columnComparator();
        }

        @Override // com.google.common.collect.StandardTable.C11553g, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return m41346i(obj) && super.containsKey(obj);
        }

        /* renamed from: f */
        public int m41343f(Object obj, Object obj2) {
            return comparator().compare(obj, obj2);
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            m41308d();
            Map map = this.f35458b;
            if (map != null) {
                return ((SortedMap) map).firstKey();
            }
            throw new NoSuchElementException();
        }

        @Override // com.google.common.collect.StandardTable.C11553g
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public SortedMap mo41306b() {
            m41347j();
            SortedMap sortedMapTailMap = this.f35479f;
            if (sortedMapTailMap == null) {
                return null;
            }
            Object obj = this.f35477d;
            if (obj != null) {
                sortedMapTailMap = sortedMapTailMap.tailMap(obj);
            }
            Object obj2 = this.f35478e;
            return obj2 != null ? sortedMapTailMap.headMap(obj2) : sortedMapTailMap;
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedSet keySet() {
            return new Maps.C11503o(this);
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            AbstractC11267o.m40603d(m41346i(AbstractC11267o.m40615p(obj)));
            return new C11565c(this.f35457a, this.f35477d, obj);
        }

        /* renamed from: i */
        public boolean m41346i(Object obj) {
            if (obj == null) {
                return false;
            }
            Object obj2 = this.f35477d;
            if (obj2 != null && m41343f(obj2, obj) > 0) {
                return false;
            }
            Object obj3 = this.f35478e;
            return obj3 == null || m41343f(obj3, obj) > 0;
        }

        /* renamed from: j */
        public void m41347j() {
            SortedMap sortedMap = this.f35479f;
            if (sortedMap == null || (sortedMap.isEmpty() && TreeBasedTable.this.backingMap.containsKey(this.f35457a))) {
                this.f35479f = (SortedMap) TreeBasedTable.this.backingMap.get(this.f35457a);
            }
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            m41308d();
            Map map = this.f35458b;
            if (map != null) {
                return ((SortedMap) map).lastKey();
            }
            throw new NoSuchElementException();
        }

        @Override // com.google.common.collect.StandardTable.C11553g, java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            AbstractC11267o.m40603d(m41346i(AbstractC11267o.m40615p(obj)));
            return super.put(obj, obj2);
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            AbstractC11267o.m40603d(m41346i(AbstractC11267o.m40615p(obj)) && m41346i(AbstractC11267o.m40615p(obj2)));
            return new C11565c(this.f35457a, obj, obj2);
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            AbstractC11267o.m40603d(m41346i(AbstractC11267o.m40615p(obj)));
            return new C11565c(this.f35457a, obj, this.f35478e);
        }

        public C11565c(Object obj, Object obj2, Object obj3) {
            super(obj);
            this.f35477d = obj2;
            this.f35478e = obj3;
            AbstractC11267o.m40603d(obj2 == null || obj3 == null || m41343f(obj2, obj3) <= 0);
        }
    }

    public TreeBasedTable(Comparator<? super R> comparator, Comparator<? super C> comparator2) {
        super(new TreeMap(comparator), new Factory(comparator2));
        this.columnComparator = comparator2;
    }

    public static <R extends Comparable, C extends Comparable, V> TreeBasedTable<R, C, V> create() {
        return new TreeBasedTable<>(Ordering.natural(), Ordering.natural());
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ Set cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ Map column(Object obj) {
        return super.column(obj);
    }

    @Deprecated
    public Comparator<? super C> columnComparator() {
        return this.columnComparator;
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ Set columnKeySet() {
        return super.columnKeySet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ Map columnMap() {
        return super.columnMap();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.contains(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean containsColumn(@CheckForNull Object obj) {
        return super.containsColumn(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean containsRow(@CheckForNull Object obj) {
        return super.containsRow(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean containsValue(@CheckForNull Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.StandardTable
    public Iterator<C> createColumnKeyIterator() {
        Comparator<? super C> comparatorColumnComparator = columnComparator();
        return new C11564b(this, Iterators.m41076o(AbstractC11598g0.m41443n(this.backingMap.values(), new C11563a(this)), comparatorColumnComparator), comparatorColumnComparator);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @CheckForNull
    public /* bridge */ /* synthetic */ Object get(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2, Object obj3) {
        return super.put(obj, obj2, obj3);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ void putAll(InterfaceC11581a1 interfaceC11581a1) {
        super.putAll(interfaceC11581a1);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.remove(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ Map row(Object obj) {
        return row((TreeBasedTable<R, C, V>) obj);
    }

    @Deprecated
    public Comparator<? super R> rowComparator() {
        Comparator<? super R> comparator = rowKeySet().comparator();
        Objects.requireNonNull(comparator);
        return comparator;
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.AbstractC11601i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    public static <R, C, V> TreeBasedTable<R, C, V> create(Comparator<? super R> comparator, Comparator<? super C> comparator2) {
        AbstractC11267o.m40615p(comparator);
        AbstractC11267o.m40615p(comparator2);
        return new TreeBasedTable<>(comparator, comparator2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public SortedMap<C, V> row(R r11) {
        return new C11565c(this, r11);
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public SortedSet<R> rowKeySet() {
        return super.rowKeySet();
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public SortedMap<R, Map<C, V>> rowMap() {
        return super.rowMap();
    }

    public static <R, C, V> TreeBasedTable<R, C, V> create(TreeBasedTable<R, C, ? extends V> treeBasedTable) {
        TreeBasedTable<R, C, V> treeBasedTable2 = new TreeBasedTable<>(treeBasedTable.rowComparator(), treeBasedTable.columnComparator());
        treeBasedTable2.putAll(treeBasedTable);
        return treeBasedTable2;
    }
}
