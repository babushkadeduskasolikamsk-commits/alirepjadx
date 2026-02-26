package com.google.common.collect;

import java.util.ListIterator;

/* renamed from: com.google.common.collect.d1 */
/* loaded from: classes5.dex */
public abstract class AbstractC11590d1 extends AbstractC11587c1 implements ListIterator {
    public AbstractC11590d1(ListIterator listIterator) {
        super(listIterator);
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public final ListIterator m41425b() {
        return Iterators.m41064c(this.f35536a);
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m41425b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m41425b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo41086a(m41425b().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m41425b().previousIndex();
    }

    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
