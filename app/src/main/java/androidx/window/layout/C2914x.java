package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.DisplayCutout;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.layout.x */
/* loaded from: classes3.dex */
public final class C2914x implements InterfaceC2911u {

    /* renamed from: a */
    public static final C2914x f10538a = new C2914x();

    /* renamed from: b */
    public static final String f10539b;

    static {
        String simpleName = C2914x.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        f10539b = simpleName;
    }

    /* renamed from: a */
    public C2910t m13692a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i11 = Build.VERSION.SDK_INT;
        return new C2910t(i11 >= 30 ? C2892b.f10490a.m13645a(activity) : i11 >= 29 ? m13696e(activity) : i11 >= 28 ? m13695d(activity) : i11 >= 24 ? m13694c(activity) : m13693b(activity));
    }

    /* renamed from: b */
    public final Rect m13693b(Activity activity) {
        int i11;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Intrinsics.checkNotNullExpressionValue(defaultDisplay, "defaultDisplay");
        Point pointM13699h = m13699h(defaultDisplay);
        Rect rect = new Rect();
        int i12 = pointM13699h.x;
        if (i12 == 0 || (i11 = pointM13699h.y) == 0) {
            defaultDisplay.getRectSize(rect);
            return rect;
        }
        rect.right = i12;
        rect.bottom = i11;
        return rect;
    }

    /* renamed from: c */
    public final Rect m13694c(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!C2891a.f10489a.m13644a(activity)) {
            Intrinsics.checkNotNullExpressionValue(defaultDisplay, "defaultDisplay");
            Point pointM13699h = m13699h(defaultDisplay);
            int iM13698g = m13698g(activity);
            int i11 = rect.bottom;
            if (i11 + iM13698g == pointM13699h.y) {
                rect.bottom = i11 + iM13698g;
                return rect;
            }
            int i12 = rect.right;
            if (i12 + iM13698g == pointM13699h.x) {
                rect.right = i12 + iM13698g;
            }
        }
        return rect;
    }

    /* renamed from: d */
    public final Rect m13695d(Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        DisplayCutout displayCutoutM13697f;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (C2891a.f10489a.m13644a(activity)) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                if (objInvoke2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException unused) {
            m13700i(activity, rect);
        } catch (NoSuchFieldException unused2) {
            m13700i(activity, rect);
        } catch (NoSuchMethodException unused3) {
            m13700i(activity, rect);
        } catch (InvocationTargetException unused4) {
            m13700i(activity, rect);
        }
        Display currentDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        C2893c c2893c = C2893c.f10491a;
        Intrinsics.checkNotNullExpressionValue(currentDisplay, "currentDisplay");
        c2893c.m13646a(currentDisplay, point);
        C2891a c2891a = C2891a.f10489a;
        if (!c2891a.m13644a(activity)) {
            int iM13698g = m13698g(activity);
            int i11 = rect.bottom;
            if (i11 + iM13698g == point.y) {
                rect.bottom = i11 + iM13698g;
            } else {
                int i12 = rect.right;
                if (i12 + iM13698g == point.x) {
                    rect.right = i12 + iM13698g;
                } else if (rect.left == iM13698g) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !c2891a.m13644a(activity) && (displayCutoutM13697f = m13697f(currentDisplay)) != null) {
            int i13 = rect.left;
            C2894d c2894d = C2894d.f10492a;
            if (i13 == c2894d.m13648b(displayCutoutM13697f)) {
                rect.left = 0;
            }
            if (point.x - rect.right == c2894d.m13649c(displayCutoutM13697f)) {
                rect.right += c2894d.m13649c(displayCutoutM13697f);
            }
            if (rect.top == c2894d.m13650d(displayCutoutM13697f)) {
                rect.top = 0;
            }
            if (point.y - rect.bottom == c2894d.m13647a(displayCutoutM13697f)) {
                rect.bottom += c2894d.m13647a(displayCutoutM13697f);
            }
        }
        return rect;
    }

    /* renamed from: e */
    public final Rect m13696e(Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            if (objInvoke != null) {
                return new Rect((Rect) objInvoke);
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
        } catch (IllegalAccessException unused) {
            return m13695d(activity);
        } catch (NoSuchFieldException unused2) {
            return m13695d(activity);
        } catch (NoSuchMethodException unused3) {
            return m13695d(activity);
        } catch (InvocationTargetException unused4) {
            return m13695d(activity);
        }
    }

    /* renamed from: f */
    public final DisplayCutout m13697f(Display display) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, objNewInstance);
            Field declaredField = objNewInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objNewInstance);
            if (C2912v.m13690a(obj)) {
                return C2913w.m13691a(obj);
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return null;
    }

    /* renamed from: g */
    public final int m13698g(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", ConstantDeviceInfo.APP_PLATFORM);
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: h */
    public final Point m13699h(Display display) {
        Intrinsics.checkNotNullParameter(display, "display");
        Point point = new Point();
        C2893c.f10491a.m13646a(display, point);
        return point;
    }

    /* renamed from: i */
    public final void m13700i(Activity activity, Rect rect) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
    }
}
