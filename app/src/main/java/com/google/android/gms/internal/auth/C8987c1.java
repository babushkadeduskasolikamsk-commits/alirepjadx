package com.google.android.gms.internal.auth;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.auth.c1 */
/* loaded from: classes5.dex */
public final class C8987c1 extends AbstractC8999e1 {

    /* renamed from: a */
    public int f28618a = 0;

    /* renamed from: b */
    public final int f28619b;

    /* renamed from: c */
    public final /* synthetic */ zzee f28620c;

    public C8987c1(zzee zzeeVar) {
        this.f28620c = zzeeVar;
        this.f28619b = zzeeVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f28618a < this.f28619b;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9005f1
    public final byte zza() {
        int i11 = this.f28618a;
        if (i11 >= this.f28619b) {
            throw new NoSuchElementException();
        }
        this.f28618a = i11 + 1;
        return this.f28620c.zzb(i11);
    }
}
