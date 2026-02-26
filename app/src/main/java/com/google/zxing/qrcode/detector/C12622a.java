package com.google.zxing.qrcode.detector;

import com.google.zxing.AbstractC12602f;

/* renamed from: com.google.zxing.qrcode.detector.a */
/* loaded from: classes5.dex */
public final class C12622a extends AbstractC12602f {

    /* renamed from: c */
    public final float f37793c;

    public C12622a(float f11, float f12, float f13) {
        super(f11, f12);
        this.f37793c = f13;
    }

    /* renamed from: f */
    public boolean m45806f(float f11, float f12, float f13) {
        if (Math.abs(f12 - m45748d()) > f11 || Math.abs(f13 - m45747c()) > f11) {
            return false;
        }
        float fAbs = Math.abs(f11 - this.f37793c);
        return fAbs <= 1.0f || fAbs <= this.f37793c;
    }

    /* renamed from: g */
    public C12622a m45807g(float f11, float f12, float f13) {
        return new C12622a((m45747c() + f12) / 2.0f, (m45748d() + f11) / 2.0f, (this.f37793c + f13) / 2.0f);
    }
}
