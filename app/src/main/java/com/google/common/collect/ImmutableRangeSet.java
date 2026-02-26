package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SortedLists;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class ImmutableRangeSet<C extends Comparable> extends AbstractC11594f implements Serializable {

    @CheckForNull
    @LazyInit
    private transient ImmutableRangeSet<C> complement;
    private final transient ImmutableList<Range<C>> ranges;
    private static final ImmutableRangeSet<Comparable<?>> EMPTY = new ImmutableRangeSet<>(ImmutableList.m40886of());
    private static final ImmutableRangeSet<Comparable<?>> ALL = new ImmutableRangeSet<>(ImmutableList.m40887of(Range.all()));

    public final class AsSet extends ImmutableSortedSet<C> {
        private final DiscreteDomain domain;

        @CheckForNull
        private transient Integer size;

        /* renamed from: com.google.common.collect.ImmutableRangeSet$AsSet$a */
        public class C11426a extends AbstractIterator {

            /* renamed from: c */
            public final Iterator f35255c;

            /* renamed from: d */
            public Iterator f35256d = Iterators.m41069h();

            public C11426a() {
                this.f35255c = ImmutableRangeSet.this.ranges.iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Comparable mo40768a() {
                while (!this.f35256d.hasNext()) {
                    if (!this.f35255c.hasNext()) {
                        return (Comparable) m40769b();
                    }
                    this.f35256d = ContiguousSet.create((Range) this.f35255c.next(), AsSet.this.domain).iterator();
                }
                return (Comparable) this.f35256d.next();
            }
        }

        /* renamed from: com.google.common.collect.ImmutableRangeSet$AsSet$b */
        public class C11427b extends AbstractIterator {

            /* renamed from: c */
            public final Iterator f35258c;

            /* renamed from: d */
            public Iterator f35259d = Iterators.m41069h();

            public C11427b() {
                this.f35258c = ImmutableRangeSet.this.ranges.reverse().iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Comparable mo40768a() {
                while (!this.f35259d.hasNext()) {
                    if (!this.f35258c.hasNext()) {
                        return (Comparable) m40769b();
                    }
                    this.f35259d = ContiguousSet.create((Range) this.f35258c.next(), AsSet.this.domain).descendingIterator();
                }
                return (Comparable) this.f35259d.next();
            }
        }

        public AsSet(DiscreteDomain discreteDomain) {
            super(Ordering.natural());
            this.domain = discreteDomain;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.contains((Comparable) obj);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet<C> createDescendingSet() {
            return new DescendingImmutableSortedSet(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSortedSet
        public int indexOf(@CheckForNull Object obj) {
            if (!contains(obj)) {
                return -1;
            }
            Objects.requireNonNull(obj);
            Comparable comparable = (Comparable) obj;
            AbstractC11593e1 it = ImmutableRangeSet.this.ranges.iterator();
            long size = 0;
            while (it.hasNext()) {
                if (((Range) it.next()).contains(comparable)) {
                    return Ints.m41727k(size + ContiguousSet.create(r3, this.domain).indexOf(comparable));
                }
                size += ContiguousSet.create(r3, this.domain).size();
            }
            throw new AssertionError("impossible");
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableRangeSet.this.ranges.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.size;
            if (numValueOf == null) {
                AbstractC11593e1 it = ImmutableRangeSet.this.ranges.iterator();
                long size = 0;
                while (it.hasNext()) {
                    size += ContiguousSet.create((Range) it.next(), this.domain).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(Ints.m41727k(size));
                this.size = numValueOf;
            }
            return numValueOf.intValue();
        }

        public ImmutableSortedSet<C> subSet(Range<C> range) {
            return ImmutableRangeSet.this.m74282subRangeSet((Range) range).asSet(this.domain);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return ImmutableRangeSet.this.ranges.toString();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new AsSetSerializedForm(ImmutableRangeSet.this.ranges, this.domain);
        }

        @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
        @GwtIncompatible
        public AbstractC11593e1 descendingIterator() {
            return new C11427b();
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet<C> headSetImpl(C c11, boolean z11) {
            return subSet(Range.upTo(c11, BoundType.forBoolean(z11)));
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public AbstractC11593e1 iterator() {
            return new C11426a();
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet<C> subSetImpl(C c11, boolean z11, C c12, boolean z12) {
            return (z11 || z12 || Range.compareOrThrow(c11, c12) != 0) ? subSet(Range.range(c11, BoundType.forBoolean(z11), c12, BoundType.forBoolean(z12))) : ImmutableSortedSet.m41039of();
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet<C> tailSetImpl(C c11, boolean z11) {
            return subSet(Range.downTo(c11, BoundType.forBoolean(z11)));
        }
    }

    public static class AsSetSerializedForm<C extends Comparable> implements Serializable {
        private final DiscreteDomain domain;
        private final ImmutableList<Range<C>> ranges;

        public AsSetSerializedForm(ImmutableList<Range<C>> immutableList, DiscreteDomain discreteDomain) {
            this.ranges = immutableList;
            this.domain = discreteDomain;
        }

        public Object readResolve() {
            return new ImmutableRangeSet(this.ranges).asSet(this.domain);
        }
    }

    public final class ComplementRanges extends ImmutableList<Range<C>> {
        private final boolean positiveBoundedAbove;
        private final boolean positiveBoundedBelow;
        private final int size;

        /* JADX WARN: Multi-variable type inference failed */
        public ComplementRanges() {
            boolean zHasLowerBound = ((Range) ImmutableRangeSet.this.ranges.get(0)).hasLowerBound();
            this.positiveBoundedBelow = zHasLowerBound;
            boolean zHasUpperBound = ((Range) AbstractC11598g0.m41435f(ImmutableRangeSet.this.ranges)).hasUpperBound();
            this.positiveBoundedAbove = zHasUpperBound;
            int size = ImmutableRangeSet.this.ranges.size();
            size = zHasLowerBound ? size : size - 1;
            this.size = zHasUpperBound ? size + 1 : size;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public Range<C> get(int i11) {
            AbstractC11267o.m40613n(i11, this.size);
            return Range.create(this.positiveBoundedBelow ? i11 == 0 ? Cut.belowAll() : ((Range) ImmutableRangeSet.this.ranges.get(i11 - 1)).upperBound : ((Range) ImmutableRangeSet.this.ranges.get(i11)).upperBound, (this.positiveBoundedAbove && i11 == this.size + (-1)) ? Cut.aboveAll() : ((Range) ImmutableRangeSet.this.ranges.get(i11 + (!this.positiveBoundedBelow ? 1 : 0))).lowerBound);
        }
    }

    public static final class SerializedForm<C extends Comparable> implements Serializable {
        private final ImmutableList<Range<C>> ranges;

        public SerializedForm(ImmutableList<Range<C>> immutableList) {
            this.ranges = immutableList;
        }

        public Object readResolve() {
            return this.ranges.isEmpty() ? ImmutableRangeSet.m40958of() : this.ranges.equals(ImmutableList.m40887of(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(this.ranges);
        }
    }

    /* renamed from: com.google.common.collect.ImmutableRangeSet$a */
    public static class C11428a {

        /* renamed from: a */
        public final List f35261a = Lists.m41111i();

        /* renamed from: a */
        public C11428a m40962a(Range range) {
            AbstractC11267o.m40610k(!range.isEmpty(), "range must not be empty, but was %s", range);
            this.f35261a.add(range);
            return this;
        }

        /* renamed from: b */
        public C11428a m40963b(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m40962a((Range) it.next());
            }
            return this;
        }

        /* renamed from: c */
        public ImmutableRangeSet m40964c() {
            ImmutableList.C11408a c11408a = new ImmutableList.C11408a(this.f35261a.size());
            Collections.sort(this.f35261a, Range.rangeLexOrdering());
            InterfaceC11614o0 interfaceC11614o0M41077p = Iterators.m41077p(this.f35261a.iterator());
            while (interfaceC11614o0M41077p.hasNext()) {
                Range rangeSpan = (Range) interfaceC11614o0M41077p.next();
                while (interfaceC11614o0M41077p.hasNext()) {
                    Range<C> range = (Range) interfaceC11614o0M41077p.peek();
                    if (rangeSpan.isConnected(range)) {
                        AbstractC11267o.m40611l(rangeSpan.intersection(range).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", rangeSpan, range);
                        rangeSpan = rangeSpan.span((Range) interfaceC11614o0M41077p.next());
                    }
                }
                c11408a.mo40883a(rangeSpan);
            }
            ImmutableList immutableListM40902l = c11408a.m40902l();
            return immutableListM40902l.isEmpty() ? ImmutableRangeSet.m40958of() : (immutableListM40902l.size() == 1 && ((Range) AbstractC11598g0.m41437h(immutableListM40902l)).equals(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(immutableListM40902l);
        }
    }

    public ImmutableRangeSet(ImmutableList<Range<C>> immutableList) {
        this.ranges = immutableList;
    }

    public static <C extends Comparable> ImmutableRangeSet<C> all() {
        return ALL;
    }

    public static <C extends Comparable<?>> C11428a builder() {
        return new C11428a();
    }

    public static <C extends Comparable> ImmutableRangeSet<C> copyOf(InterfaceC11620r0 interfaceC11620r0) {
        AbstractC11267o.m40615p(interfaceC11620r0);
        if (interfaceC11620r0.isEmpty()) {
            return m40958of();
        }
        if (interfaceC11620r0.encloses(Range.all())) {
            return all();
        }
        if (interfaceC11620r0 instanceof ImmutableRangeSet) {
            ImmutableRangeSet<C> immutableRangeSet = (ImmutableRangeSet) interfaceC11620r0;
            if (!immutableRangeSet.isPartialView()) {
                return immutableRangeSet;
            }
        }
        return new ImmutableRangeSet<>(ImmutableList.copyOf((Collection) interfaceC11620r0.asRanges()));
    }

    private ImmutableList<Range<C>> intersectRanges(final Range<C> range) {
        if (this.ranges.isEmpty() || range.isEmpty()) {
            return ImmutableList.m40886of();
        }
        if (range.encloses(span())) {
            return this.ranges;
        }
        final int iM41295a = range.hasLowerBound() ? SortedLists.m41295a(this.ranges, Range.upperBoundFn(), range.lowerBound, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : 0;
        final int iM41295a2 = (range.hasUpperBound() ? SortedLists.m41295a(this.ranges, Range.lowerBoundFn(), range.upperBound, SortedLists.KeyPresentBehavior.FIRST_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : this.ranges.size()) - iM41295a;
        return iM41295a2 == 0 ? ImmutableList.m40886of() : (ImmutableList<Range<C>>) new ImmutableList<Range<C>>() { // from class: com.google.common.collect.ImmutableRangeSet.1
            @Override // com.google.common.collect.ImmutableCollection
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return iM41295a2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            public Range<C> get(int i11) {
                AbstractC11267o.m40613n(i11, iM41295a2);
                return (i11 == 0 || i11 == iM41295a2 + (-1)) ? ((Range) ImmutableRangeSet.this.ranges.get(i11 + iM41295a)).intersection(range) : (Range) ImmutableRangeSet.this.ranges.get(i11 + iM41295a);
            }
        };
    }

    /* renamed from: of */
    public static <C extends Comparable> ImmutableRangeSet<C> m40958of() {
        return EMPTY;
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> unionOf(Iterable<Range<C>> iterable) {
        return copyOf(TreeRangeSet.create(iterable));
    }

    @Override // com.google.common.collect.AbstractC11594f
    @DoNotCall
    @Deprecated
    public void add(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC11594f
    @DoNotCall
    @Deprecated
    public void addAll(InterfaceC11620r0 interfaceC11620r0) {
        throw new UnsupportedOperationException();
    }

    public ImmutableSortedSet<C> asSet(DiscreteDomain discreteDomain) {
        AbstractC11267o.m40615p(discreteDomain);
        if (isEmpty()) {
            return ImmutableSortedSet.m41039of();
        }
        Range<C> rangeCanonical = span().canonical(discreteDomain);
        if (!rangeCanonical.hasLowerBound()) {
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if (!rangeCanonical.hasUpperBound()) {
            try {
                discreteDomain.maxValue();
            } catch (NoSuchElementException unused) {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new AsSet(discreteDomain);
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    public ImmutableRangeSet<C> difference(InterfaceC11620r0 interfaceC11620r0) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(interfaceC11620r0);
        return copyOf(treeRangeSetCreate);
    }

    @Override // com.google.common.collect.AbstractC11594f, com.google.common.collect.InterfaceC11620r0
    public boolean encloses(Range<C> range) {
        int iM41296b = SortedLists.m41296b(this.ranges, Range.lowerBoundFn(), range.lowerBound, Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        return iM41296b != -1 && this.ranges.get(iM41296b).encloses(range);
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ boolean enclosesAll(InterfaceC11620r0 interfaceC11620r0) {
        return super.enclosesAll(interfaceC11620r0);
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    public ImmutableRangeSet<C> intersection(InterfaceC11620r0 interfaceC11620r0) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(interfaceC11620r0.complement());
        return copyOf(treeRangeSetCreate);
    }

    public boolean intersects(Range<C> range) {
        int iM41296b = SortedLists.m41296b(this.ranges, Range.lowerBoundFn(), range.lowerBound, Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        if (iM41296b < this.ranges.size() && this.ranges.get(iM41296b).isConnected(range) && !this.ranges.get(iM41296b).intersection(range).isEmpty()) {
            return true;
        }
        if (iM41296b <= 0) {
            return false;
        }
        int i11 = iM41296b - 1;
        return this.ranges.get(i11).isConnected(range) && !this.ranges.get(i11).intersection(range).isEmpty();
    }

    @Override // com.google.common.collect.AbstractC11594f, com.google.common.collect.InterfaceC11620r0
    public boolean isEmpty() {
        return this.ranges.isEmpty();
    }

    public boolean isPartialView() {
        return this.ranges.isPartialView();
    }

    @Override // com.google.common.collect.AbstractC11594f
    @CheckForNull
    public Range<C> rangeContaining(C c11) {
        int iM41296b = SortedLists.m41296b(this.ranges, Range.lowerBoundFn(), Cut.belowValue(c11), Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iM41296b != -1) {
            Range<C> range = this.ranges.get(iM41296b);
            if (range.contains(c11)) {
                return range;
            }
        }
        return null;
    }

    @Override // com.google.common.collect.AbstractC11594f
    @DoNotCall
    @Deprecated
    public void remove(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC11594f, com.google.common.collect.InterfaceC11620r0
    @DoNotCall
    @Deprecated
    public void removeAll(InterfaceC11620r0 interfaceC11620r0) {
        throw new UnsupportedOperationException();
    }

    public Range<C> span() {
        if (this.ranges.isEmpty()) {
            throw new NoSuchElementException();
        }
        return Range.create(this.ranges.get(0).lowerBound, this.ranges.get(r1.size() - 1).upperBound);
    }

    public ImmutableRangeSet<C> union(InterfaceC11620r0 interfaceC11620r0) {
        return unionOf(AbstractC11598g0.m41432c(asRanges(), interfaceC11620r0.asRanges()));
    }

    public Object writeReplace() {
        return new SerializedForm(this.ranges);
    }

    /* renamed from: of */
    public static <C extends Comparable> ImmutableRangeSet<C> m40959of(Range<C> range) {
        AbstractC11267o.m40615p(range);
        return range.isEmpty() ? m40958of() : range.equals(Range.all()) ? all() : new ImmutableRangeSet<>(ImmutableList.m40887of(range));
    }

    @Override // com.google.common.collect.AbstractC11594f
    @DoNotCall
    @Deprecated
    public void addAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: asDescendingSetOfRanges, reason: merged with bridge method [inline-methods] */
    public ImmutableSet<Range<C>> m74281asDescendingSetOfRanges() {
        return this.ranges.isEmpty() ? ImmutableSet.m40965of() : new RegularImmutableSortedSet(this.ranges.reverse(), Range.rangeLexOrdering().reverse());
    }

    @Override // com.google.common.collect.InterfaceC11620r0
    public ImmutableSet<Range<C>> asRanges() {
        return this.ranges.isEmpty() ? ImmutableSet.m40965of() : new RegularImmutableSortedSet(this.ranges, Range.rangeLexOrdering());
    }

    @Override // com.google.common.collect.InterfaceC11620r0
    public ImmutableRangeSet<C> complement() {
        ImmutableRangeSet<C> immutableRangeSet = this.complement;
        if (immutableRangeSet != null) {
            return immutableRangeSet;
        }
        if (this.ranges.isEmpty()) {
            ImmutableRangeSet<C> immutableRangeSetAll = all();
            this.complement = immutableRangeSetAll;
            return immutableRangeSetAll;
        }
        if (this.ranges.size() == 1 && this.ranges.get(0).equals(Range.all())) {
            ImmutableRangeSet<C> immutableRangeSetM40958of = m40958of();
            this.complement = immutableRangeSetM40958of;
            return immutableRangeSetM40958of;
        }
        ImmutableRangeSet<C> immutableRangeSet2 = new ImmutableRangeSet<>(new ComplementRanges(), this);
        this.complement = immutableRangeSet2;
        return immutableRangeSet2;
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    @Override // com.google.common.collect.AbstractC11594f
    @DoNotCall
    @Deprecated
    public void removeAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: subRangeSet, reason: merged with bridge method [inline-methods] */
    public ImmutableRangeSet<C> m74282subRangeSet(Range<C> range) {
        if (!isEmpty()) {
            Range<C> rangeSpan = span();
            if (range.encloses(rangeSpan)) {
                return this;
            }
            if (range.isConnected(rangeSpan)) {
                return new ImmutableRangeSet<>(intersectRanges(range));
            }
        }
        return m40958of();
    }

    private ImmutableRangeSet(ImmutableList<Range<C>> immutableList, ImmutableRangeSet<C> immutableRangeSet) {
        this.ranges = immutableList;
        this.complement = immutableRangeSet;
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> copyOf(Iterable<Range<C>> iterable) {
        return new C11428a().m40963b(iterable).m40964c();
    }
}
