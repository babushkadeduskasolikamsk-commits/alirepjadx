package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.C0803g4;

/* renamed from: androidx.camera.camera2.internal.e */
/* loaded from: classes3.dex */
public final class C0784e extends C0803g4.b {

    /* renamed from: a */
    public final int f2848a;

    /* renamed from: b */
    public final int f2849b;

    /* renamed from: c */
    public final boolean f2850c;

    /* renamed from: d */
    public final boolean f2851d;

    public C0784e(int i11, int i12, boolean z11, boolean z12) {
        this.f2848a = i11;
        this.f2849b = i12;
        this.f2850c = z11;
        this.f2851d = z12;
    }

    @Override // androidx.camera.camera2.internal.C0803g4.b
    /* renamed from: a */
    public int mo3036a() {
        return this.f2848a;
    }

    @Override // androidx.camera.camera2.internal.C0803g4.b
    /* renamed from: b */
    public int mo3037b() {
        return this.f2849b;
    }

    @Override // androidx.camera.camera2.internal.C0803g4.b
    /* renamed from: c */
    public boolean mo3038c() {
        return this.f2850c;
    }

    @Override // androidx.camera.camera2.internal.C0803g4.b
    /* renamed from: d */
    public boolean mo3039d() {
        return this.f2851d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0803g4.b) {
            C0803g4.b bVar = (C0803g4.b) obj;
            if (this.f2848a == bVar.mo3036a() && this.f2849b == bVar.mo3037b() && this.f2850c == bVar.mo3038c() && this.f2851d == bVar.mo3039d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f2848a ^ 1000003) * 1000003) ^ this.f2849b) * 1000003) ^ (this.f2850c ? 1231 : 1237)) * 1000003) ^ (this.f2851d ? 1231 : 1237);
    }

    public String toString() {
        return "FeatureSettings{cameraMode=" + this.f2848a + ", requiredMaxBitDepth=" + this.f2849b + ", previewStabilizationOn=" + this.f2850c + ", ultraHdrOn=" + this.f2851d + "}";
    }
}
