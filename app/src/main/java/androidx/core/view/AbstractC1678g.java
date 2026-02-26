package androidx.core.view;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.core.view.g */
/* loaded from: classes.dex */
public abstract class AbstractC1678g {

    /* renamed from: a */
    public static boolean f6400a = false;

    /* renamed from: b */
    public static Method f6401b = null;

    /* renamed from: c */
    public static boolean f6402c = false;

    /* renamed from: d */
    public static Field f6403d;

    /* renamed from: androidx.core.view.g$a */
    public interface a {
        /* renamed from: G */
        boolean mo1541G(KeyEvent keyEvent);
    }

    /* renamed from: a */
    public static boolean m7590a(ActionBar actionBar, KeyEvent keyEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!f6400a) {
            try {
                f6401b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f6400a = true;
        }
        Method method = f6401b;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(actionBar, keyEvent);
                if (objInvoke == null) {
                    return false;
                }
                return ((Boolean) objInvoke).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m7591b(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m7590a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m7277m(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* renamed from: c */
    public static boolean m7592c(Dialog dialog, KeyEvent keyEvent) throws NoSuchFieldException, SecurityException {
        DialogInterface.OnKeyListener onKeyListenerM7595f = m7595f(dialog);
        if (onKeyListenerM7595f != null && onKeyListenerM7595f.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m7277m(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    /* renamed from: d */
    public static boolean m7593d(View view, KeyEvent keyEvent) {
        return ViewCompat.m7279n(view, keyEvent);
    }

    /* renamed from: e */
    public static boolean m7594e(a aVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 28 ? aVar.mo1541G(keyEvent) : callback instanceof Activity ? m7591b((Activity) callback, keyEvent) : callback instanceof Dialog ? m7592c((Dialog) callback, keyEvent) : (view != null && ViewCompat.m7277m(view, keyEvent)) || aVar.mo1541G(keyEvent);
    }

    /* renamed from: f */
    public static DialogInterface.OnKeyListener m7595f(Dialog dialog) throws NoSuchFieldException, SecurityException {
        if (!f6402c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f6403d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f6402c = true;
        }
        Field field = f6403d;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }
}
