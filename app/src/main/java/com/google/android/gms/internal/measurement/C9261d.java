package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.d */
/* loaded from: classes5.dex */
public final class C9261d implements Iterator {

    /* renamed from: a */
    public final /* synthetic */ Iterator f28975a;

    /* renamed from: b */
    public final /* synthetic */ Iterator f28976b;

    public C9261d(C9295f c9295f, Iterator it, Iterator it2) {
        this.f28975a = it;
        this.f28976b = it2;
        Objects.requireNonNull(c9295f);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f28975a.hasNext()) {
            return true;
        }
        return this.f28976b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f28975a;
        if (it.hasNext()) {
            return new C9565v(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f28976b;
        if (it2.hasNext()) {
            return new C9565v((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
