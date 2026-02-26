package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.ModelType;

/* renamed from: com.google.android.gms.internal.mlkit_common.dc */
/* loaded from: classes5.dex */
public final class C9703dc extends AbstractC9879pc {

    /* renamed from: a */
    public final zzkb f29656a;

    /* renamed from: b */
    public final String f29657b;

    /* renamed from: c */
    public final boolean f29658c;

    /* renamed from: d */
    public final boolean f29659d;

    /* renamed from: e */
    public final ModelType f29660e;

    /* renamed from: f */
    public final zzkh f29661f;

    /* renamed from: g */
    public final int f29662g;

    public /* synthetic */ C9703dc(zzkb zzkbVar, String str, boolean z11, boolean z12, ModelType modelType, zzkh zzkhVar, int i11, AbstractC9688cc abstractC9688cc) {
        this.f29656a = zzkbVar;
        this.f29657b = str;
        this.f29658c = z11;
        this.f29659d = z12;
        this.f29660e = modelType;
        this.f29661f = zzkhVar;
        this.f29662g = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9879pc
    /* renamed from: a */
    public final int mo36321a() {
        return this.f29662g;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9879pc
    /* renamed from: b */
    public final ModelType mo36322b() {
        return this.f29660e;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9879pc
    /* renamed from: c */
    public final zzkb mo36323c() {
        return this.f29656a;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9879pc
    /* renamed from: d */
    public final zzkh mo36324d() {
        return this.f29661f;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9879pc
    /* renamed from: e */
    public final String mo36325e() {
        return this.f29657b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC9879pc) {
            AbstractC9879pc abstractC9879pc = (AbstractC9879pc) obj;
            if (this.f29656a.equals(abstractC9879pc.mo36323c()) && this.f29657b.equals(abstractC9879pc.mo36325e()) && this.f29658c == abstractC9879pc.mo36327g() && this.f29659d == abstractC9879pc.mo36326f() && this.f29660e.equals(abstractC9879pc.mo36322b()) && this.f29661f.equals(abstractC9879pc.mo36324d()) && this.f29662g == abstractC9879pc.mo36321a()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9879pc
    /* renamed from: f */
    public final boolean mo36326f() {
        return this.f29659d;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9879pc
    /* renamed from: g */
    public final boolean mo36327g() {
        return this.f29658c;
    }

    public final int hashCode() {
        int iHashCode = ((this.f29656a.hashCode() ^ 1000003) * 1000003) ^ this.f29657b.hashCode();
        return (((((((((iHashCode * 1000003) ^ (true != this.f29658c ? 1237 : 1231)) * 1000003) ^ (true != this.f29659d ? 1237 : 1231)) * 1000003) ^ this.f29660e.hashCode()) * 1000003) ^ this.f29661f.hashCode()) * 1000003) ^ this.f29662g;
    }

    public final String toString() {
        return "RemoteModelLoggingOptions{errorCode=" + this.f29656a.toString() + ", tfliteSchemaVersion=" + this.f29657b + ", shouldLogRoughDownloadTime=" + this.f29658c + ", shouldLogExactDownloadTime=" + this.f29659d + ", modelType=" + this.f29660e.toString() + ", downloadStatus=" + this.f29661f.toString() + ", failureStatusCode=" + this.f29662g + "}";
    }
}
