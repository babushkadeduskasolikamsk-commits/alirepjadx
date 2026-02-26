package com.google.android.gms.internal.auth;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.auth.k3 */
/* loaded from: classes5.dex */
public final class C9037k3 implements Iterator {

    /* renamed from: a */
    public final Iterator f28656a;

    /* renamed from: b */
    public final /* synthetic */ C9043l3 f28657b;

    public C9037k3(C9043l3 c9043l3) {
        this.f28657b = c9043l3;
        this.f28656a = c9043l3.f28669a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f28656a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f28656a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
