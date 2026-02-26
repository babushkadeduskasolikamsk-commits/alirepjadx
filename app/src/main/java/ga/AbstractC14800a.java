package ga;

import android.animation.ValueAnimator;
import android.os.Build;

/* renamed from: ga.a */
/* loaded from: classes4.dex */
public abstract class AbstractC14800a {
    /* renamed from: a */
    public static void m51974a(int i11) {
        if (i11 < 0 || i11 > 360) {
            throw new IllegalArgumentException(String.format("Illegal angle %d: must be >=0 and <=360", Integer.valueOf(i11)));
        }
    }

    /* renamed from: b */
    public static void m51975b(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("You must provide at least 1 color");
        }
    }

    /* renamed from: c */
    public static void m51976c(float f11, String str) {
        if (f11 < 0.0f) {
            throw new IllegalArgumentException(String.format("%s %f must be positive", str, Float.valueOf(f11)));
        }
    }

    /* renamed from: d */
    public static void m51977d(float f11) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("Speed must be >= 0");
        }
    }

    /* renamed from: e */
    public static float m51978e(ValueAnimator valueAnimator) {
        if (Build.VERSION.SDK_INT >= 23) {
            return valueAnimator.getAnimatedFraction();
        }
        return valueAnimator.getInterpolator().getInterpolation(Math.min(valueAnimator.getDuration() > 0 ? valueAnimator.getCurrentPlayTime() / valueAnimator.getDuration() : 0.0f, 1.0f));
    }
}
