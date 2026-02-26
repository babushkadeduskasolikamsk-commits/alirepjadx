package com.google.android.material.bottomappbar;

import com.google.android.material.shape.C11022c;
import g20.C14698g;

/* renamed from: com.google.android.material.bottomappbar.b */
/* loaded from: classes5.dex */
public class C10810b extends C14698g implements Cloneable {

    /* renamed from: a */
    public float f32862a;

    /* renamed from: b */
    public float f32863b;

    /* renamed from: c */
    public float f32864c;

    /* renamed from: d */
    public float f32865d;

    /* renamed from: e */
    public float f32866e;

    /* renamed from: f */
    public float f32867f = -1.0f;

    public C10810b(float f11, float f12, float f13) {
        this.f32863b = f11;
        this.f32862a = f12;
        m38129m(f13);
        this.f32866e = 0.0f;
    }

    @Override // g20.C14698g
    /* renamed from: c */
    public void mo38122c(float f11, float f12, float f13, C11022c c11022c) {
        float f14;
        float f15;
        float f16 = this.f32864c;
        if (f16 == 0.0f) {
            c11022c.m39581m(f11, 0.0f);
            return;
        }
        float f17 = ((this.f32863b * 2.0f) + f16) / 2.0f;
        float f18 = f13 * this.f32862a;
        float f19 = f12 + this.f32866e;
        float f21 = (this.f32865d * f13) + ((1.0f - f13) * f17);
        if (f21 / f17 >= 1.0f) {
            c11022c.m39581m(f11, 0.0f);
            return;
        }
        float f22 = this.f32867f;
        float f23 = f22 * f13;
        boolean z11 = f22 == -1.0f || Math.abs((f22 * 2.0f) - f16) < 0.1f;
        if (z11) {
            f14 = f21;
            f15 = 0.0f;
        } else {
            f15 = 1.75f;
            f14 = 0.0f;
        }
        float f24 = f17 + f18;
        float f25 = f14 + f18;
        float fSqrt = (float) Math.sqrt((f24 * f24) - (f25 * f25));
        float f26 = f19 - fSqrt;
        float f27 = f19 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f25));
        float f28 = (90.0f - degrees) + f15;
        c11022c.m39581m(f26, 0.0f);
        float f29 = f26 - f18;
        float f31 = f26 + f18;
        float f32 = f18 * 2.0f;
        c11022c.m39569a(f29, 0.0f, f31, f32, 270.0f, degrees);
        if (z11) {
            c11022c.m39569a(f19 - f17, (-f17) - f14, f19 + f17, f17 - f14, 180.0f - f28, (f28 * 2.0f) - 180.0f);
        } else {
            float f33 = this.f32863b;
            float f34 = f23 * 2.0f;
            float f35 = f33 + f34;
            float f36 = f19 - f17;
            c11022c.m39569a(f36, -(f23 + f33), f35 + f36, f33 + f23, 180.0f - f28, ((f28 * 2.0f) - 180.0f) / 2.0f);
            float f37 = f19 + f17;
            float f38 = this.f32863b;
            c11022c.m39581m(f37 - ((f38 / 2.0f) + f23), f38 + f23);
            float f39 = this.f32863b;
            c11022c.m39569a(f37 - (f34 + f39), -(f23 + f39), f37, f39 + f23, 90.0f, f28 - 90.0f);
        }
        c11022c.m39569a(f27 - f18, 0.0f, f27 + f18, f32, 270.0f - degrees, degrees);
        c11022c.m39581m(f11, 0.0f);
    }

    /* renamed from: d */
    public float m38123d() {
        return this.f32865d;
    }

    /* renamed from: e */
    public float m38124e() {
        return this.f32867f;
    }

    /* renamed from: f */
    public float m38125f() {
        return this.f32863b;
    }

    /* renamed from: h */
    public float m38126h() {
        return this.f32862a;
    }

    /* renamed from: j */
    public float m38127j() {
        return this.f32864c;
    }

    /* renamed from: l */
    public float m38128l() {
        return this.f32866e;
    }

    /* renamed from: m */
    public void m38129m(float f11) {
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f32865d = f11;
    }

    /* renamed from: n */
    public void m38130n(float f11) {
        this.f32867f = f11;
    }

    /* renamed from: o */
    public void m38131o(float f11) {
        this.f32863b = f11;
    }

    /* renamed from: p */
    public void m38132p(float f11) {
        this.f32862a = f11;
    }

    /* renamed from: q */
    public void m38133q(float f11) {
        this.f32864c = f11;
    }

    /* renamed from: r */
    public void m38134r(float f11) {
        this.f32866e = f11;
    }
}
