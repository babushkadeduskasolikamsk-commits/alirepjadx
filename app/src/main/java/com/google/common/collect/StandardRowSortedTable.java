package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11271s;
import com.google.common.collect.Maps;
import com.google.common.collect.StandardTable;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
class StandardRowSortedTable<R, C, V> extends StandardTable<R, C, V> implements InterfaceC11622s0 {
    private static final long serialVersionUID = 0;

    /* renamed from: com.google.common.collect.StandardRowSortedTable$b */
    public class C11546b extends StandardTable.C11554h implements SortedMap {
        public C11546b() {
            super();
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return StandardRowSortedTable.this.sortedBackingMap().comparator();
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public SortedSet mo40780g() {
            return new Maps.C11503o(this);
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return StandardRowSortedTable.this.sortedBackingMap().firstKey();
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u, java.util.AbstractMap, java.util.Map
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public SortedSet mo40781h() {
            return (SortedSet) super.mo40781h();
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            AbstractC11267o.m40615p(obj);
            return new StandardRowSortedTable(StandardRowSortedTable.this.sortedBackingMap().headMap(obj), StandardRowSortedTable.this.factory).rowMap();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return StandardRowSortedTable.this.sortedBackingMap().lastKey();
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            AbstractC11267o.m40615p(obj);
            AbstractC11267o.m40615p(obj2);
            return new StandardRowSortedTable(StandardRowSortedTable.this.sortedBackingMap().subMap(obj, obj2), StandardRowSortedTable.this.factory).rowMap();
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            AbstractC11267o.m40615p(obj);
            return new StandardRowSortedTable(StandardRowSortedTable.this.sortedBackingMap().tailMap(obj), StandardRowSortedTable.this.factory).rowMap();
        }
    }

    public StandardRowSortedTable(SortedMap<R, Map<C, V>> sortedMap, InterfaceC11271s interfaceC11271s) {
        super(sortedMap, interfaceC11271s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SortedMap<R, Map<C, V>> sortedBackingMap() {
        return (SortedMap) this.backingMap;
    }

    @Override // com.google.common.collect.StandardTable
    public SortedMap<R, Map<C, V>> createRowMap() {
        return new C11546b();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public SortedSet<R> rowKeySet() {
        return (SortedSet) rowMap().keySet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.InterfaceC11581a1
    public SortedMap<R, Map<C, V>> rowMap() {
        return (SortedMap) super.rowMap();
    }
}
