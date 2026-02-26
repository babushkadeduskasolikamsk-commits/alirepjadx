package com.google.android.gms.internal.fido;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.fido.l */
/* loaded from: classes5.dex */
public abstract class AbstractC9145l extends AbstractC9150q {

    /* renamed from: a */
    public final int f28836a;

    /* renamed from: b */
    public int f28837b;

    public AbstractC9145l(int i11, int i12) {
        AbstractC9143j.m34646b(i12, i11, "index");
        this.f28836a = i11;
        this.f28837b = i12;
    }

    /* renamed from: a */
    public abstract Object mo34652a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f28837b < this.f28836a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f28837b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f28837b;
        this.f28837b = i11 + 1;
        return mo34652a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f28837b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f28837b - 1;
        this.f28837b = i11;
        return mo34652a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f28837b - 1;
    }
}
