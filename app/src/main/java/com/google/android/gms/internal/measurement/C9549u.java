package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.u */
/* loaded from: classes5.dex */
public final class C9549u implements Iterator {

    /* renamed from: a */
    public int f29335a;

    /* renamed from: b */
    public final /* synthetic */ C9565v f29336b;

    public C9549u(C9565v c9565v) {
        Objects.requireNonNull(c9565v);
        this.f29336b = c9565v;
        this.f29335a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29335a < this.f29336b.m35719b().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        C9565v c9565v = this.f29336b;
        String strM35719b = c9565v.m35719b();
        int i11 = this.f29335a;
        if (i11 >= strM35719b.length()) {
            throw new NoSuchElementException();
        }
        this.f29335a = i11 + 1;
        return new C9565v(String.valueOf(c9565v.m35719b().charAt(i11)));
    }
}
