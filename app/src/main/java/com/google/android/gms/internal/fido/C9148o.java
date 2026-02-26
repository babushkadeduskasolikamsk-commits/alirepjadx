package com.google.android.gms.internal.fido;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.fido.o */
/* loaded from: classes5.dex */
public final class C9148o extends AbstractC9149p {

    /* renamed from: a */
    public boolean f28839a;

    /* renamed from: b */
    public final /* synthetic */ Object f28840b;

    public C9148o(Object obj) {
        this.f28840b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f28839a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f28839a) {
            throw new NoSuchElementException();
        }
        this.f28839a = true;
        return this.f28840b;
    }
}
