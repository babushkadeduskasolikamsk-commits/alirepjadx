package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11262j;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.InterfaceC11581a1;
import com.google.common.collect.Tables;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public abstract class ImmutableTable<R, C, V> extends AbstractC11601i implements Serializable {

    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final Object[] cellValues;
        private final Object[] columnKeys;
        private final Object[] rowKeys;

        private SerializedForm(Object[] objArr, Object[] objArr2, Object[] objArr3, int[] iArr, int[] iArr2) {
            this.rowKeys = objArr;
            this.columnKeys = objArr2;
            this.cellValues = objArr3;
            this.cellRowIndices = iArr;
            this.cellColumnIndices = iArr2;
        }

        public static SerializedForm create(ImmutableTable<?, ?, ?> immutableTable, int[] iArr, int[] iArr2) {
            return new SerializedForm(immutableTable.rowKeySet().toArray(), immutableTable.columnKeySet().toArray(), immutableTable.values().toArray(), iArr, iArr2);
        }

        public Object readResolve() {
            Object[] objArr = this.cellValues;
            if (objArr.length == 0) {
                return ImmutableTable.m41056of();
            }
            int i11 = 0;
            if (objArr.length == 1) {
                return ImmutableTable.m41057of(this.rowKeys[0], this.columnKeys[0], objArr[0]);
            }
            ImmutableList.C11408a c11408a = new ImmutableList.C11408a(objArr.length);
            while (true) {
                Object[] objArr2 = this.cellValues;
                if (i11 >= objArr2.length) {
                    return RegularImmutableTable.forOrderedComponents(c11408a.m40902l(), ImmutableSet.copyOf(this.rowKeys), ImmutableSet.copyOf(this.columnKeys));
                }
                c11408a.mo40883a(ImmutableTable.cellOf(this.rowKeys[this.cellRowIndices[i11]], this.columnKeys[this.cellColumnIndices[i11]], objArr2[i11]));
                i11++;
            }
        }
    }

    /* renamed from: com.google.common.collect.ImmutableTable$a */
    public static final class C11437a {

        /* renamed from: a */
        public final List f35275a = Lists.m41111i();

        /* renamed from: b */
        public Comparator f35276b;

        /* renamed from: c */
        public Comparator f35277c;

        /* renamed from: a */
        public ImmutableTable m41058a() {
            return m41059b();
        }

        /* renamed from: b */
        public ImmutableTable m41059b() {
            int size = this.f35275a.size();
            return size != 0 ? size != 1 ? RegularImmutableTable.forCells(this.f35275a, this.f35276b, this.f35277c) : new SingletonImmutableTable((InterfaceC11581a1.a) AbstractC11598g0.m41437h(this.f35275a)) : ImmutableTable.m41056of();
        }

        /* renamed from: c */
        public C11437a m41060c(InterfaceC11581a1.a aVar) {
            if (!(aVar instanceof Tables.ImmutableCell)) {
                m41061d(aVar.getRowKey(), aVar.getColumnKey(), aVar.getValue());
                return this;
            }
            AbstractC11267o.m40616q(aVar.getRowKey(), "row");
            AbstractC11267o.m40616q(aVar.getColumnKey(), "column");
            AbstractC11267o.m40616q(aVar.getValue(), "value");
            this.f35275a.add(aVar);
            return this;
        }

        /* renamed from: d */
        public C11437a m41061d(Object obj, Object obj2, Object obj3) {
            this.f35275a.add(ImmutableTable.cellOf(obj, obj2, obj3));
            return this;
        }
    }

    public static <R, C, V> C11437a builder() {
        return new C11437a();
    }

    public static <R, C, V> InterfaceC11581a1.a cellOf(R r11, C c11, V v11) {
        return Tables.m41339c(AbstractC11267o.m40616q(r11, "rowKey"), AbstractC11267o.m40616q(c11, "columnKey"), AbstractC11267o.m40616q(v11, "value"));
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(InterfaceC11581a1 interfaceC11581a1) {
        return interfaceC11581a1 instanceof ImmutableTable ? (ImmutableTable) interfaceC11581a1 : copyOf(interfaceC11581a1.cellSet());
    }

    /* renamed from: of */
    public static <R, C, V> ImmutableTable<R, C, V> m41056of() {
        return (ImmutableTable<R, C, V>) SparseImmutableTable.EMPTY;
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ Map column(Object obj) {
        return column((ImmutableTable<R, C, V>) obj);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public abstract ImmutableMap<C, Map<R, V>> columnMap();

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean contains(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return get(obj, obj2) != null;
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean containsColumn(@CheckForNull Object obj) {
        return super.containsColumn(obj);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean containsRow(@CheckForNull Object obj) {
        return super.containsRow(obj);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.AbstractC11601i
    public abstract ImmutableSet<InterfaceC11581a1.a> createCellSet();

    public abstract SerializedForm createSerializedForm();

    @Override // com.google.common.collect.AbstractC11601i
    public abstract ImmutableCollection<V> createValues();

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @CheckForNull
    public /* bridge */ /* synthetic */ Object get(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final V put(R r11, C c11, V v11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @DoNotCall
    @Deprecated
    public final void putAll(InterfaceC11581a1 interfaceC11581a1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final V remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ Map row(Object obj) {
        return row((ImmutableTable<R, C, V>) obj);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public abstract ImmutableMap<R, Map<C, V>> rowMap();

    @Override // com.google.common.collect.InterfaceC11581a1
    public abstract /* synthetic */ int size();

    @Override // com.google.common.collect.AbstractC11601i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractC11601i
    public final Iterator<V> valuesIterator() {
        throw new AssertionError("should never be called");
    }

    public final Object writeReplace() {
        return createSerializedForm();
    }

    /* renamed from: of */
    public static <R, C, V> ImmutableTable<R, C, V> m41057of(R r11, C c11, V v11) {
        return new SingletonImmutableTable(r11, c11, v11);
    }

    @Override // com.google.common.collect.AbstractC11601i
    public final AbstractC11593e1 cellIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public ImmutableSet<InterfaceC11581a1.a> cellSet() {
        return (ImmutableSet) super.cellSet();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public ImmutableMap<R, V> column(C c11) {
        AbstractC11267o.m40616q(c11, "columnKey");
        return (ImmutableMap) AbstractC11262j.m40575a((ImmutableMap) columnMap().get(c11), ImmutableMap.m40915of());
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public ImmutableMap<C, V> row(R r11) {
        AbstractC11267o.m40616q(r11, "rowKey");
        return (ImmutableMap) AbstractC11262j.m40575a((ImmutableMap) rowMap().get(r11), ImmutableMap.m40915of());
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(Iterable<? extends InterfaceC11581a1.a> iterable) {
        C11437a c11437aBuilder = builder();
        Iterator<? extends InterfaceC11581a1.a> it = iterable.iterator();
        while (it.hasNext()) {
            c11437aBuilder.m41060c(it.next());
        }
        return c11437aBuilder.m41058a();
    }
}
