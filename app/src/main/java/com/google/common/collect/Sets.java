package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Sets {

    /* renamed from: com.google.common.collect.Sets$a */
    public class C11533a extends AbstractC11535c {

        /* renamed from: a */
        public final /* synthetic */ Set f35429a;

        /* renamed from: b */
        public final /* synthetic */ Set f35430b;

        /* renamed from: com.google.common.collect.Sets$a$a */
        public class a extends AbstractIterator {

            /* renamed from: c */
            public final Iterator f35431c;

            /* renamed from: d */
            public final Iterator f35432d;

            public a() {
                this.f35431c = C11533a.this.f35429a.iterator();
                this.f35432d = C11533a.this.f35430b.iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: a */
            public Object mo40768a() {
                if (this.f35431c.hasNext()) {
                    return this.f35431c.next();
                }
                while (this.f35432d.hasNext()) {
                    Object next = this.f35432d.next();
                    if (!C11533a.this.f35429a.contains(next)) {
                        return next;
                    }
                }
                return m40769b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11533a(Set set, Set set2) {
            super(null);
            this.f35429a = set;
            this.f35430b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC11593e1 iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f35429a.contains(obj) || this.f35430b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f35429a.isEmpty() && this.f35430b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f35429a.size();
            Iterator it = this.f35430b.iterator();
            while (it.hasNext()) {
                if (!this.f35429a.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    /* renamed from: com.google.common.collect.Sets$b */
    public static abstract class AbstractC11534b extends AbstractSet {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return Sets.m41290f(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return super.retainAll((Collection) AbstractC11267o.m40615p(collection));
        }
    }

    /* renamed from: com.google.common.collect.Sets$c */
    public static abstract class AbstractC11535c extends AbstractSet {
        public /* synthetic */ AbstractC11535c(C11533a c11533a) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public abstract AbstractC11593e1 iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        public AbstractC11535c() {
        }
    }

    /* renamed from: a */
    public static boolean m41285a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    public static int m41286b(Set set) {
        Iterator it = set.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i11 = ~(~(i11 + (next != null ? next.hashCode() : 0)));
        }
        return i11;
    }

    /* renamed from: c */
    public static HashSet m41287c() {
        return new HashSet();
    }

    /* renamed from: d */
    public static HashSet m41288d(int i11) {
        return new HashSet(Maps.m41208e(i11));
    }

    /* renamed from: e */
    public static LinkedHashSet m41289e() {
        return new LinkedHashSet();
    }

    /* renamed from: f */
    public static boolean m41290f(Set set, Collection collection) {
        AbstractC11267o.m40615p(collection);
        if (collection instanceof InterfaceC11604j0) {
            collection = ((InterfaceC11604j0) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m41291g(set, collection.iterator()) : Iterators.m41079r(set.iterator(), collection);
    }

    /* renamed from: g */
    public static boolean m41291g(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* renamed from: h */
    public static AbstractC11535c m41292h(Set set, Set set2) {
        AbstractC11267o.m40616q(set, "set1");
        AbstractC11267o.m40616q(set2, "set2");
        return new C11533a(set, set2);
    }

    /* renamed from: i */
    public static NavigableSet m41293i(NavigableSet navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof UnmodifiableNavigableSet)) ? navigableSet : new UnmodifiableNavigableSet(navigableSet);
    }

    public static final class UnmodifiableNavigableSet<E> extends AbstractC11589d0 implements NavigableSet<E>, Serializable {
        private static final long serialVersionUID = 0;
        private final NavigableSet<E> delegate;

        @CheckForNull
        private transient UnmodifiableNavigableSet<E> descendingSet;
        private final SortedSet<E> unmodifiableDelegate;

        public UnmodifiableNavigableSet(NavigableSet<E> navigableSet) {
            this.delegate = (NavigableSet) AbstractC11267o.m40615p(navigableSet);
            this.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSet);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E ceiling(@ParametricNullness E e11) {
            return this.delegate.ceiling(e11);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return Iterators.m41085x(this.delegate.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            UnmodifiableNavigableSet<E> unmodifiableNavigableSet = this.descendingSet;
            if (unmodifiableNavigableSet != null) {
                return unmodifiableNavigableSet;
            }
            UnmodifiableNavigableSet<E> unmodifiableNavigableSet2 = new UnmodifiableNavigableSet<>(this.delegate.descendingSet());
            this.descendingSet = unmodifiableNavigableSet2;
            unmodifiableNavigableSet2.descendingSet = this;
            return unmodifiableNavigableSet2;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E floor(@ParametricNullness E e11) {
            return this.delegate.floor(e11);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(@ParametricNullness E e11, boolean z11) {
            return Sets.m41293i(this.delegate.headSet(e11, z11));
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E higher(@ParametricNullness E e11) {
            return this.delegate.higher(e11);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E lower(@ParametricNullness E e11) {
            return this.delegate.lower(e11);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(@ParametricNullness E e11, boolean z11, @ParametricNullness E e12, boolean z12) {
            return Sets.m41293i(this.delegate.subSet(e11, z11, e12, z12));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(@ParametricNullness E e11, boolean z11) {
            return Sets.m41293i(this.delegate.tailSet(e11, z11));
        }

        @Override // com.google.common.collect.AbstractC11583b0, com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public SortedSet<E> delegate() {
            return this.unmodifiableDelegate;
        }
    }
}
