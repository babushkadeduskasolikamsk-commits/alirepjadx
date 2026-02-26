package p255h2;

import androidx.constraintlayout.motion.widget.AbstractInterpolatorC1450o;

/* renamed from: h2.g */
/* loaded from: classes3.dex */
public class C15016g extends AbstractInterpolatorC1450o {

    /* renamed from: a */
    public float f44407a;

    /* renamed from: b */
    public float f44408b;

    /* renamed from: c */
    public float f44409c;

    /* renamed from: d */
    public float f44410d;

    /* renamed from: e */
    public float f44411e;

    /* renamed from: f */
    public float f44412f;

    /* renamed from: g */
    public float f44413g;

    /* renamed from: h */
    public float f44414h;

    /* renamed from: i */
    public float f44415i;

    /* renamed from: j */
    public int f44416j;

    /* renamed from: k */
    public String f44417k;

    /* renamed from: l */
    public boolean f44418l = false;

    /* renamed from: m */
    public float f44419m;

    /* renamed from: n */
    public float f44420n;

    @Override // androidx.constraintlayout.motion.widget.AbstractInterpolatorC1450o
    /* renamed from: a */
    public float mo5707a() {
        return this.f44418l ? -m52482d(this.f44420n) : m52482d(this.f44420n);
    }

    /* renamed from: b */
    public final float m52480b(float f11) {
        float f12 = this.f44410d;
        if (f11 <= f12) {
            float f13 = this.f44407a;
            return (f13 * f11) + ((((this.f44408b - f13) * f11) * f11) / (f12 * 2.0f));
        }
        int i11 = this.f44416j;
        if (i11 == 1) {
            return this.f44413g;
        }
        float f14 = f11 - f12;
        float f15 = this.f44411e;
        if (f14 < f15) {
            float f16 = this.f44413g;
            float f17 = this.f44408b;
            return f16 + (f17 * f14) + ((((this.f44409c - f17) * f14) * f14) / (f15 * 2.0f));
        }
        if (i11 == 2) {
            return this.f44414h;
        }
        float f18 = f14 - f15;
        float f19 = this.f44412f;
        if (f18 >= f19) {
            return this.f44415i;
        }
        float f21 = this.f44414h;
        float f22 = this.f44409c;
        return (f21 + (f22 * f18)) - (((f22 * f18) * f18) / (f19 * 2.0f));
    }

    /* renamed from: c */
    public void m52481c(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f44419m = f11;
        boolean z11 = f11 > f12;
        this.f44418l = z11;
        if (z11) {
            m52483e(-f13, f11 - f12, f15, f16, f14);
        } else {
            m52483e(f13, f12 - f11, f15, f16, f14);
        }
    }

    /* renamed from: d */
    public float m52482d(float f11) {
        float f12 = this.f44410d;
        if (f11 <= f12) {
            float f13 = this.f44407a;
            return f13 + (((this.f44408b - f13) * f11) / f12);
        }
        int i11 = this.f44416j;
        if (i11 == 1) {
            return 0.0f;
        }
        float f14 = f11 - f12;
        float f15 = this.f44411e;
        if (f14 < f15) {
            float f16 = this.f44408b;
            return f16 + (((this.f44409c - f16) * f14) / f15);
        }
        if (i11 == 2) {
            return this.f44414h;
        }
        float f17 = f14 - f15;
        float f18 = this.f44412f;
        if (f17 >= f18) {
            return this.f44415i;
        }
        float f19 = this.f44409c;
        return f19 - ((f17 * f19) / f18);
    }

    /* renamed from: e */
    public final void m52483e(float f11, float f12, float f13, float f14, float f15) {
        if (f11 == 0.0f) {
            f11 = 1.0E-4f;
        }
        this.f44407a = f11;
        float f16 = f11 / f13;
        float f17 = (f16 * f11) / 2.0f;
        if (f11 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f12 - ((((-f11) / f13) * f11) / 2.0f)) * f13);
            if (fSqrt < f14) {
                this.f44417k = "backward accelerate, decelerate";
                this.f44416j = 2;
                this.f44407a = f11;
                this.f44408b = fSqrt;
                this.f44409c = 0.0f;
                float f18 = (fSqrt - f11) / f13;
                this.f44410d = f18;
                this.f44411e = fSqrt / f13;
                this.f44413g = ((f11 + fSqrt) * f18) / 2.0f;
                this.f44414h = f12;
                this.f44415i = f12;
                return;
            }
            this.f44417k = "backward accelerate cruse decelerate";
            this.f44416j = 3;
            this.f44407a = f11;
            this.f44408b = f14;
            this.f44409c = f14;
            float f19 = (f14 - f11) / f13;
            this.f44410d = f19;
            float f21 = f14 / f13;
            this.f44412f = f21;
            float f22 = ((f11 + f14) * f19) / 2.0f;
            float f23 = (f21 * f14) / 2.0f;
            this.f44411e = ((f12 - f22) - f23) / f14;
            this.f44413g = f22;
            this.f44414h = f12 - f23;
            this.f44415i = f12;
            return;
        }
        if (f17 >= f12) {
            this.f44417k = "hard stop";
            this.f44416j = 1;
            this.f44407a = f11;
            this.f44408b = 0.0f;
            this.f44413g = f12;
            this.f44410d = (2.0f * f12) / f11;
            return;
        }
        float f24 = f12 - f17;
        float f25 = f24 / f11;
        if (f25 + f16 < f15) {
            this.f44417k = "cruse decelerate";
            this.f44416j = 2;
            this.f44407a = f11;
            this.f44408b = f11;
            this.f44409c = 0.0f;
            this.f44413g = f24;
            this.f44414h = f12;
            this.f44410d = f25;
            this.f44411e = f16;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f13 * f12) + ((f11 * f11) / 2.0f));
        float f26 = (fSqrt2 - f11) / f13;
        this.f44410d = f26;
        float f27 = fSqrt2 / f13;
        this.f44411e = f27;
        if (fSqrt2 < f14) {
            this.f44417k = "accelerate decelerate";
            this.f44416j = 2;
            this.f44407a = f11;
            this.f44408b = fSqrt2;
            this.f44409c = 0.0f;
            this.f44410d = f26;
            this.f44411e = f27;
            this.f44413g = ((f11 + fSqrt2) * f26) / 2.0f;
            this.f44414h = f12;
            return;
        }
        this.f44417k = "accelerate cruse decelerate";
        this.f44416j = 3;
        this.f44407a = f11;
        this.f44408b = f14;
        this.f44409c = f14;
        float f28 = (f14 - f11) / f13;
        this.f44410d = f28;
        float f29 = f14 / f13;
        this.f44412f = f29;
        float f31 = ((f11 + f14) * f28) / 2.0f;
        float f32 = (f29 * f14) / 2.0f;
        this.f44411e = ((f12 - f31) - f32) / f14;
        this.f44413g = f31;
        this.f44414h = f12 - f32;
        this.f44415i = f12;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        float fM52480b = m52480b(f11);
        this.f44420n = f11;
        return this.f44418l ? this.f44419m - fM52480b : this.f44419m + fM52480b;
    }
}
