package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.collect.Multisets;
import java.util.Comparator;
import java.util.NavigableSet;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class UnmodifiableSortedMultiset<E> extends Multisets.UnmodifiableMultiset<E> implements InterfaceC11632x0 {
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient UnmodifiableSortedMultiset<E> descendingMultiset;

    public UnmodifiableSortedMultiset(InterfaceC11632x0 interfaceC11632x0) {
        super(interfaceC11632x0);
    }

    @Override // com.google.common.collect.InterfaceC11632x0, com.google.common.collect.InterfaceC11628v0
    public Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 descendingMultiset() {
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset = this.descendingMultiset;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset<>(delegate().descendingMultiset());
        unmodifiableSortedMultiset2.descendingMultiset = this;
        this.descendingMultiset = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    public InterfaceC11604j0.a firstEntry() {
        return delegate().firstEntry();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 headMultiset(@ParametricNullness E e11, BoundType boundType) {
        return Multisets.m41274p(delegate().headMultiset(e11, boundType));
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    public InterfaceC11604j0.a lastEntry() {
        return delegate().lastEntry();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    public InterfaceC11604j0.a pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    @CheckForNull
    public InterfaceC11604j0.a pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 subMultiset(@ParametricNullness E e11, BoundType boundType, @ParametricNullness E e12, BoundType boundType2) {
        return Multisets.m41274p(delegate().subMultiset(e11, boundType, e12, boundType2));
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 tailMultiset(@ParametricNullness E e11, BoundType boundType) {
        return Multisets.m41274p(delegate().tailMultiset(e11, boundType));
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset
    public NavigableSet<E> createElementSet() {
        return Sets.m41293i(delegate().elementSet());
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.InterfaceC11604j0
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
    public InterfaceC11632x0 delegate() {
        return (InterfaceC11632x0) super.delegate();
    }
}
