package androidx.camera.core.impl.utils;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.core.util.AbstractC1614i;
import java.util.Locale;

/* renamed from: androidx.camera.core.impl.utils.p */
/* loaded from: classes3.dex */
public abstract class AbstractC1117p {

    /* renamed from: a */
    public static final RectF f3928a = new RectF(-1.0f, -1.0f, 1.0f, 1.0f);

    /* renamed from: a */
    public static float m4405a(float f11, float f12, float f13, float f14) {
        float f15 = (f11 * f13) + (f12 * f14);
        float f16 = (f11 * f14) - (f12 * f13);
        double dSqrt = Math.sqrt((f11 * f11) + (f12 * f12)) * Math.sqrt((f13 * f13) + (f14 * f14));
        return (float) Math.toDegrees(Math.atan2(f16 / dSqrt, f15 / dSqrt));
    }

    /* renamed from: b */
    public static Matrix m4406b(Rect rect) {
        return m4407c(new RectF(rect));
    }

    /* renamed from: c */
    public static Matrix m4407c(RectF rectF) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(f3928a, rectF, Matrix.ScaleToFit.FILL);
        return matrix;
    }

    /* renamed from: d */
    public static Matrix m4408d(RectF rectF, RectF rectF2, int i11) {
        return m4409e(rectF, rectF2, i11, false);
    }

    /* renamed from: e */
    public static Matrix m4409e(RectF rectF, RectF rectF2, int i11, boolean z11) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(rectF, f3928a, Matrix.ScaleToFit.FILL);
        matrix.postRotate(i11);
        if (z11) {
            matrix.postScale(-1.0f, 1.0f);
        }
        matrix.postConcat(m4407c(rectF2));
        return matrix;
    }

    /* renamed from: f */
    public static Size m4410f(Rect rect, int i11) {
        return m4420p(m4417m(rect), i11);
    }

    /* renamed from: g */
    public static int m4411g(Matrix matrix) {
        matrix.getValues(new float[9]);
        return m4426v((int) Math.round(Math.atan2(r0[3], r0[0]) * 57.29577951308232d));
    }

    /* renamed from: h */
    public static boolean m4412h(Rect rect, Size size) {
        return (rect.left == 0 && rect.top == 0 && rect.width() == size.getWidth() && rect.height() == size.getHeight()) ? false : true;
    }

    /* renamed from: i */
    public static boolean m4413i(int i11) {
        if (i11 == 90 || i11 == 270) {
            return true;
        }
        if (i11 == 0 || i11 == 180) {
            return false;
        }
        throw new IllegalArgumentException("Invalid rotation degrees: " + i11);
    }

    /* renamed from: j */
    public static boolean m4414j(Size size, Size size2) {
        return m4415k(size, false, size2, false);
    }

    /* renamed from: k */
    public static boolean m4415k(Size size, boolean z11, Size size2, boolean z12) {
        float width;
        float width2;
        float width3;
        float width4;
        if (z11) {
            width = size.getWidth() / size.getHeight();
            width2 = width;
        } else {
            width = (size.getWidth() + 1.0f) / (size.getHeight() - 1.0f);
            width2 = (size.getWidth() - 1.0f) / (size.getHeight() + 1.0f);
        }
        if (z12) {
            width3 = size2.getWidth() / size2.getHeight();
            width4 = width3;
        } else {
            width3 = (size2.getWidth() - 1.0f) / (size2.getHeight() + 1.0f);
            width4 = (size2.getWidth() + 1.0f) / (size2.getHeight() - 1.0f);
        }
        return width >= width3 && width4 >= width2;
    }

    /* renamed from: l */
    public static boolean m4416l(Matrix matrix) {
        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
        matrix.mapVectors(fArr);
        return m4405a(fArr[0], fArr[1], fArr[2], fArr[3]) > 0.0f;
    }

    /* renamed from: m */
    public static Size m4417m(Rect rect) {
        return new Size(rect.width(), rect.height());
    }

    /* renamed from: n */
    public static String m4418n(Rect rect) {
        return String.format(Locale.US, "%s(%dx%d)", rect, Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
    }

    /* renamed from: o */
    public static Size m4419o(Size size) {
        return new Size(size.getHeight(), size.getWidth());
    }

    /* renamed from: p */
    public static Size m4420p(Size size, int i11) {
        AbstractC1614i.m7163b(i11 % 90 == 0, "Invalid rotation degrees: " + i11);
        return m4413i(m4426v(i11)) ? m4419o(size) : size;
    }

    /* renamed from: q */
    public static Rect m4421q(Size size) {
        return m4422r(size, 0, 0);
    }

    /* renamed from: r */
    public static Rect m4422r(Size size, int i11, int i12) {
        return new Rect(i11, i12, size.getWidth() + i11, size.getHeight() + i12);
    }

    /* renamed from: s */
    public static RectF m4423s(Size size) {
        return m4424t(size, 0, 0);
    }

    /* renamed from: t */
    public static RectF m4424t(Size size, int i11, int i12) {
        return new RectF(i11, i12, i11 + size.getWidth(), i12 + size.getHeight());
    }

    /* renamed from: u */
    public static Matrix m4425u(Matrix matrix, Rect rect) {
        Matrix matrix2 = new Matrix(matrix);
        matrix2.postTranslate(-rect.left, -rect.top);
        return matrix2;
    }

    /* renamed from: v */
    public static int m4426v(int i11) {
        return ((i11 % 360) + 360) % 360;
    }
}
