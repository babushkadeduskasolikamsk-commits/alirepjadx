package p030b2;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.AbstractC0986h1;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.view.C1364b;

/* renamed from: b2.v */
/* loaded from: classes3.dex */
public class C3273v extends AbstractC0986h1 {

    /* renamed from: e */
    public static final PointF f11682e = new PointF(2.0f, 2.0f);

    /* renamed from: b */
    public final C1364b f11683b;

    /* renamed from: c */
    public Rect f11684c = null;

    /* renamed from: d */
    public Matrix f11685d;

    public C3273v(C1364b c1364b) {
        this.f11683b = c1364b;
    }

    @Override // androidx.camera.core.AbstractC0986h1
    /* renamed from: a */
    public PointF mo3863a(float f11, float f12) {
        float[] fArr = {f11, f12};
        synchronized (this) {
            try {
                Matrix matrix = this.f11685d;
                if (matrix == null) {
                    return f11682e;
                }
                matrix.mapPoints(fArr);
                return new PointF(fArr[0], fArr[1]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void m14910f(Size size, int i11) {
        Rect rect;
        AbstractC1116o.m4401a();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.f11684c) != null) {
                    this.f11685d = this.f11683b.m5372c(size, i11, rect);
                    return;
                }
                this.f11685d = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public void m14911g(Rect rect) {
        m3866e(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.f11684c = rect;
        }
    }
}
