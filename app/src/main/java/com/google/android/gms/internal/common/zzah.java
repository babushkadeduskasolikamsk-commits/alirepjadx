package com.google.android.gms.internal.common;

import java.util.List;

/* loaded from: classes5.dex */
final class zzah extends zzaj {
    private final transient zzaj zza;

    public zzah(zzaj zzajVar) {
        this.zza = zzajVar;
    }

    private final int zzs(int i11) {
        return (this.zza.size() - 1) - i11;
    }

    @Override // com.google.android.gms.internal.common.zzaj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.zza.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        zzaj zzajVar = this.zza;
        AbstractC9130q.m34635b(i11, zzajVar.size(), "index");
        return zzajVar.get(zzs(i11));
    }

    @Override // com.google.android.gms.internal.common.zzaj, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.zza.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return zzs(iLastIndexOf);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzaj, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.zza.indexOf(obj);
        if (iIndexOf >= 0) {
            return zzs(iIndexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.common.zzaj, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final boolean zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.common.zzaj
    public final zzaj zzh() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.common.zzaj
    /* renamed from: zzi */
    public final zzaj subList(int i11, int i12) {
        zzaj zzajVar = this.zza;
        AbstractC9130q.m34637d(i11, i12, zzajVar.size());
        return zzajVar.subList(zzajVar.size() - i12, zzajVar.size() - i11).zzh();
    }
}
