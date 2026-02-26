package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public abstract class ImmutableCollection<E> extends AbstractCollection<E> implements Serializable {
    private static final Object[] EMPTY_ARRAY = new Object[0];

    /* renamed from: com.google.common.collect.ImmutableCollection$a */
    public static abstract class AbstractC11404a extends AbstractC11405b {

        /* renamed from: a */
        public Object[] f35223a;

        /* renamed from: b */
        public int f35224b;

        /* renamed from: c */
        public boolean f35225c;

        public AbstractC11404a(int i11) {
            AbstractC11609m.m41460b(i11, "initialCapacity");
            this.f35223a = new Object[i11];
            this.f35224b = 0;
        }

        @Override // com.google.common.collect.ImmutableCollection.AbstractC11405b
        /* renamed from: b */
        public AbstractC11405b mo40878b(Object... objArr) {
            m40880g(objArr, objArr.length);
            return this;
        }

        /* renamed from: f */
        public AbstractC11404a m40879f(Object obj) {
            AbstractC11267o.m40615p(obj);
            m40881h(this.f35224b + 1);
            Object[] objArr = this.f35223a;
            int i11 = this.f35224b;
            this.f35224b = i11 + 1;
            objArr[i11] = obj;
            return this;
        }

        /* renamed from: g */
        public final void m40880g(Object[] objArr, int i11) {
            AbstractC11608l0.m41453c(objArr, i11);
            m40881h(this.f35224b + i11);
            System.arraycopy(objArr, 0, this.f35223a, this.f35224b, i11);
            this.f35224b += i11;
        }

        /* renamed from: h */
        public final void m40881h(int i11) {
            Object[] objArr = this.f35223a;
            if (objArr.length < i11) {
                this.f35223a = Arrays.copyOf(objArr, AbstractC11405b.m40882e(objArr.length, i11));
                this.f35225c = false;
            } else if (this.f35225c) {
                this.f35223a = (Object[]) objArr.clone();
                this.f35225c = false;
            }
        }
    }

    /* renamed from: com.google.common.collect.ImmutableCollection$b */
    public static abstract class AbstractC11405b {
        /* renamed from: e */
        public static int m40882e(int i11, int i12) {
            if (i12 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i11 + (i11 >> 1) + 1;
            if (iHighestOneBit < i12) {
                iHighestOneBit = Integer.highestOneBit(i12 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* renamed from: a */
        public abstract AbstractC11405b mo40883a(Object obj);

        /* renamed from: b */
        public AbstractC11405b mo40878b(Object... objArr) {
            for (Object obj : objArr) {
                mo40883a(obj);
            }
            return this;
        }

        /* renamed from: c */
        public AbstractC11405b m40884c(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo40883a(it.next());
            }
            return this;
        }

        /* renamed from: d */
        public AbstractC11405b m40885d(Iterator it) {
            while (it.hasNext()) {
                mo40883a(it.next());
            }
            return this;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean add(E e11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<E> asList() {
        return isEmpty() ? ImmutableList.m40886of() : ImmutableList.asImmutableList(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(@CheckForNull Object obj);

    @CanIgnoreReturnValue
    public int copyIntoArray(Object[] objArr, int i11) {
        AbstractC11593e1 it = iterator();
        while (it.hasNext()) {
            objArr[i11] = it.next();
            i11++;
        }
        return i11;
    }

    @CheckForNull
    public Object[] internalArray() {
        return null;
    }

    public int internalArrayEnd() {
        throw new UnsupportedOperationException();
    }

    public int internalArrayStart() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean isPartialView();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract AbstractC11593e1 iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(EMPTY_ARRAY);
    }

    public Object writeReplace() {
        return new ImmutableList.SerializedForm(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final <T> T[] toArray(T[] tArr) {
        AbstractC11267o.m40615p(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrInternalArray = internalArray();
            if (objArrInternalArray != null) {
                return (T[]) AbstractC11616p0.m41522a(objArrInternalArray, internalArrayStart(), internalArrayEnd(), tArr);
            }
            tArr = (T[]) AbstractC11608l0.m41455e(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        copyIntoArray(tArr, 0);
        return tArr;
    }
}
