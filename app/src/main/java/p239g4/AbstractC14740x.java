package p239g4;

import android.graphics.Matrix;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: g4.x */
/* loaded from: classes3.dex */
public abstract class AbstractC14740x {

    /* renamed from: a */
    public static Method f43610a;

    /* renamed from: b */
    public static boolean f43611b;

    /* renamed from: c */
    public static Field f43612c;

    /* renamed from: d */
    public static boolean f43613d;

    /* renamed from: a */
    public abstract void mo51864a(View view);

    /* renamed from: b */
    public final void m51872b() throws NoSuchMethodException, SecurityException {
        if (f43611b) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
            f43610a = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        f43611b = true;
    }

    /* renamed from: c */
    public abstract float mo51865c(View view);

    /* renamed from: d */
    public abstract void mo51866d(View view);

    /* renamed from: e */
    public void mo51870e(View view, int i11, int i12, int i13, int i14) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m51872b();
        Method method = f43610a;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11.getCause());
            }
        }
    }

    /* renamed from: f */
    public abstract void mo51867f(View view, float f11);

    /* renamed from: g */
    public void mo51871g(View view, int i11) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!f43613d) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f43612c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f43613d = true;
        }
        Field field = f43612c;
        if (field != null) {
            try {
                f43612c.setInt(view, i11 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* renamed from: h */
    public abstract void mo51868h(View view, Matrix matrix);

    /* renamed from: i */
    public abstract void mo51869i(View view, Matrix matrix);
}
