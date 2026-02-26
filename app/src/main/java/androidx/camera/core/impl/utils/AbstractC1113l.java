package androidx.camera.core.impl.utils;

import android.opengl.Matrix;

/* renamed from: androidx.camera.core.impl.utils.l */
/* loaded from: classes3.dex */
public abstract class AbstractC1113l {

    /* renamed from: a */
    public static final float[] f3927a = new float[16];

    /* renamed from: a */
    public static void m4394a(float[] fArr, float f11, float f12) {
        Matrix.translateM(fArr, 0, -f11, -f12, 0.0f);
    }

    /* renamed from: b */
    public static void m4395b(float[] fArr, float f11, float f12) {
        Matrix.translateM(fArr, 0, f11, f12, 0.0f);
    }

    /* renamed from: c */
    public static void m4396c(float[] fArr, float f11, float f12, float f13) {
        m4395b(fArr, f12, f13);
        Matrix.rotateM(fArr, 0, f11, 0.0f, 0.0f, 1.0f);
        m4394a(fArr, f12, f13);
    }

    /* renamed from: d */
    public static void m4397d(float[] fArr, float f11) {
        m4395b(fArr, 0.0f, f11);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        m4394a(fArr, 0.0f, f11);
    }
}
