package com.google.android.gms.internal.location;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.location.j0 */
/* loaded from: classes5.dex */
public abstract class AbstractC9179j0 extends AbstractC9185m0 {

    /* renamed from: a */
    public final int f28872a;

    /* renamed from: b */
    public int f28873b;

    public AbstractC9179j0(int i11, int i12) {
        AbstractC9175h0.m34672b(i12, i11, "index");
        this.f28872a = i11;
        this.f28873b = i12;
    }

    /* renamed from: a */
    public abstract Object mo34676a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f28873b < this.f28872a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f28873b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f28873b;
        this.f28873b = i11 + 1;
        return mo34676a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f28873b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f28873b - 1;
        this.f28873b = i11;
        return mo34676a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f28873b - 1;
    }
}
