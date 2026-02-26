package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.e */
/* loaded from: classes5.dex */
public final class C9278e implements Iterator {

    /* renamed from: a */
    public int f29001a;

    /* renamed from: b */
    public final /* synthetic */ C9295f f29002b;

    public C9278e(C9295f c9295f) {
        Objects.requireNonNull(c9295f);
        this.f29002b = c9295f;
        this.f29001a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29001a < this.f29002b.m34924r();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        C9295f c9295f = this.f29002b;
        if (this.f29001a < c9295f.m34924r()) {
            int i11 = this.f29001a;
            this.f29001a = i11 + 1;
            return c9295f.m34926t(i11);
        }
        int i12 = this.f29001a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 21);
        sb2.append("Out of bounds index: ");
        sb2.append(i12);
        throw new NoSuchElementException(sb2.toString());
    }
}
