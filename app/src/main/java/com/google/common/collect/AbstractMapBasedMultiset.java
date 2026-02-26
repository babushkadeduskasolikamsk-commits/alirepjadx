package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
abstract class AbstractMapBasedMultiset<E> extends AbstractC11588d implements Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    transient C11610m0 backingMap;
    transient long size;

    /* renamed from: com.google.common.collect.AbstractMapBasedMultiset$a */
    public class C11361a extends AbstractC11363c {
        public C11361a() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.AbstractC11363c
        /* renamed from: b */
        public Object mo40807b(int i11) {
            return AbstractMapBasedMultiset.this.backingMap.m41479i(i11);
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultiset$b */
    public class C11362b extends AbstractC11363c {
        public C11362b() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.AbstractC11363c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC11604j0.a mo40807b(int i11) {
            return AbstractMapBasedMultiset.this.backingMap.m41478g(i11);
        }
    }

    /* renamed from: com.google.common.collect.AbstractMapBasedMultiset$c */
    public abstract class AbstractC11363c implements Iterator {

        /* renamed from: a */
        public int f35151a;

        /* renamed from: b */
        public int f35152b = -1;

        /* renamed from: c */
        public int f35153c;

        public AbstractC11363c() {
            this.f35151a = AbstractMapBasedMultiset.this.backingMap.mo41476e();
            this.f35153c = AbstractMapBasedMultiset.this.backingMap.f35555d;
        }

        /* renamed from: a */
        public final void m40809a() {
            if (AbstractMapBasedMultiset.this.backingMap.f35555d != this.f35153c) {
                throw new ConcurrentModificationException();
            }
        }

        /* renamed from: b */
        public abstract Object mo40807b(int i11);

        @Override // java.util.Iterator
        public boolean hasNext() {
            m40809a();
            return this.f35151a >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objMo40807b = mo40807b(this.f35151a);
            int i11 = this.f35151a;
            this.f35152b = i11;
            this.f35151a = AbstractMapBasedMultiset.this.backingMap.mo41486s(i11);
            return objMo40807b;
        }

        @Override // java.util.Iterator
        public void remove() {
            m40809a();
            AbstractC11609m.m41463e(this.f35152b != -1);
            AbstractMapBasedMultiset.this.size -= r0.backingMap.m41491x(this.f35152b);
            this.f35151a = AbstractMapBasedMultiset.this.backingMap.mo41487t(this.f35151a, this.f35152b);
            this.f35152b = -1;
            this.f35153c = AbstractMapBasedMultiset.this.backingMap.f35555d;
        }
    }

    public AbstractMapBasedMultiset(int i11) {
        this.backingMap = newBackingMap(i11);
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iM41546h = AbstractC11624t0.m41546h(objectInputStream);
        this.backingMap = newBackingMap(3);
        AbstractC11624t0.m41545g(this, objectInputStream, iM41546h);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        AbstractC11624t0.m41549k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public final int add(@ParametricNullness E e11, int i11) {
        if (i11 == 0) {
            return count(e11);
        }
        AbstractC11267o.m40605f(i11 > 0, "occurrences cannot be negative: %s", i11);
        int iM41482m = this.backingMap.m41482m(e11);
        if (iM41482m == -1) {
            this.backingMap.m41488u(e11, i11);
            this.size += i11;
            return 0;
        }
        int iM41480k = this.backingMap.m41480k(iM41482m);
        long j11 = i11;
        long j12 = iM41480k + j11;
        AbstractC11267o.m40607h(j12 <= 2147483647L, "too many occurrences: %s", j12);
        this.backingMap.m41472B(iM41482m, (int) j12);
        this.size += j11;
        return iM41480k;
    }

    public void addTo(InterfaceC11604j0 interfaceC11604j0) {
        AbstractC11267o.m40615p(interfaceC11604j0);
        int iMo41476e = this.backingMap.mo41476e();
        while (iMo41476e >= 0) {
            interfaceC11604j0.add(this.backingMap.m41479i(iMo41476e), this.backingMap.m41480k(iMo41476e));
            iMo41476e = this.backingMap.mo41486s(iMo41476e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.mo41474a();
        this.size = 0L;
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    public final int count(@CheckForNull Object obj) {
        return this.backingMap.m41477f(obj);
    }

    @Override // com.google.common.collect.AbstractC11588d
    public final int distinctElements() {
        return this.backingMap.m41473C();
    }

    @Override // com.google.common.collect.AbstractC11588d
    public final Iterator<E> elementIterator() {
        return new C11361a();
    }

    @Override // com.google.common.collect.AbstractC11588d
    public final Iterator<InterfaceC11604j0.a> entryIterator() {
        return new C11362b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.InterfaceC11604j0
    public final Iterator<E> iterator() {
        return Multisets.m41267i(this);
    }

    public abstract C11610m0 newBackingMap(int i11);

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public final int remove(@CheckForNull Object obj, int i11) {
        if (i11 == 0) {
            return count(obj);
        }
        AbstractC11267o.m40605f(i11 > 0, "occurrences cannot be negative: %s", i11);
        int iM41482m = this.backingMap.m41482m(obj);
        if (iM41482m == -1) {
            return 0;
        }
        int iM41480k = this.backingMap.m41480k(iM41482m);
        if (iM41480k > i11) {
            this.backingMap.m41472B(iM41482m, iM41480k - i11);
        } else {
            this.backingMap.m41491x(iM41482m);
            i11 = iM41480k;
        }
        this.size -= i11;
        return iM41480k;
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public final int setCount(@ParametricNullness E e11, int i11) {
        AbstractC11609m.m41460b(i11, "count");
        C11610m0 c11610m0 = this.backingMap;
        int iM41489v = i11 == 0 ? c11610m0.m41489v(e11) : c11610m0.m41488u(e11, i11);
        this.size += i11 - iM41489v;
        return iM41489v;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public final int size() {
        return Ints.m41727k(this.size);
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    public final boolean setCount(@ParametricNullness E e11, int i11, int i12) {
        AbstractC11609m.m41460b(i11, "oldCount");
        AbstractC11609m.m41460b(i12, "newCount");
        int iM41482m = this.backingMap.m41482m(e11);
        if (iM41482m == -1) {
            if (i11 != 0) {
                return false;
            }
            if (i12 > 0) {
                this.backingMap.m41488u(e11, i12);
                this.size += i12;
            }
            return true;
        }
        if (this.backingMap.m41480k(iM41482m) != i11) {
            return false;
        }
        if (i12 == 0) {
            this.backingMap.m41491x(iM41482m);
            this.size -= i11;
        } else {
            this.backingMap.m41472B(iM41482m, i12);
            this.size += i12 - i11;
        }
        return true;
    }
}
