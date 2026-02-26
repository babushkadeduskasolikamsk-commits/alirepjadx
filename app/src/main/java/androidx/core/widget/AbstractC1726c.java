package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* renamed from: androidx.core.widget.c */
/* loaded from: classes3.dex */
public abstract class AbstractC1726c {

    /* renamed from: a */
    public static Field f6507a;

    /* renamed from: b */
    public static boolean f6508b;

    /* renamed from: androidx.core.widget.c$a */
    public static class a {
        /* renamed from: a */
        public static ColorStateList m7876a(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        /* renamed from: b */
        public static PorterDuff.Mode m7877b(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        /* renamed from: c */
        public static void m7878c(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        /* renamed from: d */
        public static void m7879d(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    /* renamed from: androidx.core.widget.c$b */
    public static class b {
        /* renamed from: a */
        public static Drawable m7880a(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    /* renamed from: a */
    public static Drawable m7871a(CompoundButton compoundButton) throws NoSuchFieldException, SecurityException {
        if (Build.VERSION.SDK_INT >= 23) {
            return b.m7880a(compoundButton);
        }
        if (!f6508b) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                f6507a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f6508b = true;
        }
        Field field = f6507a;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException unused2) {
                f6507a = null;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static ColorStateList m7872b(CompoundButton compoundButton) {
        return a.m7876a(compoundButton);
    }

    /* renamed from: c */
    public static PorterDuff.Mode m7873c(CompoundButton compoundButton) {
        return a.m7877b(compoundButton);
    }

    /* renamed from: d */
    public static void m7874d(CompoundButton compoundButton, ColorStateList colorStateList) {
        a.m7878c(compoundButton, colorStateList);
    }

    /* renamed from: e */
    public static void m7875e(CompoundButton compoundButton, PorterDuff.Mode mode) {
        a.m7879d(compoundButton, mode);
    }
}
