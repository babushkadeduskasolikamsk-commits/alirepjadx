package com.google.common.collect;

import com.google.common.collect.InterfaceC11604j0;
import com.google.common.collect.Multisets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.d */
/* loaded from: classes5.dex */
public abstract class AbstractC11588d extends AbstractCollection implements InterfaceC11604j0 {

    @CheckForNull
    @LazyInit
    private transient Set<Object> elementSet;

    @CheckForNull
    @LazyInit
    private transient Set<InterfaceC11604j0.a> entrySet;

    /* renamed from: com.google.common.collect.d$a */
    public class a extends Multisets.AbstractC11517c {
        public a() {
        }

        @Override // com.google.common.collect.Multisets.AbstractC11517c
        /* renamed from: b */
        public InterfaceC11604j0 mo41276b() {
            return AbstractC11588d.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractC11588d.this.elementIterator();
        }
    }

    /* renamed from: com.google.common.collect.d$b */
    public class b extends Multisets.AbstractC11518d {
        public b() {
        }

        @Override // com.google.common.collect.Multisets.AbstractC11518d
        /* renamed from: b */
        public InterfaceC11604j0 mo40836b() {
            return AbstractC11588d.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractC11588d.this.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC11588d.this.distinctElements();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean add(@ParametricNullness Object obj) {
        add(obj, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean addAll(Collection<Object> collection) {
        return Multisets.m41261c(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public boolean contains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    public Set<Object> createElementSet() {
        return new a();
    }

    public Set<InterfaceC11604j0.a> createEntrySet() {
        return new b();
    }

    public abstract int distinctElements();

    public abstract Iterator elementIterator();

    public Set<Object> elementSet() {
        Set<Object> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateElementSet = createElementSet();
        this.elementSet = setCreateElementSet;
        return setCreateElementSet;
    }

    public abstract Iterator entryIterator();

    public Set<InterfaceC11604j0.a> entrySet() {
        Set<InterfaceC11604j0.a> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<InterfaceC11604j0.a> setCreateEntrySet = createEntrySet();
        this.entrySet = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public final boolean equals(@CheckForNull Object obj) {
        return Multisets.m41264f(this, obj);
    }

    @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    public abstract int remove(Object obj, int i11);

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public final boolean remove(@CheckForNull Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean removeAll(Collection<?> collection) {
        return Multisets.m41269k(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean retainAll(Collection<?> collection) {
        return Multisets.m41270l(this, collection);
    }

    public int setCount(Object obj, int i11) {
        return Multisets.m41271m(this, obj, i11);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    public int add(Object obj, int i11) {
        throw new UnsupportedOperationException();
    }

    public boolean setCount(Object obj, int i11, int i12) {
        return Multisets.m41272n(this, obj, i11, i12);
    }
}
