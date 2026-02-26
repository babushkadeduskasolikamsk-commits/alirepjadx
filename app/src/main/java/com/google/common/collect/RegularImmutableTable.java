package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.InterfaceC11581a1;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
abstract class RegularImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {

    public final class CellSet extends IndexedImmutableSet<InterfaceC11581a1.a> {
        private CellSet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            if (obj instanceof InterfaceC11581a1.a) {
                InterfaceC11581a1.a aVar = (InterfaceC11581a1.a) obj;
                Object obj2 = RegularImmutableTable.this.get(aVar.getRowKey(), aVar.getColumnKey());
                if (obj2 != null && obj2.equals(aVar.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableTable.this.size();
        }

        public /* synthetic */ CellSet(RegularImmutableTable regularImmutableTable, C11532a c11532a) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.collect.IndexedImmutableSet
        public InterfaceC11581a1.a get(int i11) {
            return RegularImmutableTable.this.getCell(i11);
        }
    }

    public final class Values extends ImmutableList<V> {
        private Values() {
        }

        @Override // java.util.List
        public V get(int i11) {
            return (V) RegularImmutableTable.this.getValue(i11);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return RegularImmutableTable.this.size();
        }

        public /* synthetic */ Values(RegularImmutableTable regularImmutableTable, C11532a c11532a) {
            this();
        }
    }

    /* renamed from: com.google.common.collect.RegularImmutableTable$a */
    public class C11532a implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ Comparator f35427a;

        /* renamed from: b */
        public final /* synthetic */ Comparator f35428b;

        public C11532a(Comparator comparator, Comparator comparator2) {
            this.f35427a = comparator;
            this.f35428b = comparator2;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(InterfaceC11581a1.a aVar, InterfaceC11581a1.a aVar2) {
            Comparator comparator = this.f35427a;
            int iCompare = comparator == null ? 0 : comparator.compare(aVar.getRowKey(), aVar2.getRowKey());
            if (iCompare != 0) {
                return iCompare;
            }
            Comparator comparator2 = this.f35428b;
            if (comparator2 == null) {
                return 0;
            }
            return comparator2.compare(aVar.getColumnKey(), aVar2.getColumnKey());
        }
    }

    public static <R, C, V> RegularImmutableTable<R, C, V> forCells(List<InterfaceC11581a1.a> list, @CheckForNull Comparator<? super R> comparator, @CheckForNull Comparator<? super C> comparator2) {
        AbstractC11267o.m40615p(list);
        if (comparator != null || comparator2 != null) {
            Collections.sort(list, new C11532a(comparator, comparator2));
        }
        return forCellsInternal(list, comparator, comparator2);
    }

    private static <R, C, V> RegularImmutableTable<R, C, V> forCellsInternal(Iterable<InterfaceC11581a1.a> iterable, @CheckForNull Comparator<? super R> comparator, @CheckForNull Comparator<? super C> comparator2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(iterable);
        for (InterfaceC11581a1.a aVar : iterable) {
            linkedHashSet.add(aVar.getRowKey());
            linkedHashSet2.add(aVar.getColumnKey());
        }
        return forOrderedComponents(immutableListCopyOf, comparator == null ? ImmutableSet.copyOf((Collection) linkedHashSet) : ImmutableSet.copyOf((Collection) ImmutableList.sortedCopyOf(comparator, linkedHashSet)), comparator2 == null ? ImmutableSet.copyOf((Collection) linkedHashSet2) : ImmutableSet.copyOf((Collection) ImmutableList.sortedCopyOf(comparator2, linkedHashSet2)));
    }

    public static <R, C, V> RegularImmutableTable<R, C, V> forOrderedComponents(ImmutableList<InterfaceC11581a1.a> immutableList, ImmutableSet<R> immutableSet, ImmutableSet<C> immutableSet2) {
        return ((long) immutableList.size()) > (((long) immutableSet.size()) * ((long) immutableSet2.size())) / 2 ? new DenseImmutableTable(immutableList, immutableSet, immutableSet2) : new SparseImmutableTable(immutableList, immutableSet, immutableSet2);
    }

    public final void checkNoDuplicate(R r11, C c11, @CheckForNull V v11, V v12) {
        AbstractC11267o.m40612m(v11 == null, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", r11, c11, v12, v11);
    }

    public abstract InterfaceC11581a1.a getCell(int i11);

    public abstract V getValue(int i11);

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC11581a1
    public abstract /* synthetic */ int size();

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractC11601i
    public final ImmutableSet<InterfaceC11581a1.a> createCellSet() {
        return isEmpty() ? ImmutableSet.m40965of() : new CellSet(this, null);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractC11601i
    public final ImmutableCollection<V> createValues() {
        return isEmpty() ? ImmutableList.m40886of() : new Values(this, null);
    }

    public static <R, C, V> RegularImmutableTable<R, C, V> forCells(Iterable<InterfaceC11581a1.a> iterable) {
        return forCellsInternal(iterable, null, null);
    }
}
