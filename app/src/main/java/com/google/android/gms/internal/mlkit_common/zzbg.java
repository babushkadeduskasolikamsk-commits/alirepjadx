package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes5.dex */
final class zzbg implements zzbl {

    /* renamed from: x */
    public final int f30416x;

    /* renamed from: y */
    public final zzbk f30417y;

    public zzbg(int i11, zzbk zzbkVar) {
        this.f30416x = i11;
        this.f30417y = zzbkVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return zzbl.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbl)) {
            return false;
        }
        zzbl zzblVar = (zzbl) obj;
        return this.f30416x == zzblVar.zza() && this.f30417y.equals(zzblVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f30416x ^ 14552422) + (this.f30417y.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f30416x + "intEncoding=" + this.f30417y + ')';
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbl
    public final int zza() {
        return this.f30416x;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbl
    public final zzbk zzb() {
        return this.f30417y;
    }
}
