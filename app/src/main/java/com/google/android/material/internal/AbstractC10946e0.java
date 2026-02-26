package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import androidx.core.view.C1707u0;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import k10.AbstractC17645m;
import v10.AbstractC22329c;

/* renamed from: com.google.android.material.internal.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC10946e0 {

    /* renamed from: com.google.android.material.internal.e0$a */
    /* loaded from: classes5.dex */
    public class a implements d {

        /* renamed from: a */
        public final /* synthetic */ boolean f33744a;

        /* renamed from: b */
        public final /* synthetic */ boolean f33745b;

        /* renamed from: c */
        public final /* synthetic */ boolean f33746c;

        /* renamed from: d */
        public final /* synthetic */ d f33747d;

        public a(boolean z11, boolean z12, boolean z13, d dVar) {
            this.f33744a = z11;
            this.f33745b = z12;
            this.f33746c = z13;
            this.f33747d = dVar;
        }

        @Override // com.google.android.material.internal.AbstractC10946e0.d
        /* renamed from: a */
        public WindowInsetsCompat mo38119a(View view, WindowInsetsCompat windowInsetsCompat, e eVar) {
            if (this.f33744a) {
                eVar.f33753d += windowInsetsCompat.m7463i();
            }
            boolean zM39128o = AbstractC10946e0.m39128o(view);
            if (this.f33745b) {
                if (zM39128o) {
                    eVar.f33752c += windowInsetsCompat.m7464j();
                } else {
                    eVar.f33750a += windowInsetsCompat.m7464j();
                }
            }
            if (this.f33746c) {
                if (zM39128o) {
                    eVar.f33750a += windowInsetsCompat.m7465k();
                } else {
                    eVar.f33752c += windowInsetsCompat.m7465k();
                }
            }
            eVar.m39133a(view);
            d dVar = this.f33747d;
            return dVar != null ? dVar.mo38119a(view, windowInsetsCompat, eVar) : windowInsetsCompat;
        }
    }

    /* renamed from: com.google.android.material.internal.e0$b */
    public class b implements InterfaceC1706u {

        /* renamed from: a */
        public final /* synthetic */ d f33748a;

        /* renamed from: b */
        public final /* synthetic */ e f33749b;

        public b(d dVar, e eVar) {
            this.f33748a = dVar;
            this.f33749b = eVar;
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
            return this.f33748a.mo38119a(view, windowInsetsCompat, new e(this.f33749b));
        }
    }

    /* renamed from: com.google.android.material.internal.e0$c */
    public class c implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            ViewCompat.m7296v0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.google.android.material.internal.e0$d */
    public interface d {
        /* renamed from: a */
        WindowInsetsCompat mo38119a(View view, WindowInsetsCompat windowInsetsCompat, e eVar);
    }

    /* renamed from: b */
    public static Rect m39115b(View view, View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i13 = i11 - iArr2[0];
        int i14 = i12 - iArr2[1];
        return new Rect(i13, i14, view2.getWidth() + i13, view2.getHeight() + i14);
    }

    /* renamed from: c */
    public static Rect m39116c(View view) {
        return m39117d(view, 0);
    }

    /* renamed from: d */
    public static Rect m39117d(View view, int i11) {
        return new Rect(view.getLeft(), view.getTop() + i11, view.getRight(), view.getBottom() + i11);
    }

    /* renamed from: e */
    public static void m39118e(View view, AttributeSet attributeSet, int i11, int i12, d dVar) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, AbstractC17645m.f51655d4, i11, i12);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51669e4, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51683f4, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51697g4, false);
        typedArrayObtainStyledAttributes.recycle();
        m39119f(view, new a(z11, z12, z13, dVar));
    }

    /* renamed from: f */
    public static void m39119f(View view, d dVar) {
        ViewCompat.m7230R0(view, new b(dVar, new e(ViewCompat.m7221N(view), view.getPaddingTop(), ViewCompat.m7219M(view), view.getPaddingBottom())));
        m39130q(view);
    }

    /* renamed from: g */
    public static float m39120g(Context context, int i11) {
        return TypedValue.applyDimension(1, i11, context.getResources().getDisplayMetrics());
    }

    /* renamed from: h */
    public static Integer m39121h(View view) {
        ColorStateList colorStateListM71222g = AbstractC22329c.m71222g(view.getBackground());
        if (colorStateListM71222g != null) {
            return Integer.valueOf(colorStateListM71222g.getDefaultColor());
        }
        return null;
    }

    /* renamed from: i */
    public static ViewGroup m39122i(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    /* renamed from: j */
    public static InterfaceC10942c0 m39123j(View view) {
        return m39125l(m39122i(view));
    }

    /* renamed from: k */
    public static InputMethodManager m39124k(View view) {
        return (InputMethodManager) ContextCompat.m6908l(view.getContext(), InputMethodManager.class);
    }

    /* renamed from: l */
    public static InterfaceC10942c0 m39125l(View view) {
        if (view == null) {
            return null;
        }
        return new C10940b0(view);
    }

    /* renamed from: m */
    public static float m39126m(View view) {
        float fM7197B = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fM7197B += ViewCompat.m7197B((View) parent);
        }
        return fM7197B;
    }

    /* renamed from: n */
    public static void m39127n(View view, boolean z11) {
        C1707u0 c1707u0M7233T;
        if (z11 && (c1707u0M7233T = ViewCompat.m7233T(view)) != null) {
            c1707u0M7233T.m7707b(WindowInsetsCompat.Type.m7478b());
            return;
        }
        InputMethodManager inputMethodManagerM39124k = m39124k(view);
        if (inputMethodManagerM39124k != null) {
            inputMethodManagerM39124k.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: o */
    public static boolean m39128o(View view) {
        return ViewCompat.m7209H(view) == 1;
    }

    /* renamed from: p */
    public static PorterDuff.Mode m39129p(int i11, PorterDuff.Mode mode) {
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

    /* renamed from: q */
    public static void m39130q(View view) {
        if (ViewCompat.m7254c0(view)) {
            ViewCompat.m7296v0(view);
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    /* renamed from: r */
    public static void m39131r(final View view, final boolean z11) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.d0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC10946e0.m39132s(view, z11);
            }
        });
    }

    /* renamed from: s */
    public static void m39132s(View view, boolean z11) {
        C1707u0 c1707u0M7233T;
        if (!z11 || (c1707u0M7233T = ViewCompat.m7233T(view)) == null) {
            m39124k(view).showSoftInput(view, 1);
        } else {
            c1707u0M7233T.m7712g(WindowInsetsCompat.Type.m7478b());
        }
    }

    /* renamed from: com.google.android.material.internal.e0$e */
    public static class e {

        /* renamed from: a */
        public int f33750a;

        /* renamed from: b */
        public int f33751b;

        /* renamed from: c */
        public int f33752c;

        /* renamed from: d */
        public int f33753d;

        public e(int i11, int i12, int i13, int i14) {
            this.f33750a = i11;
            this.f33751b = i12;
            this.f33752c = i13;
            this.f33753d = i14;
        }

        /* renamed from: a */
        public void m39133a(View view) {
            ViewCompat.m7234T0(view, this.f33750a, this.f33751b, this.f33752c, this.f33753d);
        }

        public e(e eVar) {
            this.f33750a = eVar.f33750a;
            this.f33751b = eVar.f33751b;
            this.f33752c = eVar.f33752c;
            this.f33753d = eVar.f33753d;
        }
    }
}
