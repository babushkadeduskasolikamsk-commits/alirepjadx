package p613t2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: t2.a */
/* loaded from: classes.dex */
public abstract class AbstractC21672a {

    /* renamed from: a */
    public static Method f64044a;

    /* renamed from: b */
    public static boolean f64045b;

    /* renamed from: c */
    public static Method f64046c;

    /* renamed from: d */
    public static boolean f64047d;

    /* renamed from: t2.a$a */
    /* loaded from: classes3.dex */
    public static class a {
        /* renamed from: a */
        public static int m69448a(Drawable drawable) {
            return drawable.getAlpha();
        }

        /* renamed from: b */
        public static Drawable m69449b(DrawableContainer.DrawableContainerState drawableContainerState, int i11) {
            return drawableContainerState.getChild(i11);
        }

        /* renamed from: c */
        public static Drawable m69450c(InsetDrawable insetDrawable) {
            return insetDrawable.getDrawable();
        }

        /* renamed from: d */
        public static boolean m69451d(Drawable drawable) {
            return drawable.isAutoMirrored();
        }

        /* renamed from: e */
        public static void m69452e(Drawable drawable, boolean z11) {
            drawable.setAutoMirrored(z11);
        }
    }

    /* renamed from: t2.a$b */
    public static class b {
        /* renamed from: a */
        public static void m69453a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        /* renamed from: b */
        public static boolean m69454b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        /* renamed from: c */
        public static ColorFilter m69455c(Drawable drawable) {
            return drawable.getColorFilter();
        }

        /* renamed from: d */
        public static void m69456d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        /* renamed from: e */
        public static void m69457e(Drawable drawable, float f11, float f12) {
            drawable.setHotspot(f11, f12);
        }

        /* renamed from: f */
        public static void m69458f(Drawable drawable, int i11, int i12, int i13, int i14) {
            drawable.setHotspotBounds(i11, i12, i13, i14);
        }

        /* renamed from: g */
        public static void m69459g(Drawable drawable, int i11) {
            drawable.setTint(i11);
        }

        /* renamed from: h */
        public static void m69460h(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        /* renamed from: i */
        public static void m69461i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* renamed from: t2.a$c */
    /* loaded from: classes3.dex */
    public static class c {
        /* renamed from: a */
        public static int m69462a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        /* renamed from: b */
        public static boolean m69463b(Drawable drawable, int i11) {
            return drawable.setLayoutDirection(i11);
        }
    }

    /* renamed from: a */
    public static void m69430a(Drawable drawable, Resources.Theme theme) {
        b.m69453a(drawable, theme);
    }

    /* renamed from: b */
    public static boolean m69431b(Drawable drawable) {
        return b.m69454b(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static void m69432c(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        if (Build.VERSION.SDK_INT >= 23) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof InsetDrawable) {
            m69432c(a.m69450c((InsetDrawable) drawable));
            return;
        }
        if (drawable instanceof InterfaceC21674c) {
            m69432c(((InterfaceC21674c) drawable).mo69464a());
            return;
        }
        if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
            return;
        }
        int childCount = drawableContainerState.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            Drawable drawableM69449b = a.m69449b(drawableContainerState, i11);
            if (drawableM69449b != null) {
                m69432c(drawableM69449b);
            }
        }
    }

    /* renamed from: d */
    public static int m69433d(Drawable drawable) {
        return a.m69448a(drawable);
    }

    /* renamed from: e */
    public static ColorFilter m69434e(Drawable drawable) {
        return b.m69455c(drawable);
    }

    /* renamed from: f */
    public static int m69435f(Drawable drawable) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT >= 23) {
            return c.m69462a(drawable);
        }
        if (!f64047d) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", null);
                f64046c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f64047d = true;
        }
        Method method = f64046c;
        if (method == null) {
            return 0;
        }
        try {
            return ((Integer) method.invoke(drawable, null)).intValue();
        } catch (Exception unused2) {
            f64046c = null;
            return 0;
        }
    }

    /* renamed from: g */
    public static void m69436g(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        b.m69456d(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    /* renamed from: h */
    public static boolean m69437h(Drawable drawable) {
        return a.m69451d(drawable);
    }

    /* renamed from: i */
    public static void m69438i(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    /* renamed from: j */
    public static void m69439j(Drawable drawable, boolean z11) {
        a.m69452e(drawable, z11);
    }

    /* renamed from: k */
    public static void m69440k(Drawable drawable, float f11, float f12) {
        b.m69457e(drawable, f11, f12);
    }

    /* renamed from: l */
    public static void m69441l(Drawable drawable, int i11, int i12, int i13, int i14) {
        b.m69458f(drawable, i11, i12, i13, i14);
    }

    /* renamed from: m */
    public static boolean m69442m(Drawable drawable, int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 23) {
            return c.m69463b(drawable, i11);
        }
        if (!f64045b) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f64044a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f64045b = true;
        }
        Method method = f64044a;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i11));
                return true;
            } catch (Exception unused2) {
                f64044a = null;
            }
        }
        return false;
    }

    /* renamed from: n */
    public static void m69443n(Drawable drawable, int i11) {
        b.m69459g(drawable, i11);
    }

    /* renamed from: o */
    public static void m69444o(Drawable drawable, ColorStateList colorStateList) {
        b.m69460h(drawable, colorStateList);
    }

    /* renamed from: p */
    public static void m69445p(Drawable drawable, PorterDuff.Mode mode) {
        b.m69461i(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static Drawable m69446q(Drawable drawable) {
        return drawable instanceof InterfaceC21674c ? ((InterfaceC21674c) drawable).mo69464a() : drawable;
    }

    /* renamed from: r */
    public static Drawable m69447r(Drawable drawable) {
        return (Build.VERSION.SDK_INT < 23 && !(drawable instanceof InterfaceC21673b)) ? new C21676e(drawable) : drawable;
    }
}
