package com.google.android.gms.internal.common;

import p315j$.util.Objects;

/* loaded from: classes5.dex */
final class zzal extends zzaj {
    static final zzaj zza = new zzal(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public zzal(Object[] objArr, int i11) {
        this.zzb = objArr;
        this.zzc = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC9130q.m34635b(i11, this.zzc, "index");
        Object obj = this.zzb[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.common.zzaj, com.google.android.gms.internal.common.zzae
    public final int zzg(Object[] objArr, int i11) {
        Object[] objArr2 = this.zzb;
        int i12 = this.zzc;
        System.arraycopy(objArr2, 0, objArr, 0, i12);
        return i12;
    }
}
