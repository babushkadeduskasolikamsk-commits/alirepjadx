package androidx.core.widget;

import android.os.Build;
import android.view.View;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.core.widget.h */
/* loaded from: classes3.dex */
public abstract class AbstractC1731h {

    /* renamed from: a */
    public static Method f6510a;

    /* renamed from: b */
    public static boolean f6511b;

    /* renamed from: c */
    public static Field f6512c;

    /* renamed from: d */
    public static boolean f6513d;

    /* renamed from: androidx.core.widget.h$a */
    public static class a {
        /* renamed from: a */
        public static void m7904a(PopupWindow popupWindow, View view, int i11, int i12, int i13) {
            popupWindow.showAsDropDown(view, i11, i12, i13);
        }
    }

    /* renamed from: androidx.core.widget.h$b */
    public static class b {
        /* renamed from: a */
        public static void m7905a(PopupWindow popupWindow, boolean z11) {
            popupWindow.setOverlapAnchor(z11);
        }

        /* renamed from: b */
        public static void m7906b(PopupWindow popupWindow, int i11) {
            popupWindow.setWindowLayoutType(i11);
        }
    }

    /* renamed from: a */
    public static void m7901a(PopupWindow popupWindow, boolean z11) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 23) {
            b.m7905a(popupWindow, z11);
            return;
        }
        if (!f6513d) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f6512c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f6513d = true;
        }
        Field field = f6512c;
        if (field != null) {
            try {
                field.set(popupWindow, Boolean.valueOf(z11));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* renamed from: b */
    public static void m7902b(PopupWindow popupWindow, int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 23) {
            b.m7906b(popupWindow, i11);
            return;
        }
        if (!f6511b) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f6510a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f6511b = true;
        }
        Method method = f6510a;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i11));
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: c */
    public static void m7903c(PopupWindow popupWindow, View view, int i11, int i12, int i13) {
        a.m7904a(popupWindow, view, i11, i12, i13);
    }
}
