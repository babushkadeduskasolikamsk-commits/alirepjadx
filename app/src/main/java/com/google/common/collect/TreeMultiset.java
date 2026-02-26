package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11262j;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.collect.Multisets;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.taobao.mtop.wvplugin.ANetBridge;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class TreeMultiset<E> extends AbstractC11599h implements Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 1;
    private final transient C11572e header;
    private final transient GeneralRange<E> range;
    private final transient C11573f rootReference;

    public enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(C11572e c11572e) {
                return c11572e.f35491b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(@CheckForNull C11572e c11572e) {
                if (c11572e == null) {
                    return 0L;
                }
                return c11572e.f35493d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(C11572e c11572e) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(@CheckForNull C11572e c11572e) {
                if (c11572e == null) {
                    return 0L;
                }
                return c11572e.f35492c;
            }
        };

        public abstract int nodeAggregate(C11572e c11572e);

        public abstract long treeAggregate(@CheckForNull C11572e c11572e);

        /* synthetic */ Aggregate(C11568a c11568a) {
            this();
        }
    }

    /* renamed from: com.google.common.collect.TreeMultiset$a */
    public class C11568a extends Multisets.AbstractC11516b {

        /* renamed from: a */
        public final /* synthetic */ C11572e f35481a;

        public C11568a(C11572e c11572e) {
            this.f35481a = c11572e;
        }

        @Override // com.google.common.collect.InterfaceC11604j0.a
        public int getCount() {
            int iM41386w = this.f35481a.m41386w();
            return iM41386w == 0 ? TreeMultiset.this.count(getElement()) : iM41386w;
        }

        @Override // com.google.common.collect.InterfaceC11604j0.a
        public Object getElement() {
            return this.f35481a.m41387x();
        }
    }

    /* renamed from: com.google.common.collect.TreeMultiset$b */
    public class C11569b implements Iterator {

        /* renamed from: a */
        public C11572e f35483a;

        /* renamed from: b */
        public InterfaceC11604j0.a f35484b;

        public C11569b() {
            this.f35483a = TreeMultiset.this.firstNode();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC11604j0.a next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            TreeMultiset treeMultiset = TreeMultiset.this;
            C11572e c11572e = this.f35483a;
            Objects.requireNonNull(c11572e);
            InterfaceC11604j0.a aVarWrapEntry = treeMultiset.wrapEntry(c11572e);
            this.f35484b = aVarWrapEntry;
            if (this.f35483a.m41377L() == TreeMultiset.this.header) {
                this.f35483a = null;
                return aVarWrapEntry;
            }
            this.f35483a = this.f35483a.m41377L();
            return aVarWrapEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f35483a == null) {
                return false;
            }
            if (!TreeMultiset.this.range.tooHigh(this.f35483a.m41387x())) {
                return true;
            }
            this.f35483a = null;
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            AbstractC11267o.m40621v(this.f35484b != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f35484b.getElement(), 0);
            this.f35484b = null;
        }
    }

    /* renamed from: com.google.common.collect.TreeMultiset$c */
    public class C11570c implements Iterator {

        /* renamed from: a */
        public C11572e f35486a;

        /* renamed from: b */
        public InterfaceC11604j0.a f35487b = null;

        public C11570c() {
            this.f35486a = TreeMultiset.this.lastNode();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC11604j0.a next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Objects.requireNonNull(this.f35486a);
            InterfaceC11604j0.a aVarWrapEntry = TreeMultiset.this.wrapEntry(this.f35486a);
            this.f35487b = aVarWrapEntry;
            if (this.f35486a.m41388z() == TreeMultiset.this.header) {
                this.f35486a = null;
                return aVarWrapEntry;
            }
            this.f35486a = this.f35486a.m41388z();
            return aVarWrapEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f35486a == null) {
                return false;
            }
            if (!TreeMultiset.this.range.tooLow(this.f35486a.m41387x())) {
                return true;
            }
            this.f35486a = null;
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            AbstractC11267o.m40621v(this.f35487b != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f35487b.getElement(), 0);
            this.f35487b = null;
        }
    }

    /* renamed from: com.google.common.collect.TreeMultiset$d */
    public static /* synthetic */ class C11571d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35489a;

        static {
            int[] iArr = new int[BoundType.values().length];
            f35489a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35489a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.google.common.collect.TreeMultiset$f */
    public static final class C11573f {

        /* renamed from: a */
        public Object f35499a;

        public C11573f() {
        }

        /* renamed from: a */
        public void m41389a(Object obj, Object obj2) {
            if (this.f35499a != obj) {
                throw new ConcurrentModificationException();
            }
            this.f35499a = obj2;
        }

        /* renamed from: b */
        public void m41390b() {
            this.f35499a = null;
        }

        /* renamed from: c */
        public Object m41391c() {
            return this.f35499a;
        }

        public /* synthetic */ C11573f(C11568a c11568a) {
            this();
        }
    }

    public TreeMultiset(C11573f c11573f, GeneralRange<E> generalRange, C11572e c11572e) {
        super(generalRange.comparator());
        this.rootReference = c11573f;
        this.range = generalRange;
        this.header = c11572e;
    }

    private long aggregateAboveRange(Aggregate aggregate, @CheckForNull C11572e c11572e) {
        long jTreeAggregate;
        long jAggregateAboveRange;
        if (c11572e == null) {
            return 0L;
        }
        int iCompare = comparator().compare(AbstractC11606k0.m41447a(this.range.getUpperEndpoint()), c11572e.m41387x());
        if (iCompare > 0) {
            return aggregateAboveRange(aggregate, c11572e.f35496g);
        }
        if (iCompare == 0) {
            int i11 = C11571d.f35489a[this.range.getUpperBoundType().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    return aggregate.treeAggregate(c11572e.f35496g);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggregate.nodeAggregate(c11572e);
            jAggregateAboveRange = aggregate.treeAggregate(c11572e.f35496g);
        } else {
            jTreeAggregate = aggregate.treeAggregate(c11572e.f35496g) + aggregate.nodeAggregate(c11572e);
            jAggregateAboveRange = aggregateAboveRange(aggregate, c11572e.f35495f);
        }
        return jTreeAggregate + jAggregateAboveRange;
    }

    private long aggregateBelowRange(Aggregate aggregate, @CheckForNull C11572e c11572e) {
        long jTreeAggregate;
        long jAggregateBelowRange;
        if (c11572e == null) {
            return 0L;
        }
        int iCompare = comparator().compare(AbstractC11606k0.m41447a(this.range.getLowerEndpoint()), c11572e.m41387x());
        if (iCompare < 0) {
            return aggregateBelowRange(aggregate, c11572e.f35495f);
        }
        if (iCompare == 0) {
            int i11 = C11571d.f35489a[this.range.getLowerBoundType().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    return aggregate.treeAggregate(c11572e.f35495f);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggregate.nodeAggregate(c11572e);
            jAggregateBelowRange = aggregate.treeAggregate(c11572e.f35495f);
        } else {
            jTreeAggregate = aggregate.treeAggregate(c11572e.f35495f) + aggregate.nodeAggregate(c11572e);
            jAggregateBelowRange = aggregateBelowRange(aggregate, c11572e.f35496g);
        }
        return jTreeAggregate + jAggregateBelowRange;
    }

    private long aggregateForEntries(Aggregate aggregate) {
        C11572e c11572e = (C11572e) this.rootReference.m41391c();
        long jTreeAggregate = aggregate.treeAggregate(c11572e);
        if (this.range.hasLowerBound()) {
            jTreeAggregate -= aggregateBelowRange(aggregate, c11572e);
        }
        return this.range.hasUpperBound() ? jTreeAggregate - aggregateAboveRange(aggregate, c11572e) : jTreeAggregate;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(Ordering.natural());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CheckForNull
    public C11572e firstNode() {
        C11572e c11572eM41377L;
        C11572e c11572e = (C11572e) this.rootReference.m41391c();
        if (c11572e == null) {
            return null;
        }
        if (this.range.hasLowerBound()) {
            Object objM41447a = AbstractC11606k0.m41447a(this.range.getLowerEndpoint());
            c11572eM41377L = c11572e.m41382s(comparator(), objM41447a);
            if (c11572eM41377L == null) {
                return null;
            }
            if (this.range.getLowerBoundType() == BoundType.OPEN && comparator().compare(objM41447a, c11572eM41377L.m41387x()) == 0) {
                c11572eM41377L = c11572eM41377L.m41377L();
            }
        } else {
            c11572eM41377L = this.header.m41377L();
        }
        if (c11572eM41377L == this.header || !this.range.contains(c11572eM41377L.m41387x())) {
            return null;
        }
        return c11572eM41377L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CheckForNull
    public C11572e lastNode() {
        C11572e c11572eM41388z;
        C11572e c11572e = (C11572e) this.rootReference.m41391c();
        if (c11572e == null) {
            return null;
        }
        if (this.range.hasUpperBound()) {
            Object objM41447a = AbstractC11606k0.m41447a(this.range.getUpperEndpoint());
            c11572eM41388z = c11572e.m41385v(comparator(), objM41447a);
            if (c11572eM41388z == null) {
                return null;
            }
            if (this.range.getUpperBoundType() == BoundType.OPEN && comparator().compare(objM41447a, c11572eM41388z.m41387x()) == 0) {
                c11572eM41388z = c11572eM41388z.m41388z();
            }
        } else {
            c11572eM41388z = this.header.m41388z();
        }
        if (c11572eM41388z == this.header || !this.range.contains(c11572eM41388z.m41387x())) {
            return null;
        }
        return c11572eM41388z;
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        AbstractC11624t0.m41539a(AbstractC11599h.class, "comparator").m41551b(this, comparator);
        AbstractC11624t0.m41539a(TreeMultiset.class, "range").m41551b(this, GeneralRange.all(comparator));
        AbstractC11624t0.m41539a(TreeMultiset.class, "rootReference").m41551b(this, new C11573f(null));
        C11572e c11572e = new C11572e();
        AbstractC11624t0.m41539a(TreeMultiset.class, ANetBridge.KEY_HEADER).m41551b(this, c11572e);
        successor(c11572e, c11572e);
        AbstractC11624t0.m41544f(this, objectInputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(C11572e c11572e, C11572e c11572e2) {
        c11572e.f35498i = c11572e2;
        c11572e2.f35497h = c11572e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC11604j0.a wrapEntry(C11572e c11572e) {
        return new C11568a(c11572e);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        AbstractC11624t0.m41549k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public int add(@ParametricNullness E e11, int i11) {
        AbstractC11609m.m41460b(i11, "occurrences");
        if (i11 == 0) {
            return count(e11);
        }
        AbstractC11267o.m40603d(this.range.contains(e11));
        C11572e c11572e = (C11572e) this.rootReference.m41391c();
        if (c11572e != null) {
            int[] iArr = new int[1];
            this.rootReference.m41389a(c11572e, c11572e.m41378o(comparator(), e11, i11, iArr));
            return iArr[0];
        }
        comparator().compare(e11, e11);
        C11572e c11572e2 = new C11572e(e11, i11);
        C11572e c11572e3 = this.header;
        successor(c11572e3, c11572e2, c11572e3);
        this.rootReference.m41389a(c11572e, c11572e2);
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.range.hasLowerBound() || this.range.hasUpperBound()) {
            Iterators.m41065d(entryIterator());
            return;
        }
        C11572e c11572eM41377L = this.header.m41377L();
        while (true) {
            C11572e c11572e = this.header;
            if (c11572eM41377L == c11572e) {
                successor(c11572e, c11572e);
                this.rootReference.m41390b();
                return;
            }
            C11572e c11572eM41377L2 = c11572eM41377L.m41377L();
            c11572eM41377L.f35491b = 0;
            c11572eM41377L.f35495f = null;
            c11572eM41377L.f35496g = null;
            c11572eM41377L.f35497h = null;
            c11572eM41377L.f35498i = null;
            c11572eM41377L = c11572eM41377L2;
        }
    }

    @Override // com.google.common.collect.AbstractC11599h, com.google.common.collect.InterfaceC11632x0, com.google.common.collect.InterfaceC11628v0
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.AbstractC11588d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    public int count(@CheckForNull Object obj) {
        try {
            C11572e c11572e = (C11572e) this.rootReference.m41391c();
            if (this.range.contains(obj) && c11572e != null) {
                return c11572e.m41383t(comparator(), obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.AbstractC11599h
    public Iterator<InterfaceC11604j0.a> descendingEntryIterator() {
        return new C11570c();
    }

    @Override // com.google.common.collect.AbstractC11599h, com.google.common.collect.InterfaceC11632x0
    public /* bridge */ /* synthetic */ InterfaceC11632x0 descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // com.google.common.collect.AbstractC11588d
    public int distinctElements() {
        return Ints.m41727k(aggregateForEntries(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.AbstractC11588d
    public Iterator<E> elementIterator() {
        return Multisets.m41263e(entryIterator());
    }

    @Override // com.google.common.collect.AbstractC11599h, com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractC11588d
    public Iterator<InterfaceC11604j0.a> entryIterator() {
        return new C11569b();
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractC11599h, com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    public /* bridge */ /* synthetic */ InterfaceC11604j0.a firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 headMultiset(@ParametricNullness E e11, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.upTo(comparator(), e11, boundType)), this.header);
    }

    @Override // com.google.common.collect.AbstractC11588d, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.InterfaceC11604j0
    public Iterator<E> iterator() {
        return Multisets.m41267i(this);
    }

    @Override // com.google.common.collect.AbstractC11599h, com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    public /* bridge */ /* synthetic */ InterfaceC11604j0.a lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.AbstractC11599h, com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    public /* bridge */ /* synthetic */ InterfaceC11604j0.a pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.AbstractC11599h, com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    public /* bridge */ /* synthetic */ InterfaceC11604j0.a pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object obj, int i11) {
        AbstractC11609m.m41460b(i11, "occurrences");
        if (i11 == 0) {
            return count(obj);
        }
        C11572e c11572e = (C11572e) this.rootReference.m41391c();
        int[] iArr = new int[1];
        try {
            if (this.range.contains(obj) && c11572e != null) {
                this.rootReference.m41389a(c11572e, c11572e.m41370E(comparator(), obj, i11, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public int setCount(@ParametricNullness E e11, int i11) {
        AbstractC11609m.m41460b(i11, "count");
        if (!this.range.contains(e11)) {
            AbstractC11267o.m40603d(i11 == 0);
            return 0;
        }
        C11572e c11572e = (C11572e) this.rootReference.m41391c();
        if (c11572e == null) {
            if (i11 > 0) {
                add(e11, i11);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.m41389a(c11572e, c11572e.m41376K(comparator(), e11, i11, iArr));
        return iArr[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public int size() {
        return Ints.m41727k(aggregateForEntries(Aggregate.SIZE));
    }

    @Override // com.google.common.collect.AbstractC11599h, com.google.common.collect.InterfaceC11632x0
    public /* bridge */ /* synthetic */ InterfaceC11632x0 subMultiset(@ParametricNullness Object obj, BoundType boundType, @ParametricNullness Object obj2, BoundType boundType2) {
        return super.subMultiset(obj, boundType, obj2, boundType2);
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 tailMultiset(@ParametricNullness E e11, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.downTo(comparator(), e11, boundType)), this.header);
    }

    public static <E> TreeMultiset<E> create(@CheckForNull Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(Ordering.natural()) : new TreeMultiset<>(comparator);
    }

    public static int distinctElements(@CheckForNull C11572e c11572e) {
        if (c11572e == null) {
            return 0;
        }
        return c11572e.f35492c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(C11572e c11572e, C11572e c11572e2, C11572e c11572e3) {
        successor(c11572e, c11572e2);
        successor(c11572e2, c11572e3);
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> treeMultisetCreate = create();
        AbstractC11598g0.m41430a(treeMultisetCreate, iterable);
        return treeMultisetCreate;
    }

    public TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.range = GeneralRange.all(comparator);
        C11572e c11572e = new C11572e();
        this.header = c11572e;
        successor(c11572e, c11572e);
        this.rootReference = new C11573f(null);
    }

    /* renamed from: com.google.common.collect.TreeMultiset$e */
    public static final class C11572e {

        /* renamed from: a */
        public final Object f35490a;

        /* renamed from: b */
        public int f35491b;

        /* renamed from: c */
        public int f35492c;

        /* renamed from: d */
        public long f35493d;

        /* renamed from: e */
        public int f35494e;

        /* renamed from: f */
        public C11572e f35495f;

        /* renamed from: g */
        public C11572e f35496g;

        /* renamed from: h */
        public C11572e f35497h;

        /* renamed from: i */
        public C11572e f35498i;

        public C11572e(Object obj, int i11) {
            AbstractC11267o.m40603d(i11 > 0);
            this.f35490a = obj;
            this.f35491b = i11;
            this.f35493d = i11;
            this.f35492c = 1;
            this.f35494e = 1;
            this.f35495f = null;
            this.f35496g = null;
        }

        /* renamed from: M */
        public static long m41350M(C11572e c11572e) {
            if (c11572e == null) {
                return 0L;
            }
            return c11572e.f35493d;
        }

        /* renamed from: y */
        public static int m41365y(C11572e c11572e) {
            if (c11572e == null) {
                return 0;
            }
            return c11572e.f35494e;
        }

        /* renamed from: A */
        public final C11572e m41366A() {
            int iM41381r = m41381r();
            if (iM41381r == -2) {
                Objects.requireNonNull(this.f35496g);
                if (this.f35496g.m41381r() > 0) {
                    this.f35496g = this.f35496g.m41374I();
                }
                return m41373H();
            }
            if (iM41381r != 2) {
                m41368C();
                return this;
            }
            Objects.requireNonNull(this.f35495f);
            if (this.f35495f.m41381r() < 0) {
                this.f35495f = this.f35495f.m41373H();
            }
            return m41374I();
        }

        /* renamed from: B */
        public final void m41367B() {
            m41369D();
            m41368C();
        }

        /* renamed from: C */
        public final void m41368C() {
            this.f35494e = Math.max(m41365y(this.f35495f), m41365y(this.f35496g)) + 1;
        }

        /* renamed from: D */
        public final void m41369D() {
            this.f35492c = TreeMultiset.distinctElements(this.f35495f) + 1 + TreeMultiset.distinctElements(this.f35496g);
            this.f35493d = this.f35491b + m41350M(this.f35495f) + m41350M(this.f35496g);
        }

        /* renamed from: E */
        public C11572e m41370E(Comparator comparator, Object obj, int i11, int[] iArr) {
            int iCompare = comparator.compare(obj, m41387x());
            if (iCompare < 0) {
                C11572e c11572e = this.f35495f;
                if (c11572e == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f35495f = c11572e.m41370E(comparator, obj, i11, iArr);
                int i12 = iArr[0];
                if (i12 > 0) {
                    if (i11 >= i12) {
                        this.f35492c--;
                        this.f35493d -= i12;
                    } else {
                        this.f35493d -= i11;
                    }
                }
                return i12 == 0 ? this : m41366A();
            }
            if (iCompare <= 0) {
                int i13 = this.f35491b;
                iArr[0] = i13;
                if (i11 >= i13) {
                    return m41384u();
                }
                this.f35491b = i13 - i11;
                this.f35493d -= i11;
                return this;
            }
            C11572e c11572e2 = this.f35496g;
            if (c11572e2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.f35496g = c11572e2.m41370E(comparator, obj, i11, iArr);
            int i14 = iArr[0];
            if (i14 > 0) {
                if (i11 >= i14) {
                    this.f35492c--;
                    this.f35493d -= i14;
                } else {
                    this.f35493d -= i11;
                }
            }
            return m41366A();
        }

        /* renamed from: F */
        public final C11572e m41371F(C11572e c11572e) {
            C11572e c11572e2 = this.f35496g;
            if (c11572e2 == null) {
                return this.f35495f;
            }
            this.f35496g = c11572e2.m41371F(c11572e);
            this.f35492c--;
            this.f35493d -= c11572e.f35491b;
            return m41366A();
        }

        /* renamed from: G */
        public final C11572e m41372G(C11572e c11572e) {
            C11572e c11572e2 = this.f35495f;
            if (c11572e2 == null) {
                return this.f35496g;
            }
            this.f35495f = c11572e2.m41372G(c11572e);
            this.f35492c--;
            this.f35493d -= c11572e.f35491b;
            return m41366A();
        }

        /* renamed from: H */
        public final C11572e m41373H() {
            AbstractC11267o.m40620u(this.f35496g != null);
            C11572e c11572e = this.f35496g;
            this.f35496g = c11572e.f35495f;
            c11572e.f35495f = this;
            c11572e.f35493d = this.f35493d;
            c11572e.f35492c = this.f35492c;
            m41367B();
            c11572e.m41368C();
            return c11572e;
        }

        /* renamed from: I */
        public final C11572e m41374I() {
            AbstractC11267o.m40620u(this.f35495f != null);
            C11572e c11572e = this.f35495f;
            this.f35495f = c11572e.f35496g;
            c11572e.f35496g = this;
            c11572e.f35493d = this.f35493d;
            c11572e.f35492c = this.f35492c;
            m41367B();
            c11572e.m41368C();
            return c11572e;
        }

        /* renamed from: J */
        public C11572e m41375J(Comparator comparator, Object obj, int i11, int i12, int[] iArr) {
            int iCompare = comparator.compare(obj, m41387x());
            if (iCompare < 0) {
                C11572e c11572e = this.f35495f;
                if (c11572e != null) {
                    this.f35495f = c11572e.m41375J(comparator, obj, i11, i12, iArr);
                    int i13 = iArr[0];
                    if (i13 == i11) {
                        if (i12 == 0 && i13 != 0) {
                            this.f35492c--;
                        } else if (i12 > 0 && i13 == 0) {
                            this.f35492c++;
                        }
                        this.f35493d += i12 - i13;
                    }
                    return m41366A();
                }
                iArr[0] = 0;
                if (i11 == 0 && i12 > 0) {
                    return m41379p(obj, i12);
                }
            } else if (iCompare > 0) {
                C11572e c11572e2 = this.f35496g;
                if (c11572e2 != null) {
                    this.f35496g = c11572e2.m41375J(comparator, obj, i11, i12, iArr);
                    int i14 = iArr[0];
                    if (i14 == i11) {
                        if (i12 == 0 && i14 != 0) {
                            this.f35492c--;
                        } else if (i12 > 0 && i14 == 0) {
                            this.f35492c++;
                        }
                        this.f35493d += i12 - i14;
                    }
                    return m41366A();
                }
                iArr[0] = 0;
                if (i11 == 0 && i12 > 0) {
                    return m41380q(obj, i12);
                }
            } else {
                int i15 = this.f35491b;
                iArr[0] = i15;
                if (i11 == i15) {
                    if (i12 == 0) {
                        return m41384u();
                    }
                    this.f35493d += i12 - i15;
                    this.f35491b = i12;
                }
            }
            return this;
        }

        /* renamed from: K */
        public C11572e m41376K(Comparator comparator, Object obj, int i11, int[] iArr) {
            int iCompare = comparator.compare(obj, m41387x());
            if (iCompare < 0) {
                C11572e c11572e = this.f35495f;
                if (c11572e != null) {
                    this.f35495f = c11572e.m41376K(comparator, obj, i11, iArr);
                    if (i11 == 0 && iArr[0] != 0) {
                        this.f35492c--;
                    } else if (i11 > 0 && iArr[0] == 0) {
                        this.f35492c++;
                    }
                    this.f35493d += i11 - iArr[0];
                    return m41366A();
                }
                iArr[0] = 0;
                if (i11 > 0) {
                    return m41379p(obj, i11);
                }
            } else {
                if (iCompare <= 0) {
                    iArr[0] = this.f35491b;
                    if (i11 == 0) {
                        return m41384u();
                    }
                    this.f35493d += i11 - r3;
                    this.f35491b = i11;
                    return this;
                }
                C11572e c11572e2 = this.f35496g;
                if (c11572e2 != null) {
                    this.f35496g = c11572e2.m41376K(comparator, obj, i11, iArr);
                    if (i11 == 0 && iArr[0] != 0) {
                        this.f35492c--;
                    } else if (i11 > 0 && iArr[0] == 0) {
                        this.f35492c++;
                    }
                    this.f35493d += i11 - iArr[0];
                    return m41366A();
                }
                iArr[0] = 0;
                if (i11 > 0) {
                    return m41380q(obj, i11);
                }
            }
            return this;
        }

        /* renamed from: L */
        public final C11572e m41377L() {
            C11572e c11572e = this.f35498i;
            Objects.requireNonNull(c11572e);
            return c11572e;
        }

        /* renamed from: o */
        public C11572e m41378o(Comparator comparator, Object obj, int i11, int[] iArr) {
            int iCompare = comparator.compare(obj, m41387x());
            if (iCompare < 0) {
                C11572e c11572e = this.f35495f;
                if (c11572e == null) {
                    iArr[0] = 0;
                    return m41379p(obj, i11);
                }
                int i12 = c11572e.f35494e;
                C11572e c11572eM41378o = c11572e.m41378o(comparator, obj, i11, iArr);
                this.f35495f = c11572eM41378o;
                if (iArr[0] == 0) {
                    this.f35492c++;
                }
                this.f35493d += i11;
                if (c11572eM41378o.f35494e != i12) {
                    return m41366A();
                }
            } else {
                if (iCompare <= 0) {
                    int i13 = this.f35491b;
                    iArr[0] = i13;
                    long j11 = i11;
                    AbstractC11267o.m40603d(((long) i13) + j11 <= 2147483647L);
                    this.f35491b += i11;
                    this.f35493d += j11;
                    return this;
                }
                C11572e c11572e2 = this.f35496g;
                if (c11572e2 == null) {
                    iArr[0] = 0;
                    return m41380q(obj, i11);
                }
                int i14 = c11572e2.f35494e;
                C11572e c11572eM41378o2 = c11572e2.m41378o(comparator, obj, i11, iArr);
                this.f35496g = c11572eM41378o2;
                if (iArr[0] == 0) {
                    this.f35492c++;
                }
                this.f35493d += i11;
                if (c11572eM41378o2.f35494e != i14) {
                    return m41366A();
                }
            }
            return this;
        }

        /* renamed from: p */
        public final C11572e m41379p(Object obj, int i11) {
            this.f35495f = new C11572e(obj, i11);
            TreeMultiset.successor(m41388z(), this.f35495f, this);
            this.f35494e = Math.max(2, this.f35494e);
            this.f35492c++;
            this.f35493d += i11;
            return this;
        }

        /* renamed from: q */
        public final C11572e m41380q(Object obj, int i11) {
            C11572e c11572e = new C11572e(obj, i11);
            this.f35496g = c11572e;
            TreeMultiset.successor(this, c11572e, m41377L());
            this.f35494e = Math.max(2, this.f35494e);
            this.f35492c++;
            this.f35493d += i11;
            return this;
        }

        /* renamed from: r */
        public final int m41381r() {
            return m41365y(this.f35495f) - m41365y(this.f35496g);
        }

        /* renamed from: s */
        public final C11572e m41382s(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, m41387x());
            if (iCompare < 0) {
                C11572e c11572e = this.f35495f;
                if (c11572e != null) {
                    return (C11572e) AbstractC11262j.m40575a(c11572e.m41382s(comparator, obj), this);
                }
            } else if (iCompare != 0) {
                C11572e c11572e2 = this.f35496g;
                if (c11572e2 == null) {
                    return null;
                }
                return c11572e2.m41382s(comparator, obj);
            }
            return this;
        }

        /* renamed from: t */
        public int m41383t(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, m41387x());
            if (iCompare < 0) {
                C11572e c11572e = this.f35495f;
                if (c11572e == null) {
                    return 0;
                }
                return c11572e.m41383t(comparator, obj);
            }
            if (iCompare <= 0) {
                return this.f35491b;
            }
            C11572e c11572e2 = this.f35496g;
            if (c11572e2 == null) {
                return 0;
            }
            return c11572e2.m41383t(comparator, obj);
        }

        public String toString() {
            return Multisets.m41265g(m41387x(), m41386w()).toString();
        }

        /* renamed from: u */
        public final C11572e m41384u() {
            int i11 = this.f35491b;
            this.f35491b = 0;
            TreeMultiset.successor(m41388z(), m41377L());
            C11572e c11572e = this.f35495f;
            if (c11572e == null) {
                return this.f35496g;
            }
            C11572e c11572e2 = this.f35496g;
            if (c11572e2 == null) {
                return c11572e;
            }
            if (c11572e.f35494e >= c11572e2.f35494e) {
                C11572e c11572eM41388z = m41388z();
                c11572eM41388z.f35495f = this.f35495f.m41371F(c11572eM41388z);
                c11572eM41388z.f35496g = this.f35496g;
                c11572eM41388z.f35492c = this.f35492c - 1;
                c11572eM41388z.f35493d = this.f35493d - i11;
                return c11572eM41388z.m41366A();
            }
            C11572e c11572eM41377L = m41377L();
            c11572eM41377L.f35496g = this.f35496g.m41372G(c11572eM41377L);
            c11572eM41377L.f35495f = this.f35495f;
            c11572eM41377L.f35492c = this.f35492c - 1;
            c11572eM41377L.f35493d = this.f35493d - i11;
            return c11572eM41377L.m41366A();
        }

        /* renamed from: v */
        public final C11572e m41385v(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, m41387x());
            if (iCompare > 0) {
                C11572e c11572e = this.f35496g;
                if (c11572e != null) {
                    return (C11572e) AbstractC11262j.m40575a(c11572e.m41385v(comparator, obj), this);
                }
            } else if (iCompare != 0) {
                C11572e c11572e2 = this.f35495f;
                if (c11572e2 == null) {
                    return null;
                }
                return c11572e2.m41385v(comparator, obj);
            }
            return this;
        }

        /* renamed from: w */
        public int m41386w() {
            return this.f35491b;
        }

        /* renamed from: x */
        public Object m41387x() {
            return AbstractC11606k0.m41447a(this.f35490a);
        }

        /* renamed from: z */
        public final C11572e m41388z() {
            C11572e c11572e = this.f35497h;
            Objects.requireNonNull(c11572e);
            return c11572e;
        }

        public C11572e() {
            this.f35490a = null;
            this.f35491b = 1;
        }
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public boolean setCount(@ParametricNullness E e11, int i11, int i12) {
        AbstractC11609m.m41460b(i12, "newCount");
        AbstractC11609m.m41460b(i11, "oldCount");
        AbstractC11267o.m40603d(this.range.contains(e11));
        C11572e c11572e = (C11572e) this.rootReference.m41391c();
        if (c11572e != null) {
            int[] iArr = new int[1];
            this.rootReference.m41389a(c11572e, c11572e.m41375J(comparator(), e11, i11, i12, iArr));
            return iArr[0] == i11;
        }
        if (i11 != 0) {
            return false;
        }
        if (i12 > 0) {
            add(e11, i12);
        }
        return true;
    }
}
