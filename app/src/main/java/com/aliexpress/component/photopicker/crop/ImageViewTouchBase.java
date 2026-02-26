package com.aliexpress.component.photopicker.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.ImageView;

/* loaded from: classes4.dex */
abstract class ImageViewTouchBase extends ImageView {

    /* renamed from: a */
    public Matrix f24341a;

    /* renamed from: b */
    public Matrix f24342b;

    /* renamed from: c */
    public final Matrix f24343c;

    /* renamed from: d */
    public final float[] f24344d;

    /* renamed from: e */
    public final C7912e f24345e;

    /* renamed from: f */
    public int f24346f;

    /* renamed from: g */
    public int f24347g;

    /* renamed from: h */
    public float f24348h;

    /* renamed from: i */
    public Runnable f24349i;

    /* renamed from: j */
    public Handler f24350j;

    /* renamed from: k */
    public InterfaceC7907b f24351k;

    /* renamed from: com.aliexpress.component.photopicker.crop.ImageViewTouchBase$a */
    public class RunnableC7906a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C7912e f24352a;

        /* renamed from: b */
        public final /* synthetic */ boolean f24353b;

        public RunnableC7906a(C7912e c7912e, boolean z11) {
            this.f24352a = c7912e;
            this.f24353b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageViewTouchBase.this.mo29714m(this.f24352a, this.f24353b);
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.crop.ImageViewTouchBase$b */
    public interface InterfaceC7907b {
        /* renamed from: a */
        void mo29707a(Bitmap bitmap);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24341a = new Matrix();
        this.f24342b = new Matrix();
        this.f24343c = new Matrix();
        this.f24344d = new float[9];
        this.f24345e = new C7912e(null, 0);
        this.f24346f = -1;
        this.f24347g = -1;
        this.f24350j = new Handler();
        m29744i();
    }

    /* renamed from: a */
    public float m29737a() {
        if (this.f24345e.m29764a() == null) {
            return 1.0f;
        }
        return Math.max(this.f24345e.m29768e() / this.f24346f, this.f24345e.m29765b() / this.f24347g) * 4.0f;
    }

    /* renamed from: b */
    public void m29738b() {
        if (this.f24345e.m29764a() == null) {
            return;
        }
        Matrix imageViewMatrix = getImageViewMatrix();
        RectF rectF = new RectF(0.0f, 0.0f, r0.getWidth(), r0.getHeight());
        imageViewMatrix.mapRect(rectF);
        float fHeight = rectF.height();
        mo29712j(m29739c(rectF, rectF.width(), 0.0f), m29740d(rectF, fHeight, 0.0f));
        setImageMatrix(getImageViewMatrix());
    }

    /* renamed from: c */
    public final float m29739c(RectF rectF, float f11, float f12) {
        float width = getWidth();
        if (f11 < width) {
            return ((width - f11) / 2.0f) - rectF.left;
        }
        float f13 = rectF.left;
        if (f13 > 0.0f) {
            return -f13;
        }
        float f14 = rectF.right;
        return f14 < width ? width - f14 : f12;
    }

    /* renamed from: d */
    public final float m29740d(RectF rectF, float f11, float f12) {
        float height = getHeight();
        if (f11 < height) {
            return ((height - f11) / 2.0f) - rectF.top;
        }
        float f13 = rectF.top;
        return f13 > 0.0f ? -f13 : rectF.bottom < height ? getHeight() - rectF.bottom : f12;
    }

    /* renamed from: e */
    public void mo29711e() {
        mo29713l(null, true);
    }

    /* renamed from: f */
    public final void m29741f(C7912e c7912e, Matrix matrix, boolean z11) {
        float width = getWidth();
        float height = getHeight();
        float fM29768e = c7912e.m29768e();
        float fM29765b = c7912e.m29765b();
        matrix.reset();
        float fMin = Math.min(Math.min(width / fM29768e, 3.0f), Math.min(height / fM29765b, 3.0f));
        if (z11) {
            matrix.postConcat(c7912e.m29766c());
        }
        matrix.postScale(fMin, fMin);
        matrix.postTranslate((width - (fM29768e * fMin)) / 2.0f, (height - (fM29765b * fMin)) / 2.0f);
    }

    /* renamed from: g */
    public float m29742g(Matrix matrix) {
        return m29743h(matrix, 0);
    }

    public Matrix getImageViewMatrix() {
        this.f24343c.set(this.f24341a);
        this.f24343c.postConcat(this.f24342b);
        return this.f24343c;
    }

    public float getScale() {
        return m29742g(this.f24342b);
    }

    public Matrix getUnrotatedMatrix() {
        Matrix matrix = new Matrix();
        m29741f(this.f24345e, matrix, false);
        matrix.postConcat(this.f24342b);
        return matrix;
    }

    /* renamed from: h */
    public float m29743h(Matrix matrix, int i11) {
        matrix.getValues(this.f24344d);
        return this.f24344d[i11];
    }

    /* renamed from: i */
    public final void m29744i() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: j */
    public void mo29712j(float f11, float f12) {
        this.f24342b.postTranslate(f11, f12);
    }

    /* renamed from: k */
    public final void m29745k(Bitmap bitmap, int i11) {
        InterfaceC7907b interfaceC7907b;
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setDither(true);
        }
        Bitmap bitmapM29764a = this.f24345e.m29764a();
        this.f24345e.m29771h(bitmap);
        this.f24345e.m29772i(i11);
        if (bitmapM29764a == null || bitmapM29764a == bitmap || (interfaceC7907b = this.f24351k) == null) {
            return;
        }
        interfaceC7907b.mo29707a(bitmapM29764a);
    }

    /* renamed from: l */
    public void mo29713l(Bitmap bitmap, boolean z11) {
        mo29714m(new C7912e(bitmap, 0), z11);
    }

    /* renamed from: m */
    public void mo29714m(C7912e c7912e, boolean z11) {
        if (getWidth() <= 0) {
            this.f24349i = new RunnableC7906a(c7912e, z11);
            return;
        }
        if (c7912e.m29764a() != null) {
            m29741f(c7912e, this.f24341a, true);
            m29745k(c7912e.m29764a(), c7912e.m29767d());
        } else {
            this.f24341a.reset();
            setImageBitmap(null);
        }
        if (z11) {
            this.f24342b.reset();
        }
        setImageMatrix(getImageViewMatrix());
        this.f24348h = m29737a();
    }

    /* renamed from: n */
    public void m29746n(float f11) {
        mo29715o(f11, getWidth() / 2.0f, getHeight() / 2.0f);
    }

    /* renamed from: o */
    public void mo29715o(float f11, float f12, float f13) {
        float f14 = this.f24348h;
        if (f11 > f14) {
            f11 = f14;
        }
        float scale = f11 / getScale();
        this.f24342b.postScale(scale, scale, f12, f13);
        setImageMatrix(getImageViewMatrix());
        m29738b();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i11, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (i11 != 4 || !keyEvent.isTracking() || keyEvent.isCanceled() || getScale() <= 1.0f) {
            return super.onKeyUp(i11, keyEvent);
        }
        m29746n(1.0f);
        return true;
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f24346f = i13 - i11;
        this.f24347g = i14 - i12;
        Runnable runnable = this.f24349i;
        if (runnable != null) {
            this.f24349i = null;
            runnable.run();
        }
        if (this.f24345e.m29764a() != null) {
            m29741f(this.f24345e, this.f24341a, true);
            setImageMatrix(getImageViewMatrix());
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m29745k(bitmap, 0);
    }

    public void setRecycler(InterfaceC7907b interfaceC7907b) {
        this.f24351k = interfaceC7907b;
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24341a = new Matrix();
        this.f24342b = new Matrix();
        this.f24343c = new Matrix();
        this.f24344d = new float[9];
        this.f24345e = new C7912e(null, 0);
        this.f24346f = -1;
        this.f24347g = -1;
        this.f24350j = new Handler();
        m29744i();
    }
}
