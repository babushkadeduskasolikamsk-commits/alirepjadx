package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import p378l0.AbstractC18824j;
import p598s2.AbstractC21373b;

/* renamed from: androidx.appcompat.widget.k0 */
/* loaded from: classes.dex */
public abstract class AbstractC0655k0 {

    /* renamed from: a */
    public static final ThreadLocal f2401a = new ThreadLocal();

    /* renamed from: b */
    public static final int[] f2402b = {-16842910};

    /* renamed from: c */
    public static final int[] f2403c = {R.attr.state_focused};

    /* renamed from: d */
    public static final int[] f2404d = {R.attr.state_activated};

    /* renamed from: e */
    public static final int[] f2405e = {R.attr.state_pressed};

    /* renamed from: f */
    public static final int[] f2406f = {R.attr.state_checked};

    /* renamed from: g */
    public static final int[] f2407g = {R.attr.state_selected};

    /* renamed from: h */
    public static final int[] f2408h = {-16842919, -16842908};

    /* renamed from: i */
    public static final int[] f2409i = new int[0];

    /* renamed from: j */
    public static final int[] f2410j = new int[1];

    /* renamed from: a */
    public static void m2318a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC18824j.f54645A0);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54670F0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m2319b(Context context, int i11) {
        ColorStateList colorStateListM2322e = m2322e(context, i11);
        if (colorStateListM2322e != null && colorStateListM2322e.isStateful()) {
            return colorStateListM2322e.getColorForState(f2402b, colorStateListM2322e.getDefaultColor());
        }
        TypedValue typedValueM2323f = m2323f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueM2323f, true);
        return m2321d(context, i11, typedValueM2323f.getFloat());
    }

    /* renamed from: c */
    public static int m2320c(Context context, int i11) {
        int[] iArr = f2410j;
        iArr[0] = i11;
        C0663o0 c0663o0M2345u = C0663o0.m2345u(context, null, iArr);
        try {
            return c0663o0M2345u.m2348b(0, 0);
        } finally {
            c0663o0M2345u.m2367x();
        }
    }

    /* renamed from: d */
    public static int m2321d(Context context, int i11, float f11) {
        return AbstractC21373b.m68586k(m2320c(context, i11), Math.round(Color.alpha(r0) * f11));
    }

    /* renamed from: e */
    public static ColorStateList m2322e(Context context, int i11) {
        int[] iArr = f2410j;
        iArr[0] = i11;
        C0663o0 c0663o0M2345u = C0663o0.m2345u(context, null, iArr);
        try {
            return c0663o0M2345u.m2349c(0);
        } finally {
            c0663o0M2345u.m2367x();
        }
    }

    /* renamed from: f */
    public static TypedValue m2323f() {
        ThreadLocal threadLocal = f2401a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
