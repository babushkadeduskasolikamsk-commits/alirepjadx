package com.google.common.collect;

import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.math.AbstractC11681c;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Lists {

    public static class OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;

        @ParametricNullness
        final E first;
        final E[] rest;

        public OnePlusArrayList(@ParametricNullness E e11, E[] eArr) {
            this.first = e11;
            this.rest = (E[]) ((Object[]) AbstractC11267o.m40615p(eArr));
        }

        @Override // java.util.AbstractList, java.util.List
        @ParametricNullness
        public E get(int i11) {
            AbstractC11267o.m40613n(i11, size());
            return i11 == 0 ? this.first : this.rest[i11 - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return AbstractC11681c.m41627f(this.rest.length, 1);
        }
    }

    public static final class StringAsImmutableList extends ImmutableList<Character> {
        private final String string;

        public StringAsImmutableList(String str) {
            this.string = str;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(@CheckForNull Object obj) {
            if (obj instanceof Character) {
                return this.string.indexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            if (obj instanceof Character) {
                return this.string.lastIndexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.string.length();
        }

        @Override // java.util.List
        public Character get(int i11) {
            AbstractC11267o.m40613n(i11, size());
            return Character.valueOf(this.string.charAt(i11));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<Character> subList(int i11, int i12) {
            AbstractC11267o.m40619t(i11, i12, size());
            return Lists.m41104b(this.string.substring(i11, i12));
        }
    }

    public static class TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final List<F> fromList;
        final InterfaceC11259g function;

        /* renamed from: com.google.common.collect.Lists$TransformingRandomAccessList$a */
        public class C11459a extends AbstractC11590d1 {
            public C11459a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.AbstractC11587c1
            /* renamed from: a */
            public Object mo41086a(Object obj) {
                return TransformingRandomAccessList.this.function.apply(obj);
            }
        }

        public TransformingRandomAccessList(List<F> list, InterfaceC11259g interfaceC11259g) {
            this.fromList = (List) AbstractC11267o.m40615p(list);
            this.function = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        @ParametricNullness
        public T get(int i11) {
            return (T) this.function.apply(this.fromList.get(i11));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i11) {
            return new C11459a(this.fromList.listIterator(i11));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i11) {
            return (T) this.function.apply(this.fromList.remove(i11));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    public static class TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;
        final List<F> fromList;
        final InterfaceC11259g function;

        /* renamed from: com.google.common.collect.Lists$TransformingSequentialList$a */
        public class C11460a extends AbstractC11590d1 {
            public C11460a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.AbstractC11587c1
            /* renamed from: a */
            public Object mo41086a(Object obj) {
                return TransformingSequentialList.this.function.apply(obj);
            }
        }

        public TransformingSequentialList(List<F> list, InterfaceC11259g interfaceC11259g) {
            this.fromList = (List) AbstractC11267o.m40615p(list);
            this.function = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i11) {
            return new C11460a(this.fromList.listIterator(i11));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    public static class TwoPlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;

        @ParametricNullness
        final E first;
        final E[] rest;

        @ParametricNullness
        final E second;

        public TwoPlusArrayList(@ParametricNullness E e11, @ParametricNullness E e12, E[] eArr) {
            this.first = e11;
            this.second = e12;
            this.rest = (E[]) ((Object[]) AbstractC11267o.m40615p(eArr));
        }

        @Override // java.util.AbstractList, java.util.List
        @ParametricNullness
        public E get(int i11) {
            if (i11 == 0) {
                return this.first;
            }
            if (i11 == 1) {
                return this.second;
            }
            AbstractC11267o.m40613n(i11, size());
            return this.rest[i11 - 2];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return AbstractC11681c.m41627f(this.rest.length, 2);
        }
    }

    /* renamed from: a */
    public static List m41103a(Object obj, Object[] objArr) {
        return new OnePlusArrayList(obj, objArr);
    }

    /* renamed from: b */
    public static ImmutableList m41104b(String str) {
        return new StringAsImmutableList((String) AbstractC11267o.m40615p(str));
    }

    /* renamed from: c */
    public static int m41105c(int i11) {
        AbstractC11609m.m41460b(i11, "arraySize");
        return Ints.m41727k(i11 + 5 + (i11 / 10));
    }

    /* renamed from: d */
    public static boolean m41106d(List list, Object obj) {
        if (obj == AbstractC11267o.m40615p(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return Iterators.m41068g(list.iterator(), list2.iterator());
        }
        for (int i11 = 0; i11 < size; i11++) {
            if (!AbstractC11264l.m40589a(list.get(i11), list2.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public static int m41107e(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m41108f(list, obj);
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (AbstractC11264l.m40589a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* renamed from: f */
    public static int m41108f(List list, Object obj) {
        int size = list.size();
        int i11 = 0;
        if (obj == null) {
            while (i11 < size) {
                if (list.get(i11) == null) {
                    return i11;
                }
                i11++;
            }
            return -1;
        }
        while (i11 < size) {
            if (obj.equals(list.get(i11))) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: g */
    public static int m41109g(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m41110h(list, obj);
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (AbstractC11264l.m40589a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* renamed from: h */
    public static int m41110h(List list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* renamed from: i */
    public static ArrayList m41111i() {
        return new ArrayList();
    }

    /* renamed from: j */
    public static ArrayList m41112j(Iterable iterable) {
        AbstractC11267o.m40615p(iterable);
        return iterable instanceof Collection ? new ArrayList((Collection) iterable) : m41113k(iterable.iterator());
    }

    /* renamed from: k */
    public static ArrayList m41113k(Iterator it) {
        ArrayList arrayListM41111i = m41111i();
        Iterators.m41062a(arrayListM41111i, it);
        return arrayListM41111i;
    }

    /* renamed from: l */
    public static ArrayList m41114l(int i11) {
        AbstractC11609m.m41460b(i11, "initialArraySize");
        return new ArrayList(i11);
    }

    /* renamed from: m */
    public static ArrayList m41115m(int i11) {
        return new ArrayList(m41105c(i11));
    }

    /* renamed from: n */
    public static List m41116n(List list, InterfaceC11259g interfaceC11259g) {
        return list instanceof RandomAccess ? new TransformingRandomAccessList(list, interfaceC11259g) : new TransformingSequentialList(list, interfaceC11259g);
    }
}
