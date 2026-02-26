package r50;

/* renamed from: r50.j */
/* loaded from: classes5.dex */
public final class C20674j {

    /* renamed from: a */
    public final float f60872a;

    /* renamed from: b */
    public final float f60873b;

    /* renamed from: c */
    public final float f60874c;

    /* renamed from: d */
    public final float f60875d;

    /* renamed from: e */
    public final float f60876e;

    /* renamed from: f */
    public final float f60877f;

    /* renamed from: g */
    public final float f60878g;

    /* renamed from: h */
    public final float f60879h;

    /* renamed from: i */
    public final float f60880i;

    public C20674j(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        this.f60872a = f11;
        this.f60873b = f14;
        this.f60874c = f17;
        this.f60875d = f12;
        this.f60876e = f15;
        this.f60877f = f18;
        this.f60878g = f13;
        this.f60879h = f16;
        this.f60880i = f19;
    }

    /* renamed from: b */
    public static C20674j m66158b(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, float f27) {
        return m66160d(f19, f21, f22, f23, f24, f25, f26, f27).m66162e(m66159c(f11, f12, f13, f14, f15, f16, f17, f18));
    }

    /* renamed from: c */
    public static C20674j m66159c(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        return m66160d(f11, f12, f13, f14, f15, f16, f17, f18).m66161a();
    }

    /* renamed from: d */
    public static C20674j m66160d(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        float f19 = ((f11 - f13) + f15) - f17;
        float f21 = ((f12 - f14) + f16) - f18;
        if (f19 == 0.0f && f21 == 0.0f) {
            return new C20674j(f13 - f11, f15 - f13, f11, f14 - f12, f16 - f14, f12, 0.0f, 0.0f, 1.0f);
        }
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = f14 - f16;
        float f25 = f18 - f16;
        float f26 = (f22 * f25) - (f23 * f24);
        float f27 = ((f25 * f19) - (f23 * f21)) / f26;
        float f28 = ((f22 * f21) - (f19 * f24)) / f26;
        return new C20674j((f13 - f11) + (f27 * f13), (f17 - f11) + (f28 * f17), f11, (f14 - f12) + (f27 * f14), (f18 - f12) + (f28 * f18), f12, f27, f28, 1.0f);
    }

    /* renamed from: a */
    public C20674j m66161a() {
        float f11 = this.f60876e;
        float f12 = this.f60880i;
        float f13 = this.f60877f;
        float f14 = this.f60879h;
        float f15 = (f11 * f12) - (f13 * f14);
        float f16 = this.f60878g;
        float f17 = this.f60875d;
        float f18 = (f13 * f16) - (f17 * f12);
        float f19 = (f17 * f14) - (f11 * f16);
        float f21 = this.f60874c;
        float f22 = this.f60873b;
        float f23 = (f21 * f14) - (f22 * f12);
        float f24 = this.f60872a;
        return new C20674j(f15, f18, f19, f23, (f12 * f24) - (f21 * f16), (f16 * f22) - (f14 * f24), (f22 * f13) - (f21 * f11), (f21 * f17) - (f13 * f24), (f24 * f11) - (f22 * f17));
    }

    /* renamed from: e */
    public C20674j m66162e(C20674j c20674j) {
        float f11 = this.f60872a;
        float f12 = c20674j.f60872a;
        float f13 = this.f60875d;
        float f14 = c20674j.f60873b;
        float f15 = this.f60878g;
        float f16 = c20674j.f60874c;
        float f17 = (f11 * f12) + (f13 * f14) + (f15 * f16);
        float f18 = c20674j.f60875d;
        float f19 = c20674j.f60876e;
        float f21 = c20674j.f60877f;
        float f22 = (f11 * f18) + (f13 * f19) + (f15 * f21);
        float f23 = c20674j.f60878g;
        float f24 = c20674j.f60879h;
        float f25 = c20674j.f60880i;
        float f26 = (f11 * f23) + (f13 * f24) + (f15 * f25);
        float f27 = this.f60873b;
        float f28 = this.f60876e;
        float f29 = (f27 * f12) + (f28 * f14);
        float f31 = this.f60879h;
        float f32 = f29 + (f31 * f16);
        float f33 = (f27 * f18) + (f28 * f19) + (f31 * f21);
        float f34 = (f27 * f23) + (f28 * f24) + (f31 * f25);
        float f35 = this.f60874c;
        float f36 = f12 * f35;
        float f37 = this.f60877f;
        float f38 = f36 + (f14 * f37);
        float f39 = this.f60880i;
        return new C20674j(f17, f22, f26, f32, f33, f34, f38 + (f16 * f39), (f35 * f18) + (f19 * f37) + (f21 * f39), (f35 * f23) + (f37 * f24) + (f39 * f25));
    }

    /* renamed from: f */
    public void m66163f(float[] fArr) {
        int length = fArr.length;
        float f11 = this.f60872a;
        float f12 = this.f60873b;
        float f13 = this.f60874c;
        float f14 = this.f60875d;
        float f15 = this.f60876e;
        float f16 = this.f60877f;
        float f17 = this.f60878g;
        float f18 = this.f60879h;
        float f19 = this.f60880i;
        for (int i11 = 0; i11 < length; i11 += 2) {
            float f21 = fArr[i11];
            int i12 = i11 + 1;
            float f22 = fArr[i12];
            float f23 = (f13 * f21) + (f16 * f22) + f19;
            fArr[i11] = (((f11 * f21) + (f14 * f22)) + f17) / f23;
            fArr[i12] = (((f21 * f12) + (f22 * f15)) + f18) / f23;
        }
    }
}
