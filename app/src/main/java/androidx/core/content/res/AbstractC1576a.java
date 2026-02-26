package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.core.util.AbstractC1609d;
import androidx.core.util.AbstractC1614i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p541r2.AbstractC20617c;

/* renamed from: androidx.core.content.res.a */
/* loaded from: classes.dex */
public abstract class AbstractC1576a {

    /* renamed from: a */
    public static final ThreadLocal f6190a = new ThreadLocal();

    /* renamed from: b */
    public static final WeakHashMap f6191b = new WeakHashMap(0);

    /* renamed from: c */
    public static final Object f6192c = new Object();

    /* renamed from: androidx.core.content.res.a$a */
    /* loaded from: classes3.dex */
    public static class a {
        /* renamed from: a */
        public static Drawable m7014a(Resources resources, int i11, Resources.Theme theme) {
            return resources.getDrawable(i11, theme);
        }

        /* renamed from: b */
        public static Drawable m7015b(Resources resources, int i11, int i12, Resources.Theme theme) {
            return resources.getDrawableForDensity(i11, i12, theme);
        }
    }

    /* renamed from: androidx.core.content.res.a$b */
    /* loaded from: classes3.dex */
    public static class b {
        /* renamed from: a */
        public static int m7016a(Resources resources, int i11, Resources.Theme theme) {
            return resources.getColor(i11, theme);
        }

        /* renamed from: b */
        public static ColorStateList m7017b(Resources resources, int i11, Resources.Theme theme) {
            return resources.getColorStateList(i11, theme);
        }
    }

    /* renamed from: androidx.core.content.res.a$c */
    public static class c {

        /* renamed from: a */
        public final ColorStateList f6193a;

        /* renamed from: b */
        public final Configuration f6194b;

        /* renamed from: c */
        public final int f6195c;

        public c(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f6193a = colorStateList;
            this.f6194b = configuration;
            this.f6195c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* renamed from: androidx.core.content.res.a$d */
    public static final class d {

        /* renamed from: a */
        public final Resources f6196a;

        /* renamed from: b */
        public final Resources.Theme f6197b;

        public d(Resources resources, Resources.Theme theme) {
            this.f6196a = resources;
            this.f6197b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f6196a.equals(dVar.f6196a) && AbstractC1609d.m7151a(this.f6197b, dVar.f6197b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return AbstractC1609d.m7152b(this.f6196a, this.f6197b);
        }
    }

    /* renamed from: androidx.core.content.res.a$e */
    public static abstract class e {
        /* renamed from: e */
        public static Handler m7020e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* renamed from: c */
        public final void m7021c(final int i11, Handler handler) {
            m7020e(handler).post(new Runnable() { // from class: r2.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60739a.mo2401f(i11);
                }
            });
        }

        /* renamed from: d */
        public final void m7022d(final Typeface typeface, Handler handler) {
            m7020e(handler).post(new Runnable() { // from class: r2.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60737a.mo2402g(typeface);
                }
            });
        }

        /* renamed from: f */
        public abstract void mo2401f(int i11);

        /* renamed from: g */
        public abstract void mo2402g(Typeface typeface);
    }

    /* renamed from: androidx.core.content.res.a$f */
    public static final class f {

        /* renamed from: androidx.core.content.res.a$f$a */
        /* loaded from: classes3.dex */
        public static class a {

            /* renamed from: a */
            public static final Object f6198a = new Object();

            /* renamed from: b */
            public static Method f6199b;

            /* renamed from: c */
            public static boolean f6200c;

            /* renamed from: a */
            public static void m7024a(Resources.Theme theme) {
                synchronized (f6198a) {
                    if (!f6200c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            f6199b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException unused) {
                        }
                        f6200c = true;
                    }
                    Method method = f6199b;
                    if (method != null) {
                        try {
                            method.invoke(theme, null);
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                            f6199b = null;
                        }
                    }
                }
            }
        }

        /* renamed from: androidx.core.content.res.a$f$b */
        public static class b {
            /* renamed from: a */
            public static void m7025a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* renamed from: a */
        public static void m7023a(Resources.Theme theme) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 29) {
                b.m7025a(theme);
            } else if (i11 >= 23) {
                a.m7024a(theme);
            }
        }
    }

    /* renamed from: a */
    public static void m6999a(d dVar, int i11, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f6192c) {
            try {
                WeakHashMap weakHashMap = f6191b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i11, new c(colorStateList, dVar.f6196a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f6195c == r5.hashCode()) goto L22;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.res.ColorStateList m7000b(androidx.core.content.res.AbstractC1576a.d r5, int r6) {
        /*
            java.lang.Object r0 = androidx.core.content.res.AbstractC1576a.f6192c
            monitor-enter(r0)
            java.util.WeakHashMap r1 = androidx.core.content.res.AbstractC1576a.f6191b     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            androidx.core.content.res.a$c r2 = (androidx.core.content.res.AbstractC1576a.c) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.f6194b     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.f6196a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.f6197b     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.f6195c     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.f6195c     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.f6193a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r5
        L42:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L32
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            r5 = 0
            return r5
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.AbstractC1576a.m7000b(androidx.core.content.res.a$d, int):android.content.res.ColorStateList");
    }

    /* renamed from: c */
    public static Typeface m7001c(Context context, int i11) {
        if (context.isRestricted()) {
            return null;
        }
        return m7012n(context, i11, new TypedValue(), 0, null, null, false, true);
    }

    /* renamed from: d */
    public static int m7002d(Resources resources, int i11, Resources.Theme theme) {
        return Build.VERSION.SDK_INT >= 23 ? b.m7016a(resources, i11, theme) : resources.getColor(i11);
    }

    /* renamed from: e */
    public static ColorStateList m7003e(Resources resources, int i11, Resources.Theme theme) {
        d dVar = new d(resources, theme);
        ColorStateList colorStateListM7000b = m7000b(dVar, i11);
        if (colorStateListM7000b != null) {
            return colorStateListM7000b;
        }
        ColorStateList colorStateListM7010l = m7010l(resources, i11, theme);
        if (colorStateListM7010l == null) {
            return Build.VERSION.SDK_INT >= 23 ? b.m7017b(resources, i11, theme) : resources.getColorStateList(i11);
        }
        m6999a(dVar, i11, colorStateListM7010l, theme);
        return colorStateListM7010l;
    }

    /* renamed from: f */
    public static Drawable m7004f(Resources resources, int i11, Resources.Theme theme) {
        return a.m7014a(resources, i11, theme);
    }

    /* renamed from: g */
    public static Drawable m7005g(Resources resources, int i11, int i12, Resources.Theme theme) {
        return a.m7015b(resources, i11, i12, theme);
    }

    /* renamed from: h */
    public static Typeface m7006h(Context context, int i11) {
        if (context.isRestricted()) {
            return null;
        }
        return m7012n(context, i11, new TypedValue(), 0, null, null, false, false);
    }

    /* renamed from: i */
    public static Typeface m7007i(Context context, int i11, TypedValue typedValue, int i12, e eVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m7012n(context, i11, typedValue, i12, eVar, null, true, false);
    }

    /* renamed from: j */
    public static void m7008j(Context context, int i11, e eVar, Handler handler) throws Resources.NotFoundException {
        AbstractC1614i.m7168g(eVar);
        if (context.isRestricted()) {
            eVar.m7021c(-4, handler);
        } else {
            m7012n(context, i11, new TypedValue(), 0, eVar, handler, false, false);
        }
    }

    /* renamed from: k */
    public static TypedValue m7009k() {
        ThreadLocal threadLocal = f6190a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: l */
    public static ColorStateList m7010l(Resources resources, int i11, Resources.Theme theme) {
        if (m7011m(resources, i11)) {
            return null;
        }
        try {
            return AbstractC20617c.m65954a(resources, resources.getXml(i11), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: m */
    public static boolean m7011m(Resources resources, int i11) throws Resources.NotFoundException {
        TypedValue typedValueM7009k = m7009k();
        resources.getValue(i11, typedValueM7009k, true);
        int i12 = typedValueM7009k.type;
        return i12 >= 28 && i12 <= 31;
    }

    /* renamed from: n */
    public static Typeface m7012n(Context context, int i11, TypedValue typedValue, int i12, e eVar, Handler handler, boolean z11, boolean z12) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        resources.getValue(i11, typedValue, true);
        Typeface typefaceM7013o = m7013o(context, resources, typedValue, i11, i12, eVar, handler, z11, z12);
        if (typefaceM7013o != null || eVar != null || z12) {
            return typefaceM7013o;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i11) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Typeface m7013o(android.content.Context r13, android.content.res.Resources r14, android.util.TypedValue r15, int r16, int r17, androidx.core.content.res.AbstractC1576a.e r18, android.os.Handler r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.AbstractC1576a.m7013o(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, androidx.core.content.res.a$e, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }
}
