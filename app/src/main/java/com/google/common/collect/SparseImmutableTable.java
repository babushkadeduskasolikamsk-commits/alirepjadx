package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.InterfaceC11581a1;
import com.google.errorprone.annotations.Immutable;
import java.util.LinkedHashMap;
import java.util.Map;
import p315j$.util.Objects;

@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class SparseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {
    static final ImmutableTable<Object, Object, Object> EMPTY = new SparseImmutableTable(ImmutableList.m40886of(), ImmutableSet.m40965of(), ImmutableSet.m40965of());
    private final int[] cellColumnInRowIndices;
    private final int[] cellRowIndices;
    private final ImmutableMap<C, ImmutableMap<R, V>> columnMap;
    private final ImmutableMap<R, ImmutableMap<C, V>> rowMap;

    /* JADX WARN: Multi-variable type inference failed */
    public SparseImmutableTable(ImmutableList<InterfaceC11581a1.a> immutableList, ImmutableSet<R> immutableSet, ImmutableSet<C> immutableSet2) {
        ImmutableMap immutableMapM41214k = Maps.m41214k(immutableSet);
        LinkedHashMap linkedHashMapM41221r = Maps.m41221r();
        AbstractC11593e1 it = immutableSet.iterator();
        while (it.hasNext()) {
            linkedHashMapM41221r.put(it.next(), new LinkedHashMap());
        }
        LinkedHashMap linkedHashMapM41221r2 = Maps.m41221r();
        AbstractC11593e1 it2 = immutableSet2.iterator();
        while (it2.hasNext()) {
            linkedHashMapM41221r2.put(it2.next(), new LinkedHashMap());
        }
        int[] iArr = new int[immutableList.size()];
        int[] iArr2 = new int[immutableList.size()];
        for (int i11 = 0; i11 < immutableList.size(); i11++) {
            InterfaceC11581a1.a aVar = immutableList.get(i11);
            Object rowKey = aVar.getRowKey();
            Object columnKey = aVar.getColumnKey();
            Object value = aVar.getValue();
            Integer num = (Integer) immutableMapM41214k.get(rowKey);
            Objects.requireNonNull(num);
            iArr[i11] = num.intValue();
            Map map = (Map) linkedHashMapM41221r.get(rowKey);
            Objects.requireNonNull(map);
            Map map2 = map;
            iArr2[i11] = map2.size();
            checkNoDuplicate(rowKey, columnKey, map2.put(columnKey, value), value);
            Map map3 = (Map) linkedHashMapM41221r2.get(columnKey);
            Objects.requireNonNull(map3);
            map3.put(rowKey, value);
        }
        this.cellRowIndices = iArr;
        this.cellColumnInRowIndices = iArr2;
        ImmutableMap.C11413b c11413b = new ImmutableMap.C11413b(linkedHashMapM41221r.size());
        for (Map.Entry entry : linkedHashMapM41221r.entrySet()) {
            c11413b.mo40863d(entry.getKey(), ImmutableMap.copyOf((Map) entry.getValue()));
        }
        this.rowMap = c11413b.mo40861a();
        ImmutableMap.C11413b c11413b2 = new ImmutableMap.C11413b(linkedHashMapM41221r2.size());
        for (Map.Entry entry2 : linkedHashMapM41221r2.entrySet()) {
            c11413b2.mo40863d(entry2.getKey(), ImmutableMap.copyOf((Map) entry2.getValue()));
        }
        this.columnMap = c11413b2.mo40861a();
    }

    @Override // com.google.common.collect.ImmutableTable
    public ImmutableTable.SerializedForm createSerializedForm() {
        ImmutableMap immutableMapM41214k = Maps.m41214k(columnKeySet());
        int[] iArr = new int[cellSet().size()];
        AbstractC11593e1 it = cellSet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Integer num = (Integer) immutableMapM41214k.get(((InterfaceC11581a1.a) it.next()).getColumnKey());
            Objects.requireNonNull(num);
            iArr[i11] = num.intValue();
            i11++;
        }
        return ImmutableTable.SerializedForm.create(this, this.cellRowIndices, iArr);
    }

    @Override // com.google.common.collect.RegularImmutableTable
    public InterfaceC11581a1.a getCell(int i11) {
        Map.Entry<R, ImmutableMap<C, V>> entry = this.rowMap.entrySet().asList().get(this.cellRowIndices[i11]);
        ImmutableMap<C, V> value = entry.getValue();
        Map.Entry<C, V> entry2 = value.entrySet().asList().get(this.cellColumnInRowIndices[i11]);
        return ImmutableTable.cellOf(entry.getKey(), entry2.getKey(), entry2.getValue());
    }

    @Override // com.google.common.collect.RegularImmutableTable
    public V getValue(int i11) {
        ImmutableMap<C, V> immutableMap = this.rowMap.values().asList().get(this.cellRowIndices[i11]);
        return immutableMap.values().asList().get(this.cellColumnInRowIndices[i11]);
    }

    @Override // com.google.common.collect.RegularImmutableTable, com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC11581a1
    public int size() {
        return this.cellRowIndices.length;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC11581a1
    public ImmutableMap<C, Map<R, V>> columnMap() {
        return ImmutableMap.copyOf((Map) this.columnMap);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC11581a1
    public ImmutableMap<R, Map<C, V>> rowMap() {
        return ImmutableMap.copyOf((Map) this.rowMap);
    }
}
