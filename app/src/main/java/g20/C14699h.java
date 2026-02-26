package g20;

import com.google.android.material.shape.C11022c;

/* renamed from: g20.h */
/* loaded from: classes5.dex */
public final class C14699h extends C14698g {

    /* renamed from: a */
    public final float f43569a;

    public C14699h(float f11) {
        this.f43569a = f11 - 0.001f;
    }

    @Override // g20.C14698g
    /* renamed from: a */
    public boolean mo51795a() {
        return true;
    }

    @Override // g20.C14698g
    /* renamed from: c */
    public void mo38122c(float f11, float f12, float f13, C11022c c11022c) {
        float fSqrt = (float) ((this.f43569a * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.f43569a, 2.0d) - Math.pow(fSqrt, 2.0d));
        c11022c.m39582n(f12 - fSqrt, ((float) (-((this.f43569a * Math.sqrt(2.0d)) - this.f43569a))) + fSqrt2);
        c11022c.m39581m(f12, (float) (-((this.f43569a * Math.sqrt(2.0d)) - this.f43569a)));
        c11022c.m39581m(f12 + fSqrt, ((float) (-((this.f43569a * Math.sqrt(2.0d)) - this.f43569a))) + fSqrt2);
    }
}
