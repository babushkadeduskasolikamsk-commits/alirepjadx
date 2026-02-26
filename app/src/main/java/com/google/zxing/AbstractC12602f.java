package com.google.zxing;

import s50.AbstractC21444a;

/* renamed from: com.google.zxing.f */
/* loaded from: classes5.dex */
public abstract class AbstractC12602f {

    /* renamed from: a */
    public final float f37760a;

    /* renamed from: b */
    public final float f37761b;

    public AbstractC12602f(float f11, float f12) {
        this.f37760a = f11;
        this.f37761b = f12;
    }

    /* renamed from: a */
    public static float m45744a(AbstractC12602f abstractC12602f, AbstractC12602f abstractC12602f2, AbstractC12602f abstractC12602f3) {
        float f11 = abstractC12602f2.f37760a;
        float f12 = abstractC12602f2.f37761b;
        return ((abstractC12602f3.f37760a - f11) * (abstractC12602f.f37761b - f12)) - ((abstractC12602f3.f37761b - f12) * (abstractC12602f.f37760a - f11));
    }

    /* renamed from: b */
    public static float m45745b(AbstractC12602f abstractC12602f, AbstractC12602f abstractC12602f2) {
        return AbstractC21444a.m68868a(abstractC12602f.f37760a, abstractC12602f.f37761b, abstractC12602f2.f37760a, abstractC12602f2.f37761b);
    }

    /* renamed from: e */
    public static void m45746e(AbstractC12602f[] abstractC12602fArr) {
        AbstractC12602f abstractC12602f;
        AbstractC12602f abstractC12602f2;
        AbstractC12602f abstractC12602f3;
        float fM45745b = m45745b(abstractC12602fArr[0], abstractC12602fArr[1]);
        float fM45745b2 = m45745b(abstractC12602fArr[1], abstractC12602fArr[2]);
        float fM45745b3 = m45745b(abstractC12602fArr[0], abstractC12602fArr[2]);
        if (fM45745b2 >= fM45745b && fM45745b2 >= fM45745b3) {
            abstractC12602f = abstractC12602fArr[0];
            abstractC12602f2 = abstractC12602fArr[1];
            abstractC12602f3 = abstractC12602fArr[2];
        } else if (fM45745b3 < fM45745b2 || fM45745b3 < fM45745b) {
            abstractC12602f = abstractC12602fArr[2];
            abstractC12602f2 = abstractC12602fArr[0];
            abstractC12602f3 = abstractC12602fArr[1];
        } else {
            abstractC12602f = abstractC12602fArr[1];
            abstractC12602f2 = abstractC12602fArr[0];
            abstractC12602f3 = abstractC12602fArr[2];
        }
        if (m45744a(abstractC12602f2, abstractC12602f, abstractC12602f3) < 0.0f) {
            AbstractC12602f abstractC12602f4 = abstractC12602f3;
            abstractC12602f3 = abstractC12602f2;
            abstractC12602f2 = abstractC12602f4;
        }
        abstractC12602fArr[0] = abstractC12602f2;
        abstractC12602fArr[1] = abstractC12602f;
        abstractC12602fArr[2] = abstractC12602f3;
    }

    /* renamed from: c */
    public final float m45747c() {
        return this.f37760a;
    }

    /* renamed from: d */
    public final float m45748d() {
        return this.f37761b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC12602f) {
            AbstractC12602f abstractC12602f = (AbstractC12602f) obj;
            if (this.f37760a == abstractC12602f.f37760a && this.f37761b == abstractC12602f.f37761b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f37760a) * 31) + Float.floatToIntBits(this.f37761b);
    }

    public final String toString() {
        return "(" + this.f37760a + ',' + this.f37761b + ')';
    }
}
