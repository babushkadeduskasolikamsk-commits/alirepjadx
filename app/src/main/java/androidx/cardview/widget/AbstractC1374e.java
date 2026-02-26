package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* renamed from: androidx.cardview.widget.e */
/* loaded from: classes3.dex */
public abstract class AbstractC1374e extends Drawable {

    /* renamed from: a */
    public static final double f4765a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    public static float m5463a(float f11, float f12, boolean z11) {
        return z11 ? (float) (f11 + ((1.0d - f4765a) * f12)) : f11;
    }

    /* renamed from: b */
    public static float m5464b(float f11, float f12, boolean z11) {
        return z11 ? (float) ((f11 * 1.5f) + ((1.0d - f4765a) * f12)) : f11 * 1.5f;
    }
}
