package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableCollection;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    private static final int CUTOFF = 751619276;
    private static final double DESIRED_LOAD_FACTOR = 0.7d;
    static final int MAX_TABLE_SIZE = 1073741824;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableList<E> asList;

    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        public SerializedForm(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            return ImmutableSet.copyOf(this.elements);
        }
    }

    /* renamed from: com.google.common.collect.ImmutableSet$a */
    public static class C11429a extends ImmutableCollection.AbstractC11404a {

        /* renamed from: d */
        public Object[] f35262d;

        /* renamed from: e */
        public int f35263e;

        public C11429a() {
            super(4);
        }

        @Override // com.google.common.collect.ImmutableCollection.AbstractC11405b
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public C11429a mo40883a(Object obj) {
            AbstractC11267o.m40615p(obj);
            if (this.f35262d != null && ImmutableSet.chooseTableSize(this.f35224b) <= this.f35262d.length) {
                m40975l(obj);
                return this;
            }
            this.f35262d = null;
            super.m40879f(obj);
            return this;
        }

        /* renamed from: j */
        public C11429a m40973j(Object... objArr) {
            if (this.f35262d == null) {
                super.mo40878b(objArr);
                return this;
            }
            for (Object obj : objArr) {
                mo40883a(obj);
            }
            return this;
        }

        /* renamed from: k */
        public C11429a mo40974k(Iterator it) {
            AbstractC11267o.m40615p(it);
            while (it.hasNext()) {
                mo40883a(it.next());
            }
            return this;
        }

        /* renamed from: l */
        public final void m40975l(Object obj) {
            Objects.requireNonNull(this.f35262d);
            int length = this.f35262d.length - 1;
            int iHashCode = obj.hashCode();
            int iM41428c = AbstractC11595f0.m41428c(iHashCode);
            while (true) {
                int i11 = iM41428c & length;
                Object[] objArr = this.f35262d;
                Object obj2 = objArr[i11];
                if (obj2 == null) {
                    objArr[i11] = obj;
                    this.f35263e += iHashCode;
                    super.m40879f(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iM41428c = i11 + 1;
                }
            }
        }

        /* renamed from: m */
        public ImmutableSet mo40976m() {
            ImmutableSet immutableSetConstruct;
            int i11 = this.f35224b;
            if (i11 == 0) {
                return ImmutableSet.m40965of();
            }
            if (i11 == 1) {
                Object obj = this.f35223a[0];
                Objects.requireNonNull(obj);
                return ImmutableSet.m40966of(obj);
            }
            if (this.f35262d == null || ImmutableSet.chooseTableSize(i11) != this.f35262d.length) {
                immutableSetConstruct = ImmutableSet.construct(this.f35224b, this.f35223a);
                this.f35224b = immutableSetConstruct.size();
            } else {
                Object[] objArrCopyOf = ImmutableSet.shouldTrim(this.f35224b, this.f35223a.length) ? Arrays.copyOf(this.f35223a, this.f35224b) : this.f35223a;
                immutableSetConstruct = new RegularImmutableSet(objArrCopyOf, this.f35263e, this.f35262d, r5.length - 1, this.f35224b);
            }
            this.f35225c = true;
            this.f35262d = null;
            return immutableSetConstruct;
        }

        public C11429a(int i11) {
            super(i11);
            this.f35262d = new Object[ImmutableSet.chooseTableSize(i11)];
        }
    }

    public static <E> C11429a builder() {
        return new C11429a();
    }

    @Beta
    public static <E> C11429a builderWithExpectedSize(int i11) {
        AbstractC11609m.m41460b(i11, "expectedSize");
        return new C11429a(i11);
    }

    @VisibleForTesting
    public static int chooseTableSize(int i11) {
        int iMax = Math.max(i11, 2);
        if (iMax >= CUTOFF) {
            AbstractC11267o.m40604e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (iHighestOneBit * DESIRED_LOAD_FACTOR < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ImmutableSet<E> construct(int i11, Object... objArr) {
        if (i11 == 0) {
            return m40965of();
        }
        if (i11 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return m40966of(obj);
        }
        int iChooseTableSize = chooseTableSize(i11);
        Object[] objArr2 = new Object[iChooseTableSize];
        int i12 = iChooseTableSize - 1;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            Object objM41451a = AbstractC11608l0.m41451a(objArr[i15], i15);
            int iHashCode = objM41451a.hashCode();
            int iM41428c = AbstractC11595f0.m41428c(iHashCode);
            while (true) {
                int i16 = iM41428c & i12;
                Object obj2 = objArr2[i16];
                if (obj2 == null) {
                    objArr[i14] = objM41451a;
                    objArr2[i16] = objM41451a;
                    i13 += iHashCode;
                    i14++;
                    break;
                }
                if (obj2.equals(objM41451a)) {
                    break;
                }
                iM41428c++;
            }
        }
        Arrays.fill(objArr, i14, i11, (Object) null);
        if (i14 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new SingletonImmutableSet(obj3);
        }
        if (chooseTableSize(i14) < iChooseTableSize / 2) {
            return construct(i14, objArr);
        }
        if (shouldTrim(i14, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i14);
        }
        return new RegularImmutableSet(objArr, i13, objArr2, i12, i14);
    }

    public static <E> ImmutableSet<E> copyOf(Collection<? extends E> collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet<E> immutableSet = (ImmutableSet) collection;
            if (!immutableSet.isPartialView()) {
                return immutableSet;
            }
        }
        Object[] array = collection.toArray();
        return construct(array.length, array);
    }

    /* renamed from: of */
    public static <E> ImmutableSet<E> m40965of() {
        return RegularImmutableSet.EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldTrim(int i11, int i12) {
        return i11 < (i12 >> 1) + (i12 >> 2);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListCreateAsList = createAsList();
        this.asList = immutableListCreateAsList;
        return immutableListCreateAsList;
    }

    public ImmutableList<E> createAsList() {
        return ImmutableList.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && isHashCodeFast() && ((ImmutableSet) obj).isHashCodeFast() && hashCode() != obj.hashCode()) {
            return false;
        }
        return Sets.m41285a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.m41286b(this);
    }

    public boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract AbstractC11593e1 iterator();

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(toArray());
    }

    /* renamed from: of */
    public static <E> ImmutableSet<E> m40966of(E e11) {
        return new SingletonImmutableSet(e11);
    }

    /* renamed from: of */
    public static <E> ImmutableSet<E> m40967of(E e11, E e12) {
        return construct(2, e11, e12);
    }

    /* renamed from: of */
    public static <E> ImmutableSet<E> m40968of(E e11, E e12, E e13) {
        return construct(3, e11, e12, e13);
    }

    /* renamed from: of */
    public static <E> ImmutableSet<E> m40969of(E e11, E e12, E e13, E e14) {
        return construct(4, e11, e12, e13, e14);
    }

    public static <E> ImmutableSet<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    /* renamed from: of */
    public static <E> ImmutableSet<E> m40970of(E e11, E e12, E e13, E e14, E e15) {
        return construct(5, e11, e12, e13, e14, e15);
    }

    @SafeVarargs
    /* renamed from: of */
    public static <E> ImmutableSet<E> m40971of(E e11, E e12, E e13, E e14, E e15, E e16, E... eArr) {
        AbstractC11267o.m40604e(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e11;
        objArr[1] = e12;
        objArr[2] = e13;
        objArr[3] = e14;
        objArr[4] = e15;
        objArr[5] = e16;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return construct(length, objArr);
    }

    public static <E> ImmutableSet<E> copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return m40965of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return m40966of((Object) next);
        }
        return new C11429a().mo40883a(next).mo40974k(it).mo40976m();
    }

    public static <E> ImmutableSet<E> copyOf(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return m40965of();
        }
        if (length != 1) {
            return construct(eArr.length, (Object[]) eArr.clone());
        }
        return m40966of((Object) eArr[0]);
    }
}
