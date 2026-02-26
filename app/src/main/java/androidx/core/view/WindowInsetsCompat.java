package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1609d;
import androidx.core.util.AbstractC1614i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p315j$.util.Objects;
import p598s2.C21374c;

/* loaded from: classes.dex */
public class WindowInsetsCompat {

    /* renamed from: b */
    public static final WindowInsetsCompat f6353b;

    /* renamed from: a */
    public final C1663l f6354a;

    public static final class Type {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        /* loaded from: classes3.dex */
        public @interface InsetsType {
        }

        /* renamed from: a */
        public static int m7477a() {
            return 128;
        }

        /* renamed from: b */
        public static int m7478b() {
            return 8;
        }

        /* renamed from: c */
        public static int m7479c(int i11) {
            if (i11 == 1) {
                return 0;
            }
            if (i11 == 2) {
                return 1;
            }
            if (i11 == 4) {
                return 2;
            }
            if (i11 == 8) {
                return 3;
            }
            if (i11 == 16) {
                return 4;
            }
            if (i11 == 32) {
                return 5;
            }
            if (i11 == 64) {
                return 6;
            }
            if (i11 == 128) {
                return 7;
            }
            if (i11 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i11);
        }

        /* renamed from: d */
        public static int m7480d() {
            return 32;
        }

        /* renamed from: e */
        public static int m7481e() {
            return 2;
        }

        /* renamed from: f */
        public static int m7482f() {
            return 1;
        }

        /* renamed from: g */
        public static int m7483g() {
            return 7;
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$a */
    /* loaded from: classes3.dex */
    public static class C1652a {

        /* renamed from: a */
        public static Field f6355a;

        /* renamed from: b */
        public static Field f6356b;

        /* renamed from: c */
        public static Field f6357c;

        /* renamed from: d */
        public static boolean f6358d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f6355a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f6356b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f6357c = declaredField3;
                declaredField3.setAccessible(true);
                f6358d = true;
            } catch (ReflectiveOperationException e11) {
                e11.getMessage();
            }
        }

        /* renamed from: a */
        public static WindowInsetsCompat m7484a(View view) throws IllegalAccessException, IllegalArgumentException {
            if (f6358d && view.isAttachedToWindow()) {
                try {
                    Object obj = f6355a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f6356b.get(obj);
                        Rect rect2 = (Rect) f6357c.get(obj);
                        if (rect != null && rect2 != null) {
                            WindowInsetsCompat windowInsetsCompatM7485a = new C1653b().m7487c(C21374c.m68589c(rect)).m7488d(C21374c.m68589c(rect2)).m7485a();
                            windowInsetsCompatM7485a.m7474u(windowInsetsCompatM7485a);
                            windowInsetsCompatM7485a.m7458d(view.getRootView());
                            return windowInsetsCompatM7485a;
                        }
                    }
                } catch (IllegalAccessException e11) {
                    e11.getMessage();
                }
            }
            return null;
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$e */
    public static class C1656e extends C1655d {
        public C1656e() {
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        /* renamed from: c */
        public void mo7496c(int i11, @NonNull C21374c c21374c) {
            this.f6366c.setInsets(C1664m.m7524a(i11), c21374c.m68592f());
        }

        public C1656e(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$f */
    public static class C1657f {

        /* renamed from: a */
        public final WindowInsetsCompat f6367a;

        /* renamed from: b */
        public C21374c[] f6368b;

        public C1657f() {
            this(new WindowInsetsCompat((WindowInsetsCompat) null));
        }

        /* renamed from: a */
        public final void m7497a() {
            C21374c[] c21374cArr = this.f6368b;
            if (c21374cArr != null) {
                C21374c c21374cM7460f = c21374cArr[Type.m7479c(1)];
                C21374c c21374cM7460f2 = this.f6368b[Type.m7479c(2)];
                if (c21374cM7460f2 == null) {
                    c21374cM7460f2 = this.f6367a.m7460f(2);
                }
                if (c21374cM7460f == null) {
                    c21374cM7460f = this.f6367a.m7460f(1);
                }
                mo7492g(C21374c.m68587a(c21374cM7460f, c21374cM7460f2));
                C21374c c21374c = this.f6368b[Type.m7479c(16)];
                if (c21374c != null) {
                    mo7494f(c21374c);
                }
                C21374c c21374c2 = this.f6368b[Type.m7479c(32)];
                if (c21374c2 != null) {
                    mo7493d(c21374c2);
                }
                C21374c c21374c3 = this.f6368b[Type.m7479c(64)];
                if (c21374c3 != null) {
                    mo7495h(c21374c3);
                }
            }
        }

        @NonNull
        /* renamed from: b */
        public abstract WindowInsetsCompat mo7490b();

        /* renamed from: c */
        public void mo7496c(int i11, @NonNull C21374c c21374c) {
            if (this.f6368b == null) {
                this.f6368b = new C21374c[9];
            }
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i11 & i12) != 0) {
                    this.f6368b[Type.m7479c(i12)] = c21374c;
                }
            }
        }

        /* renamed from: e */
        public abstract void mo7491e(@NonNull C21374c c21374c);

        /* renamed from: g */
        public abstract void mo7492g(@NonNull C21374c c21374c);

        public C1657f(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f6367a = windowInsetsCompat;
        }

        /* renamed from: d */
        public void mo7493d(@NonNull C21374c c21374c) {
        }

        /* renamed from: f */
        public void mo7494f(@NonNull C21374c c21374c) {
        }

        /* renamed from: h */
        public void mo7495h(@NonNull C21374c c21374c) {
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$i */
    public static class C1660i extends C1659h {
        public C1660i(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat mo7519a() {
            return WindowInsetsCompat.m7453x(this.f6374c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1658g, androidx.core.view.WindowInsetsCompat.C1663l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1660i)) {
                return false;
            }
            C1660i c1660i = (C1660i) obj;
            return Objects.equals(this.f6374c, c1660i.f6374c) && Objects.equals(this.f6378g, c1660i.f6378g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @Nullable
        /* renamed from: f */
        public C1674e mo7520f() {
            return C1674e.m7563e(this.f6374c.getDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        public int hashCode() {
            return this.f6374c.hashCode();
        }

        public C1660i(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull C1660i c1660i) {
            super(windowInsetsCompat, c1660i);
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$k */
    public static class C1662k extends C1661j {

        /* renamed from: q */
        public static final WindowInsetsCompat f6383q = WindowInsetsCompat.m7453x(WindowInsets.CONSUMED);

        public C1662k(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1658g, androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: d */
        public final void mo7502d(@NonNull View view) {
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1658g, androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: g */
        public C21374c mo7504g(int i11) {
            return C21374c.m68591e(this.f6374c.getInsets(C1664m.m7524a(i11)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1658g, androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: p */
        public boolean mo7508p(int i11) {
            return this.f6374c.isVisible(C1664m.m7524a(i11));
        }

        public C1662k(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull C1662k c1662k) {
            super(windowInsetsCompat, c1662k);
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$m */
    public static final class C1664m {
        /* renamed from: a */
        public static int m7524a(int i11) {
            int iStatusBars;
            int i12 = 0;
            for (int i13 = 1; i13 <= 256; i13 <<= 1) {
                if ((i11 & i13) != 0) {
                    if (i13 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i13 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i13 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i13 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i13 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i13 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i13 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i13 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i12 |= iStatusBars;
                }
            }
            return i12;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f6353b = C1662k.f6383q;
        } else {
            f6353b = C1663l.f6384b;
        }
    }

    public WindowInsetsCompat(WindowInsets windowInsets) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            this.f6354a = new C1662k(this, windowInsets);
            return;
        }
        if (i11 >= 29) {
            this.f6354a = new C1661j(this, windowInsets);
        } else if (i11 >= 28) {
            this.f6354a = new C1660i(this, windowInsets);
        } else {
            this.f6354a = new C1659h(this, windowInsets);
        }
    }

    /* renamed from: o */
    public static C21374c m7452o(C21374c c21374c, int i11, int i12, int i13, int i14) {
        int iMax = Math.max(0, c21374c.f63316a - i11);
        int iMax2 = Math.max(0, c21374c.f63317b - i12);
        int iMax3 = Math.max(0, c21374c.f63318c - i13);
        int iMax4 = Math.max(0, c21374c.f63319d - i14);
        return (iMax == i11 && iMax2 == i12 && iMax3 == i13 && iMax4 == i14) ? c21374c : C21374c.m68588b(iMax, iMax2, iMax3, iMax4);
    }

    /* renamed from: x */
    public static WindowInsetsCompat m7453x(WindowInsets windowInsets) {
        return m7454y(windowInsets, null);
    }

    /* renamed from: y */
    public static WindowInsetsCompat m7454y(WindowInsets windowInsets, View view) {
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat((WindowInsets) AbstractC1614i.m7168g(windowInsets));
        if (view != null && ViewCompat.m7254c0(view)) {
            windowInsetsCompat.m7474u(ViewCompat.m7225P(view));
            windowInsetsCompat.m7458d(view.getRootView());
        }
        return windowInsetsCompat;
    }

    /* renamed from: a */
    public WindowInsetsCompat m7455a() {
        return this.f6354a.mo7519a();
    }

    /* renamed from: b */
    public WindowInsetsCompat m7456b() {
        return this.f6354a.mo7514b();
    }

    /* renamed from: c */
    public WindowInsetsCompat m7457c() {
        return this.f6354a.mo7515c();
    }

    /* renamed from: d */
    public void m7458d(View view) {
        this.f6354a.mo7502d(view);
    }

    /* renamed from: e */
    public C1674e m7459e() {
        return this.f6354a.mo7520f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WindowInsetsCompat) {
            return AbstractC1609d.m7151a(this.f6354a, ((WindowInsetsCompat) obj).f6354a);
        }
        return false;
    }

    /* renamed from: f */
    public C21374c m7460f(int i11) {
        return this.f6354a.mo7504g(i11);
    }

    /* renamed from: g */
    public C21374c m7461g() {
        return this.f6354a.mo7516i();
    }

    /* renamed from: h */
    public C21374c m7462h() {
        return this.f6354a.mo7522j();
    }

    public int hashCode() {
        C1663l c1663l = this.f6354a;
        if (c1663l == null) {
            return 0;
        }
        return c1663l.hashCode();
    }

    /* renamed from: i */
    public int m7463i() {
        return this.f6354a.mo7505k().f63319d;
    }

    /* renamed from: j */
    public int m7464j() {
        return this.f6354a.mo7505k().f63316a;
    }

    /* renamed from: k */
    public int m7465k() {
        return this.f6354a.mo7505k().f63318c;
    }

    /* renamed from: l */
    public int m7466l() {
        return this.f6354a.mo7505k().f63317b;
    }

    /* renamed from: m */
    public boolean m7467m() {
        return !this.f6354a.mo7505k().equals(C21374c.f63315e);
    }

    /* renamed from: n */
    public WindowInsetsCompat m7468n(int i11, int i12, int i13, int i14) {
        return this.f6354a.mo7506m(i11, i12, i13, i14);
    }

    /* renamed from: p */
    public boolean m7469p() {
        return this.f6354a.mo7517n();
    }

    /* renamed from: q */
    public boolean m7470q(int i11) {
        return this.f6354a.mo7508p(i11);
    }

    /* renamed from: r */
    public WindowInsetsCompat m7471r(int i11, int i12, int i13, int i14) {
        return new C1653b(this).m7488d(C21374c.m68588b(i11, i12, i13, i14)).m7485a();
    }

    /* renamed from: s */
    public void m7472s(C21374c[] c21374cArr) {
        this.f6354a.mo7509q(c21374cArr);
    }

    /* renamed from: t */
    public void m7473t(C21374c c21374c) {
        this.f6354a.mo7510r(c21374c);
    }

    /* renamed from: u */
    public void m7474u(WindowInsetsCompat windowInsetsCompat) {
        this.f6354a.mo7511s(windowInsetsCompat);
    }

    /* renamed from: v */
    public void m7475v(C21374c c21374c) {
        this.f6354a.mo7518t(c21374c);
    }

    /* renamed from: w */
    public WindowInsets m7476w() {
        C1663l c1663l = this.f6354a;
        if (c1663l instanceof C1658g) {
            return ((C1658g) c1663l).f6374c;
        }
        return null;
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$c */
    /* loaded from: classes3.dex */
    public static class C1654c extends C1657f {

        /* renamed from: e */
        public static Field f6360e = null;

        /* renamed from: f */
        public static boolean f6361f = false;

        /* renamed from: g */
        public static Constructor f6362g = null;

        /* renamed from: h */
        public static boolean f6363h = false;

        /* renamed from: c */
        public WindowInsets f6364c;

        /* renamed from: d */
        public C21374c f6365d;

        public C1654c() {
            this.f6364c = m7489i();
        }

        @Nullable
        /* renamed from: i */
        private static WindowInsets m7489i() {
            if (!f6361f) {
                try {
                    f6360e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                f6361f = true;
            }
            Field field = f6360e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!f6363h) {
                try {
                    f6362g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                f6363h = true;
            }
            Constructor constructor = f6362g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        @NonNull
        /* renamed from: b */
        public WindowInsetsCompat mo7490b() {
            m7497a();
            WindowInsetsCompat windowInsetsCompatM7453x = WindowInsetsCompat.m7453x(this.f6364c);
            windowInsetsCompatM7453x.m7472s(this.f6368b);
            windowInsetsCompatM7453x.m7475v(this.f6365d);
            return windowInsetsCompatM7453x;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        /* renamed from: e */
        public void mo7491e(@Nullable C21374c c21374c) {
            this.f6365d = c21374c;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        /* renamed from: g */
        public void mo7492g(@NonNull C21374c c21374c) {
            WindowInsets windowInsets = this.f6364c;
            if (windowInsets != null) {
                this.f6364c = windowInsets.replaceSystemWindowInsets(c21374c.f63316a, c21374c.f63317b, c21374c.f63318c, c21374c.f63319d);
            }
        }

        public C1654c(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            this.f6364c = windowInsetsCompat.m7476w();
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$d */
    public static class C1655d extends C1657f {

        /* renamed from: c */
        public final WindowInsets.Builder f6366c;

        public C1655d() {
            this.f6366c = AbstractC1703s0.m7698a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        @NonNull
        /* renamed from: b */
        public WindowInsetsCompat mo7490b() {
            m7497a();
            WindowInsetsCompat windowInsetsCompatM7453x = WindowInsetsCompat.m7453x(this.f6366c.build());
            windowInsetsCompatM7453x.m7472s(this.f6368b);
            return windowInsetsCompatM7453x;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        /* renamed from: d */
        public void mo7493d(@NonNull C21374c c21374c) {
            this.f6366c.setMandatorySystemGestureInsets(c21374c.m68592f());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        /* renamed from: e */
        public void mo7491e(@NonNull C21374c c21374c) {
            this.f6366c.setStableInsets(c21374c.m68592f());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        /* renamed from: f */
        public void mo7494f(@NonNull C21374c c21374c) {
            this.f6366c.setSystemGestureInsets(c21374c.m68592f());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        /* renamed from: g */
        public void mo7492g(@NonNull C21374c c21374c) {
            this.f6366c.setSystemWindowInsets(c21374c.m68592f());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1657f
        /* renamed from: h */
        public void mo7495h(@NonNull C21374c c21374c) {
            this.f6366c.setTappableElementInsets(c21374c.m68592f());
        }

        public C1655d(@NonNull WindowInsetsCompat windowInsetsCompat) {
            WindowInsets.Builder builderM7698a;
            super(windowInsetsCompat);
            WindowInsets windowInsetsM7476w = windowInsetsCompat.m7476w();
            if (windowInsetsM7476w != null) {
                builderM7698a = AbstractC1701r0.m7697a(windowInsetsM7476w);
            } else {
                builderM7698a = AbstractC1703s0.m7698a();
            }
            this.f6366c = builderM7698a;
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$h */
    public static class C1659h extends C1658g {

        /* renamed from: m */
        public C21374c f6379m;

        public C1659h(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f6379m = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: b */
        public WindowInsetsCompat mo7514b() {
            return WindowInsetsCompat.m7453x(this.f6374c.consumeStableInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: c */
        public WindowInsetsCompat mo7515c() {
            return WindowInsetsCompat.m7453x(this.f6374c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: i */
        public final C21374c mo7516i() {
            if (this.f6379m == null) {
                this.f6379m = C21374c.m68588b(this.f6374c.getStableInsetLeft(), this.f6374c.getStableInsetTop(), this.f6374c.getStableInsetRight(), this.f6374c.getStableInsetBottom());
            }
            return this.f6379m;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: n */
        public boolean mo7517n() {
            return this.f6374c.isConsumed();
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: t */
        public void mo7518t(@Nullable C21374c c21374c) {
            this.f6379m = c21374c;
        }

        public C1659h(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull C1659h c1659h) {
            super(windowInsetsCompat, c1659h);
            this.f6379m = null;
            this.f6379m = c1659h.f6379m;
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$g */
    public static class C1658g extends C1663l {

        /* renamed from: h */
        public static boolean f6369h = false;

        /* renamed from: i */
        public static Method f6370i;

        /* renamed from: j */
        public static Class f6371j;

        /* renamed from: k */
        public static Field f6372k;

        /* renamed from: l */
        public static Field f6373l;

        /* renamed from: c */
        public final WindowInsets f6374c;

        /* renamed from: d */
        public C21374c[] f6375d;

        /* renamed from: e */
        public C21374c f6376e;

        /* renamed from: f */
        public WindowInsetsCompat f6377f;

        /* renamed from: g */
        public C21374c f6378g;

        public C1658g(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.f6376e = null;
            this.f6374c = windowInsets;
        }

        @NonNull
        @SuppressLint({"WrongConstant"})
        /* renamed from: u */
        private C21374c m7498u(int i11, boolean z11) {
            C21374c c21374cM68587a = C21374c.f63315e;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i11 & i12) != 0) {
                    c21374cM68587a = C21374c.m68587a(c21374cM68587a, m7512v(i12, z11));
                }
            }
            return c21374cM68587a;
        }

        /* renamed from: w */
        private C21374c m7499w() {
            WindowInsetsCompat windowInsetsCompat = this.f6377f;
            return windowInsetsCompat != null ? windowInsetsCompat.m7461g() : C21374c.f63315e;
        }

        @Nullable
        /* renamed from: x */
        private C21374c m7500x(@NonNull View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f6369h) {
                m7501z();
            }
            Method method = f6370i;
            if (method != null && f6371j != null && f6372k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        return null;
                    }
                    Rect rect = (Rect) f6372k.get(f6373l.get(objInvoke));
                    if (rect != null) {
                        return C21374c.m68589c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e11) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e11.getMessage(), e11);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        /* renamed from: z */
        private static void m7501z() throws ClassNotFoundException, SecurityException {
            try {
                f6370i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f6371j = cls;
                f6372k = cls.getDeclaredField("mVisibleInsets");
                f6373l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f6372k.setAccessible(true);
                f6373l.setAccessible(true);
            } catch (ReflectiveOperationException e11) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e11.getMessage(), e11);
            }
            f6369h = true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: d */
        public void mo7502d(@NonNull View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            C21374c c21374cM7500x = m7500x(view);
            if (c21374cM7500x == null) {
                c21374cM7500x = C21374c.f63315e;
            }
            mo7510r(c21374cM7500x);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: e */
        public void mo7503e(@NonNull WindowInsetsCompat windowInsetsCompat) {
            windowInsetsCompat.m7474u(this.f6377f);
            windowInsetsCompat.m7473t(this.f6378g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f6378g, ((C1658g) obj).f6378g);
            }
            return false;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: g */
        public C21374c mo7504g(int i11) {
            return m7498u(i11, false);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: k */
        public final C21374c mo7505k() {
            if (this.f6376e == null) {
                this.f6376e = C21374c.m68588b(this.f6374c.getSystemWindowInsetLeft(), this.f6374c.getSystemWindowInsetTop(), this.f6374c.getSystemWindowInsetRight(), this.f6374c.getSystemWindowInsetBottom());
            }
            return this.f6376e;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: m */
        public WindowInsetsCompat mo7506m(int i11, int i12, int i13, int i14) {
            C1653b c1653b = new C1653b(WindowInsetsCompat.m7453x(this.f6374c));
            c1653b.m7488d(WindowInsetsCompat.m7452o(mo7505k(), i11, i12, i13, i14));
            c1653b.m7487c(WindowInsetsCompat.m7452o(mo7516i(), i11, i12, i13, i14));
            return c1653b.m7485a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: o */
        public boolean mo7507o() {
            return this.f6374c.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @SuppressLint({"WrongConstant"})
        /* renamed from: p */
        public boolean mo7508p(int i11) {
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i11 & i12) != 0 && !m7513y(i12)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: q */
        public void mo7509q(C21374c[] c21374cArr) {
            this.f6375d = c21374cArr;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: r */
        public void mo7510r(@NonNull C21374c c21374c) {
            this.f6378g = c21374c;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: s */
        public void mo7511s(@Nullable WindowInsetsCompat windowInsetsCompat) {
            this.f6377f = windowInsetsCompat;
        }

        @NonNull
        /* renamed from: v */
        public C21374c m7512v(int i11, boolean z11) {
            C21374c c21374cM7461g;
            int i12;
            if (i11 == 1) {
                return z11 ? C21374c.m68588b(0, Math.max(m7499w().f63317b, mo7505k().f63317b), 0, 0) : C21374c.m68588b(0, mo7505k().f63317b, 0, 0);
            }
            if (i11 == 2) {
                if (z11) {
                    C21374c c21374cM7499w = m7499w();
                    C21374c c21374cMo7516i = mo7516i();
                    return C21374c.m68588b(Math.max(c21374cM7499w.f63316a, c21374cMo7516i.f63316a), 0, Math.max(c21374cM7499w.f63318c, c21374cMo7516i.f63318c), Math.max(c21374cM7499w.f63319d, c21374cMo7516i.f63319d));
                }
                C21374c c21374cMo7505k = mo7505k();
                WindowInsetsCompat windowInsetsCompat = this.f6377f;
                c21374cM7461g = windowInsetsCompat != null ? windowInsetsCompat.m7461g() : null;
                int iMin = c21374cMo7505k.f63319d;
                if (c21374cM7461g != null) {
                    iMin = Math.min(iMin, c21374cM7461g.f63319d);
                }
                return C21374c.m68588b(c21374cMo7505k.f63316a, 0, c21374cMo7505k.f63318c, iMin);
            }
            if (i11 != 8) {
                if (i11 == 16) {
                    return mo7522j();
                }
                if (i11 == 32) {
                    return mo7521h();
                }
                if (i11 == 64) {
                    return mo7523l();
                }
                if (i11 != 128) {
                    return C21374c.f63315e;
                }
                WindowInsetsCompat windowInsetsCompat2 = this.f6377f;
                C1674e c1674eM7459e = windowInsetsCompat2 != null ? windowInsetsCompat2.m7459e() : mo7520f();
                return c1674eM7459e != null ? C21374c.m68588b(c1674eM7459e.m7565b(), c1674eM7459e.m7567d(), c1674eM7459e.m7566c(), c1674eM7459e.m7564a()) : C21374c.f63315e;
            }
            C21374c[] c21374cArr = this.f6375d;
            c21374cM7461g = c21374cArr != null ? c21374cArr[Type.m7479c(8)] : null;
            if (c21374cM7461g != null) {
                return c21374cM7461g;
            }
            C21374c c21374cMo7505k2 = mo7505k();
            C21374c c21374cM7499w2 = m7499w();
            int i13 = c21374cMo7505k2.f63319d;
            if (i13 > c21374cM7499w2.f63319d) {
                return C21374c.m68588b(0, 0, 0, i13);
            }
            C21374c c21374c = this.f6378g;
            return (c21374c == null || c21374c.equals(C21374c.f63315e) || (i12 = this.f6378g.f63319d) <= c21374cM7499w2.f63319d) ? C21374c.f63315e : C21374c.m68588b(0, 0, 0, i12);
        }

        /* renamed from: y */
        public boolean m7513y(int i11) {
            if (i11 != 1 && i11 != 2) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 8 && i11 != 128) {
                    return true;
                }
            }
            return !m7512v(i11, false).equals(C21374c.f63315e);
        }

        public C1658g(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull C1658g c1658g) {
            this(windowInsetsCompat, new WindowInsets(c1658g.f6374c));
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$j */
    public static class C1661j extends C1660i {

        /* renamed from: n */
        public C21374c f6380n;

        /* renamed from: o */
        public C21374c f6381o;

        /* renamed from: p */
        public C21374c f6382p;

        public C1661j(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f6380n = null;
            this.f6381o = null;
            this.f6382p = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: h */
        public C21374c mo7521h() {
            if (this.f6381o == null) {
                this.f6381o = C21374c.m68591e(this.f6374c.getMandatorySystemGestureInsets());
            }
            return this.f6381o;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: j */
        public C21374c mo7522j() {
            if (this.f6380n == null) {
                this.f6380n = C21374c.m68591e(this.f6374c.getSystemGestureInsets());
            }
            return this.f6380n;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: l */
        public C21374c mo7523l() {
            if (this.f6382p == null) {
                this.f6382p = C21374c.m68591e(this.f6374c.getTappableElementInsets());
            }
            return this.f6382p;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1658g, androidx.core.view.WindowInsetsCompat.C1663l
        @NonNull
        /* renamed from: m */
        public WindowInsetsCompat mo7506m(int i11, int i12, int i13, int i14) {
            return WindowInsetsCompat.m7453x(this.f6374c.inset(i11, i12, i13, i14));
        }

        public C1661j(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull C1661j c1661j) {
            super(windowInsetsCompat, c1661j);
            this.f6380n = null;
            this.f6381o = null;
            this.f6382p = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C1659h, androidx.core.view.WindowInsetsCompat.C1663l
        /* renamed from: t */
        public void mo7518t(@Nullable C21374c c21374c) {
        }
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$b */
    public static final class C1653b {

        /* renamed from: a */
        public final C1657f f6359a;

        public C1653b() {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30) {
                this.f6359a = new C1656e();
            } else if (i11 >= 29) {
                this.f6359a = new C1655d();
            } else {
                this.f6359a = new C1654c();
            }
        }

        /* renamed from: a */
        public WindowInsetsCompat m7485a() {
            return this.f6359a.mo7490b();
        }

        /* renamed from: b */
        public C1653b m7486b(int i11, C21374c c21374c) {
            this.f6359a.mo7496c(i11, c21374c);
            return this;
        }

        /* renamed from: c */
        public C1653b m7487c(C21374c c21374c) {
            this.f6359a.mo7491e(c21374c);
            return this;
        }

        /* renamed from: d */
        public C1653b m7488d(C21374c c21374c) {
            this.f6359a.mo7492g(c21374c);
            return this;
        }

        public C1653b(WindowInsetsCompat windowInsetsCompat) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30) {
                this.f6359a = new C1656e(windowInsetsCompat);
            } else if (i11 >= 29) {
                this.f6359a = new C1655d(windowInsetsCompat);
            } else {
                this.f6359a = new C1654c(windowInsetsCompat);
            }
        }
    }

    public WindowInsetsCompat(WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat != null) {
            C1663l c1663l = windowInsetsCompat.f6354a;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30 && (c1663l instanceof C1662k)) {
                this.f6354a = new C1662k(this, (C1662k) c1663l);
            } else if (i11 >= 29 && (c1663l instanceof C1661j)) {
                this.f6354a = new C1661j(this, (C1661j) c1663l);
            } else if (i11 >= 28 && (c1663l instanceof C1660i)) {
                this.f6354a = new C1660i(this, (C1660i) c1663l);
            } else if (c1663l instanceof C1659h) {
                this.f6354a = new C1659h(this, (C1659h) c1663l);
            } else if (c1663l instanceof C1658g) {
                this.f6354a = new C1658g(this, (C1658g) c1663l);
            } else {
                this.f6354a = new C1663l(this);
            }
            c1663l.mo7503e(this);
            return;
        }
        this.f6354a = new C1663l(this);
    }

    /* renamed from: androidx.core.view.WindowInsetsCompat$l */
    public static class C1663l {

        /* renamed from: b */
        public static final WindowInsetsCompat f6384b = new C1653b().m7485a().m7455a().m7456b().m7457c();

        /* renamed from: a */
        public final WindowInsetsCompat f6385a;

        public C1663l(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f6385a = windowInsetsCompat;
        }

        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat mo7519a() {
            return this.f6385a;
        }

        @NonNull
        /* renamed from: b */
        public WindowInsetsCompat mo7514b() {
            return this.f6385a;
        }

        @NonNull
        /* renamed from: c */
        public WindowInsetsCompat mo7515c() {
            return this.f6385a;
        }

        /* renamed from: d */
        public void mo7502d(@NonNull View view) {
        }

        /* renamed from: e */
        public void mo7503e(@NonNull WindowInsetsCompat windowInsetsCompat) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1663l)) {
                return false;
            }
            C1663l c1663l = (C1663l) obj;
            return mo7507o() == c1663l.mo7507o() && mo7517n() == c1663l.mo7517n() && AbstractC1609d.m7151a(mo7505k(), c1663l.mo7505k()) && AbstractC1609d.m7151a(mo7516i(), c1663l.mo7516i()) && AbstractC1609d.m7151a(mo7520f(), c1663l.mo7520f());
        }

        @Nullable
        /* renamed from: f */
        public C1674e mo7520f() {
            return null;
        }

        @NonNull
        /* renamed from: g */
        public C21374c mo7504g(int i11) {
            return C21374c.f63315e;
        }

        @NonNull
        /* renamed from: h */
        public C21374c mo7521h() {
            return mo7505k();
        }

        public int hashCode() {
            return AbstractC1609d.m7152b(Boolean.valueOf(mo7507o()), Boolean.valueOf(mo7517n()), mo7505k(), mo7516i(), mo7520f());
        }

        @NonNull
        /* renamed from: i */
        public C21374c mo7516i() {
            return C21374c.f63315e;
        }

        @NonNull
        /* renamed from: j */
        public C21374c mo7522j() {
            return mo7505k();
        }

        @NonNull
        /* renamed from: k */
        public C21374c mo7505k() {
            return C21374c.f63315e;
        }

        @NonNull
        /* renamed from: l */
        public C21374c mo7523l() {
            return mo7505k();
        }

        @NonNull
        /* renamed from: m */
        public WindowInsetsCompat mo7506m(int i11, int i12, int i13, int i14) {
            return f6384b;
        }

        /* renamed from: n */
        public boolean mo7517n() {
            return false;
        }

        /* renamed from: o */
        public boolean mo7507o() {
            return false;
        }

        /* renamed from: p */
        public boolean mo7508p(int i11) {
            return true;
        }

        /* renamed from: s */
        public void mo7511s(@Nullable WindowInsetsCompat windowInsetsCompat) {
        }

        /* renamed from: q */
        public void mo7509q(C21374c[] c21374cArr) {
        }

        /* renamed from: r */
        public void mo7510r(@NonNull C21374c c21374c) {
        }

        /* renamed from: t */
        public void mo7518t(C21374c c21374c) {
        }
    }
}
