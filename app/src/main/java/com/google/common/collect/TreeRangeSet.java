package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11262j;
import com.google.common.base.AbstractC11267o;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.CheckForNull;

@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public class TreeRangeSet<C extends Comparable<?>> extends AbstractC11594f implements Serializable {

    @CheckForNull
    private transient Set<Range<C>> asDescendingSetOfRanges;

    @CheckForNull
    private transient Set<Range<C>> asRanges;

    @CheckForNull
    private transient InterfaceC11620r0 complement;

    @VisibleForTesting
    final NavigableMap<Cut<C>, Range<C>> rangesByLowerBound;

    public final class Complement extends TreeRangeSet<C> {
        public Complement() {
            super(new C11576c(TreeRangeSet.this.rangesByLowerBound));
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC11594f
        public void add(Range<C> range) {
            TreeRangeSet.this.remove(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.InterfaceC11620r0
        public InterfaceC11620r0 complement() {
            return TreeRangeSet.this;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC11594f
        public boolean contains(C c11) {
            return !TreeRangeSet.this.contains(c11);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC11594f
        public void remove(Range<C> range) {
            TreeRangeSet.this.add(range);
        }
    }

    public final class SubRangeSet extends TreeRangeSet<C> {
        private final Range<C> restriction;

        /* JADX WARN: Illegal instructions before constructor call */
        public SubRangeSet(Range<C> range) {
            super(new C11578e(Range.all(), range, TreeRangeSet.this.rangesByLowerBound));
            this.restriction = range;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC11594f
        public void add(Range<C> range) {
            AbstractC11267o.m40611l(this.restriction.encloses(range), "Cannot add range %s to subRangeSet(%s)", range, this.restriction);
            TreeRangeSet.this.add(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC11594f
        public void clear() {
            TreeRangeSet.this.remove(this.restriction);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC11594f
        public boolean contains(C c11) {
            return this.restriction.contains(c11) && TreeRangeSet.this.contains(c11);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC11594f, com.google.common.collect.InterfaceC11620r0
        public boolean encloses(Range<C> range) {
            Range rangeRangeEnclosing;
            return (this.restriction.isEmpty() || !this.restriction.encloses(range) || (rangeRangeEnclosing = TreeRangeSet.this.rangeEnclosing(range)) == null || rangeRangeEnclosing.intersection(this.restriction).isEmpty()) ? false : true;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC11594f
        @CheckForNull
        public Range<C> rangeContaining(C c11) {
            Range<C> rangeRangeContaining;
            if (this.restriction.contains(c11) && (rangeRangeContaining = TreeRangeSet.this.rangeContaining(c11)) != null) {
                return rangeRangeContaining.intersection(this.restriction);
            }
            return null;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC11594f
        public void remove(Range<C> range) {
            if (range.isConnected(this.restriction)) {
                TreeRangeSet.this.remove(range.intersection(this.restriction));
            }
        }

        @Override // com.google.common.collect.TreeRangeSet
        public InterfaceC11620r0 subRangeSet(Range<C> range) {
            return range.encloses(this.restriction) ? this : range.isConnected(this.restriction) ? new SubRangeSet(this.restriction.intersection(range)) : ImmutableRangeSet.m40958of();
        }
    }

    /* renamed from: com.google.common.collect.TreeRangeSet$b */
    public final class C11575b extends AbstractC11621s implements Set {

        /* renamed from: a */
        public final Collection f35500a;

        public C11575b(TreeRangeSet treeRangeSet, Collection collection) {
            this.f35500a = collection;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.m41285a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.m41286b(this);
        }

        @Override // com.google.common.collect.AbstractC11635z
        public Collection delegate() {
            return this.f35500a;
        }
    }

    /* renamed from: com.google.common.collect.TreeRangeSet$c */
    public static final class C11576c extends AbstractC11591e {

        /* renamed from: a */
        public final NavigableMap f35501a;

        /* renamed from: b */
        public final NavigableMap f35502b;

        /* renamed from: c */
        public final Range f35503c;

        /* renamed from: com.google.common.collect.TreeRangeSet$c$a */
        public class a extends AbstractIterator {

            /* renamed from: c */
            public Cut f35504c;

            /* renamed from: d */
            public final /* synthetic */ Cut f35505d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC11614o0 f35506e;

            public a(Cut cut, InterfaceC11614o0 interfaceC11614o0) {
                this.f35505d = cut;
                this.f35506e = interfaceC11614o0;
                this.f35504c = cut;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo40768a() {
                Range rangeCreate;
                if (C11576c.this.f35503c.upperBound.isLessThan(this.f35504c) || this.f35504c == Cut.aboveAll()) {
                    return (Map.Entry) m40769b();
                }
                if (this.f35506e.hasNext()) {
                    Range range = (Range) this.f35506e.next();
                    rangeCreate = Range.create(this.f35504c, range.lowerBound);
                    this.f35504c = range.upperBound;
                } else {
                    rangeCreate = Range.create(this.f35504c, Cut.aboveAll());
                    this.f35504c = Cut.aboveAll();
                }
                return Maps.m41213j(rangeCreate.lowerBound, rangeCreate);
            }
        }

        /* renamed from: com.google.common.collect.TreeRangeSet$c$b */
        public class b extends AbstractIterator {

            /* renamed from: c */
            public Cut f35508c;

            /* renamed from: d */
            public final /* synthetic */ Cut f35509d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC11614o0 f35510e;

            public b(Cut cut, InterfaceC11614o0 interfaceC11614o0) {
                this.f35509d = cut;
                this.f35510e = interfaceC11614o0;
                this.f35508c = cut;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo40768a() {
                if (this.f35508c == Cut.belowAll()) {
                    return (Map.Entry) m40769b();
                }
                if (this.f35510e.hasNext()) {
                    Range range = (Range) this.f35510e.next();
                    Range rangeCreate = Range.create(range.upperBound, this.f35508c);
                    this.f35508c = range.lowerBound;
                    if (C11576c.this.f35503c.lowerBound.isLessThan(rangeCreate.lowerBound)) {
                        return Maps.m41213j(rangeCreate.lowerBound, rangeCreate);
                    }
                } else if (C11576c.this.f35503c.lowerBound.isLessThan(Cut.belowAll())) {
                    Range rangeCreate2 = Range.create(Cut.belowAll(), this.f35508c);
                    this.f35508c = Cut.belowAll();
                    return Maps.m41213j(Cut.belowAll(), rangeCreate2);
                }
                return (Map.Entry) m40769b();
            }
        }

        public C11576c(NavigableMap navigableMap) {
            this(navigableMap, Range.all());
        }

        @Override // com.google.common.collect.Maps.AbstractC11500l
        /* renamed from: a */
        public Iterator mo40813a() {
            Collection collectionValues;
            Cut cutBelowAll;
            if (this.f35503c.hasLowerBound()) {
                collectionValues = this.f35502b.tailMap((Cut) this.f35503c.lowerEndpoint(), this.f35503c.lowerBoundType() == BoundType.CLOSED).values();
            } else {
                collectionValues = this.f35502b.values();
            }
            InterfaceC11614o0 interfaceC11614o0M41077p = Iterators.m41077p(collectionValues.iterator());
            if (this.f35503c.contains(Cut.belowAll()) && (!interfaceC11614o0M41077p.hasNext() || ((Range) interfaceC11614o0M41077p.peek()).lowerBound != Cut.belowAll())) {
                cutBelowAll = Cut.belowAll();
            } else {
                if (!interfaceC11614o0M41077p.hasNext()) {
                    return Iterators.m41069h();
                }
                cutBelowAll = ((Range) interfaceC11614o0M41077p.next()).upperBound;
            }
            return new a(cutBelowAll, interfaceC11614o0M41077p);
        }

        @Override // com.google.common.collect.AbstractC11591e
        /* renamed from: b */
        public Iterator mo41393b() {
            Object obj;
            InterfaceC11614o0 interfaceC11614o0M41077p = Iterators.m41077p(this.f35502b.headMap(this.f35503c.hasUpperBound() ? (Cut) this.f35503c.upperEndpoint() : Cut.aboveAll(), this.f35503c.hasUpperBound() && this.f35503c.upperBoundType() == BoundType.CLOSED).descendingMap().values().iterator());
            if (interfaceC11614o0M41077p.hasNext()) {
                obj = ((Range) interfaceC11614o0M41077p.peek()).upperBound == Cut.aboveAll() ? ((Range) interfaceC11614o0M41077p.next()).lowerBound : (Cut) this.f35501a.higherKey(((Range) interfaceC11614o0M41077p.peek()).upperBound);
            } else {
                if (!this.f35503c.contains(Cut.belowAll()) || this.f35501a.containsKey(Cut.belowAll())) {
                    return Iterators.m41069h();
                }
                obj = (Cut) this.f35501a.higherKey(Cut.belowAll());
            }
            return new b((Cut) AbstractC11262j.m40575a(obj, Cut.aboveAll()), interfaceC11614o0M41077p);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    Map.Entry entryFirstEntry = tailMap(cut, true).firstEntry();
                    if (entryFirstEntry != null && ((Cut) entryFirstEntry.getKey()).equals(cut)) {
                        return (Range) entryFirstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Cut cut, boolean z11) {
            return m41397g(Range.upTo(cut, BoundType.forBoolean(z11)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Cut cut, boolean z11, Cut cut2, boolean z12) {
            return m41397g(Range.range(cut, BoundType.forBoolean(z11), cut2, BoundType.forBoolean(z12)));
        }

        /* renamed from: g */
        public final NavigableMap m41397g(Range range) {
            if (!this.f35503c.isConnected(range)) {
                return ImmutableSortedMap.m40987of();
            }
            return new C11576c(this.f35501a, range.intersection(this.f35503c));
        }

        @Override // java.util.NavigableMap
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Cut cut, boolean z11) {
            return m41397g(Range.downTo(cut, BoundType.forBoolean(z11)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.m41082u(mo40813a());
        }

        public C11576c(NavigableMap navigableMap, Range range) {
            this.f35501a = navigableMap;
            this.f35502b = new C11577d(navigableMap);
            this.f35503c = range;
        }
    }

    /* renamed from: com.google.common.collect.TreeRangeSet$e */
    public static final class C11578e extends AbstractC11591e {

        /* renamed from: a */
        public final Range f35518a;

        /* renamed from: b */
        public final Range f35519b;

        /* renamed from: c */
        public final NavigableMap f35520c;

        /* renamed from: d */
        public final NavigableMap f35521d;

        /* renamed from: com.google.common.collect.TreeRangeSet$e$a */
        public class a extends AbstractIterator {

            /* renamed from: c */
            public final /* synthetic */ Iterator f35522c;

            /* renamed from: d */
            public final /* synthetic */ Cut f35523d;

            public a(Iterator it, Cut cut) {
                this.f35522c = it;
                this.f35523d = cut;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo40768a() {
                if (!this.f35522c.hasNext()) {
                    return (Map.Entry) m40769b();
                }
                Range range = (Range) this.f35522c.next();
                if (this.f35523d.isLessThan(range.lowerBound)) {
                    return (Map.Entry) m40769b();
                }
                Range rangeIntersection = range.intersection(C11578e.this.f35519b);
                return Maps.m41213j(rangeIntersection.lowerBound, rangeIntersection);
            }
        }

        /* renamed from: com.google.common.collect.TreeRangeSet$e$b */
        public class b extends AbstractIterator {

            /* renamed from: c */
            public final /* synthetic */ Iterator f35525c;

            public b(Iterator it) {
                this.f35525c = it;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo40768a() {
                if (!this.f35525c.hasNext()) {
                    return (Map.Entry) m40769b();
                }
                Range range = (Range) this.f35525c.next();
                if (C11578e.this.f35519b.lowerBound.compareTo((Cut) range.upperBound) >= 0) {
                    return (Map.Entry) m40769b();
                }
                Range rangeIntersection = range.intersection(C11578e.this.f35519b);
                return C11578e.this.f35518a.contains(rangeIntersection.lowerBound) ? Maps.m41213j(rangeIntersection.lowerBound, rangeIntersection) : (Map.Entry) m40769b();
            }
        }

        /* renamed from: h */
        private NavigableMap m41411h(Range range) {
            return !range.isConnected(this.f35518a) ? ImmutableSortedMap.m40987of() : new C11578e(this.f35518a.intersection(range), this.f35519b, this.f35520c);
        }

        @Override // com.google.common.collect.Maps.AbstractC11500l
        /* renamed from: a */
        public Iterator mo40813a() {
            Iterator it;
            if (this.f35519b.isEmpty()) {
                return Iterators.m41069h();
            }
            if (this.f35518a.upperBound.isLessThan(this.f35519b.lowerBound)) {
                return Iterators.m41069h();
            }
            if (this.f35518a.lowerBound.isLessThan(this.f35519b.lowerBound)) {
                it = this.f35521d.tailMap(this.f35519b.lowerBound, false).values().iterator();
            } else {
                it = this.f35520c.tailMap((Cut) this.f35518a.lowerBound.endpoint(), this.f35518a.lowerBoundType() == BoundType.CLOSED).values().iterator();
            }
            return new a(it, (Cut) Ordering.natural().min(this.f35518a.upperBound, Cut.belowValue(this.f35519b.upperBound)));
        }

        @Override // com.google.common.collect.AbstractC11591e
        /* renamed from: b */
        public Iterator mo41393b() {
            if (this.f35519b.isEmpty()) {
                return Iterators.m41069h();
            }
            Cut cut = (Cut) Ordering.natural().min(this.f35518a.upperBound, Cut.belowValue(this.f35519b.upperBound));
            return new b(this.f35520c.headMap((Cut) cut.endpoint(), cut.typeAsUpperBound() == BoundType.CLOSED).descendingMap().values().iterator());
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    if (this.f35518a.contains(cut) && cut.compareTo((Cut) this.f35519b.lowerBound) >= 0 && cut.compareTo((Cut) this.f35519b.upperBound) < 0) {
                        if (cut.equals(this.f35519b.lowerBound)) {
                            Range range = (Range) Maps.m41202L(this.f35520c.floorEntry(cut));
                            if (range != null && range.upperBound.compareTo((Cut) this.f35519b.lowerBound) > 0) {
                                return range.intersection(this.f35519b);
                            }
                        } else {
                            Range range2 = (Range) this.f35520c.get(cut);
                            if (range2 != null) {
                                return range2.intersection(this.f35519b);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Cut cut, boolean z11) {
            return m41411h(Range.upTo(cut, BoundType.forBoolean(z11)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Cut cut, boolean z11, Cut cut2, boolean z12) {
            return m41411h(Range.range(cut, BoundType.forBoolean(z11), cut2, BoundType.forBoolean(z12)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Cut cut, boolean z11) {
            return m41411h(Range.downTo(cut, BoundType.forBoolean(z11)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.m41082u(mo40813a());
        }

        public C11578e(Range range, Range range2, NavigableMap navigableMap) {
            this.f35518a = (Range) AbstractC11267o.m40615p(range);
            this.f35519b = (Range) AbstractC11267o.m40615p(range2);
            this.f35520c = (NavigableMap) AbstractC11267o.m40615p(navigableMap);
            this.f35521d = new C11577d(navigableMap);
        }
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create() {
        return new TreeRangeSet<>(new TreeMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CheckForNull
    public Range<C> rangeEnclosing(Range<C> range) {
        AbstractC11267o.m40615p(range);
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        if (entryFloorEntry == null || !entryFloorEntry.getValue().encloses(range)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    private void replaceRangeWithSameLowerBound(Range<C> range) {
        if (range.isEmpty()) {
            this.rangesByLowerBound.remove(range.lowerBound);
        } else {
            this.rangesByLowerBound.put(range.lowerBound, range);
        }
    }

    @Override // com.google.common.collect.AbstractC11594f
    public void add(Range<C> range) {
        AbstractC11267o.m40615p(range);
        if (range.isEmpty()) {
            return;
        }
        Cut<C> cut = range.lowerBound;
        Cut<C> cut2 = range.upperBound;
        Map.Entry<Cut<C>, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(cut);
        if (entryLowerEntry != null) {
            Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo((Cut) cut) >= 0) {
                if (value.upperBound.compareTo((Cut) cut2) >= 0) {
                    cut2 = value.upperBound;
                }
                cut = value.lowerBound;
            }
        }
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(cut2);
        if (entryFloorEntry != null) {
            Range<C> value2 = entryFloorEntry.getValue();
            if (value2.upperBound.compareTo((Cut) cut2) >= 0) {
                cut2 = value2.upperBound;
            }
        }
        this.rangesByLowerBound.subMap(cut, cut2).clear();
        replaceRangeWithSameLowerBound(Range.create(cut, cut2));
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ void addAll(InterfaceC11620r0 interfaceC11620r0) {
        super.addAll(interfaceC11620r0);
    }

    public Set<Range<C>> asDescendingSetOfRanges() {
        Set<Range<C>> set = this.asDescendingSetOfRanges;
        if (set != null) {
            return set;
        }
        C11575b c11575b = new C11575b(this, this.rangesByLowerBound.descendingMap().values());
        this.asDescendingSetOfRanges = c11575b;
        return c11575b;
    }

    @Override // com.google.common.collect.InterfaceC11620r0
    public Set<Range<C>> asRanges() {
        Set<Range<C>> set = this.asRanges;
        if (set != null) {
            return set;
        }
        C11575b c11575b = new C11575b(this, this.rangesByLowerBound.values());
        this.asRanges = c11575b;
        return c11575b;
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.InterfaceC11620r0
    public InterfaceC11620r0 complement() {
        InterfaceC11620r0 interfaceC11620r0 = this.complement;
        if (interfaceC11620r0 != null) {
            return interfaceC11620r0;
        }
        Complement complement = new Complement();
        this.complement = complement;
        return complement;
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    @Override // com.google.common.collect.AbstractC11594f, com.google.common.collect.InterfaceC11620r0
    public boolean encloses(Range<C> range) {
        AbstractC11267o.m40615p(range);
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        return entryFloorEntry != null && entryFloorEntry.getValue().encloses(range);
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ boolean enclosesAll(InterfaceC11620r0 interfaceC11620r0) {
        return super.enclosesAll(interfaceC11620r0);
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    public boolean intersects(Range<C> range) {
        AbstractC11267o.m40615p(range);
        Map.Entry<Cut<C>, Range<C>> entryCeilingEntry = this.rangesByLowerBound.ceilingEntry(range.lowerBound);
        if (entryCeilingEntry != null && entryCeilingEntry.getValue().isConnected(range) && !entryCeilingEntry.getValue().intersection(range).isEmpty()) {
            return true;
        }
        Map.Entry<Cut<C>, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        return (entryLowerEntry == null || !entryLowerEntry.getValue().isConnected(range) || entryLowerEntry.getValue().intersection(range).isEmpty()) ? false : true;
    }

    @Override // com.google.common.collect.AbstractC11594f, com.google.common.collect.InterfaceC11620r0
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractC11594f
    @CheckForNull
    public Range<C> rangeContaining(C c11) {
        AbstractC11267o.m40615p(c11);
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(Cut.belowValue(c11));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().contains(c11)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.AbstractC11594f
    public void remove(Range<C> range) {
        AbstractC11267o.m40615p(range);
        if (range.isEmpty()) {
            return;
        }
        Map.Entry<Cut<C>, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        if (entryLowerEntry != null) {
            Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo((Cut) range.lowerBound) >= 0) {
                if (range.hasUpperBound() && value.upperBound.compareTo((Cut) range.upperBound) >= 0) {
                    replaceRangeWithSameLowerBound(Range.create(range.upperBound, value.upperBound));
                }
                replaceRangeWithSameLowerBound(Range.create(value.lowerBound, range.lowerBound));
            }
        }
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.upperBound);
        if (entryFloorEntry != null) {
            Range<C> value2 = entryFloorEntry.getValue();
            if (range.hasUpperBound() && value2.upperBound.compareTo((Cut) range.upperBound) >= 0) {
                replaceRangeWithSameLowerBound(Range.create(range.upperBound, value2.upperBound));
            }
        }
        this.rangesByLowerBound.subMap(range.lowerBound, range.upperBound).clear();
    }

    @Override // com.google.common.collect.AbstractC11594f, com.google.common.collect.InterfaceC11620r0
    public /* bridge */ /* synthetic */ void removeAll(InterfaceC11620r0 interfaceC11620r0) {
        super.removeAll(interfaceC11620r0);
    }

    public Range<C> span() {
        Map.Entry<Cut<C>, Range<C>> entryFirstEntry = this.rangesByLowerBound.firstEntry();
        Map.Entry<Cut<C>, Range<C>> entryLastEntry = this.rangesByLowerBound.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return Range.create(entryFirstEntry.getValue().lowerBound, entryLastEntry.getValue().upperBound);
    }

    public InterfaceC11620r0 subRangeSet(Range<C> range) {
        return range.equals(Range.all()) ? this : new SubRangeSet(range);
    }

    private TreeRangeSet(NavigableMap<Cut<C>, Range<C>> navigableMap) {
        this.rangesByLowerBound = navigableMap;
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(InterfaceC11620r0 interfaceC11620r0) {
        TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(interfaceC11620r0);
        return treeRangeSetCreate;
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ void addAll(Iterable iterable) {
        super.addAll(iterable);
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    @Override // com.google.common.collect.AbstractC11594f
    public /* bridge */ /* synthetic */ void removeAll(Iterable iterable) {
        super.removeAll(iterable);
    }

    /* renamed from: com.google.common.collect.TreeRangeSet$d */
    public static final class C11577d extends AbstractC11591e {

        /* renamed from: a */
        public final NavigableMap f35512a;

        /* renamed from: b */
        public final Range f35513b;

        /* renamed from: com.google.common.collect.TreeRangeSet$d$a */
        public class a extends AbstractIterator {

            /* renamed from: c */
            public final /* synthetic */ Iterator f35514c;

            public a(Iterator it) {
                this.f35514c = it;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo40768a() {
                if (!this.f35514c.hasNext()) {
                    return (Map.Entry) m40769b();
                }
                Range range = (Range) this.f35514c.next();
                return C11577d.this.f35513b.upperBound.isLessThan(range.upperBound) ? (Map.Entry) m40769b() : Maps.m41213j(range.upperBound, range);
            }
        }

        /* renamed from: com.google.common.collect.TreeRangeSet$d$b */
        public class b extends AbstractIterator {

            /* renamed from: c */
            public final /* synthetic */ InterfaceC11614o0 f35516c;

            public b(InterfaceC11614o0 interfaceC11614o0) {
                this.f35516c = interfaceC11614o0;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo40768a() {
                if (!this.f35516c.hasNext()) {
                    return (Map.Entry) m40769b();
                }
                Range range = (Range) this.f35516c.next();
                return C11577d.this.f35513b.lowerBound.isLessThan(range.upperBound) ? Maps.m41213j(range.upperBound, range) : (Map.Entry) m40769b();
            }
        }

        public C11577d(NavigableMap navigableMap) {
            this.f35512a = navigableMap;
            this.f35513b = Range.all();
        }

        /* renamed from: g */
        private NavigableMap m41402g(Range range) {
            return range.isConnected(this.f35513b) ? new C11577d(this.f35512a, range.intersection(this.f35513b)) : ImmutableSortedMap.m40987of();
        }

        @Override // com.google.common.collect.Maps.AbstractC11500l
        /* renamed from: a */
        public Iterator mo40813a() {
            Map.Entry entryLowerEntry;
            Iterator it = (this.f35513b.hasLowerBound() && (entryLowerEntry = this.f35512a.lowerEntry((Cut) this.f35513b.lowerEndpoint())) != null) ? this.f35513b.lowerBound.isLessThan(((Range) entryLowerEntry.getValue()).upperBound) ? this.f35512a.tailMap((Cut) entryLowerEntry.getKey(), true).values().iterator() : this.f35512a.tailMap((Cut) this.f35513b.lowerEndpoint(), true).values().iterator() : this.f35512a.values().iterator();
            return new a(it);
        }

        @Override // com.google.common.collect.AbstractC11591e
        /* renamed from: b */
        public Iterator mo41393b() {
            InterfaceC11614o0 interfaceC11614o0M41077p = Iterators.m41077p((this.f35513b.hasUpperBound() ? this.f35512a.headMap((Cut) this.f35513b.upperEndpoint(), false).descendingMap().values() : this.f35512a.descendingMap().values()).iterator());
            if (interfaceC11614o0M41077p.hasNext() && this.f35513b.upperBound.isLessThan(((Range) interfaceC11614o0M41077p.peek()).upperBound)) {
                interfaceC11614o0M41077p.next();
            }
            return new b(interfaceC11614o0M41077p);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            Map.Entry entryLowerEntry;
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    if (this.f35513b.contains(cut) && (entryLowerEntry = this.f35512a.lowerEntry(cut)) != null && ((Range) entryLowerEntry.getValue()).upperBound.equals(cut)) {
                        return (Range) entryLowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Cut cut, boolean z11) {
            return m41402g(Range.upTo(cut, BoundType.forBoolean(z11)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Cut cut, boolean z11, Cut cut2, boolean z12) {
            return m41402g(Range.range(cut, BoundType.forBoolean(z11), cut2, BoundType.forBoolean(z12)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Cut cut, boolean z11) {
            return m41402g(Range.downTo(cut, BoundType.forBoolean(z11)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f35513b.equals(Range.all()) ? this.f35512a.isEmpty() : !mo40813a().hasNext();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f35513b.equals(Range.all()) ? this.f35512a.size() : Iterators.m41082u(mo40813a());
        }

        public C11577d(NavigableMap navigableMap, Range range) {
            this.f35512a = navigableMap;
            this.f35513b = range;
        }
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(Iterable<Range<C>> iterable) {
        TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(iterable);
        return treeRangeSetCreate;
    }
}
