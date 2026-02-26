package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.utils.AbstractC1096c;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.view.PreviewView;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.camera.view.b */
/* loaded from: classes3.dex */
public final class C1364b {

    /* renamed from: i */
    public static final PreviewView.ScaleType f4705i = PreviewView.ScaleType.FILL_CENTER;

    /* renamed from: a */
    public Size f4706a;

    /* renamed from: b */
    public Rect f4707b;

    /* renamed from: c */
    public int f4708c;

    /* renamed from: d */
    public Matrix f4709d;

    /* renamed from: e */
    public int f4710e;

    /* renamed from: f */
    public boolean f4711f;

    /* renamed from: g */
    public boolean f4712g;

    /* renamed from: h */
    public PreviewView.ScaleType f4713h = f4705i;

    /* renamed from: androidx.camera.view.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4714a;

        static {
            int[] iArr = new int[PreviewView.ScaleType.values().length];
            f4714a = iArr;
            try {
                iArr[PreviewView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4714a[PreviewView.ScaleType.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4714a[PreviewView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4714a[PreviewView.ScaleType.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4714a[PreviewView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4714a[PreviewView.ScaleType.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: b */
    public static RectF m5369b(RectF rectF, float f11) {
        float f12 = f11 + f11;
        return new RectF(f12 - rectF.right, rectF.top, f12 - rectF.left, rectF.bottom);
    }

    /* renamed from: p */
    public static void m5370p(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.ScaleType scaleType) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.f4714a[scaleType.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                AbstractC0967c1.m3808c("PreviewTransform", "Unexpected crop rect: " + scaleType);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (scaleType == PreviewView.ScaleType.FIT_CENTER || scaleType == PreviewView.ScaleType.FIT_START || scaleType == PreviewView.ScaleType.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    /* renamed from: a */
    public Bitmap m5371a(Bitmap bitmap, Size size, int i11) {
        if (!m5382m()) {
            return bitmap;
        }
        Matrix matrixM5380k = m5380k();
        RectF rectFM5381l = m5381l(size, i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixM5380k);
        matrix.postScale(rectFM5381l.width() / this.f4706a.getWidth(), rectFM5381l.height() / this.f4706a.getHeight());
        matrix.postTranslate(rectFM5381l.left, rectFM5381l.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    /* renamed from: c */
    public Matrix m5372c(Size size, int i11, Rect rect) {
        if (!m5382m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        m5377h(size, i11).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    /* renamed from: d */
    public RectF m5373d(Size size, int i11) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeM5375f = m5375f();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeM5375f.getWidth(), sizeM5375f.getHeight());
        Matrix matrix = new Matrix();
        m5370p(matrix, rectF2, rectF, this.f4713h);
        matrix.mapRect(rectF2);
        return i11 == 1 ? m5369b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    /* renamed from: e */
    public final int m5374e() {
        return !this.f4712g ? this.f4708c : -AbstractC1096c.m4321b(this.f4710e);
    }

    /* renamed from: f */
    public final Size m5375f() {
        return AbstractC1117p.m4413i(this.f4708c) ? new Size(this.f4707b.height(), this.f4707b.width()) : new Size(this.f4707b.width(), this.f4707b.height());
    }

    /* renamed from: g */
    public PreviewView.ScaleType m5376g() {
        return this.f4713h;
    }

    /* renamed from: h */
    public Matrix m5377h(Size size, int i11) {
        if (!m5382m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.f4709d);
        matrix.postConcat(m5379j(size, i11));
        return matrix;
    }

    /* renamed from: i */
    public Rect m5378i() {
        return this.f4707b;
    }

    /* renamed from: j */
    public Matrix m5379j(Size size, int i11) {
        AbstractC1614i.m7170i(m5382m());
        Matrix matrixM4408d = AbstractC1117p.m4408d(new RectF(this.f4707b), m5383n(size) ? new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()) : m5373d(size, i11), this.f4708c);
        if (this.f4711f && this.f4712g) {
            if (AbstractC1117p.m4413i(this.f4708c)) {
                matrixM4408d.preScale(1.0f, -1.0f, this.f4707b.centerX(), this.f4707b.centerY());
                return matrixM4408d;
            }
            matrixM4408d.preScale(-1.0f, 1.0f, this.f4707b.centerX(), this.f4707b.centerY());
        }
        return matrixM4408d;
    }

    /* renamed from: k */
    public Matrix m5380k() {
        AbstractC1614i.m7170i(m5382m());
        RectF rectF = new RectF(0.0f, 0.0f, this.f4706a.getWidth(), this.f4706a.getHeight());
        return AbstractC1117p.m4408d(rectF, rectF, m5374e());
    }

    /* renamed from: l */
    public final RectF m5381l(Size size, int i11) {
        AbstractC1614i.m7170i(m5382m());
        Matrix matrixM5379j = m5379j(size, i11);
        RectF rectF = new RectF(0.0f, 0.0f, this.f4706a.getWidth(), this.f4706a.getHeight());
        matrixM5379j.mapRect(rectF);
        return rectF;
    }

    /* renamed from: m */
    public final boolean m5382m() {
        return (this.f4707b == null || this.f4706a == null || !(!this.f4712g || this.f4710e != -1)) ? false : true;
    }

    /* renamed from: n */
    public boolean m5383n(Size size) {
        return AbstractC1117p.m4415k(size, true, m5375f(), false);
    }

    /* renamed from: o */
    public void m5384o(int i11, int i12) {
        if (this.f4712g) {
            this.f4708c = i11;
            this.f4710e = i12;
        }
    }

    /* renamed from: q */
    public void m5385q(PreviewView.ScaleType scaleType) {
        this.f4713h = scaleType;
    }

    /* renamed from: r */
    public void m5386r(SurfaceRequest.AbstractC0953f abstractC0953f, Size size, boolean z11) {
        AbstractC0967c1.m3806a("PreviewTransform", "Transformation info set: " + abstractC0953f + " " + size + " " + z11);
        this.f4707b = abstractC0953f.mo3726a();
        this.f4708c = abstractC0953f.mo3727b();
        this.f4710e = abstractC0953f.mo3729d();
        this.f4706a = size;
        this.f4711f = z11;
        this.f4712g = abstractC0953f.mo3730e();
        this.f4709d = abstractC0953f.mo3728c();
    }

    /* renamed from: s */
    public void m5387s(Size size, int i11, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            AbstractC0967c1.m3817l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (m5382m()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(m5380k());
            } else {
                Display display = view.getDisplay();
                boolean z11 = false;
                boolean z12 = (!this.f4712g || display == null || display.getRotation() == this.f4710e) ? false : true;
                if (!this.f4712g && m5374e() != 0) {
                    z11 = true;
                }
                if (z12 || z11) {
                    AbstractC0967c1.m3808c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFM5381l = m5381l(size, i11);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFM5381l.width() / this.f4706a.getWidth());
            view.setScaleY(rectFM5381l.height() / this.f4706a.getHeight());
            view.setTranslationX(rectFM5381l.left - view.getLeft());
            view.setTranslationY(rectFM5381l.top - view.getTop());
        }
    }
}
