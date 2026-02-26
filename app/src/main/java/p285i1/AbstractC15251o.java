package p285i1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.AbstractC1614i;
import java.util.HashMap;
import java.util.Map;

/* renamed from: i1.o */
/* loaded from: classes3.dex */
public abstract class AbstractC15251o {
    /* renamed from: a */
    public static Map m53147a(Rect rect, boolean z11, Rational rational, int i11, int i12, int i13, Map map) {
        AbstractC1614i.m7163b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        HashMap map2 = new HashMap();
        RectF rectF2 = new RectF(rect);
        for (Map.Entry entry : map.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF3 = new RectF(0.0f, 0.0f, ((AbstractC1070p2) entry.getValue()).mo4149e().getWidth(), ((AbstractC1070p2) entry.getValue()).mo4149e().getHeight());
            matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
            map2.put((UseCase) entry.getKey(), matrix);
            RectF rectF4 = new RectF();
            matrix.mapRect(rectF4, rectF3);
            rectF2.intersect(rectF4);
        }
        RectF rectFM53153g = m53153g(rectF2, ImageUtil.m4571f(i11, rational), i12, z11, i13, i11);
        HashMap map3 = new HashMap();
        RectF rectF5 = new RectF();
        Matrix matrix2 = new Matrix();
        for (Map.Entry entry2 : map2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix2);
            matrix2.mapRect(rectF5, rectFM53153g);
            Rect rect2 = new Rect();
            rectF5.round(rect2);
            map3.put((UseCase) entry2.getKey(), rect2);
        }
        return map3;
    }

    /* renamed from: b */
    public static RectF m53148b(boolean z11, int i11, RectF rectF, RectF rectF2) {
        boolean z12 = false;
        boolean z13 = i11 == 0 && !z11;
        boolean z14 = i11 == 90 && z11;
        if (z13 || z14) {
            return rectF2;
        }
        boolean z15 = i11 == 0 && z11;
        boolean z16 = i11 == 270 && !z11;
        if (z15 || z16) {
            return m53149c(rectF2, rectF.centerX());
        }
        boolean z17 = i11 == 90 && !z11;
        boolean z18 = i11 == 180 && z11;
        if (z17 || z18) {
            return m53150d(rectF2, rectF.centerY());
        }
        boolean z19 = i11 == 180 && !z11;
        if (i11 == 270 && z11) {
            z12 = true;
        }
        if (z19 || z12) {
            return m53149c(m53150d(rectF2, rectF.centerY()), rectF.centerX());
        }
        throw new IllegalArgumentException("Invalid argument: mirrored " + z11 + " rotation " + i11);
    }

    /* renamed from: c */
    public static RectF m53149c(RectF rectF, float f11) {
        return new RectF(m53151e(rectF.right, f11), rectF.top, m53151e(rectF.left, f11), rectF.bottom);
    }

    /* renamed from: d */
    public static RectF m53150d(RectF rectF, float f11) {
        return new RectF(rectF.left, m53152f(rectF.bottom, f11), rectF.right, m53152f(rectF.top, f11));
    }

    /* renamed from: e */
    public static float m53151e(float f11, float f12) {
        return (f12 + f12) - f11;
    }

    /* renamed from: f */
    public static float m53152f(float f11, float f12) {
        return (f12 + f12) - f11;
    }

    /* renamed from: g */
    public static RectF m53153g(RectF rectF, Rational rational, int i11, boolean z11, int i12, int i13) {
        if (i11 == 3) {
            return rectF;
        }
        Matrix matrix = new Matrix();
        RectF rectF2 = new RectF(0.0f, 0.0f, rational.getNumerator(), rational.getDenominator());
        if (i11 == 0) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.START);
        } else if (i11 == 1) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.CENTER);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("Unexpected scale type: " + i11);
            }
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.END);
        }
        RectF rectF3 = new RectF();
        matrix.mapRect(rectF3, rectF2);
        return m53148b(m53154h(z11, i12), i13, rectF, rectF3);
    }

    /* renamed from: h */
    public static boolean m53154h(boolean z11, int i11) {
        return z11 ^ (i11 == 1);
    }
}
