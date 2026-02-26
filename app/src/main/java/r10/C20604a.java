package r10;

import p695w2.AbstractC22626a;

/* renamed from: r10.a */
/* loaded from: classes5.dex */
public final class C20604a {

    /* renamed from: a */
    public final int f60701a;

    /* renamed from: b */
    public float f60702b;

    /* renamed from: c */
    public int f60703c;

    /* renamed from: d */
    public int f60704d;

    /* renamed from: e */
    public float f60705e;

    /* renamed from: f */
    public float f60706f;

    /* renamed from: g */
    public final int f60707g;

    /* renamed from: h */
    public final float f60708h;

    public C20604a(int i11, float f11, float f12, float f13, int i12, float f14, int i13, float f15, int i14, float f16) {
        this.f60701a = i11;
        this.f60702b = AbstractC22626a.m72047b(f11, f12, f13);
        this.f60703c = i12;
        this.f60705e = f14;
        this.f60704d = i13;
        this.f60706f = f15;
        this.f60707g = i14;
        m65905d(f16, f12, f13, f15);
        this.f60708h = m65904b(f15);
    }

    /* renamed from: c */
    public static C20604a m65902c(float f11, float f12, float f13, float f14, int[] iArr, float f15, int[] iArr2, float f16, int[] iArr3) {
        C20604a c20604a = null;
        int i11 = 1;
        for (int i12 : iArr3) {
            int length = iArr2.length;
            int i13 = 0;
            while (i13 < length) {
                int i14 = iArr2[i13];
                int length2 = iArr.length;
                int i15 = 0;
                while (i15 < length2) {
                    int i16 = length;
                    int i17 = i13;
                    int i18 = i11;
                    int i19 = length2;
                    int i21 = i15;
                    C20604a c20604a2 = new C20604a(i18, f12, f13, f14, iArr[i15], f15, i14, f16, i12, f11);
                    if (c20604a == null || c20604a2.f60708h < c20604a.f60708h) {
                        if (c20604a2.f60708h == 0.0f) {
                            return c20604a2;
                        }
                        c20604a = c20604a2;
                    }
                    int i22 = i18 + 1;
                    i15 = i21 + 1;
                    i13 = i17;
                    i11 = i22;
                    length = i16;
                    length2 = i19;
                }
                i13++;
                i11 = i11;
                length = length;
            }
        }
        return c20604a;
    }

    /* renamed from: a */
    public final float m65903a(float f11, int i11, float f12, int i12, int i13) {
        if (i11 <= 0) {
            f12 = 0.0f;
        }
        float f13 = i12 / 2.0f;
        return (f11 - ((i11 + f13) * f12)) / (i13 + f13);
    }

    /* renamed from: b */
    public final float m65904b(float f11) {
        if (m65908g()) {
            return Math.abs(f11 - this.f60706f) * this.f60701a;
        }
        return Float.MAX_VALUE;
    }

    /* renamed from: d */
    public final void m65905d(float f11, float f12, float f13, float f14) {
        float fM65907f = f11 - m65907f();
        int i11 = this.f60703c;
        if (i11 > 0 && fM65907f > 0.0f) {
            float f15 = this.f60702b;
            this.f60702b = f15 + Math.min(fM65907f / i11, f13 - f15);
        } else if (i11 > 0 && fM65907f < 0.0f) {
            float f16 = this.f60702b;
            this.f60702b = f16 + Math.max(fM65907f / i11, f12 - f16);
        }
        int i12 = this.f60703c;
        float f17 = i12 > 0 ? this.f60702b : 0.0f;
        this.f60702b = f17;
        float fM65903a = m65903a(f11, i12, f17, this.f60704d, this.f60707g);
        this.f60706f = fM65903a;
        float f18 = (this.f60702b + fM65903a) / 2.0f;
        this.f60705e = f18;
        int i13 = this.f60704d;
        if (i13 <= 0 || fM65903a == f14) {
            return;
        }
        float f19 = (f14 - fM65903a) * this.f60707g;
        float fMin = Math.min(Math.abs(f19), f18 * 0.1f * i13);
        if (f19 > 0.0f) {
            this.f60705e -= fMin / this.f60704d;
            this.f60706f += fMin / this.f60707g;
        } else {
            this.f60705e += fMin / this.f60704d;
            this.f60706f -= fMin / this.f60707g;
        }
    }

    /* renamed from: e */
    public int m65906e() {
        return this.f60703c + this.f60704d + this.f60707g;
    }

    /* renamed from: f */
    public final float m65907f() {
        return (this.f60706f * this.f60707g) + (this.f60705e * this.f60704d) + (this.f60702b * this.f60703c);
    }

    /* renamed from: g */
    public final boolean m65908g() {
        int i11 = this.f60707g;
        if (i11 <= 0 || this.f60703c <= 0 || this.f60704d <= 0) {
            return i11 <= 0 || this.f60703c <= 0 || this.f60706f > this.f60702b;
        }
        float f11 = this.f60706f;
        float f12 = this.f60705e;
        return f11 > f12 && f12 > this.f60702b;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f60701a + ", smallCount=" + this.f60703c + ", smallSize=" + this.f60702b + ", mediumCount=" + this.f60704d + ", mediumSize=" + this.f60705e + ", largeCount=" + this.f60707g + ", largeSize=" + this.f60706f + ", cost=" + this.f60708h + "]";
    }
}
