package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.l */
/* loaded from: classes5.dex */
public final class C9396l implements Iterator {

    /* renamed from: a */
    public final /* synthetic */ Iterator f29149a;

    public C9396l(Iterator it) {
        this.f29149a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29149a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new C9565v((String) this.f29149a.next());
    }
}
