package com.google.android.gms.internal.mlkit_common;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.mlkit_common.f */
/* loaded from: classes.dex */
public abstract class AbstractC9720f extends AbstractC9922t {

    /* renamed from: a */
    public final int f29688a;

    /* renamed from: b */
    public int f29689b;

    public AbstractC9720f(int i11, int i12) {
        AbstractC9690d.m36303b(i12, i11, "index");
        this.f29688a = i11;
        this.f29689b = i12;
    }

    /* renamed from: a */
    public abstract Object mo36336a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f29689b < this.f29688a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f29689b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f29689b;
        this.f29689b = i11 + 1;
        return mo36336a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f29689b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f29689b - 1;
        this.f29689b = i11;
        return mo36336a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f29689b - 1;
    }
}
