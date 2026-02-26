package l10;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* renamed from: l10.f */
/* loaded from: classes5.dex */
public abstract class AbstractC18839f implements TypeEvaluator {

    /* renamed from: a */
    public final float[] f54921a = new float[9];

    /* renamed from: b */
    public final float[] f54922b = new float[9];

    /* renamed from: c */
    public final Matrix f54923c = new Matrix();

    /* renamed from: a */
    public Matrix mo38928a(float f11, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f54921a);
        matrix2.getValues(this.f54922b);
        for (int i11 = 0; i11 < 9; i11++) {
            float[] fArr = this.f54922b;
            float f12 = fArr[i11];
            float f13 = this.f54921a[i11];
            fArr[i11] = f13 + ((f12 - f13) * f11);
        }
        this.f54923c.setValues(this.f54922b);
        return this.f54923c;
    }
}
