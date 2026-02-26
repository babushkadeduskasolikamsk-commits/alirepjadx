package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import java.util.NoSuchElementException;

/* renamed from: com.google.common.collect.a */
/* loaded from: classes5.dex */
public abstract class AbstractC11579a extends AbstractC11596f1 {

    /* renamed from: a */
    public final int f35527a;

    /* renamed from: b */
    public int f35528b;

    public AbstractC11579a(int i11) {
        this(i11, 0);
    }

    /* renamed from: a */
    public abstract Object mo40811a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f35528b < this.f35527a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f35528b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f35528b;
        this.f35528b = i11 + 1;
        return mo40811a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f35528b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f35528b - 1;
        this.f35528b = i11;
        return mo40811a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f35528b - 1;
    }

    public AbstractC11579a(int i11, int i12) {
        AbstractC11267o.m40617r(i12, i11);
        this.f35527a = i11;
        this.f35528b = i12;
    }
}
