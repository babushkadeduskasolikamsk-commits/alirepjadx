package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.t */
/* loaded from: classes5.dex */
public final class C9532t implements Iterator {

    /* renamed from: a */
    public int f29321a;

    /* renamed from: b */
    public final /* synthetic */ C9565v f29322b;

    public C9532t(C9565v c9565v) {
        Objects.requireNonNull(c9565v);
        this.f29322b = c9565v;
        this.f29321a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29321a < this.f29322b.m35719b().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String strM35719b = this.f29322b.m35719b();
        int i11 = this.f29321a;
        if (i11 >= strM35719b.length()) {
            throw new NoSuchElementException();
        }
        this.f29321a = i11 + 1;
        return new C9565v(String.valueOf(i11));
    }
}
