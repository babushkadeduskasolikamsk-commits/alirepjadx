package p541r2;

/* renamed from: r2.j */
/* loaded from: classes3.dex */
public final class C20624j {

    /* renamed from: k */
    public static final C20624j f60741k = m66001k(AbstractC20616b.f60729c, (float) ((AbstractC20616b.m65953h(50.0f) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* renamed from: a */
    public final float f60742a;

    /* renamed from: b */
    public final float f60743b;

    /* renamed from: c */
    public final float f60744c;

    /* renamed from: d */
    public final float f60745d;

    /* renamed from: e */
    public final float f60746e;

    /* renamed from: f */
    public final float f60747f;

    /* renamed from: g */
    public final float[] f60748g;

    /* renamed from: h */
    public final float f60749h;

    /* renamed from: i */
    public final float f60750i;

    /* renamed from: j */
    public final float f60751j;

    public C20624j(float f11, float f12, float f13, float f14, float f15, float f16, float[] fArr, float f17, float f18, float f19) {
        this.f60747f = f11;
        this.f60742a = f12;
        this.f60743b = f13;
        this.f60744c = f14;
        this.f60745d = f15;
        this.f60746e = f16;
        this.f60748g = fArr;
        this.f60749h = f17;
        this.f60750i = f18;
        this.f60751j = f19;
    }

    /* renamed from: k */
    public static C20624j m66001k(float[] fArr, float f11, float f12, float f13, boolean z11) {
        float[][] fArr2 = AbstractC20616b.f60727a;
        float f14 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f15 = fArr3[0] * f14;
        float f16 = fArr[1];
        float f17 = f15 + (fArr3[1] * f16);
        float f18 = fArr[2];
        float f19 = f17 + (fArr3[2] * f18);
        float[] fArr4 = fArr2[1];
        float f21 = (fArr4[0] * f14) + (fArr4[1] * f16) + (fArr4[2] * f18);
        float[] fArr5 = fArr2[2];
        float f22 = (f14 * fArr5[0]) + (f16 * fArr5[1]) + (f18 * fArr5[2]);
        float f23 = (f13 / 10.0f) + 0.8f;
        float fM65949d = ((double) f23) >= 0.9d ? AbstractC20616b.m65949d(0.59f, 0.69f, (f23 - 0.9f) * 10.0f) : AbstractC20616b.m65949d(0.525f, 0.59f, (f23 - 0.8f) * 10.0f);
        float fExp = z11 ? 1.0f : (1.0f - (((float) Math.exp(((-f11) - 42.0f) / 92.0f)) * 0.2777778f)) * f23;
        double d11 = fExp;
        if (d11 > 1.0d) {
            fExp = 1.0f;
        } else if (d11 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f19) * fExp) + 1.0f) - fExp, (((100.0f / f21) * fExp) + 1.0f) - fExp, (((100.0f / f22) * fExp) + 1.0f) - fExp};
        float f24 = 1.0f / ((5.0f * f11) + 1.0f);
        float f25 = f24 * f24 * f24 * f24;
        float f26 = 1.0f - f25;
        float fCbrt = (f25 * f11) + (0.1f * f26 * f26 * ((float) Math.cbrt(f11 * 5.0d)));
        float fM65953h = AbstractC20616b.m65953h(f12) / fArr[1];
        double d12 = fM65953h;
        float fSqrt = ((float) Math.sqrt(d12)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d12, 0.2d));
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * fCbrt) * f19) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * fCbrt) * f21) / 100.0d, 0.42d), (float) Math.pow(((fArr6[2] * fCbrt) * f22) / 100.0d, 0.42d)};
        float f27 = fArr7[0];
        float f28 = (f27 * 400.0f) / (f27 + 27.13f);
        float f29 = fArr7[1];
        float f31 = (f29 * 400.0f) / (f29 + 27.13f);
        float f32 = fArr7[2];
        float[] fArr8 = {f28, f31, (400.0f * f32) / (f32 + 27.13f)};
        return new C20624j(fM65953h, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fM65949d, f23, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    /* renamed from: a */
    public float m66002a() {
        return this.f60742a;
    }

    /* renamed from: b */
    public float m66003b() {
        return this.f60745d;
    }

    /* renamed from: c */
    public float m66004c() {
        return this.f60749h;
    }

    /* renamed from: d */
    public float m66005d() {
        return this.f60750i;
    }

    /* renamed from: e */
    public float m66006e() {
        return this.f60747f;
    }

    /* renamed from: f */
    public float m66007f() {
        return this.f60743b;
    }

    /* renamed from: g */
    public float m66008g() {
        return this.f60746e;
    }

    /* renamed from: h */
    public float m66009h() {
        return this.f60744c;
    }

    /* renamed from: i */
    public float[] m66010i() {
        return this.f60748g;
    }

    /* renamed from: j */
    public float m66011j() {
        return this.f60751j;
    }
}
