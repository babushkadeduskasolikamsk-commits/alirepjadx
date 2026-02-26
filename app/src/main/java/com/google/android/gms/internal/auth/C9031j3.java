package com.google.android.gms.internal.auth;

import java.util.ListIterator;

/* renamed from: com.google.android.gms.internal.auth.j3 */
/* loaded from: classes5.dex */
public final class C9031j3 implements ListIterator {

    /* renamed from: a */
    public final ListIterator f28647a;

    /* renamed from: b */
    public final /* synthetic */ int f28648b;

    /* renamed from: c */
    public final /* synthetic */ C9043l3 f28649c;

    public C9031j3(C9043l3 c9043l3, int i11) {
        this.f28649c = c9043l3;
        this.f28648b = i11;
        this.f28647a = c9043l3.f28669a.listIterator(i11);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f28647a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f28647a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f28647a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f28647a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f28647a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f28647a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
