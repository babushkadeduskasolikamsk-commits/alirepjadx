package androidx.core.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import androidx.annotation.DoNotInline;

/* renamed from: androidx.core.widget.d */
/* loaded from: classes.dex */
public abstract class AbstractC1727d {

    /* renamed from: androidx.core.widget.d$a */
    /* loaded from: classes3.dex */
    public static class a {
        @DoNotInline
        /* renamed from: a */
        public static void m7885a(EdgeEffect edgeEffect, float f11, float f12) {
            edgeEffect.onPull(f11, f12);
        }
    }

    /* renamed from: androidx.core.widget.d$b */
    public static class b {
        @DoNotInline
        /* renamed from: a */
        public static EdgeEffect m7886a(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }

        @DoNotInline
        /* renamed from: b */
        public static float m7887b(EdgeEffect edgeEffect) {
            try {
                return edgeEffect.getDistance();
            } catch (Throwable unused) {
                return 0.0f;
            }
        }

        @DoNotInline
        /* renamed from: c */
        public static float m7888c(EdgeEffect edgeEffect, float f11, float f12) {
            try {
                return edgeEffect.onPullDistance(f11, f12);
            } catch (Throwable unused) {
                edgeEffect.onPull(f11, f12);
                return 0.0f;
            }
        }
    }

    /* renamed from: a */
    public static EdgeEffect m7881a(Context context, AttributeSet attributeSet) {
        return Build.VERSION.SDK_INT >= 31 ? b.m7886a(context, attributeSet) : new EdgeEffect(context);
    }

    /* renamed from: b */
    public static float m7882b(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.m7887b(edgeEffect);
        }
        return 0.0f;
    }

    /* renamed from: c */
    public static void m7883c(EdgeEffect edgeEffect, float f11, float f12) {
        a.m7885a(edgeEffect, f11, f12);
    }

    /* renamed from: d */
    public static float m7884d(EdgeEffect edgeEffect, float f11, float f12) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.m7888c(edgeEffect, f11, f12);
        }
        m7883c(edgeEffect, f11, f12);
        return f11;
    }
}
