package com.aliexpress.component.photopicker.crop;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* renamed from: com.aliexpress.component.photopicker.crop.e */
/* loaded from: classes4.dex */
public class C7912e {

    /* renamed from: a */
    public Bitmap f24362a;

    /* renamed from: b */
    public int f24363b;

    public C7912e(Bitmap bitmap, int i11) {
        this.f24362a = bitmap;
        this.f24363b = i11 % 360;
    }

    /* renamed from: a */
    public Bitmap m29764a() {
        return this.f24362a;
    }

    /* renamed from: b */
    public int m29765b() {
        if (this.f24362a == null) {
            return 0;
        }
        return m29769f() ? this.f24362a.getWidth() : this.f24362a.getHeight();
    }

    /* renamed from: c */
    public Matrix m29766c() {
        Matrix matrix = new Matrix();
        if (this.f24362a != null && this.f24363b != 0) {
            matrix.preTranslate(-(r1.getWidth() / 2), -(this.f24362a.getHeight() / 2));
            matrix.postRotate(this.f24363b);
            matrix.postTranslate(m29768e() / 2, m29765b() / 2);
        }
        return matrix;
    }

    /* renamed from: d */
    public int m29767d() {
        return this.f24363b;
    }

    /* renamed from: e */
    public int m29768e() {
        if (this.f24362a == null) {
            return 0;
        }
        return m29769f() ? this.f24362a.getHeight() : this.f24362a.getWidth();
    }

    /* renamed from: f */
    public boolean m29769f() {
        return (this.f24363b / 90) % 2 != 0;
    }

    /* renamed from: g */
    public void m29770g() {
        Bitmap bitmap = this.f24362a;
        if (bitmap != null) {
            bitmap.recycle();
            this.f24362a = null;
        }
    }

    /* renamed from: h */
    public void m29771h(Bitmap bitmap) {
        this.f24362a = bitmap;
    }

    /* renamed from: i */
    public void m29772i(int i11) {
        this.f24363b = i11;
    }
}
