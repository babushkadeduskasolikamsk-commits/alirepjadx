package com.airbnb.lottie;

import android.graphics.Bitmap;

/* renamed from: com.airbnb.lottie.i0 */
/* loaded from: classes3.dex */
public class C3984i0 {

    /* renamed from: a */
    public final int f13461a;

    /* renamed from: b */
    public final int f13462b;

    /* renamed from: c */
    public final String f13463c;

    /* renamed from: d */
    public final String f13464d;

    /* renamed from: e */
    public final String f13465e;

    /* renamed from: f */
    public Bitmap f13466f;

    public C3984i0(int i11, int i12, String str, String str2, String str3) {
        this.f13461a = i11;
        this.f13462b = i12;
        this.f13463c = str;
        this.f13464d = str2;
        this.f13465e = str3;
    }

    /* renamed from: a */
    public C3984i0 m16706a(float f11) {
        C3984i0 c3984i0 = new C3984i0((int) (this.f13461a * f11), (int) (this.f13462b * f11), this.f13463c, this.f13464d, this.f13465e);
        Bitmap bitmap = this.f13466f;
        if (bitmap != null) {
            c3984i0.m16712g(Bitmap.createScaledBitmap(bitmap, c3984i0.f13461a, c3984i0.f13462b, true));
        }
        return c3984i0;
    }

    /* renamed from: b */
    public Bitmap m16707b() {
        return this.f13466f;
    }

    /* renamed from: c */
    public String m16708c() {
        return this.f13464d;
    }

    /* renamed from: d */
    public int m16709d() {
        return this.f13462b;
    }

    /* renamed from: e */
    public String m16710e() {
        return this.f13463c;
    }

    /* renamed from: f */
    public int m16711f() {
        return this.f13461a;
    }

    /* renamed from: g */
    public void m16712g(Bitmap bitmap) {
        this.f13466f = bitmap;
    }
}
