package p285i1;

/* renamed from: i1.a */
/* loaded from: classes3.dex */
public final class C15237a extends AbstractC15241e {

    /* renamed from: a */
    public final float f45142a;

    /* renamed from: b */
    public final float f45143b;

    /* renamed from: c */
    public final float f45144c;

    /* renamed from: d */
    public final float f45145d;

    public C15237a(float f11, float f12, float f13, float f14) {
        this.f45142a = f11;
        this.f45143b = f12;
        this.f45144c = f13;
        this.f45145d = f14;
    }

    @Override // p285i1.AbstractC15241e, androidx.camera.core.InterfaceC0977e2
    /* renamed from: a */
    public float mo3181a() {
        return this.f45143b;
    }

    @Override // p285i1.AbstractC15241e, androidx.camera.core.InterfaceC0977e2
    /* renamed from: b */
    public float mo3182b() {
        return this.f45145d;
    }

    @Override // p285i1.AbstractC15241e, androidx.camera.core.InterfaceC0977e2
    /* renamed from: c */
    public float mo3183c() {
        return this.f45144c;
    }

    @Override // p285i1.AbstractC15241e, androidx.camera.core.InterfaceC0977e2
    /* renamed from: d */
    public float mo3184d() {
        return this.f45142a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15241e) {
            AbstractC15241e abstractC15241e = (AbstractC15241e) obj;
            if (Float.floatToIntBits(this.f45142a) == Float.floatToIntBits(abstractC15241e.mo3184d()) && Float.floatToIntBits(this.f45143b) == Float.floatToIntBits(abstractC15241e.mo3181a()) && Float.floatToIntBits(this.f45144c) == Float.floatToIntBits(abstractC15241e.mo3183c()) && Float.floatToIntBits(this.f45145d) == Float.floatToIntBits(abstractC15241e.mo3182b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f45142a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f45143b)) * 1000003) ^ Float.floatToIntBits(this.f45144c)) * 1000003) ^ Float.floatToIntBits(this.f45145d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f45142a + ", maxZoomRatio=" + this.f45143b + ", minZoomRatio=" + this.f45144c + ", linearZoom=" + this.f45145d + "}";
    }
}
