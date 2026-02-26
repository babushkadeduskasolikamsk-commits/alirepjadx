package p422n3;

import android.view.animation.Interpolator;

/* renamed from: n3.d */
/* loaded from: classes.dex */
public abstract class AbstractInterpolatorC19372d implements Interpolator {

    /* renamed from: a */
    public final float[] f56776a;

    /* renamed from: b */
    public final float f56777b;

    public AbstractInterpolatorC19372d(float[] fArr) {
        this.f56776a = fArr;
        this.f56777b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        if (f11 >= 1.0f) {
            return 1.0f;
        }
        if (f11 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f56776a;
        int iMin = Math.min((int) ((fArr.length - 1) * f11), fArr.length - 2);
        float f12 = this.f56777b;
        float f13 = (f11 - (iMin * f12)) / f12;
        float[] fArr2 = this.f56776a;
        float f14 = fArr2[iMin];
        return f14 + (f13 * (fArr2[iMin + 1] - f14));
    }
}
