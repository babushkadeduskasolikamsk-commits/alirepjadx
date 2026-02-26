package com.google.android.gms.internal.common;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.common.b */
/* loaded from: classes5.dex */
public abstract class AbstractC9115b extends AbstractC9122i {

    /* renamed from: a */
    public final int f28792a;

    /* renamed from: b */
    public int f28793b;

    public AbstractC9115b(int i11, int i12) {
        AbstractC9130q.m34636c(i12, i11, "index");
        this.f28792a = i11;
        this.f28793b = i12;
    }

    /* renamed from: a */
    public abstract Object mo34619a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f28793b < this.f28792a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f28793b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f28793b;
        this.f28793b = i11 + 1;
        return mo34619a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f28793b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f28793b - 1;
        this.f28793b = i11;
        return mo34619a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f28793b - 1;
    }
}
