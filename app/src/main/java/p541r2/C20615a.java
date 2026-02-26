package p541r2;

import p598s2.AbstractC21373b;

/* renamed from: r2.a */
/* loaded from: classes3.dex */
public class C20615a {

    /* renamed from: a */
    public final float f60718a;

    /* renamed from: b */
    public final float f60719b;

    /* renamed from: c */
    public final float f60720c;

    /* renamed from: d */
    public final float f60721d;

    /* renamed from: e */
    public final float f60722e;

    /* renamed from: f */
    public final float f60723f;

    /* renamed from: g */
    public final float f60724g;

    /* renamed from: h */
    public final float f60725h;

    /* renamed from: i */
    public final float f60726i;

    public C20615a(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        this.f60718a = f11;
        this.f60719b = f12;
        this.f60720c = f13;
        this.f60721d = f14;
        this.f60722e = f15;
        this.f60723f = f16;
        this.f60724g = f17;
        this.f60725h = f18;
        this.f60726i = f19;
    }

    /* renamed from: b */
    public static C20615a m65930b(float f11, float f12, float f13) {
        float f14 = 100.0f;
        float f15 = 1000.0f;
        C20615a c20615a = null;
        float f16 = 1000.0f;
        float f17 = 0.0f;
        while (Math.abs(f17 - f14) > 0.01f) {
            float f18 = ((f14 - f17) / 2.0f) + f17;
            int iM65945p = m65933e(f18, f12, f11).m65945p();
            float fM65947b = AbstractC20616b.m65947b(iM65945p);
            float fAbs = Math.abs(f13 - fM65947b);
            if (fAbs < 0.2f) {
                C20615a c20615aM65931c = m65931c(iM65945p);
                float fM65937a = c20615aM65931c.m65937a(m65933e(c20615aM65931c.m65942k(), c20615aM65931c.m65940i(), f11));
                if (fM65937a <= 1.0f) {
                    c20615a = c20615aM65931c;
                    f15 = fAbs;
                    f16 = fM65937a;
                }
            }
            if (f15 == 0.0f && f16 == 0.0f) {
                return c20615a;
            }
            if (fM65947b < f13) {
                f17 = f18;
            } else {
                f14 = f18;
            }
        }
        return c20615a;
    }

    /* renamed from: c */
    public static C20615a m65931c(int i11) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        m65932d(i11, C20624j.f60741k, fArr, fArr2);
        return new C20615a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    /* renamed from: d */
    public static void m65932d(int i11, C20624j c20624j, float[] fArr, float[] fArr2) {
        AbstractC20616b.m65951f(i11, fArr2);
        float[][] fArr3 = AbstractC20616b.f60727a;
        float f11 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f12 = fArr4[0] * f11;
        float f13 = fArr2[1];
        float f14 = f12 + (fArr4[1] * f13);
        float f15 = fArr2[2];
        float f16 = f14 + (fArr4[2] * f15);
        float[] fArr5 = fArr3[1];
        float f17 = (fArr5[0] * f11) + (fArr5[1] * f13) + (fArr5[2] * f15);
        float[] fArr6 = fArr3[2];
        float f18 = (f11 * fArr6[0]) + (f13 * fArr6[1]) + (f15 * fArr6[2]);
        float f19 = c20624j.m66010i()[0] * f16;
        float f21 = c20624j.m66010i()[1] * f17;
        float f22 = c20624j.m66010i()[2] * f18;
        float fPow = (float) Math.pow((c20624j.m66004c() * Math.abs(f19)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((c20624j.m66004c() * Math.abs(f21)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((c20624j.m66004c() * Math.abs(f22)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f19) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f21) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f22) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d11 = fSignum3;
        float f23 = ((float) (((fSignum * 11.0d) + (fSignum2 * (-12.0d))) + d11)) / 11.0f;
        float f24 = ((float) ((fSignum + fSignum2) - (d11 * 2.0d))) / 9.0f;
        float f25 = fSignum2 * 20.0f;
        float f26 = (((fSignum * 20.0f) + f25) + (21.0f * fSignum3)) / 20.0f;
        float f27 = (((fSignum * 40.0f) + f25) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f24, f23)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f28 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f27 * c20624j.m66007f()) / c20624j.m66002a(), c20624j.m66003b() * c20624j.m66011j())) * 100.0f;
        float fM66003b = (4.0f / c20624j.m66003b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (c20624j.m66002a() + 4.0f) * c20624j.m66005d();
        float fSqrt = ((float) Math.sqrt(fPow4 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, c20624j.m66006e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c20624j.m66008g()) * c20624j.m66009h()) * ((float) Math.sqrt((f23 * f23) + (f24 * f24)))) / (f26 + 0.305f), 0.9d));
        float fM66005d = c20624j.m66005d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((r4 * c20624j.m66003b()) / (c20624j.m66002a() + 4.0f))) * 50.0f;
        float f29 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fM66005d) + 1.0f)) * 43.85965f;
        double d12 = f28;
        float fCos = ((float) Math.cos(d12)) * fLog;
        float fSin = fLog * ((float) Math.sin(d12));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fM66003b;
            fArr[2] = fM66005d;
            fArr[3] = fSqrt2;
            fArr[4] = f29;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    /* renamed from: e */
    public static C20615a m65933e(float f11, float f12, float f13) {
        return m65934f(f11, f12, f13, C20624j.f60741k);
    }

    /* renamed from: f */
    public static C20615a m65934f(float f11, float f12, float f13, C20624j c20624j) {
        float fM66003b = (4.0f / c20624j.m66003b()) * ((float) Math.sqrt(f11 / 100.0d)) * (c20624j.m66002a() + 4.0f) * c20624j.m66005d();
        float fM66005d = c20624j.m66005d() * f12;
        float fSqrt = ((float) Math.sqrt(((f12 / ((float) Math.sqrt(r4))) * c20624j.m66003b()) / (c20624j.m66002a() + 4.0f))) * 50.0f;
        float f14 = (1.7f * f11) / ((0.007f * f11) + 1.0f);
        float fLog = ((float) Math.log((fM66005d * 0.0228d) + 1.0d)) * 43.85965f;
        double d11 = (3.1415927f * f13) / 180.0f;
        return new C20615a(f13, f12, f11, fM66003b, fM66005d, fSqrt, f14, ((float) Math.cos(d11)) * fLog, fLog * ((float) Math.sin(d11)));
    }

    /* renamed from: m */
    public static int m65935m(float f11, float f12, float f13) {
        return m65936n(f11, f12, f13, C20624j.f60741k);
    }

    /* renamed from: n */
    public static int m65936n(float f11, float f12, float f13, C20624j c20624j) {
        if (f12 < 1.0d || Math.round(f13) <= 0.0d || Math.round(f13) >= 100.0d) {
            return AbstractC20616b.m65946a(f13);
        }
        float fMin = f11 < 0.0f ? 0.0f : Math.min(360.0f, f11);
        float f14 = f12;
        C20615a c20615a = null;
        float f15 = 0.0f;
        boolean z11 = true;
        while (Math.abs(f15 - f12) >= 0.4f) {
            C20615a c20615aM65930b = m65930b(fMin, f14, f13);
            if (!z11) {
                if (c20615aM65930b == null) {
                    f12 = f14;
                } else {
                    f15 = f14;
                    c20615a = c20615aM65930b;
                }
                f14 = ((f12 - f15) / 2.0f) + f15;
            } else {
                if (c20615aM65930b != null) {
                    return c20615aM65930b.m65944o(c20624j);
                }
                f14 = ((f12 - f15) / 2.0f) + f15;
                z11 = false;
            }
        }
        return c20615a == null ? AbstractC20616b.m65946a(f13) : c20615a.m65944o(c20624j);
    }

    /* renamed from: a */
    public float m65937a(C20615a c20615a) {
        float fM65943l = m65943l() - c20615a.m65943l();
        float fM65938g = m65938g() - c20615a.m65938g();
        float fM65939h = m65939h() - c20615a.m65939h();
        return (float) (Math.pow(Math.sqrt((fM65943l * fM65943l) + (fM65938g * fM65938g) + (fM65939h * fM65939h)), 0.63d) * 1.41d);
    }

    /* renamed from: g */
    public float m65938g() {
        return this.f60725h;
    }

    /* renamed from: h */
    public float m65939h() {
        return this.f60726i;
    }

    /* renamed from: i */
    public float m65940i() {
        return this.f60719b;
    }

    /* renamed from: j */
    public float m65941j() {
        return this.f60718a;
    }

    /* renamed from: k */
    public float m65942k() {
        return this.f60720c;
    }

    /* renamed from: l */
    public float m65943l() {
        return this.f60724g;
    }

    /* renamed from: o */
    public int m65944o(C20624j c20624j) {
        float fPow = (float) Math.pow(((((double) m65940i()) == 0.0d || ((double) m65942k()) == 0.0d) ? 0.0f : m65940i() / ((float) Math.sqrt(m65942k() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, c20624j.m66006e()), 0.73d), 1.1111111111111112d);
        double dM65941j = (m65941j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dM65941j) + 3.8d)) * 0.25f;
        float fM66002a = c20624j.m66002a() * ((float) Math.pow(m65942k() / 100.0d, (1.0d / c20624j.m66003b()) / c20624j.m66011j()));
        float fM66008g = fCos * 3846.1538f * c20624j.m66008g() * c20624j.m66009h();
        float fM66007f = fM66002a / c20624j.m66007f();
        float fSin = (float) Math.sin(dM65941j);
        float fCos2 = (float) Math.cos(dM65941j);
        float f11 = (((0.305f + fM66007f) * 23.0f) * fPow) / (((fM66008g * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f12 = fCos2 * f11;
        float f13 = f11 * fSin;
        float f14 = fM66007f * 460.0f;
        float f15 = (((451.0f * f12) + f14) + (288.0f * f13)) / 1403.0f;
        float f16 = ((f14 - (891.0f * f12)) - (261.0f * f13)) / 1403.0f;
        float fSignum = Math.signum(f15) * (100.0f / c20624j.m66004c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f15) * 27.13d) / (400.0d - Math.abs(f15))), 2.380952380952381d));
        float fSignum2 = Math.signum(f16) * (100.0f / c20624j.m66004c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f16) * 27.13d) / (400.0d - Math.abs(f16))), 2.380952380952381d));
        float fSignum3 = Math.signum(((f14 - (f12 * 220.0f)) - (f13 * 6300.0f)) / 1403.0f) * (100.0f / c20624j.m66004c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r8) * 27.13d) / (400.0d - Math.abs(r8))), 2.380952380952381d));
        float f17 = fSignum / c20624j.m66010i()[0];
        float f18 = fSignum2 / c20624j.m66010i()[1];
        float f19 = fSignum3 / c20624j.m66010i()[2];
        float[][] fArr = AbstractC20616b.f60728b;
        float[] fArr2 = fArr[0];
        float f21 = (fArr2[0] * f17) + (fArr2[1] * f18) + (fArr2[2] * f19);
        float[] fArr3 = fArr[1];
        float f22 = (fArr3[0] * f17) + (fArr3[1] * f18) + (fArr3[2] * f19);
        float[] fArr4 = fArr[2];
        return AbstractC21373b.m68577b(f21, f22, (f17 * fArr4[0]) + (f18 * fArr4[1]) + (f19 * fArr4[2]));
    }

    /* renamed from: p */
    public int m65945p() {
        return m65944o(C20624j.f60741k);
    }
}
