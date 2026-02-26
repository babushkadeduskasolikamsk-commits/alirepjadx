package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.InterfaceC11604j0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements InterfaceC11604j0 {

    @CheckForNull
    @LazyInit
    private transient ImmutableList<E> asList;

    @CheckForNull
    @LazyInit
    private transient ImmutableSet<InterfaceC11604j0.a> entrySet;

    public final class EntrySet extends IndexedImmutableSet<InterfaceC11604j0.a> {
        private static final long serialVersionUID = 0;

        private EntrySet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            if (obj instanceof InterfaceC11604j0.a) {
                InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) obj;
                if (aVar.getCount() > 0 && ImmutableMultiset.this.count(aVar.getElement()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        @GwtIncompatible
        public Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }

        public /* synthetic */ EntrySet(ImmutableMultiset immutableMultiset, C11420a c11420a) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.collect.IndexedImmutableSet
        public InterfaceC11604j0.a get(int i11) {
            return ImmutableMultiset.this.getEntry(i11);
        }
    }

    @GwtIncompatible
    public static class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        public EntrySetSerializedForm(ImmutableMultiset<E> immutableMultiset) {
            this.multiset = immutableMultiset;
        }

        public Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    /* renamed from: com.google.common.collect.ImmutableMultiset$a */
    public class C11420a extends AbstractC11593e1 {

        /* renamed from: a */
        public int f35248a;

        /* renamed from: b */
        public Object f35249b;

        /* renamed from: c */
        public final /* synthetic */ Iterator f35250c;

        public C11420a(ImmutableMultiset immutableMultiset, Iterator it) {
            this.f35250c = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35248a > 0 || this.f35250c.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f35248a <= 0) {
                InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) this.f35250c.next();
                this.f35249b = aVar.getElement();
                this.f35248a = aVar.getCount();
            }
            this.f35248a--;
            Object obj = this.f35249b;
            Objects.requireNonNull(obj);
            return obj;
        }
    }

    /* renamed from: com.google.common.collect.ImmutableMultiset$b */
    public static class C11421b extends ImmutableCollection.AbstractC11405b {

        /* renamed from: a */
        public C11610m0 f35251a;

        /* renamed from: b */
        public boolean f35252b;

        /* renamed from: c */
        public boolean f35253c;

        public C11421b() {
            this(4);
        }

        /* renamed from: l */
        public static C11610m0 m40947l(Iterable iterable) {
            if (iterable instanceof RegularImmutableMultiset) {
                return ((RegularImmutableMultiset) iterable).contents;
            }
            if (iterable instanceof AbstractMapBasedMultiset) {
                return ((AbstractMapBasedMultiset) iterable).backingMap;
            }
            return null;
        }

        @Override // com.google.common.collect.ImmutableCollection.AbstractC11405b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C11421b mo40883a(Object obj) {
            return mo40952j(obj, 1);
        }

        /* renamed from: g */
        public C11421b mo40949g(Object... objArr) {
            super.mo40878b(objArr);
            return this;
        }

        /* renamed from: h */
        public C11421b mo40950h(Iterable iterable) {
            Objects.requireNonNull(this.f35251a);
            if (!(iterable instanceof InterfaceC11604j0)) {
                super.m40884c(iterable);
                return this;
            }
            InterfaceC11604j0 interfaceC11604j0M41262d = Multisets.m41262d(iterable);
            C11610m0 c11610m0M40947l = m40947l(interfaceC11604j0M41262d);
            if (c11610m0M40947l != null) {
                C11610m0 c11610m0 = this.f35251a;
                c11610m0.m41475d(Math.max(c11610m0.m41473C(), c11610m0M40947l.m41473C()));
                for (int iMo41476e = c11610m0M40947l.mo41476e(); iMo41476e >= 0; iMo41476e = c11610m0M40947l.mo41486s(iMo41476e)) {
                    mo40952j(c11610m0M40947l.m41479i(iMo41476e), c11610m0M40947l.m41480k(iMo41476e));
                }
            } else {
                Set setEntrySet = interfaceC11604j0M41262d.entrySet();
                C11610m0 c11610m02 = this.f35251a;
                c11610m02.m41475d(Math.max(c11610m02.m41473C(), setEntrySet.size()));
                for (InterfaceC11604j0.a aVar : interfaceC11604j0M41262d.entrySet()) {
                    mo40952j(aVar.getElement(), aVar.getCount());
                }
            }
            return this;
        }

        /* renamed from: i */
        public C11421b mo40951i(Iterator it) {
            super.m40885d(it);
            return this;
        }

        /* renamed from: j */
        public C11421b mo40952j(Object obj, int i11) {
            Objects.requireNonNull(this.f35251a);
            if (i11 == 0) {
                return this;
            }
            if (this.f35252b) {
                this.f35251a = new C11610m0(this.f35251a);
                this.f35253c = false;
            }
            this.f35252b = false;
            AbstractC11267o.m40615p(obj);
            C11610m0 c11610m0 = this.f35251a;
            c11610m0.m41488u(obj, i11 + c11610m0.m41477f(obj));
            return this;
        }

        /* renamed from: k */
        public ImmutableMultiset mo40953k() {
            Objects.requireNonNull(this.f35251a);
            if (this.f35251a.m41473C() == 0) {
                return ImmutableMultiset.m40940of();
            }
            if (this.f35253c) {
                this.f35251a = new C11610m0(this.f35251a);
                this.f35253c = false;
            }
            this.f35252b = true;
            return new RegularImmutableMultiset(this.f35251a);
        }

        public C11421b(int i11) {
            this.f35252b = false;
            this.f35253c = false;
            this.f35251a = C11610m0.m41466c(i11);
        }

        public C11421b(boolean z11) {
            this.f35252b = false;
            this.f35253c = false;
            this.f35251a = null;
        }
    }

    public static <E> C11421b builder() {
        return new C11421b();
    }

    private static <E> ImmutableMultiset<E> copyFromElements(E... eArr) {
        return new C11421b().mo40949g(eArr).mo40953k();
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends InterfaceC11604j0.a> collection) {
        C11421b c11421b = new C11421b(collection.size());
        for (InterfaceC11604j0.a aVar : collection) {
            c11421b.mo40952j(aVar.getElement(), aVar.getCount());
        }
        return c11421b.mo40953k();
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return copyFromElements(eArr);
    }

    private ImmutableSet<InterfaceC11604j0.a> createEntrySet() {
        return isEmpty() ? ImmutableSet.m40965of() : new EntrySet(this, null);
    }

    /* renamed from: of */
    public static <E> ImmutableMultiset<E> m40940of() {
        return RegularImmutableMultiset.EMPTY;
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final int add(E e11, int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.asList = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    @GwtIncompatible
    public int copyIntoArray(Object[] objArr, int i11) {
        AbstractC11593e1 it = entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) it.next();
            Arrays.fill(objArr, i11, aVar.getCount() + i11, aVar.getElement());
            i11 += aVar.getCount();
        }
        return i11;
    }

    public abstract /* synthetic */ int count(@CheckForNull @CompatibleWith Object obj);

    @Override // com.google.common.collect.InterfaceC11604j0
    public abstract ImmutableSet<E> elementSet();

    @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public boolean equals(@CheckForNull Object obj) {
        return Multisets.m41264f(this, obj);
    }

    public abstract InterfaceC11604j0.a getEntry(int i11);

    @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public int hashCode() {
        return Sets.m41286b(entrySet());
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final int remove(@CheckForNull Object obj, int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final int setCount(E e11, int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    @GwtIncompatible
    public abstract Object writeReplace();

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        C11421b c11421b = new C11421b(Multisets.m41266h(iterable));
        c11421b.mo40950h(iterable);
        return c11421b.mo40953k();
    }

    /* renamed from: of */
    public static <E> ImmutableMultiset<E> m40941of(E e11) {
        return copyFromElements(e11);
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    public ImmutableSet<InterfaceC11604j0.a> entrySet() {
        ImmutableSet<InterfaceC11604j0.a> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<InterfaceC11604j0.a> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public AbstractC11593e1 iterator() {
        return new C11420a(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean setCount(E e11, int i11, int i12) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: of */
    public static <E> ImmutableMultiset<E> m40942of(E e11, E e12) {
        return copyFromElements(e11, e12);
    }

    /* renamed from: of */
    public static <E> ImmutableMultiset<E> m40943of(E e11, E e12, E e13) {
        return copyFromElements(e11, e12, e13);
    }

    /* renamed from: of */
    public static <E> ImmutableMultiset<E> m40944of(E e11, E e12, E e13, E e14) {
        return copyFromElements(e11, e12, e13, e14);
    }

    /* renamed from: of */
    public static <E> ImmutableMultiset<E> m40945of(E e11, E e12, E e13, E e14, E e15) {
        return copyFromElements(e11, e12, e13, e14, e15);
    }

    /* renamed from: of */
    public static <E> ImmutableMultiset<E> m40946of(E e11, E e12, E e13, E e14, E e15, E e16, E... eArr) {
        return new C11421b().mo40883a(e11).mo40883a(e12).mo40883a(e13).mo40883a(e14).mo40883a(e15).mo40883a(e16).mo40949g(eArr).mo40953k();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        return new C11421b().mo40951i(it).mo40953k();
    }
}
