package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.math.AbstractC11681c;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public abstract class ImmutableSortedMultiset<E> extends ImmutableSortedMultisetFauxverideShim<E> implements InterfaceC11632x0 {

    @CheckForNull
    @LazyInit
    transient ImmutableSortedMultiset<E> descendingMultiset;

    public static final class SerializedForm<E> implements Serializable {
        final Comparator<? super E> comparator;
        final int[] counts;
        final E[] elements;

        public SerializedForm(InterfaceC11632x0 interfaceC11632x0) {
            this.comparator = interfaceC11632x0.comparator();
            int size = interfaceC11632x0.entrySet().size();
            this.elements = (E[]) new Object[size];
            this.counts = new int[size];
            int i11 = 0;
            for (InterfaceC11604j0.a aVar : interfaceC11632x0.entrySet()) {
                ((E[]) this.elements)[i11] = aVar.getElement();
                this.counts[i11] = aVar.getCount();
                i11++;
            }
        }

        public Object readResolve() {
            int length = this.elements.length;
            C11435a c11435a = new C11435a(this.comparator);
            for (int i11 = 0; i11 < length; i11++) {
                c11435a.mo40952j(this.elements[i11], this.counts[i11]);
            }
            return c11435a.mo40953k();
        }
    }

    /* renamed from: com.google.common.collect.ImmutableSortedMultiset$a */
    public static class C11435a extends ImmutableMultiset.C11421b {

        /* renamed from: d */
        public final Comparator f35269d;

        /* renamed from: e */
        public Object[] f35270e;

        /* renamed from: f */
        public int[] f35271f;

        /* renamed from: g */
        public int f35272g;

        /* renamed from: h */
        public boolean f35273h;

        public C11435a(Comparator comparator) {
            super(true);
            this.f35269d = (Comparator) AbstractC11267o.m40615p(comparator);
            this.f35270e = new Object[4];
            this.f35271f = new int[4];
        }

        @Override // com.google.common.collect.ImmutableMultiset.C11421b
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public C11435a mo40883a(Object obj) {
            return mo40952j(obj, 1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.C11421b
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public C11435a mo40949g(Object... objArr) {
            for (Object obj : objArr) {
                mo40883a(obj);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.C11421b
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public C11435a mo40950h(Iterable iterable) {
            if (iterable instanceof InterfaceC11604j0) {
                for (InterfaceC11604j0.a aVar : ((InterfaceC11604j0) iterable).entrySet()) {
                    mo40952j(aVar.getElement(), aVar.getCount());
                }
            } else {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    mo40883a(it.next());
                }
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.C11421b
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public C11435a mo40951i(Iterator it) {
            while (it.hasNext()) {
                mo40883a(it.next());
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.C11421b
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public C11435a mo40952j(Object obj, int i11) {
            AbstractC11267o.m40615p(obj);
            AbstractC11609m.m41460b(i11, "occurrences");
            if (i11 == 0) {
                return this;
            }
            m41032u();
            Object[] objArr = this.f35270e;
            int i12 = this.f35272g;
            objArr[i12] = obj;
            this.f35271f[i12] = i11;
            this.f35272g = i12 + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.C11421b
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedMultiset mo40953k() {
            m41031t();
            int i11 = this.f35272g;
            if (i11 == 0) {
                return ImmutableSortedMultiset.emptyMultiset(this.f35269d);
            }
            RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ImmutableSortedSet.construct(this.f35269d, i11, this.f35270e);
            long[] jArr = new long[this.f35272g + 1];
            int i12 = 0;
            while (i12 < this.f35272g) {
                int i13 = i12 + 1;
                jArr[i13] = jArr[i12] + this.f35271f[i12];
                i12 = i13;
            }
            this.f35273h = true;
            return new RegularImmutableSortedMultiset(regularImmutableSortedSet, jArr, 0, this.f35272g);
        }

        /* renamed from: s */
        public final void m41030s(boolean z11) {
            int i11 = this.f35272g;
            if (i11 == 0) {
                return;
            }
            Object[] objArrCopyOf = Arrays.copyOf(this.f35270e, i11);
            Arrays.sort(objArrCopyOf, this.f35269d);
            int i12 = 1;
            for (int i13 = 1; i13 < objArrCopyOf.length; i13++) {
                if (this.f35269d.compare(objArrCopyOf[i12 - 1], objArrCopyOf[i13]) < 0) {
                    objArrCopyOf[i12] = objArrCopyOf[i13];
                    i12++;
                }
            }
            Arrays.fill(objArrCopyOf, i12, this.f35272g, (Object) null);
            if (z11) {
                int i14 = i12 * 4;
                int i15 = this.f35272g;
                if (i14 > i15 * 3) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, AbstractC11681c.m41627f(i15, (i15 / 2) + 1));
                }
            }
            int[] iArr = new int[objArrCopyOf.length];
            for (int i16 = 0; i16 < this.f35272g; i16++) {
                int iBinarySearch = Arrays.binarySearch(objArrCopyOf, 0, i12, this.f35270e[i16], this.f35269d);
                int i17 = this.f35271f[i16];
                if (i17 >= 0) {
                    iArr[iBinarySearch] = iArr[iBinarySearch] + i17;
                } else {
                    iArr[iBinarySearch] = ~i17;
                }
            }
            this.f35270e = objArrCopyOf;
            this.f35271f = iArr;
            this.f35272g = i12;
        }

        /* renamed from: t */
        public final void m41031t() {
            m41030s(false);
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = this.f35272g;
                if (i11 >= i13) {
                    Arrays.fill(this.f35270e, i12, i13, (Object) null);
                    Arrays.fill(this.f35271f, i12, this.f35272g, 0);
                    this.f35272g = i12;
                    return;
                }
                int[] iArr = this.f35271f;
                int i14 = iArr[i11];
                if (i14 > 0) {
                    Object[] objArr = this.f35270e;
                    objArr[i12] = objArr[i11];
                    iArr[i12] = i14;
                    i12++;
                }
                i11++;
            }
        }

        /* renamed from: u */
        public final void m41032u() {
            int i11 = this.f35272g;
            Object[] objArr = this.f35270e;
            if (i11 == objArr.length) {
                m41030s(true);
            } else if (this.f35273h) {
                this.f35270e = Arrays.copyOf(objArr, objArr.length);
            }
            this.f35273h = false;
        }
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset copyOf(Comparable[] comparableArr) {
        return copyOf(Ordering.natural(), Arrays.asList(comparableArr));
    }

    public static <E> ImmutableSortedMultiset<E> copyOfSorted(InterfaceC11632x0 interfaceC11632x0) {
        return copyOfSortedEntries(interfaceC11632x0.comparator(), Lists.m41112j(interfaceC11632x0.entrySet()));
    }

    private static <E> ImmutableSortedMultiset<E> copyOfSortedEntries(Comparator<? super E> comparator, Collection<InterfaceC11604j0.a> collection) {
        if (collection.isEmpty()) {
            return emptyMultiset(comparator);
        }
        ImmutableList.C11408a c11408a = new ImmutableList.C11408a(collection.size());
        long[] jArr = new long[collection.size() + 1];
        Iterator<InterfaceC11604j0.a> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            c11408a.mo40883a(it.next().getElement());
            int i12 = i11 + 1;
            jArr[i12] = jArr[i11] + r5.getCount();
            i11 = i12;
        }
        return new RegularImmutableSortedMultiset(new RegularImmutableSortedSet(c11408a.m40902l(), comparator), jArr, 0, collection.size());
    }

    public static <E> ImmutableSortedMultiset<E> emptyMultiset(Comparator<? super E> comparator) {
        return Ordering.natural().equals(comparator) ? (ImmutableSortedMultiset<E>) RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET : new RegularImmutableSortedMultiset(comparator);
    }

    public static <E extends Comparable<?>> C11435a naturalOrder() {
        return new C11435a(Ordering.natural());
    }

    /* renamed from: of */
    public static <E> ImmutableSortedMultiset<E> m41017of() {
        return (ImmutableSortedMultiset<E>) RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
    }

    public static <E> C11435a orderedBy(Comparator<E> comparator) {
        return new C11435a(comparator);
    }

    public static <E extends Comparable<?>> C11435a reverseOrder() {
        return new C11435a(Ordering.natural().reverse());
    }

    @Override // com.google.common.collect.InterfaceC11632x0, com.google.common.collect.InterfaceC11628v0
    public final Comparator<? super E> comparator() {
        return elementSet().comparator();
    }

    @Override // com.google.common.collect.ImmutableSortedMultisetFauxverideShim, com.google.common.collect.ImmutableMultiset, com.google.common.collect.InterfaceC11604j0
    public abstract /* synthetic */ int count(@CheckForNull @CompatibleWith Object obj);

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.InterfaceC11604j0
    public abstract ImmutableSortedSet<E> elementSet();

    @CheckForNull
    public abstract /* synthetic */ InterfaceC11604j0.a firstEntry();

    public abstract ImmutableSortedMultiset<E> headMultiset(E e11, BoundType boundType);

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ InterfaceC11632x0 headMultiset(Object obj, BoundType boundType) {
        return headMultiset((ImmutableSortedMultiset<E>) obj, boundType);
    }

    @CheckForNull
    public abstract /* synthetic */ InterfaceC11604j0.a lastEntry();

    @Override // com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final InterfaceC11604j0.a pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final InterfaceC11604j0.a pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.InterfaceC11632x0
    public /* bridge */ /* synthetic */ InterfaceC11632x0 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return subMultiset((BoundType) obj, boundType, (BoundType) obj2, boundType2);
    }

    public abstract ImmutableSortedMultiset<E> tailMultiset(E e11, BoundType boundType);

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ InterfaceC11632x0 tailMultiset(Object obj, BoundType boundType) {
        return tailMultiset((ImmutableSortedMultiset<E>) obj, boundType);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterable<? extends E> iterable) {
        return copyOf(Ordering.natural(), iterable);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    /* renamed from: of */
    public static ImmutableSortedMultiset m41018of(Comparable comparable) {
        return new RegularImmutableSortedMultiset((RegularImmutableSortedSet) ImmutableSortedSet.m41040of(comparable), new long[]{0, 1}, 0, 1);
    }

    public ImmutableSortedMultiset<E> descendingMultiset() {
        ImmutableSortedMultiset<E> immutableSortedMultisetEmptyMultiset = this.descendingMultiset;
        if (immutableSortedMultisetEmptyMultiset == null) {
            immutableSortedMultisetEmptyMultiset = isEmpty() ? emptyMultiset(Ordering.from(comparator()).reverse()) : new DescendingImmutableSortedMultiset<>(this);
            this.descendingMultiset = immutableSortedMultisetEmptyMultiset;
        }
        return immutableSortedMultisetEmptyMultiset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.InterfaceC11632x0
    public ImmutableSortedMultiset<E> subMultiset(E e11, BoundType boundType, E e12, BoundType boundType2) {
        AbstractC11267o.m40611l(comparator().compare(e11, e12) <= 0, "Expected lowerBound <= upperBound but %s > %s", e11, e12);
        return tailMultiset((ImmutableSortedMultiset<E>) e11, boundType).headMultiset((ImmutableSortedMultiset<E>) e12, boundType2);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterator<? extends E> it) {
        return copyOf(Ordering.natural(), it);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    /* renamed from: of */
    public static ImmutableSortedMultiset m41019of(Comparable comparable, Comparable comparable2) {
        return copyOf(Ordering.natural(), Arrays.asList(comparable, comparable2));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterator<? extends E> it) {
        AbstractC11267o.m40615p(comparator);
        return new C11435a(comparator).mo40951i(it).mo40953k();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    /* renamed from: of */
    public static ImmutableSortedMultiset m41020of(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        return copyOf(Ordering.natural(), Arrays.asList(comparable, comparable2, comparable3));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    /* renamed from: of */
    public static ImmutableSortedMultiset m41021of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4) {
        return copyOf(Ordering.natural(), Arrays.asList(comparable, comparable2, comparable3, comparable4));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableSortedMultiset) {
            ImmutableSortedMultiset<E> immutableSortedMultiset = (ImmutableSortedMultiset) iterable;
            if (comparator.equals(immutableSortedMultiset.comparator())) {
                return immutableSortedMultiset.isPartialView() ? copyOfSortedEntries(comparator, immutableSortedMultiset.entrySet().asList()) : immutableSortedMultiset;
            }
        }
        return new C11435a(comparator).mo40950h(iterable).mo40953k();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    /* renamed from: of */
    public static ImmutableSortedMultiset m41022of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5) {
        return copyOf(Ordering.natural(), Arrays.asList(comparable, comparable2, comparable3, comparable4, comparable5));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    /* renamed from: of */
    public static ImmutableSortedMultiset m41023of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5, Comparable comparable6, Comparable... comparableArr) {
        ArrayList arrayListM41114l = Lists.m41114l(comparableArr.length + 6);
        Collections.addAll(arrayListM41114l, comparable, comparable2, comparable3, comparable4, comparable5, comparable6);
        Collections.addAll(arrayListM41114l, comparableArr);
        return copyOf(Ordering.natural(), arrayListM41114l);
    }
}
