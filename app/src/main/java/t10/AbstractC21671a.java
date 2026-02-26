package t10;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import d20.AbstractC13951b;
import kotlin.KotlinVersion;
import p598s2.AbstractC21373b;

/* renamed from: t10.a */
/* loaded from: classes.dex */
public abstract class AbstractC21671a {
    /* renamed from: a */
    public static int m69416a(int i11, int i12) {
        return AbstractC21373b.m68586k(i11, (Color.alpha(i11) * i12) / KotlinVersion.MAX_COMPONENT_VALUE);
    }

    /* renamed from: b */
    public static int m69417b(Context context, int i11, int i12) {
        Integer numM69421f = m69421f(context, i11);
        return numM69421f != null ? numM69421f.intValue() : i12;
    }

    /* renamed from: c */
    public static int m69418c(Context context, int i11, String str) {
        return m69428m(context, AbstractC13951b.m49395e(context, i11, str));
    }

    /* renamed from: d */
    public static int m69419d(View view, int i11) {
        return m69428m(view.getContext(), AbstractC13951b.m49396f(view, i11));
    }

    /* renamed from: e */
    public static int m69420e(View view, int i11, int i12) {
        return m69417b(view.getContext(), i11, i12);
    }

    /* renamed from: f */
    public static Integer m69421f(Context context, int i11) {
        TypedValue typedValueM49391a = AbstractC13951b.m49391a(context, i11);
        if (typedValueM49391a != null) {
            return Integer.valueOf(m69428m(context, typedValueM49391a));
        }
        return null;
    }

    /* renamed from: g */
    public static ColorStateList m69422g(Context context, int i11, ColorStateList colorStateList) {
        TypedValue typedValueM49391a = AbstractC13951b.m49391a(context, i11);
        ColorStateList colorStateListM69429n = typedValueM49391a != null ? m69429n(context, typedValueM49391a) : null;
        return colorStateListM69429n == null ? colorStateList : colorStateListM69429n;
    }

    /* renamed from: h */
    public static ColorStateList m69423h(Context context, int i11) {
        TypedValue typedValueM49391a = AbstractC13951b.m49391a(context, i11);
        if (typedValueM49391a == null) {
            return null;
        }
        int i12 = typedValueM49391a.resourceId;
        if (i12 != 0) {
            return ContextCompat.m6901e(context, i12);
        }
        int i13 = typedValueM49391a.data;
        if (i13 != 0) {
            return ColorStateList.valueOf(i13);
        }
        return null;
    }

    /* renamed from: i */
    public static boolean m69424i(int i11) {
        return i11 != 0 && AbstractC21373b.m68579d(i11) > 0.5d;
    }

    /* renamed from: j */
    public static int m69425j(int i11, int i12) {
        return AbstractC21373b.m68582g(i12, i11);
    }

    /* renamed from: k */
    public static int m69426k(int i11, int i12, float f11) {
        return m69425j(i11, AbstractC21373b.m68586k(i12, Math.round(Color.alpha(i12) * f11)));
    }

    /* renamed from: l */
    public static int m69427l(View view, int i11, int i12, float f11) {
        return m69426k(m69419d(view, i11), m69419d(view, i12), f11);
    }

    /* renamed from: m */
    public static int m69428m(Context context, TypedValue typedValue) {
        int i11 = typedValue.resourceId;
        return i11 != 0 ? ContextCompat.m6900d(context, i11) : typedValue.data;
    }

    /* renamed from: n */
    public static ColorStateList m69429n(Context context, TypedValue typedValue) {
        int i11 = typedValue.resourceId;
        return i11 != 0 ? ContextCompat.m6901e(context, i11) : ColorStateList.valueOf(typedValue.data);
    }
}
