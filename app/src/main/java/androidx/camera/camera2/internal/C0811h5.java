package androidx.camera.camera2.internal;

import androidx.camera.core.InterfaceC0977e2;
import p695w2.AbstractC22626a;

/* renamed from: androidx.camera.camera2.internal.h5 */
/* loaded from: classes3.dex */
public class C0811h5 implements InterfaceC0977e2 {

    /* renamed from: a */
    public float f2946a;

    /* renamed from: b */
    public final float f2947b;

    /* renamed from: c */
    public final float f2948c;

    /* renamed from: d */
    public float f2949d;

    public C0811h5(float f11, float f12) {
        this.f2947b = f11;
        this.f2948c = f12;
    }

    @Override // androidx.camera.core.InterfaceC0977e2
    /* renamed from: a */
    public float mo3181a() {
        return this.f2947b;
    }

    @Override // androidx.camera.core.InterfaceC0977e2
    /* renamed from: b */
    public float mo3182b() {
        return this.f2949d;
    }

    @Override // androidx.camera.core.InterfaceC0977e2
    /* renamed from: c */
    public float mo3183c() {
        return this.f2948c;
    }

    @Override // androidx.camera.core.InterfaceC0977e2
    /* renamed from: d */
    public float mo3184d() {
        return this.f2946a;
    }

    /* renamed from: e */
    public final float m3185e(float f11) {
        float f12 = this.f2947b;
        float f13 = this.f2948c;
        if (f12 == f13) {
            return 0.0f;
        }
        if (f11 == f12) {
            return 1.0f;
        }
        if (f11 == f13) {
            return 0.0f;
        }
        float f14 = 1.0f / f13;
        return ((1.0f / f11) - f14) / ((1.0f / f12) - f14);
    }

    /* renamed from: f */
    public final float m3186f(float f11) {
        if (f11 == 1.0f) {
            return this.f2947b;
        }
        if (f11 == 0.0f) {
            return this.f2948c;
        }
        float f12 = this.f2947b;
        float f13 = this.f2948c;
        double d11 = 1.0f / f13;
        return (float) AbstractC22626a.m72046a(1.0d / (d11 + (((1.0f / f12) - d11) * f11)), f13, f12);
    }

    /* renamed from: g */
    public void m3187g(float f11) {
        if (f11 <= 1.0f && f11 >= 0.0f) {
            this.f2949d = f11;
            this.f2946a = m3186f(f11);
        } else {
            throw new IllegalArgumentException("Requested linearZoom " + f11 + " is not within valid range [0..1]");
        }
    }

    /* renamed from: h */
    public void m3188h(float f11) {
        if (f11 <= this.f2947b && f11 >= this.f2948c) {
            this.f2946a = f11;
            this.f2949d = m3185e(f11);
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f11 + " is not within valid range [" + this.f2948c + " , " + this.f2947b + "]");
    }
}
