package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p613t2.AbstractC21672a;

/* renamed from: androidx.appcompat.widget.z */
/* loaded from: classes.dex */
public abstract class AbstractC0684z {

    /* renamed from: a */
    public static final int[] f2516a = {R.attr.state_checked};

    /* renamed from: b */
    public static final int[] f2517b = new int[0];

    /* renamed from: c */
    public static final Rect f2518c = new Rect();

    /* renamed from: androidx.appcompat.widget.z$a */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a */
        public static final boolean f2519a;

        /* renamed from: b */
        public static final Method f2520b;

        /* renamed from: c */
        public static final Field f2521c;

        /* renamed from: d */
        public static final Field f2522d;

        /* renamed from: e */
        public static final Field f2523e;

        /* renamed from: f */
        public static final Field f2524f;

        /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
        static {
            /*
                r0 = 1
                r1 = 0
                r2 = 0
                java.lang.String r3 = "android.graphics.Insets"
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.NoSuchFieldException -> L46 java.lang.ClassNotFoundException -> L4a java.lang.NoSuchMethodException -> L4e
                java.lang.Class<android.graphics.drawable.Drawable> r4 = android.graphics.drawable.Drawable.class
                java.lang.String r5 = "getOpticalInsets"
                java.lang.reflect.Method r4 = r4.getMethod(r5, r1)     // Catch: java.lang.NoSuchFieldException -> L46 java.lang.ClassNotFoundException -> L4a java.lang.NoSuchMethodException -> L4e
                java.lang.String r5 = "left"
                java.lang.reflect.Field r5 = r3.getField(r5)     // Catch: java.lang.NoSuchFieldException -> L3a java.lang.ClassNotFoundException -> L3e java.lang.NoSuchMethodException -> L42
                java.lang.String r6 = "top"
                java.lang.reflect.Field r6 = r3.getField(r6)     // Catch: java.lang.NoSuchFieldException -> L30 java.lang.ClassNotFoundException -> L34 java.lang.NoSuchMethodException -> L37
                java.lang.String r7 = "right"
                java.lang.reflect.Field r7 = r3.getField(r7)     // Catch: java.lang.Throwable -> L2d
                java.lang.String r8 = "bottom"
                java.lang.reflect.Field r3 = r3.getField(r8)     // Catch: java.lang.Throwable -> L2b
                r8 = 1
                goto L54
            L2b:
                goto L52
            L2d:
                r7 = r1
                goto L52
            L30:
                r6 = r1
            L32:
                r7 = r6
                goto L52
            L34:
                r6 = r1
                goto L32
            L37:
                r6 = r1
                goto L32
            L3a:
                r5 = r1
            L3c:
                r6 = r5
                goto L32
            L3e:
                r5 = r1
            L40:
                r6 = r5
                goto L32
            L42:
                r5 = r1
            L44:
                r6 = r5
                goto L32
            L46:
                r4 = r1
                r5 = r4
                goto L3c
            L4a:
                r4 = r1
                r5 = r4
                goto L40
            L4e:
                r4 = r1
                r5 = r4
                goto L44
            L52:
                r3 = r1
                r8 = 0
            L54:
                if (r8 == 0) goto L63
                androidx.appcompat.widget.AbstractC0684z.a.f2520b = r4
                androidx.appcompat.widget.AbstractC0684z.a.f2521c = r5
                androidx.appcompat.widget.AbstractC0684z.a.f2522d = r6
                androidx.appcompat.widget.AbstractC0684z.a.f2523e = r7
                androidx.appcompat.widget.AbstractC0684z.a.f2524f = r3
                androidx.appcompat.widget.AbstractC0684z.a.f2519a = r0
                goto L6f
            L63:
                androidx.appcompat.widget.AbstractC0684z.a.f2520b = r1
                androidx.appcompat.widget.AbstractC0684z.a.f2521c = r1
                androidx.appcompat.widget.AbstractC0684z.a.f2522d = r1
                androidx.appcompat.widget.AbstractC0684z.a.f2523e = r1
                androidx.appcompat.widget.AbstractC0684z.a.f2524f = r1
                androidx.appcompat.widget.AbstractC0684z.a.f2519a = r2
            L6f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AbstractC0684z.a.<clinit>():void");
        }

        /* renamed from: a */
        public static Rect m2503a(Drawable drawable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT < 29 && f2519a) {
                try {
                    Object objInvoke = f2520b.invoke(drawable, null);
                    if (objInvoke != null) {
                        return new Rect(f2521c.getInt(objInvoke), f2522d.getInt(objInvoke), f2523e.getInt(objInvoke), f2524f.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return AbstractC0684z.f2518c;
        }
    }

    /* renamed from: androidx.appcompat.widget.z$b */
    /* loaded from: classes3.dex */
    public static class b {
        /* renamed from: a */
        public static Insets m2504a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    /* renamed from: a */
    public static boolean m2498a(Drawable drawable) {
        return true;
    }

    /* renamed from: b */
    public static void m2499b(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) {
            m2500c(drawable);
        } else {
            if (i11 < 29 || i11 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                return;
            }
            m2500c(drawable);
        }
    }

    /* renamed from: c */
    public static void m2500c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f2516a);
        } else {
            drawable.setState(f2517b);
        }
        drawable.setState(state);
    }

    /* renamed from: d */
    public static Rect m2501d(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return a.m2503a(AbstractC21672a.m69446q(drawable));
        }
        Insets insetsM2504a = b.m2504a(drawable);
        return new Rect(insetsM2504a.left, insetsM2504a.top, insetsM2504a.right, insetsM2504a.bottom);
    }

    /* renamed from: e */
    public static PorterDuff.Mode m2502e(int i11, PorterDuff.Mode mode) {
        if (i11 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i11 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i11 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i11) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
