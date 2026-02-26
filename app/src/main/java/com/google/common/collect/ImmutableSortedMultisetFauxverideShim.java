package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ImmutableSortedMultiset;
import com.google.errorprone.annotations.CompatibleWith;
import com.google.errorprone.annotations.DoNotCall;
import javax.annotation.CheckForNull;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
abstract class ImmutableSortedMultisetFauxverideShim<E> extends ImmutableMultiset<E> {
    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedMultiset.C11435a builder() {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedMultiset<E> copyOf(E[] eArr) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedMultiset<E> m41033of(E e11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.InterfaceC11604j0
    public abstract /* synthetic */ int count(@CheckForNull @CompatibleWith Object obj);

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedMultiset<E> m41034of(E e11, E e12) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedMultiset<E> m41035of(E e11, E e12, E e13) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedMultiset<E> m41036of(E e11, E e12, E e13, E e14) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedMultiset<E> m41037of(E e11, E e12, E e13, E e14, E e15) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedMultiset<E> m41038of(E e11, E e12, E e13, E e14, E e15, E e16, E... eArr) {
        throw new UnsupportedOperationException();
    }
}
