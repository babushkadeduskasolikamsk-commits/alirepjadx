package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SortedLists;
import com.google.errorprone.annotations.DoNotCall;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public class ImmutableRangeMap<K extends Comparable<?>, V> implements InterfaceC11618q0, Serializable {
    private static final ImmutableRangeMap<Comparable<?>, Object> EMPTY = new ImmutableRangeMap<>(ImmutableList.m40886of(), ImmutableList.m40886of());
    private static final long serialVersionUID = 0;
    private final transient ImmutableList<Range<K>> ranges;
    private final transient ImmutableList<V> values;

    public static class SerializedForm<K extends Comparable<?>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableMap<Range<K>, V> mapOfRanges;

        public SerializedForm(ImmutableMap<Range<K>, V> immutableMap) {
            this.mapOfRanges = immutableMap;
        }

        public Object createRangeMap() {
            C11424a c11424a = new C11424a();
            AbstractC11593e1 it = this.mapOfRanges.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                c11424a.m40957b((Range) entry.getKey(), entry.getValue());
            }
            return c11424a.m40956a();
        }

        public Object readResolve() {
            return this.mapOfRanges.isEmpty() ? ImmutableRangeMap.m40954of() : createRangeMap();
        }
    }

    /* renamed from: com.google.common.collect.ImmutableRangeMap$a */
    public static final class C11424a {

        /* renamed from: a */
        public final List f35254a = Lists.m41111i();

        /* renamed from: a */
        public ImmutableRangeMap m40956a() {
            Collections.sort(this.f35254a, Range.rangeLexOrdering().onKeys());
            ImmutableList.C11408a c11408a = new ImmutableList.C11408a(this.f35254a.size());
            ImmutableList.C11408a c11408a2 = new ImmutableList.C11408a(this.f35254a.size());
            for (int i11 = 0; i11 < this.f35254a.size(); i11++) {
                Range range = (Range) ((Map.Entry) this.f35254a.get(i11)).getKey();
                if (i11 > 0) {
                    Range range2 = (Range) ((Map.Entry) this.f35254a.get(i11 - 1)).getKey();
                    if (range.isConnected(range2) && !range.intersection(range2).isEmpty()) {
                        String strValueOf = String.valueOf(range2);
                        String strValueOf2 = String.valueOf(range);
                        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47 + strValueOf2.length());
                        sb2.append("Overlapping ranges: range ");
                        sb2.append(strValueOf);
                        sb2.append(" overlaps with entry ");
                        sb2.append(strValueOf2);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                }
                c11408a.mo40883a(range);
                c11408a2.mo40883a(((Map.Entry) this.f35254a.get(i11)).getValue());
            }
            return new ImmutableRangeMap(c11408a.m40902l(), c11408a2.m40902l());
        }

        /* renamed from: b */
        public C11424a m40957b(Range range, Object obj) {
            AbstractC11267o.m40615p(range);
            AbstractC11267o.m40615p(obj);
            AbstractC11267o.m40610k(!range.isEmpty(), "Range must not be empty, but was %s", range);
            this.f35254a.add(Maps.m41213j(range, obj));
            return this;
        }
    }

    public ImmutableRangeMap(ImmutableList<Range<K>> immutableList, ImmutableList<V> immutableList2) {
        this.ranges = immutableList;
        this.values = immutableList2;
    }

    public static <K extends Comparable<?>, V> C11424a builder() {
        return new C11424a();
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> copyOf(InterfaceC11618q0 interfaceC11618q0) {
        if (interfaceC11618q0 instanceof ImmutableRangeMap) {
            return (ImmutableRangeMap) interfaceC11618q0;
        }
        Map mapAsMapOfRanges = interfaceC11618q0.asMapOfRanges();
        ImmutableList.C11408a c11408a = new ImmutableList.C11408a(mapAsMapOfRanges.size());
        ImmutableList.C11408a c11408a2 = new ImmutableList.C11408a(mapAsMapOfRanges.size());
        for (Map.Entry entry : mapAsMapOfRanges.entrySet()) {
            c11408a.mo40883a((Range) entry.getKey());
            c11408a2.mo40883a(entry.getValue());
        }
        return new ImmutableRangeMap<>(c11408a.m40902l(), c11408a2.m40902l());
    }

    /* renamed from: of */
    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> m40954of() {
        return (ImmutableRangeMap<K, V>) EMPTY;
    }

    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof InterfaceC11618q0) {
            return asMapOfRanges().equals(((InterfaceC11618q0) obj).asMapOfRanges());
        }
        return false;
    }

    @CheckForNull
    public V get(K k11) {
        int iM41295a = SortedLists.m41295a(this.ranges, Range.lowerBoundFn(), Cut.belowValue(k11), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iM41295a != -1 && this.ranges.get(iM41295a).contains(k11)) {
            return this.values.get(iM41295a);
        }
        return null;
    }

    @CheckForNull
    public Map.Entry<Range<K>, V> getEntry(K k11) {
        int iM41295a = SortedLists.m41295a(this.ranges, Range.lowerBoundFn(), Cut.belowValue(k11), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iM41295a == -1) {
            return null;
        }
        Range<K> range = this.ranges.get(iM41295a);
        if (range.contains(k11)) {
            return Maps.m41213j(range, this.values.get(iM41295a));
        }
        return null;
    }

    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    @DoNotCall
    @Deprecated
    public final void put(Range<K> range, V v11) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public final void putAll(InterfaceC11618q0 interfaceC11618q0) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public final void putCoalescing(Range<K> range, V v11) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public final void remove(Range<K> range) {
        throw new UnsupportedOperationException();
    }

    public Range<K> span() {
        if (this.ranges.isEmpty()) {
            throw new NoSuchElementException();
        }
        return Range.create(this.ranges.get(0).lowerBound, this.ranges.get(r1.size() - 1).upperBound);
    }

    public String toString() {
        return asMapOfRanges().toString();
    }

    public Object writeReplace() {
        return new SerializedForm(asMapOfRanges());
    }

    /* renamed from: of */
    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> m40955of(Range<K> range, V v11) {
        return new ImmutableRangeMap<>(ImmutableList.m40887of(range), ImmutableList.m40887of(v11));
    }

    @Override // 
    /* renamed from: asDescendingMapOfRanges, reason: merged with bridge method [inline-methods] */
    public ImmutableMap<Range<K>, V> mo74279asDescendingMapOfRanges() {
        return this.ranges.isEmpty() ? ImmutableMap.m40915of() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges.reverse(), Range.rangeLexOrdering().reverse()), this.values.reverse());
    }

    @Override // com.google.common.collect.InterfaceC11618q0
    public ImmutableMap<Range<K>, V> asMapOfRanges() {
        return this.ranges.isEmpty() ? ImmutableMap.m40915of() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges, Range.rangeLexOrdering()), this.values);
    }

    @Override // 
    /* renamed from: subRangeMap */
    public ImmutableRangeMap<K, V> mo74280subRangeMap(final Range<K> range) {
        if (((Range) AbstractC11267o.m40615p(range)).isEmpty()) {
            return m40954of();
        }
        if (this.ranges.isEmpty() || range.encloses(span())) {
            return this;
        }
        ImmutableList<Range<K>> immutableList = this.ranges;
        InterfaceC11259g interfaceC11259gUpperBoundFn = Range.upperBoundFn();
        Comparable comparable = range.lowerBound;
        SortedLists.KeyPresentBehavior keyPresentBehavior = SortedLists.KeyPresentBehavior.FIRST_AFTER;
        SortedLists.KeyAbsentBehavior keyAbsentBehavior = SortedLists.KeyAbsentBehavior.NEXT_HIGHER;
        final int iM41295a = SortedLists.m41295a(immutableList, interfaceC11259gUpperBoundFn, comparable, keyPresentBehavior, keyAbsentBehavior);
        int iM41295a2 = SortedLists.m41295a(this.ranges, Range.lowerBoundFn(), range.upperBound, SortedLists.KeyPresentBehavior.ANY_PRESENT, keyAbsentBehavior);
        if (iM41295a >= iM41295a2) {
            return m40954of();
        }
        final int i11 = iM41295a2 - iM41295a;
        return (ImmutableRangeMap<K, V>) new ImmutableRangeMap<K, V>(this, new ImmutableList<Range<K>>() { // from class: com.google.common.collect.ImmutableRangeMap.1
            @Override // com.google.common.collect.ImmutableCollection
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return i11;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            public Range<K> get(int i12) {
                AbstractC11267o.m40613n(i12, i11);
                return (i12 == 0 || i12 == i11 + (-1)) ? ((Range) ImmutableRangeMap.this.ranges.get(i12 + iM41295a)).intersection(range) : (Range) ImmutableRangeMap.this.ranges.get(i12 + iM41295a);
            }
        }, this.values.subList(iM41295a, iM41295a2)) { // from class: com.google.common.collect.ImmutableRangeMap.2
            @Override // com.google.common.collect.ImmutableRangeMap
            /* renamed from: asDescendingMapOfRanges */
            public /* bridge */ /* synthetic */ Map mo74279asDescendingMapOfRanges() {
                return super.mo74279asDescendingMapOfRanges();
            }

            @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.InterfaceC11618q0
            public /* bridge */ /* synthetic */ Map asMapOfRanges() {
                return super.asMapOfRanges();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.ImmutableRangeMap
            /* renamed from: subRangeMap, reason: merged with bridge method [inline-methods] */
            public ImmutableRangeMap<K, V> mo74280subRangeMap(Range<K> range2) {
                return range.isConnected(range2) ? this.mo74280subRangeMap((Range) range2.intersection(range)) : ImmutableRangeMap.m40954of();
            }
        };
    }
}
