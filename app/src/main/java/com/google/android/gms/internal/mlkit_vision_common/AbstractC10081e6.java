package com.google.android.gms.internal.mlkit_vision_common;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.e6 */
/* loaded from: classes.dex */
public abstract class AbstractC10081e6 extends AbstractC10061d {

    /* renamed from: a */
    public final int f30552a;

    /* renamed from: b */
    public int f30553b;

    public AbstractC10081e6(int i11, int i12) {
        AbstractC10053c4.m36490b(i12, i11, "index");
        this.f30552a = i11;
        this.f30553b = i12;
    }

    /* renamed from: a */
    public abstract Object mo36527a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f30553b < this.f30552a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f30553b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f30553b;
        this.f30553b = i11 + 1;
        return mo36527a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f30553b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f30553b - 1;
        this.f30553b = i11;
        return mo36527a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f30553b - 1;
    }
}
