package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.auth.l3 */
/* loaded from: classes5.dex */
public final class C9043l3 extends AbstractList implements RandomAccess, InterfaceC8976a2 {

    /* renamed from: a */
    public final InterfaceC8976a2 f28669a;

    public C9043l3(InterfaceC8976a2 interfaceC8976a2) {
        this.f28669a = interfaceC8976a2;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8976a2
    /* renamed from: e */
    public final InterfaceC8976a2 mo34366e() {
        return this;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8976a2
    /* renamed from: g */
    public final List mo34367g() {
        return this.f28669a.mo34367g();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        return ((C9111z1) this.f28669a).get(i11);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C9037k3(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        return new C9031j3(this, i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28669a.size();
    }
}
