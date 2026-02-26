package com.google.common.collect;

import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public abstract class Multisets {

    public static class ImmutableEntry<E> extends AbstractC11516b implements Serializable {
        private static final long serialVersionUID = 0;
        private final int count;

        @ParametricNullness
        private final E element;

        public ImmutableEntry(@ParametricNullness E e11, int i11) {
            this.element = e11;
            this.count = i11;
            AbstractC11609m.m41460b(i11, "count");
        }

        @Override // com.google.common.collect.InterfaceC11604j0.a
        public final int getCount() {
            return this.count;
        }

        @Override // com.google.common.collect.InterfaceC11604j0.a
        @ParametricNullness
        public final E getElement() {
            return this.element;
        }

        @CheckForNull
        public ImmutableEntry<E> nextInBucket() {
            return null;
        }
    }

    public static class UnmodifiableMultiset<E> extends AbstractC11633y implements Serializable {
        private static final long serialVersionUID = 0;
        final InterfaceC11604j0 delegate;

        @CheckForNull
        transient Set<E> elementSet;

        @CheckForNull
        transient Set<InterfaceC11604j0.a> entrySet;

        public UnmodifiableMultiset(InterfaceC11604j0 interfaceC11604j0) {
            this.delegate = interfaceC11604j0;
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Queue
        public boolean add(@ParametricNullness E e11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        public Set<E> createElementSet() {
            return Collections.unmodifiableSet(this.delegate.elementSet());
        }

        @Override // com.google.common.collect.InterfaceC11604j0
        public Set<E> elementSet() {
            Set<E> set = this.elementSet;
            if (set != null) {
                return set;
            }
            Set<E> setCreateElementSet = createElementSet();
            this.elementSet = setCreateElementSet;
            return setCreateElementSet;
        }

        @Override // com.google.common.collect.AbstractC11633y, com.google.common.collect.InterfaceC11604j0
        public Set<InterfaceC11604j0.a> entrySet() {
            Set<InterfaceC11604j0.a> set = this.entrySet;
            if (set != null) {
                return set;
            }
            Set<InterfaceC11604j0.a> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.entrySet());
            this.entrySet = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Iterators.m41085x(this.delegate.iterator());
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11633y, com.google.common.collect.InterfaceC11604j0
        public int setCount(@ParametricNullness E e11, int i11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11633y, com.google.common.collect.InterfaceC11604j0
        public int add(@ParametricNullness E e11, int i11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11633y, com.google.common.collect.InterfaceC11604j0
        public int remove(@CheckForNull Object obj, int i11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11633y, com.google.common.collect.InterfaceC11604j0
        public boolean setCount(@ParametricNullness E e11, int i11, int i12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public InterfaceC11604j0 delegate() {
            return this.delegate;
        }
    }

    /* renamed from: com.google.common.collect.Multisets$a */
    public class C11515a extends AbstractC11587c1 {
        public C11515a(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.AbstractC11587c1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object mo41086a(InterfaceC11604j0.a aVar) {
            return aVar.getElement();
        }
    }

    /* renamed from: com.google.common.collect.Multisets$b */
    public static abstract class AbstractC11516b implements InterfaceC11604j0.a {
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof InterfaceC11604j0.a) {
                InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) obj;
                if (getCount() == aVar.getCount() && AbstractC11264l.m40589a(getElement(), aVar.getElement())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Object element = getElement();
            return (element == null ? 0 : element.hashCode()) ^ getCount();
        }

        @Override // com.google.common.collect.InterfaceC11604j0.a
        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 14);
            sb2.append(strValueOf);
            sb2.append(" x ");
            sb2.append(count);
            return sb2.toString();
        }
    }

    /* renamed from: com.google.common.collect.Multisets$c */
    public static abstract class AbstractC11517c extends Sets.AbstractC11534b {
        /* renamed from: b */
        public abstract InterfaceC11604j0 mo41276b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo41276b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return mo41276b().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return mo41276b().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo41276b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return mo41276b().remove(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo41276b().entrySet().size();
        }
    }

    /* renamed from: com.google.common.collect.Multisets$d */
    public static abstract class AbstractC11518d extends Sets.AbstractC11534b {
        /* renamed from: b */
        public abstract InterfaceC11604j0 mo40836b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo40836b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof InterfaceC11604j0.a) {
                InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) obj;
                if (aVar.getCount() > 0 && mo40836b().count(aVar.getElement()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof InterfaceC11604j0.a) {
                InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return mo40836b().setCount(element, count, 0);
                }
            }
            return false;
        }
    }

    /* renamed from: com.google.common.collect.Multisets$e */
    public static final class C11519e implements Iterator {

        /* renamed from: a */
        public final InterfaceC11604j0 f35409a;

        /* renamed from: b */
        public final Iterator f35410b;

        /* renamed from: c */
        public InterfaceC11604j0.a f35411c;

        /* renamed from: d */
        public int f35412d;

        /* renamed from: e */
        public int f35413e;

        /* renamed from: f */
        public boolean f35414f;

        public C11519e(InterfaceC11604j0 interfaceC11604j0, Iterator it) {
            this.f35409a = interfaceC11604j0;
            this.f35410b = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35412d > 0 || this.f35410b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.f35412d == 0) {
                InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) this.f35410b.next();
                this.f35411c = aVar;
                int count = aVar.getCount();
                this.f35412d = count;
                this.f35413e = count;
            }
            this.f35412d--;
            this.f35414f = true;
            InterfaceC11604j0.a aVar2 = this.f35411c;
            Objects.requireNonNull(aVar2);
            return aVar2.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC11609m.m41463e(this.f35414f);
            if (this.f35413e == 1) {
                this.f35410b.remove();
            } else {
                InterfaceC11604j0 interfaceC11604j0 = this.f35409a;
                InterfaceC11604j0.a aVar = this.f35411c;
                Objects.requireNonNull(aVar);
                interfaceC11604j0.remove(aVar.getElement());
            }
            this.f35413e--;
            this.f35414f = false;
        }
    }

    /* renamed from: a */
    public static boolean m41259a(InterfaceC11604j0 interfaceC11604j0, AbstractMapBasedMultiset abstractMapBasedMultiset) {
        if (abstractMapBasedMultiset.isEmpty()) {
            return false;
        }
        abstractMapBasedMultiset.addTo(interfaceC11604j0);
        return true;
    }

    /* renamed from: b */
    public static boolean m41260b(InterfaceC11604j0 interfaceC11604j0, InterfaceC11604j0 interfaceC11604j02) {
        if (interfaceC11604j02 instanceof AbstractMapBasedMultiset) {
            return m41259a(interfaceC11604j0, (AbstractMapBasedMultiset) interfaceC11604j02);
        }
        if (interfaceC11604j02.isEmpty()) {
            return false;
        }
        for (InterfaceC11604j0.a aVar : interfaceC11604j02.entrySet()) {
            interfaceC11604j0.add(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m41261c(InterfaceC11604j0 interfaceC11604j0, Collection collection) {
        AbstractC11267o.m40615p(interfaceC11604j0);
        AbstractC11267o.m40615p(collection);
        if (collection instanceof InterfaceC11604j0) {
            return m41260b(interfaceC11604j0, m41262d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return Iterators.m41062a(interfaceC11604j0, collection.iterator());
    }

    /* renamed from: d */
    public static InterfaceC11604j0 m41262d(Iterable iterable) {
        return (InterfaceC11604j0) iterable;
    }

    /* renamed from: e */
    public static Iterator m41263e(Iterator it) {
        return new C11515a(it);
    }

    /* renamed from: f */
    public static boolean m41264f(InterfaceC11604j0 interfaceC11604j0, Object obj) {
        if (obj == interfaceC11604j0) {
            return true;
        }
        if (obj instanceof InterfaceC11604j0) {
            InterfaceC11604j0 interfaceC11604j02 = (InterfaceC11604j0) obj;
            if (interfaceC11604j0.size() == interfaceC11604j02.size() && interfaceC11604j0.entrySet().size() == interfaceC11604j02.entrySet().size()) {
                for (InterfaceC11604j0.a aVar : interfaceC11604j02.entrySet()) {
                    if (interfaceC11604j0.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static InterfaceC11604j0.a m41265g(Object obj, int i11) {
        return new ImmutableEntry(obj, i11);
    }

    /* renamed from: h */
    public static int m41266h(Iterable iterable) {
        if (iterable instanceof InterfaceC11604j0) {
            return ((InterfaceC11604j0) iterable).elementSet().size();
        }
        return 11;
    }

    /* renamed from: i */
    public static Iterator m41267i(InterfaceC11604j0 interfaceC11604j0) {
        return new C11519e(interfaceC11604j0, interfaceC11604j0.entrySet().iterator());
    }

    /* renamed from: j */
    public static int m41268j(InterfaceC11604j0 interfaceC11604j0) {
        long count = 0;
        while (interfaceC11604j0.entrySet().iterator().hasNext()) {
            count += ((InterfaceC11604j0.a) r4.next()).getCount();
        }
        return Ints.m41727k(count);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public static boolean m41269k(InterfaceC11604j0 interfaceC11604j0, Collection collection) {
        if (collection instanceof InterfaceC11604j0) {
            collection = ((InterfaceC11604j0) collection).elementSet();
        }
        return interfaceC11604j0.elementSet().removeAll(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static boolean m41270l(InterfaceC11604j0 interfaceC11604j0, Collection collection) {
        AbstractC11267o.m40615p(collection);
        if (collection instanceof InterfaceC11604j0) {
            collection = ((InterfaceC11604j0) collection).elementSet();
        }
        return interfaceC11604j0.elementSet().retainAll(collection);
    }

    /* renamed from: m */
    public static int m41271m(InterfaceC11604j0 interfaceC11604j0, Object obj, int i11) {
        AbstractC11609m.m41460b(i11, "count");
        int iCount = interfaceC11604j0.count(obj);
        int i12 = i11 - iCount;
        if (i12 > 0) {
            interfaceC11604j0.add(obj, i12);
            return iCount;
        }
        if (i12 < 0) {
            interfaceC11604j0.remove(obj, -i12);
        }
        return iCount;
    }

    /* renamed from: n */
    public static boolean m41272n(InterfaceC11604j0 interfaceC11604j0, Object obj, int i11, int i12) {
        AbstractC11609m.m41460b(i11, "oldCount");
        AbstractC11609m.m41460b(i12, "newCount");
        if (interfaceC11604j0.count(obj) != i11) {
            return false;
        }
        interfaceC11604j0.setCount(obj, i12);
        return true;
    }

    /* renamed from: o */
    public static InterfaceC11604j0 m41273o(InterfaceC11604j0 interfaceC11604j0) {
        return ((interfaceC11604j0 instanceof UnmodifiableMultiset) || (interfaceC11604j0 instanceof ImmutableMultiset)) ? interfaceC11604j0 : new UnmodifiableMultiset((InterfaceC11604j0) AbstractC11267o.m40615p(interfaceC11604j0));
    }

    /* renamed from: p */
    public static InterfaceC11632x0 m41274p(InterfaceC11632x0 interfaceC11632x0) {
        return new UnmodifiableSortedMultiset((InterfaceC11632x0) AbstractC11267o.m40615p(interfaceC11632x0));
    }
}
