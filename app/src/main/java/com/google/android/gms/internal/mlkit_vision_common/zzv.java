package com.google.android.gms.internal.mlkit_vision_common;

import java.util.AbstractMap;

/* loaded from: classes5.dex */
final class zzv extends zzp {
    final /* synthetic */ zzw zza;

    public zzv(zzw zzwVar) {
        this.zza = zzwVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        AbstractC10053c4.m36489a(i11, this.zza.zzc, "index");
        zzw zzwVar = this.zza;
        int i12 = i11 + i11;
        Object obj = zzwVar.zzb[i12];
        obj.getClass();
        Object obj2 = zzwVar.zzb[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }
}
