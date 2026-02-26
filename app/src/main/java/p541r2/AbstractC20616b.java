package p541r2;

import android.graphics.Color;
import com.p125uc.webview.export.extension.UCExtension;
import p598s2.AbstractC21373b;

/* renamed from: r2.b */
/* loaded from: classes3.dex */
public abstract class AbstractC20616b {

    /* renamed from: a */
    public static final float[][] f60727a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b */
    public static final float[][] f60728b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c */
    public static final float[] f60729c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d */
    public static final float[][] f60730d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* renamed from: a */
    public static int m65946a(float f11) {
        if (f11 < 1.0f) {
            return UCExtension.EXTEND_INPUT_TYPE_MASK;
        }
        if (f11 > 99.0f) {
            return -1;
        }
        float f12 = (f11 + 16.0f) / 116.0f;
        float f13 = f11 > 8.0f ? f12 * f12 * f12 : f11 / 903.2963f;
        float f14 = f12 * f12 * f12;
        boolean z11 = f14 > 0.008856452f;
        float f15 = z11 ? f14 : ((f12 * 116.0f) - 16.0f) / 903.2963f;
        if (!z11) {
            f14 = ((f12 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f60729c;
        return AbstractC21373b.m68577b(f15 * fArr[0], f13 * fArr[1], f14 * fArr[2]);
    }

    /* renamed from: b */
    public static float m65947b(int i11) {
        return m65948c(m65952g(i11));
    }

    /* renamed from: c */
    public static float m65948c(float f11) {
        float f12 = f11 / 100.0f;
        return f12 <= 0.008856452f ? f12 * 903.2963f : (((float) Math.cbrt(f12)) * 116.0f) - 16.0f;
    }

    /* renamed from: d */
    public static float m65949d(float f11, float f12, float f13) {
        return f11 + ((f12 - f11) * f13);
    }

    /* renamed from: e */
    public static float m65950e(int i11) {
        float f11 = i11 / 255.0f;
        return (f11 <= 0.04045f ? f11 / 12.92f : (float) Math.pow((f11 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* renamed from: f */
    public static void m65951f(int i11, float[] fArr) {
        float fM65950e = m65950e(Color.red(i11));
        float fM65950e2 = m65950e(Color.green(i11));
        float fM65950e3 = m65950e(Color.blue(i11));
        float[][] fArr2 = f60730d;
        float[] fArr3 = fArr2[0];
        fArr[0] = (fArr3[0] * fM65950e) + (fArr3[1] * fM65950e2) + (fArr3[2] * fM65950e3);
        float[] fArr4 = fArr2[1];
        fArr[1] = (fArr4[0] * fM65950e) + (fArr4[1] * fM65950e2) + (fArr4[2] * fM65950e3);
        float[] fArr5 = fArr2[2];
        fArr[2] = (fM65950e * fArr5[0]) + (fM65950e2 * fArr5[1]) + (fM65950e3 * fArr5[2]);
    }

    /* renamed from: g */
    public static float m65952g(int i11) {
        float fM65950e = m65950e(Color.red(i11));
        float fM65950e2 = m65950e(Color.green(i11));
        float fM65950e3 = m65950e(Color.blue(i11));
        float[] fArr = f60730d[1];
        return (fM65950e * fArr[0]) + (fM65950e2 * fArr[1]) + (fM65950e3 * fArr[2]);
    }

    /* renamed from: h */
    public static float m65953h(float f11) {
        return (f11 > 8.0f ? (float) Math.pow((f11 + 16.0d) / 116.0d, 3.0d) : f11 / 903.2963f) * 100.0f;
    }
}
