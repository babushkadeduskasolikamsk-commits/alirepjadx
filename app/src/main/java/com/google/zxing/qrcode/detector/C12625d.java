package com.google.zxing.qrcode.detector;

import com.google.zxing.AbstractC12602f;

/* renamed from: com.google.zxing.qrcode.detector.d */
/* loaded from: classes5.dex */
public final class C12625d extends AbstractC12602f {

    /* renamed from: c */
    public final float f37803c;

    /* renamed from: d */
    public final int f37804d;

    public C12625d(float f11, float f12, float f13) {
        this(f11, f12, f13, 1);
    }

    /* renamed from: f */
    public boolean m45823f(float f11, float f12, float f13) {
        if (Math.abs(f12 - m45748d()) > f11 || Math.abs(f13 - m45747c()) > f11) {
            return false;
        }
        float fAbs = Math.abs(f11 - this.f37803c);
        return fAbs <= 1.0f || fAbs <= this.f37803c;
    }

    /* renamed from: g */
    public C12625d m45824g(float f11, float f12, float f13) {
        int i11 = this.f37804d;
        int i12 = i11 + 1;
        float fM45747c = (i11 * m45747c()) + f12;
        float f14 = i12;
        return new C12625d(fM45747c / f14, ((this.f37804d * m45748d()) + f11) / f14, ((this.f37804d * this.f37803c) + f13) / f14, i12);
    }

    /* renamed from: h */
    public int m45825h() {
        return this.f37804d;
    }

    /* renamed from: i */
    public float m45826i() {
        return this.f37803c;
    }

    public C12625d(float f11, float f12, float f13, int i11) {
        super(f11, f12);
        this.f37803c = f13;
        this.f37804d = i11;
    }
}
