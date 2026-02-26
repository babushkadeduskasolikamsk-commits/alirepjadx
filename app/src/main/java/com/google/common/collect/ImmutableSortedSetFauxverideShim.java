package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ImmutableSortedSet;
import com.google.errorprone.annotations.DoNotCall;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
abstract class ImmutableSortedSetFauxverideShim<E> extends ImmutableSet<E> {
    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet.C11436a builder() {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet.C11436a builderWithExpectedSize(int i11) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public static <E> ImmutableSortedSet<E> copyOf(E[] eArr) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedSet<E> m41050of(E e11) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedSet<E> m41051of(E e11, E e12) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedSet<E> m41052of(E e11, E e12, E e13) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedSet<E> m41053of(E e11, E e12, E e13, E e14) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedSet<E> m41054of(E e11, E e12, E e13, E e14, E e15) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    /* renamed from: of */
    public static <E> ImmutableSortedSet<E> m41055of(E e11, E e12, E e13, E e14, E e15, E e16, E... eArr) {
        throw new UnsupportedOperationException();
    }
}
