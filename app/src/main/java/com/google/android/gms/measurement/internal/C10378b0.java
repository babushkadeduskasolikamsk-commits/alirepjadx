package com.google.android.gms.measurement.internal;

import java.util.Iterator;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.b0 */
/* loaded from: classes.dex */
public final class C10378b0 implements Iterator {

    /* renamed from: a */
    public final Iterator f31443a;

    /* renamed from: b */
    public final /* synthetic */ zzbe f31444b;

    public C10378b0(zzbe zzbeVar) {
        Objects.requireNonNull(zzbeVar);
        this.f31444b = zzbeVar;
        this.f31443a = zzbeVar.m37705Y0().keySet().iterator();
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f31443a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31443a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
