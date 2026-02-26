package a20;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import d20.AbstractC13951b;
import p031b3.AbstractC3280a;
import p598s2.AbstractC21376e;

/* renamed from: a20.i */
/* loaded from: classes.dex */
public abstract class AbstractC0078i {
    /* renamed from: a */
    public static float m212a(String[] strArr, int i11) throws NumberFormatException {
        float f11 = Float.parseFloat(strArr[i11]);
        if (f11 >= 0.0f && f11 <= 1.0f) {
            return f11;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f11);
    }

    /* renamed from: b */
    public static String m213b(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    /* renamed from: c */
    public static TimeInterpolator m214c(String str) {
        if (!m216e(str, "cubic-bezier")) {
            if (m216e(str, "path")) {
                return AbstractC3280a.m14922b(AbstractC21376e.m68603e(m213b(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
        String[] strArrSplit = m213b(str, "cubic-bezier").split(",");
        if (strArrSplit.length == 4) {
            return AbstractC3280a.m14921a(m212a(strArrSplit, 0), m212a(strArrSplit, 1), m212a(strArrSplit, 2), m212a(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    /* renamed from: d */
    public static boolean m215d(String str) {
        return m216e(str, "cubic-bezier") || m216e(str, "path");
    }

    /* renamed from: e */
    public static boolean m216e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("(");
        return str.startsWith(sb2.toString()) && str.endsWith(")");
    }

    /* renamed from: f */
    public static int m217f(Context context, int i11, int i12) {
        return AbstractC13951b.m49393c(context, i11, i12);
    }

    /* renamed from: g */
    public static TimeInterpolator m218g(Context context, int i11, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i11, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        return m215d(strValueOf) ? m214c(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }
}
