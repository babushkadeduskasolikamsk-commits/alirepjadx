package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public abstract class Ordering implements Comparator {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    @VisibleForTesting
    public static class IncomparableValueException extends ClassCastException {
        private static final long serialVersionUID = 0;
        final Object value;

        public IncomparableValueException(Object obj) {
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22);
            sb2.append("Cannot compare value: ");
            sb2.append(strValueOf);
            super(sb2.toString());
            this.value = obj;
        }
    }

    /* renamed from: com.google.common.collect.Ordering$a */
    public static class C11522a extends Ordering {

        /* renamed from: a */
        public final AtomicInteger f35417a = new AtomicInteger(0);

        /* renamed from: b */
        public final ConcurrentMap f35418b = AbstractC11616p0.m41530i(new MapMaker()).m41125i();

        /* renamed from: a */
        public final Integer m41278a(Object obj) {
            Integer numValueOf = (Integer) this.f35418b.get(obj);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(this.f35417a.getAndIncrement());
                Integer num = (Integer) this.f35418b.putIfAbsent(obj, numValueOf);
                if (num != null) {
                    return num;
                }
            }
            return numValueOf;
        }

        /* renamed from: b */
        public int m41279b(Object obj) {
            return System.identityHashCode(obj);
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == obj2) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            int iM41279b = m41279b(obj);
            int iM41279b2 = m41279b(obj2);
            if (iM41279b != iM41279b2) {
                return iM41279b < iM41279b2 ? -1 : 1;
            }
            int iCompareTo = m41278a(obj).compareTo(m41278a(obj2));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            throw new AssertionError();
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    /* renamed from: com.google.common.collect.Ordering$b */
    public static class C11523b {

        /* renamed from: a */
        public static final Ordering f35419a = new C11522a();
    }

    @GwtCompatible
    public static Ordering allEqual() {
        return AllEqualOrdering.INSTANCE;
    }

    public static Ordering arbitrary() {
        return C11523b.f35419a;
    }

    @GwtCompatible
    public static <T> Ordering explicit(List<T> list) {
        return new ExplicitOrdering(list);
    }

    @GwtCompatible
    public static <T> Ordering from(Comparator<T> comparator) {
        return comparator instanceof Ordering ? (Ordering) comparator : new ComparatorOrdering(comparator);
    }

    @GwtCompatible
    public static <C extends Comparable> Ordering natural() {
        return NaturalOrdering.INSTANCE;
    }

    @GwtCompatible
    public static Ordering usingToString() {
        return UsingToStringOrdering.INSTANCE;
    }

    @Deprecated
    public int binarySearch(List<Object> list, @ParametricNullness Object obj) {
        return Collections.binarySearch(list, obj, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    @GwtCompatible
    public <U> Ordering compound(Comparator<? super U> comparator) {
        return new CompoundOrdering(this, (Comparator) AbstractC11267o.m40615p(comparator));
    }

    public <E> List<E> greatestOf(Iterable<E> iterable, int i11) {
        return reverse().leastOf(iterable, i11);
    }

    public <E> ImmutableList<E> immutableSortedCopy(Iterable<E> iterable) {
        return ImmutableList.sortedCopyOf(this, iterable);
    }

    public boolean isOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E> List<E> leastOf(Iterable<E> iterable, int i11) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= i11 * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i11) {
                    array = Arrays.copyOf(array, i11);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i11);
    }

    @GwtCompatible
    public <S> Ordering lexicographical() {
        return new LexicographicalOrdering(this);
    }

    @ParametricNullness
    public <E> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    @ParametricNullness
    public <E> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    @GwtCompatible
    public <S> Ordering nullsFirst() {
        return new NullsFirstOrdering(this);
    }

    @GwtCompatible
    public <S> Ordering nullsLast() {
        return new NullsLastOrdering(this);
    }

    public <T2> Ordering onKeys() {
        return onResultOf(Maps.m41215l());
    }

    @GwtCompatible
    public <F> Ordering onResultOf(InterfaceC11259g interfaceC11259g) {
        return new ByFunctionOrdering(interfaceC11259g, this);
    }

    @GwtCompatible
    public <S> Ordering reverse() {
        return new ReverseOrdering(this);
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        Object[] objArrM41440k = AbstractC11598g0.m41440k(iterable);
        Arrays.sort(objArrM41440k, this);
        return Lists.m41112j(Arrays.asList(objArrM41440k));
    }

    @GwtCompatible
    public static <T> Ordering compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new CompoundOrdering(iterable);
    }

    @GwtCompatible
    public static <T> Ordering explicit(T t11, T... tArr) {
        return explicit(Lists.m41103a(t11, tArr));
    }

    public <E> List<E> greatestOf(Iterator<E> it, int i11) {
        return reverse().leastOf(it, i11);
    }

    @GwtCompatible
    @Deprecated
    public static <T> Ordering from(Ordering ordering) {
        return (Ordering) AbstractC11267o.m40615p(ordering);
    }

    @ParametricNullness
    public <E> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    @ParametricNullness
    public <E> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    @ParametricNullness
    public <E> E max(@ParametricNullness E e11, @ParametricNullness E e12) {
        return compare(e11, e12) >= 0 ? e11 : e12;
    }

    @ParametricNullness
    public <E> E min(@ParametricNullness E e11, @ParametricNullness E e12) {
        return compare(e11, e12) <= 0 ? e11 : e12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ParametricNullness
    public <E> E max(@ParametricNullness E e11, @ParametricNullness E e12, @ParametricNullness E e13, E... eArr) {
        E e14 = (E) max(max(e11, e12), e13);
        for (E e15 : eArr) {
            e14 = (E) max(e14, e15);
        }
        return e14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ParametricNullness
    public <E> E min(@ParametricNullness E e11, @ParametricNullness E e12, @ParametricNullness E e13, E... eArr) {
        E e14 = (E) min(min(e11, e12), e13);
        for (E e15 : eArr) {
            e14 = (E) min(e14, e15);
        }
        return e14;
    }

    public <E> List<E> leastOf(Iterator<E> it, int i11) {
        AbstractC11267o.m40615p(it);
        AbstractC11609m.m41460b(i11, "k");
        if (i11 == 0 || !it.hasNext()) {
            return Collections.EMPTY_LIST;
        }
        if (i11 >= 1073741823) {
            ArrayList arrayListM41113k = Lists.m41113k(it);
            Collections.sort(arrayListM41113k, this);
            if (arrayListM41113k.size() > i11) {
                arrayListM41113k.subList(i11, arrayListM41113k.size()).clear();
            }
            arrayListM41113k.trimToSize();
            return Collections.unmodifiableList(arrayListM41113k);
        }
        C11584b1 c11584b1M41418a = C11584b1.m41418a(i11, this);
        c11584b1M41418a.m41420c(it);
        return c11584b1M41418a.m41423f();
    }
}
