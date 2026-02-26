package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes5.dex */
final class zzad implements zzai {

    /* renamed from: x */
    public final int f31264x;

    /* renamed from: y */
    public final zzah f31265y;

    public zzad(int i11, zzah zzahVar) {
        this.f31264x = i11;
        this.f31265y = zzahVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return zzai.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzai)) {
            return false;
        }
        zzai zzaiVar = (zzai) obj;
        return this.f31264x == zzaiVar.zza() && this.f31265y.equals(zzaiVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f31264x ^ 14552422) + (this.f31265y.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f31264x + "intEncoding=" + this.f31265y + ')';
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzai
    public final int zza() {
        return this.f31264x;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzai
    public final zzah zzb() {
        return this.f31265y;
    }
}
