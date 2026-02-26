package androidx.appcompat.widget;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.appcompat.widget.z0 */
/* loaded from: classes.dex */
public abstract class AbstractC0685z0 {

    /* renamed from: a */
    public static boolean f2525a;

    /* renamed from: b */
    public static Method f2526b;

    /* renamed from: c */
    public static final boolean f2527c;

    /* renamed from: androidx.appcompat.widget.z0$a */
    /* loaded from: classes3.dex */
    public static class a {
        /* renamed from: a */
        public static void m2508a(View view, Rect rect, Rect rect2) {
            Insets systemWindowInsets = view.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
            rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
        }
    }

    static {
        f2527c = Build.VERSION.SDK_INT >= 27;
    }

    /* renamed from: a */
    public static void m2505a(View view, Rect rect, Rect rect2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            a.m2508a(view, rect, rect2);
            return;
        }
        if (!f2525a) {
            f2525a = true;
            try {
                Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                f2526b = declaredMethod;
                if (!declaredMethod.isAccessible()) {
                    f2526b.setAccessible(true);
                }
            } catch (NoSuchMethodException unused) {
            }
        }
        Method method = f2526b;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: b */
    public static boolean m2506b(View view) {
        return view.getLayoutDirection() == 1;
    }

    /* renamed from: c */
    public static void m2507c(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(view, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }
}
