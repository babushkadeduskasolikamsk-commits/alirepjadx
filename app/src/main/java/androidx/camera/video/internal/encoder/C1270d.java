package androidx.camera.video.internal.encoder;

/* renamed from: androidx.camera.video.internal.encoder.d */
/* loaded from: classes3.dex */
public final class C1270d extends AbstractC1281g1 {

    /* renamed from: e */
    public final int f4454e;

    /* renamed from: f */
    public final int f4455f;

    /* renamed from: g */
    public final int f4456g;

    public C1270d(int i11, int i12, int i13) {
        this.f4454e = i11;
        this.f4455f = i12;
        this.f4456g = i13;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1281g1
    /* renamed from: b */
    public int mo5168b() {
        return this.f4456g;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1281g1
    /* renamed from: c */
    public int mo5169c() {
        return this.f4454e;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1281g1
    /* renamed from: d */
    public int mo5170d() {
        return this.f4455f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1281g1) {
            AbstractC1281g1 abstractC1281g1 = (AbstractC1281g1) obj;
            if (this.f4454e == abstractC1281g1.mo5169c() && this.f4455f == abstractC1281g1.mo5170d() && this.f4456g == abstractC1281g1.mo5168b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f4454e ^ 1000003) * 1000003) ^ this.f4455f) * 1000003) ^ this.f4456g;
    }

    public String toString() {
        return "VideoEncoderDataSpace{standard=" + this.f4454e + ", transfer=" + this.f4455f + ", range=" + this.f4456g + "}";
    }
}
