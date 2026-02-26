package androidx.core.util;

import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class TypedValueCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface ComplexDimensionUnit {
    }

    /* renamed from: androidx.core.util.TypedValueCompat$a */
    /* loaded from: classes3.dex */
    public static class C1605a {
        /* renamed from: a */
        public static float m7142a(int i11, float f11, DisplayMetrics displayMetrics) {
            return TypedValue.deriveDimension(i11, f11, displayMetrics);
        }
    }

    /* renamed from: a */
    public static float m7139a(int i11, float f11, DisplayMetrics displayMetrics) {
        float f12;
        float f13;
        if (Build.VERSION.SDK_INT >= 34) {
            return C1605a.m7142a(i11, f11, displayMetrics);
        }
        if (i11 == 0) {
            return f11;
        }
        if (i11 == 1) {
            float f14 = displayMetrics.density;
            if (f14 == 0.0f) {
                return 0.0f;
            }
            return f11 / f14;
        }
        if (i11 == 2) {
            float f15 = displayMetrics.scaledDensity;
            if (f15 == 0.0f) {
                return 0.0f;
            }
            return f11 / f15;
        }
        if (i11 == 3) {
            float f16 = displayMetrics.xdpi;
            if (f16 == 0.0f) {
                return 0.0f;
            }
            f12 = f11 / f16;
            f13 = 0.013888889f;
        } else {
            if (i11 == 4) {
                float f17 = displayMetrics.xdpi;
                if (f17 == 0.0f) {
                    return 0.0f;
                }
                return f11 / f17;
            }
            if (i11 != 5) {
                throw new IllegalArgumentException("Invalid unitToConvertTo " + i11);
            }
            float f18 = displayMetrics.xdpi;
            if (f18 == 0.0f) {
                return 0.0f;
            }
            f12 = f11 / f18;
            f13 = 0.03937008f;
        }
        return f12 / f13;
    }

    /* renamed from: b */
    public static int m7140b(int i11) {
        return i11 & 15;
    }

    /* renamed from: c */
    public static float m7141c(float f11, DisplayMetrics displayMetrics) {
        return m7139a(1, f11, displayMetrics);
    }
}
