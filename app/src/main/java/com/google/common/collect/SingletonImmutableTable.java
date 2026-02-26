package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.InterfaceC11581a1;
import java.util.Map;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
class SingletonImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {
    final C singleColumnKey;
    final R singleRowKey;
    final V singleValue;

    public SingletonImmutableTable(R r11, C c11, V v11) {
        this.singleRowKey = (R) AbstractC11267o.m40615p(r11);
        this.singleColumnKey = (C) AbstractC11267o.m40615p(c11);
        this.singleValue = (V) AbstractC11267o.m40615p(v11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ Map column(Object obj) {
        return column((SingletonImmutableTable<R, C, V>) obj);
    }

    @Override // com.google.common.collect.ImmutableTable
    public ImmutableTable.SerializedForm createSerializedForm() {
        return ImmutableTable.SerializedForm.create(this, new int[]{0}, new int[]{0});
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC11581a1
    public int size() {
        return 1;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC11581a1
    public ImmutableMap<R, V> column(C c11) {
        AbstractC11267o.m40615p(c11);
        return containsColumn(c11) ? ImmutableMap.m40916of(this.singleRowKey, (Object) this.singleValue) : ImmutableMap.m40915of();
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC11581a1
    public ImmutableMap<C, Map<R, V>> columnMap() {
        return ImmutableMap.m40916of(this.singleColumnKey, ImmutableMap.m40916of(this.singleRowKey, (Object) this.singleValue));
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractC11601i
    public ImmutableSet<InterfaceC11581a1.a> createCellSet() {
        return ImmutableSet.m40966of(ImmutableTable.cellOf(this.singleRowKey, this.singleColumnKey, this.singleValue));
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractC11601i
    public ImmutableCollection<V> createValues() {
        return ImmutableSet.m40966of(this.singleValue);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC11581a1
    public ImmutableMap<R, Map<C, V>> rowMap() {
        return ImmutableMap.m40916of(this.singleRowKey, ImmutableMap.m40916of(this.singleColumnKey, (Object) this.singleValue));
    }

    public SingletonImmutableTable(InterfaceC11581a1.a aVar) {
        this(aVar.getRowKey(), aVar.getColumnKey(), aVar.getValue());
    }
}
