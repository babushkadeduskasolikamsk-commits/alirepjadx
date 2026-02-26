package androidx.view;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.RequiresApi;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.lang.reflect.Field;

@RequiresApi
/* loaded from: classes3.dex */
final class ImmLeaksCleaner implements InterfaceC2172s {

    /* renamed from: b */
    public static int f1157b;

    /* renamed from: c */
    public static Field f1158c;

    /* renamed from: d */
    public static Field f1159d;

    /* renamed from: e */
    public static Field f1160e;

    /* renamed from: a */
    public Activity f1161a;

    public ImmLeaksCleaner(Activity activity) {
        this.f1161a = activity;
    }

    /* renamed from: a */
    public static void m1163a() throws NoSuchFieldException, SecurityException {
        try {
            f1157b = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f1159d = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f1160e = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f1158c = declaredField3;
            declaredField3.setAccessible(true);
            f1157b = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.view.InterfaceC2172s
    /* renamed from: g */
    public void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        if (f1157b == 0) {
            m1163a();
        }
        if (f1157b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f1161a.getSystemService("input_method");
            try {
                Object obj = f1158c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) f1159d.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    f1160e.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (ClassCastException unused3) {
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
