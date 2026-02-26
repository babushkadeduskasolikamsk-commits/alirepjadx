package androidx.core.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1614i;
import androidx.core.view.C1665a;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p007a3.C0105y;
import p007a3.InterfaceC0082b0;
import p315j$.util.Objects;
import p421n2.AbstractC19339c;

/* loaded from: classes.dex */
public abstract class ViewCompat {

    /* renamed from: c */
    public static Field f6298c;

    /* renamed from: e */
    public static ThreadLocal f6300e;

    /* renamed from: a */
    public static final AtomicInteger f6296a = new AtomicInteger(1);

    /* renamed from: b */
    public static WeakHashMap f6297b = null;

    /* renamed from: d */
    public static boolean f6299d = false;

    /* renamed from: f */
    public static final int[] f6301f = {AbstractC19339c.f56662b, AbstractC19339c.f56663c, AbstractC19339c.f56674n, AbstractC19339c.f56685y, AbstractC19339c.f56643B, AbstractC19339c.f56644C, AbstractC19339c.f56645D, AbstractC19339c.f56646E, AbstractC19339c.f56647F, AbstractC19339c.f56648G, AbstractC19339c.f56664d, AbstractC19339c.f56665e, AbstractC19339c.f56666f, AbstractC19339c.f56667g, AbstractC19339c.f56668h, AbstractC19339c.f56669i, AbstractC19339c.f56670j, AbstractC19339c.f56671k, AbstractC19339c.f56672l, AbstractC19339c.f56673m, AbstractC19339c.f56675o, AbstractC19339c.f56676p, AbstractC19339c.f56677q, AbstractC19339c.f56678r, AbstractC19339c.f56679s, AbstractC19339c.f56680t, AbstractC19339c.f56681u, AbstractC19339c.f56682v, AbstractC19339c.f56683w, AbstractC19339c.f56684x, AbstractC19339c.f56686z, AbstractC19339c.f56642A};

    /* renamed from: g */
    public static final InterfaceC1709w f6302g = new InterfaceC1709w() { // from class: androidx.core.view.d0
        @Override // androidx.core.view.InterfaceC1709w
        /* renamed from: a */
        public final ContentInfoCompat mo1905a(ContentInfoCompat contentInfoCompat) {
            return ViewCompat.m7247a(contentInfoCompat);
        }
    };

    /* renamed from: h */
    public static final ViewTreeObserverOnGlobalLayoutListenerC1628e f6303h = new ViewTreeObserverOnGlobalLayoutListenerC1628e();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface FocusDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface FocusRealDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface FocusRelativeDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface NestedScrollType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface ScrollAxis {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface ScrollIndicators {
    }

    /* renamed from: androidx.core.view.ViewCompat$a */
    public class C1624a extends AbstractC1629f {
        public C1624a(int i11, Class cls, int i12) {
            super(i11, cls, i12);
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean mo7305d(View view) {
            return Boolean.valueOf(C1640q.m7391c(view));
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo7306e(View view, Boolean bool) {
            C1640q.m7395g(view, bool.booleanValue());
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo7307h(Boolean bool, Boolean bool2) {
            return !m7325a(bool, bool2);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$b */
    public class C1625b extends AbstractC1629f {
        public C1625b(int i11, Class cls, int i12, int i13) {
            super(i11, cls, i12, i13);
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public CharSequence mo7305d(View view) {
            return C1640q.m7389a(view);
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo7306e(View view, CharSequence charSequence) {
            C1640q.m7394f(view, charSequence);
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo7307h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$c */
    public class C1626c extends AbstractC1629f {
        public C1626c(int i11, Class cls, int i12, int i13) {
            super(i11, cls, i12, i13);
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public CharSequence mo7305d(View view) {
            return C1642s.m7398a(view);
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo7306e(View view, CharSequence charSequence) {
            C1642s.m7400c(view, charSequence);
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo7307h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$d */
    public class C1627d extends AbstractC1629f {
        public C1627d(int i11, Class cls, int i12) {
            super(i11, cls, i12);
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean mo7305d(View view) {
            return Boolean.valueOf(C1640q.m7390b(view));
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo7306e(View view, Boolean bool) {
            C1640q.m7393e(view, bool.booleanValue());
        }

        @Override // androidx.core.view.ViewCompat.AbstractC1629f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo7307h(Boolean bool, Boolean bool2) {
            return !m7325a(bool, bool2);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$e */
    public static class ViewTreeObserverOnGlobalLayoutListenerC1628e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final WeakHashMap f6304a = new WeakHashMap();

        /* renamed from: a */
        public void m7320a(View view) {
            this.f6304a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (C1634k.m7358b(view)) {
                m7322c(view);
            }
        }

        /* renamed from: b */
        public final void m7321b(View view, boolean z11) {
            boolean z12 = view.isShown() && view.getWindowVisibility() == 0;
            if (z11 != z12) {
                ViewCompat.m7268h0(view, z12 ? 16 : 32);
                this.f6304a.put(view, Boolean.valueOf(z12));
            }
        }

        /* renamed from: c */
        public final void m7322c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        /* renamed from: d */
        public void m7323d(View view) {
            this.f6304a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m7324e(view);
        }

        /* renamed from: e */
        public final void m7324e(View view) {
            C1631h.m7343m(view.getViewTreeObserver(), this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry entry : this.f6304a.entrySet()) {
                    m7321b((View) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m7322c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$f */
    public static abstract class AbstractC1629f {

        /* renamed from: a */
        public final int f6305a;

        /* renamed from: b */
        public final Class f6306b;

        /* renamed from: c */
        public final int f6307c;

        /* renamed from: d */
        public final int f6308d;

        public AbstractC1629f(int i11, Class cls, int i12) {
            this(i11, cls, 0, i12);
        }

        /* renamed from: a */
        public boolean m7325a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        /* renamed from: b */
        public final boolean m7326b() {
            return true;
        }

        /* renamed from: c */
        public final boolean m7327c() {
            return Build.VERSION.SDK_INT >= this.f6307c;
        }

        /* renamed from: d */
        public abstract Object mo7305d(View view);

        /* renamed from: e */
        public abstract void mo7306e(View view, Object obj);

        /* renamed from: f */
        public Object m7328f(View view) {
            if (m7327c()) {
                return mo7305d(view);
            }
            if (!m7326b()) {
                return null;
            }
            Object tag = view.getTag(this.f6305a);
            if (this.f6306b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        /* renamed from: g */
        public void m7329g(View view, Object obj) {
            if (m7327c()) {
                mo7306e(view, obj);
            } else if (m7326b() && mo7307h(m7328f(view), obj)) {
                ViewCompat.m7281o(view);
                view.setTag(this.f6305a, obj);
                ViewCompat.m7268h0(view, this.f6308d);
            }
        }

        /* renamed from: h */
        public abstract boolean mo7307h(Object obj, Object obj2);

        public AbstractC1629f(int i11, Class cls, int i12, int i13) {
            this.f6305a = i11;
            this.f6306b = cls;
            this.f6308d = i12;
            this.f6307c = i13;
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$g */
    /* loaded from: classes3.dex */
    public static class C1630g {
        @DoNotInline
        /* renamed from: a */
        public static boolean m7330a(@NonNull View view) {
            return view.hasOnClickListeners();
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$h */
    public static class C1631h {
        @DoNotInline
        /* renamed from: a */
        public static boolean m7331a(View view) {
            return view.getFitsSystemWindows();
        }

        @DoNotInline
        /* renamed from: b */
        public static int m7332b(View view) {
            return view.getImportantForAccessibility();
        }

        @DoNotInline
        /* renamed from: c */
        public static int m7333c(View view) {
            return view.getMinimumHeight();
        }

        @DoNotInline
        /* renamed from: d */
        public static int m7334d(View view) {
            return view.getMinimumWidth();
        }

        @DoNotInline
        /* renamed from: e */
        public static ViewParent m7335e(View view) {
            return view.getParentForAccessibility();
        }

        @DoNotInline
        /* renamed from: f */
        public static int m7336f(View view) {
            return view.getWindowSystemUiVisibility();
        }

        @DoNotInline
        /* renamed from: g */
        public static boolean m7337g(View view) {
            return view.hasOverlappingRendering();
        }

        @DoNotInline
        /* renamed from: h */
        public static boolean m7338h(View view) {
            return view.hasTransientState();
        }

        @DoNotInline
        /* renamed from: i */
        public static boolean m7339i(View view, int i11, Bundle bundle) {
            return view.performAccessibilityAction(i11, bundle);
        }

        @DoNotInline
        /* renamed from: j */
        public static void m7340j(View view) {
            view.postInvalidateOnAnimation();
        }

        @DoNotInline
        /* renamed from: k */
        public static void m7341k(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        @DoNotInline
        /* renamed from: l */
        public static void m7342l(View view, Runnable runnable, long j11) {
            view.postOnAnimationDelayed(runnable, j11);
        }

        @DoNotInline
        /* renamed from: m */
        public static void m7343m(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        @DoNotInline
        /* renamed from: n */
        public static void m7344n(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        @DoNotInline
        /* renamed from: o */
        public static void m7345o(View view, boolean z11) {
            view.setHasTransientState(z11);
        }

        @DoNotInline
        /* renamed from: p */
        public static void m7346p(View view, int i11) {
            view.setImportantForAccessibility(i11);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$i */
    public static class C1632i {
        @DoNotInline
        /* renamed from: a */
        public static int m7347a() {
            return View.generateViewId();
        }

        @DoNotInline
        /* renamed from: b */
        public static Display m7348b(@NonNull View view) {
            return view.getDisplay();
        }

        @DoNotInline
        /* renamed from: c */
        public static int m7349c(View view) {
            return view.getLayoutDirection();
        }

        @DoNotInline
        /* renamed from: d */
        public static int m7350d(View view) {
            return view.getPaddingEnd();
        }

        @DoNotInline
        /* renamed from: e */
        public static int m7351e(View view) {
            return view.getPaddingStart();
        }

        @DoNotInline
        /* renamed from: f */
        public static boolean m7352f(View view) {
            return view.isPaddingRelative();
        }

        @DoNotInline
        /* renamed from: g */
        public static void m7353g(View view, int i11) {
            view.setLabelFor(i11);
        }

        @DoNotInline
        /* renamed from: h */
        public static void m7354h(View view, int i11, int i12, int i13, int i14) {
            view.setPaddingRelative(i11, i12, i13, i14);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$j */
    /* loaded from: classes3.dex */
    public static class C1633j {
        @DoNotInline
        /* renamed from: a */
        public static Rect m7355a(@NonNull View view) {
            return view.getClipBounds();
        }

        @DoNotInline
        /* renamed from: b */
        public static void m7356b(@NonNull View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$k */
    public static class C1634k {
        @DoNotInline
        /* renamed from: a */
        public static int m7357a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        @DoNotInline
        /* renamed from: b */
        public static boolean m7358b(@NonNull View view) {
            return view.isAttachedToWindow();
        }

        @DoNotInline
        /* renamed from: c */
        public static boolean m7359c(@NonNull View view) {
            return view.isLaidOut();
        }

        @DoNotInline
        /* renamed from: d */
        public static void m7360d(ViewParent viewParent, View view, View view2, int i11) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i11);
        }

        @DoNotInline
        /* renamed from: e */
        public static void m7361e(View view, int i11) {
            view.setAccessibilityLiveRegion(i11);
        }

        @DoNotInline
        /* renamed from: f */
        public static void m7362f(AccessibilityEvent accessibilityEvent, int i11) {
            accessibilityEvent.setContentChangeTypes(i11);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$l */
    public static class C1635l {
        @DoNotInline
        /* renamed from: a */
        public static WindowInsets m7363a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        /* renamed from: b */
        public static WindowInsets m7364b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        /* renamed from: c */
        public static void m7365c(View view) {
            view.requestApplyInsets();
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$m */
    public static class C1636m {

        /* renamed from: androidx.core.view.ViewCompat$m$a */
        public class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a */
            public WindowInsetsCompat f6309a = null;

            /* renamed from: b */
            public final /* synthetic */ View f6310b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC1706u f6311c;

            public a(View view, InterfaceC1706u interfaceC1706u) {
                this.f6310b = view;
                this.f6311c = interfaceC1706u;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                WindowInsetsCompat windowInsetsCompatM7454y = WindowInsetsCompat.m7454y(windowInsets, view);
                int i11 = Build.VERSION.SDK_INT;
                if (i11 < 30) {
                    C1636m.m7366a(windowInsets, this.f6310b);
                    if (windowInsetsCompatM7454y.equals(this.f6309a)) {
                        return this.f6311c.mo1472x0(view, windowInsetsCompatM7454y).m7476w();
                    }
                }
                this.f6309a = windowInsetsCompatM7454y;
                WindowInsetsCompat windowInsetsCompatMo1472x0 = this.f6311c.mo1472x0(view, windowInsetsCompatM7454y);
                if (i11 >= 30) {
                    return windowInsetsCompatMo1472x0.m7476w();
                }
                ViewCompat.m7296v0(view);
                return windowInsetsCompatMo1472x0.m7476w();
            }
        }

        @DoNotInline
        /* renamed from: a */
        public static void m7366a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(AbstractC19339c.f56660S);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        @DoNotInline
        /* renamed from: b */
        public static WindowInsetsCompat m7367b(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Rect rect) {
            WindowInsets windowInsetsM7476w = windowInsetsCompat.m7476w();
            if (windowInsetsM7476w != null) {
                return WindowInsetsCompat.m7454y(view.computeSystemWindowInsets(windowInsetsM7476w, rect), view);
            }
            rect.setEmpty();
            return windowInsetsCompat;
        }

        @DoNotInline
        /* renamed from: c */
        public static ColorStateList m7368c(View view) {
            return view.getBackgroundTintList();
        }

        @DoNotInline
        /* renamed from: d */
        public static PorterDuff.Mode m7369d(View view) {
            return view.getBackgroundTintMode();
        }

        @DoNotInline
        /* renamed from: e */
        public static float m7370e(View view) {
            return view.getElevation();
        }

        @Nullable
        @DoNotInline
        /* renamed from: f */
        public static WindowInsetsCompat m7371f(@NonNull View view) {
            return WindowInsetsCompat.C1652a.m7484a(view);
        }

        @DoNotInline
        /* renamed from: g */
        public static String m7372g(View view) {
            return view.getTransitionName();
        }

        @DoNotInline
        /* renamed from: h */
        public static float m7373h(View view) {
            return view.getTranslationZ();
        }

        @DoNotInline
        /* renamed from: i */
        public static float m7374i(@NonNull View view) {
            return view.getZ();
        }

        @DoNotInline
        /* renamed from: j */
        public static boolean m7375j(View view) {
            return view.isNestedScrollingEnabled();
        }

        @DoNotInline
        /* renamed from: k */
        public static void m7376k(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        @DoNotInline
        /* renamed from: l */
        public static void m7377l(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        @DoNotInline
        /* renamed from: m */
        public static void m7378m(View view, float f11) {
            view.setElevation(f11);
        }

        @DoNotInline
        /* renamed from: n */
        public static void m7379n(@NonNull View view, @Nullable InterfaceC1706u interfaceC1706u) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(AbstractC19339c.f56653L, interfaceC1706u);
            }
            if (interfaceC1706u == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(AbstractC19339c.f56660S));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, interfaceC1706u));
            }
        }

        @DoNotInline
        /* renamed from: o */
        public static void m7380o(View view, String str) {
            view.setTransitionName(str);
        }

        @DoNotInline
        /* renamed from: p */
        public static void m7381p(View view, float f11) {
            view.setTranslationZ(f11);
        }

        @DoNotInline
        /* renamed from: q */
        public static void m7382q(@NonNull View view, float f11) {
            view.setZ(f11);
        }

        @DoNotInline
        /* renamed from: r */
        public static void m7383r(View view) {
            view.stopNestedScroll();
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$n */
    public static class C1637n {
        @Nullable
        /* renamed from: a */
        public static WindowInsetsCompat m7384a(@NonNull View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            WindowInsetsCompat windowInsetsCompatM7453x = WindowInsetsCompat.m7453x(rootWindowInsets);
            windowInsetsCompatM7453x.m7474u(windowInsetsCompatM7453x);
            windowInsetsCompatM7453x.m7458d(view.getRootView());
            return windowInsetsCompatM7453x;
        }

        @DoNotInline
        /* renamed from: b */
        public static void m7385b(@NonNull View view, int i11, int i12) {
            view.setScrollIndicators(i11, i12);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$o */
    public static class C1638o {
        @DoNotInline
        /* renamed from: a */
        public static void m7386a(@NonNull View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$p */
    public static class C1639p {
        @DoNotInline
        /* renamed from: a */
        public static int m7387a(View view) {
            return view.getImportantForAutofill();
        }

        @DoNotInline
        /* renamed from: b */
        public static void m7388b(View view, int i11) {
            view.setImportantForAutofill(i11);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$q */
    public static class C1640q {
        @DoNotInline
        /* renamed from: a */
        public static CharSequence m7389a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        @DoNotInline
        /* renamed from: b */
        public static boolean m7390b(View view) {
            return view.isAccessibilityHeading();
        }

        @DoNotInline
        /* renamed from: c */
        public static boolean m7391c(View view) {
            return view.isScreenReaderFocusable();
        }

        @DoNotInline
        /* renamed from: d */
        public static <T> T m7392d(View view, int i11) {
            return (T) view.requireViewById(i11);
        }

        @DoNotInline
        /* renamed from: e */
        public static void m7393e(View view, boolean z11) {
            view.setAccessibilityHeading(z11);
        }

        @DoNotInline
        /* renamed from: f */
        public static void m7394f(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        @DoNotInline
        /* renamed from: g */
        public static void m7395g(View view, boolean z11) {
            view.setScreenReaderFocusable(z11);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$r */
    public static class C1641r {
        @DoNotInline
        /* renamed from: a */
        public static View.AccessibilityDelegate m7396a(View view) {
            return view.getAccessibilityDelegate();
        }

        @DoNotInline
        /* renamed from: b */
        public static void m7397b(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i11, int i12) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i11, i12);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$s */
    public static class C1642s {
        @DoNotInline
        /* renamed from: a */
        public static CharSequence m7398a(View view) {
            return view.getStateDescription();
        }

        @Nullable
        /* renamed from: b */
        public static C1707u0 m7399b(@NonNull View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return C1707u0.m7705h(windowInsetsController);
            }
            return null;
        }

        @DoNotInline
        /* renamed from: c */
        public static void m7400c(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$t */
    /* loaded from: classes3.dex */
    public static final class C1643t {
        @Nullable
        @DoNotInline
        /* renamed from: a */
        public static String[] m7401a(@NonNull View view) {
            return view.getReceiveContentMimeTypes();
        }

        @Nullable
        @DoNotInline
        /* renamed from: b */
        public static ContentInfoCompat m7402b(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
            ContentInfo contentInfoM7185f = contentInfoCompat.m7185f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM7185f);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoM7185f ? contentInfoCompat : ContentInfoCompat.m7181g(contentInfoPerformReceiveContent);
        }

        @DoNotInline
        /* renamed from: c */
        public static void m7403c(@NonNull View view, @Nullable String[] strArr, @Nullable InterfaceC1708v interfaceC1708v) {
            if (interfaceC1708v == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new OnReceiveContentListenerC1644u(interfaceC1708v));
            }
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$u */
    /* loaded from: classes3.dex */
    public static final class OnReceiveContentListenerC1644u implements OnReceiveContentListener {

        /* renamed from: a */
        public final InterfaceC1708v f6312a;

        public OnReceiveContentListenerC1644u(InterfaceC1708v interfaceC1708v) {
            this.f6312a = interfaceC1708v;
        }

        @Override // android.view.OnReceiveContentListener
        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            ContentInfoCompat contentInfoCompatM7181g = ContentInfoCompat.m7181g(contentInfo);
            ContentInfoCompat contentInfoCompatMo7728a = this.f6312a.mo7728a(view, contentInfoCompatM7181g);
            if (contentInfoCompatMo7728a == null) {
                return null;
            }
            return contentInfoCompatMo7728a == contentInfoCompatM7181g ? contentInfo : contentInfoCompatMo7728a.m7185f();
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$v */
    /* loaded from: classes3.dex */
    public static class C1645v {

        /* renamed from: d */
        public static final ArrayList f6313d = new ArrayList();

        /* renamed from: a */
        public WeakHashMap f6314a = null;

        /* renamed from: b */
        public SparseArray f6315b = null;

        /* renamed from: c */
        public WeakReference f6316c = null;

        /* renamed from: a */
        public static C1645v m7404a(View view) {
            C1645v c1645v = (C1645v) view.getTag(AbstractC19339c.f56658Q);
            if (c1645v != null) {
                return c1645v;
            }
            C1645v c1645v2 = new C1645v();
            view.setTag(AbstractC19339c.f56658Q, c1645v2);
            return c1645v2;
        }

        /* renamed from: b */
        public boolean m7405b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m7410g();
            }
            View viewM7406c = m7406c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewM7406c != null && !KeyEvent.isModifierKey(keyCode)) {
                    m7407d().put(keyCode, new WeakReference(viewM7406c));
                }
            }
            return viewM7406c != null;
        }

        /* renamed from: c */
        public final View m7406c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.f6314a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewM7406c = m7406c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewM7406c != null) {
                            return viewM7406c;
                        }
                    }
                }
                if (m7408e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* renamed from: d */
        public final SparseArray m7407d() {
            if (this.f6315b == null) {
                this.f6315b = new SparseArray();
            }
            return this.f6315b;
        }

        /* renamed from: e */
        public final boolean m7408e(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(AbstractC19339c.f56659R);
            if (arrayList == null || arrayList.size() - 1 < 0) {
                return false;
            }
            AbstractC0272a.m854a(arrayList.get(size));
            throw null;
        }

        /* renamed from: f */
        public boolean m7409f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int iIndexOfKey;
            WeakReference weakReference2 = this.f6316c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f6316c = new WeakReference(keyEvent);
            SparseArray sparseArrayM7407d = m7407d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayM7407d.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArrayM7407d.valueAt(iIndexOfKey);
                sparseArrayM7407d.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArrayM7407d.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && ViewCompat.m7254c0(view)) {
                m7408e(view, keyEvent);
            }
            return true;
        }

        /* renamed from: g */
        public final void m7410g() {
            WeakHashMap weakHashMap = this.f6314a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f6313d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f6314a == null) {
                        this.f6314a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = f6313d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f6314a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f6314a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: A */
    public static Display m7195A(View view) {
        return C1632i.m7348b(view);
    }

    /* renamed from: A0 */
    public static void m7196A0(View view, C1665a c1665a) {
        if (c1665a == null && (m7287r(view) instanceof C1665a.a)) {
            c1665a = new C1665a();
        }
        m7222N0(view);
        view.setAccessibilityDelegate(c1665a == null ? null : c1665a.m7528d());
    }

    /* renamed from: B */
    public static float m7197B(View view) {
        return C1636m.m7370e(view);
    }

    /* renamed from: B0 */
    public static void m7198B0(View view, boolean z11) {
        m7250b().m7329g(view, Boolean.valueOf(z11));
    }

    /* renamed from: C */
    public static Rect m7199C() {
        if (f6300e == null) {
            f6300e = new ThreadLocal();
        }
        Rect rect = (Rect) f6300e.get();
        if (rect == null) {
            rect = new Rect();
            f6300e.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* renamed from: C0 */
    public static void m7200C0(View view, int i11) {
        C1634k.m7361e(view, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public static InterfaceC1709w m7201D(View view) {
        return view instanceof InterfaceC1709w ? (InterfaceC1709w) view : f6302g;
    }

    /* renamed from: D0 */
    public static void m7202D0(View view, CharSequence charSequence) {
        m7278m0().m7329g(view, charSequence);
        if (charSequence != null) {
            f6303h.m7320a(view);
        } else {
            f6303h.m7323d(view);
        }
    }

    /* renamed from: E */
    public static boolean m7203E(View view) {
        return C1631h.m7331a(view);
    }

    /* renamed from: E0 */
    public static void m7204E0(View view, float f11) {
        view.setAlpha(f11);
    }

    /* renamed from: F */
    public static int m7205F(View view) {
        return C1631h.m7332b(view);
    }

    /* renamed from: F0 */
    public static void m7206F0(View view, Drawable drawable) {
        C1631h.m7344n(view, drawable);
    }

    /* renamed from: G */
    public static int m7207G(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1639p.m7387a(view);
        }
        return 0;
    }

    /* renamed from: G0 */
    public static void m7208G0(View view, ColorStateList colorStateList) {
        int i11 = Build.VERSION.SDK_INT;
        C1636m.m7376k(view, colorStateList);
        if (i11 == 21) {
            Drawable background = view.getBackground();
            boolean z11 = (C1636m.m7368c(view) == null && C1636m.m7369d(view) == null) ? false : true;
            if (background == null || !z11) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            C1631h.m7344n(view, background);
        }
    }

    /* renamed from: H */
    public static int m7209H(View view) {
        return C1632i.m7349c(view);
    }

    /* renamed from: H0 */
    public static void m7210H0(View view, PorterDuff.Mode mode) {
        int i11 = Build.VERSION.SDK_INT;
        C1636m.m7377l(view, mode);
        if (i11 == 21) {
            Drawable background = view.getBackground();
            boolean z11 = (C1636m.m7368c(view) == null && C1636m.m7369d(view) == null) ? false : true;
            if (background == null || !z11) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            C1631h.m7344n(view, background);
        }
    }

    /* renamed from: I */
    public static int m7211I(View view) {
        return view.getMeasuredState();
    }

    /* renamed from: I0 */
    public static void m7212I0(View view, Rect rect) {
        C1633j.m7356b(view, rect);
    }

    /* renamed from: J */
    public static int m7213J(View view) {
        return C1631h.m7333c(view);
    }

    /* renamed from: J0 */
    public static void m7214J0(View view, float f11) {
        C1636m.m7378m(view, f11);
    }

    /* renamed from: K */
    public static int m7215K(View view) {
        return C1631h.m7334d(view);
    }

    /* renamed from: K0 */
    public static void m7216K0(View view, boolean z11) {
        view.setFitsSystemWindows(z11);
    }

    /* renamed from: L */
    public static String[] m7217L(View view) {
        return Build.VERSION.SDK_INT >= 31 ? C1643t.m7401a(view) : (String[]) view.getTag(AbstractC19339c.f56655N);
    }

    /* renamed from: L0 */
    public static void m7218L0(View view, boolean z11) {
        C1631h.m7345o(view, z11);
    }

    /* renamed from: M */
    public static int m7219M(View view) {
        return C1632i.m7350d(view);
    }

    /* renamed from: M0 */
    public static void m7220M0(View view, int i11) {
        C1631h.m7346p(view, i11);
    }

    /* renamed from: N */
    public static int m7221N(View view) {
        return C1632i.m7351e(view);
    }

    /* renamed from: N0 */
    public static void m7222N0(View view) {
        if (m7205F(view) == 0) {
            m7220M0(view, 1);
        }
    }

    /* renamed from: O */
    public static ViewParent m7223O(View view) {
        return C1631h.m7335e(view);
    }

    /* renamed from: O0 */
    public static void m7224O0(View view, int i11) {
        if (Build.VERSION.SDK_INT >= 26) {
            C1639p.m7388b(view, i11);
        }
    }

    /* renamed from: P */
    public static WindowInsetsCompat m7225P(View view) {
        return Build.VERSION.SDK_INT >= 23 ? C1637n.m7384a(view) : C1636m.m7371f(view);
    }

    /* renamed from: P0 */
    public static void m7226P0(View view, int i11) {
        C1632i.m7353g(view, i11);
    }

    /* renamed from: Q */
    public static CharSequence m7227Q(View view) {
        return (CharSequence) m7258d1().m7328f(view);
    }

    /* renamed from: Q0 */
    public static void m7228Q0(View view, int i11, Paint paint) {
        view.setLayerType(i11, paint);
    }

    /* renamed from: R */
    public static String m7229R(View view) {
        return C1636m.m7372g(view);
    }

    /* renamed from: R0 */
    public static void m7230R0(View view, InterfaceC1706u interfaceC1706u) {
        C1636m.m7379n(view, interfaceC1706u);
    }

    /* renamed from: S */
    public static float m7231S(View view) {
        return C1636m.m7373h(view);
    }

    /* renamed from: S0 */
    public static void m7232S0(View view, String[] strArr, InterfaceC1708v interfaceC1708v) {
        if (Build.VERSION.SDK_INT >= 31) {
            C1643t.m7403c(view, strArr, interfaceC1708v);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z11 = false;
        if (interfaceC1708v != null) {
            AbstractC1614i.m7163b(strArr != null, "When the listener is set, MIME types must also be set");
        }
        if (strArr != null) {
            int length = strArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (strArr[i11].startsWith("*")) {
                    z11 = true;
                    break;
                }
                i11++;
            }
            AbstractC1614i.m7163b(!z11, "A MIME type set here must not start with *: " + Arrays.toString(strArr));
        }
        view.setTag(AbstractC19339c.f56655N, strArr);
        view.setTag(AbstractC19339c.f56654M, interfaceC1708v);
    }

    /* renamed from: T */
    public static C1707u0 m7233T(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C1642s.m7399b(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return AbstractC1691m0.m7660a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: T0 */
    public static void m7234T0(View view, int i11, int i12, int i13, int i14) {
        C1632i.m7354h(view, i11, i12, i13, i14);
    }

    /* renamed from: U */
    public static int m7235U(View view) {
        return C1631h.m7336f(view);
    }

    /* renamed from: U0 */
    public static void m7236U0(View view, C1711y c1711y) {
        if (Build.VERSION.SDK_INT >= 24) {
            C1638o.m7386a(view, C1671c0.m7561a(c1711y != null ? c1711y.m7732a() : null));
        }
    }

    /* renamed from: V */
    public static float m7237V(View view) {
        return view.getX();
    }

    /* renamed from: V0 */
    public static void m7238V0(View view, boolean z11) {
        m7304z0().m7329g(view, Boolean.valueOf(z11));
    }

    /* renamed from: W */
    public static float m7239W(View view) {
        return C1636m.m7374i(view);
    }

    /* renamed from: W0 */
    public static void m7240W0(View view, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 23) {
            C1637n.m7385b(view, i11, i12);
        }
    }

    /* renamed from: X */
    public static boolean m7241X(View view) {
        return m7287r(view) != null;
    }

    /* renamed from: X0 */
    public static void m7242X0(View view, CharSequence charSequence) {
        m7258d1().m7329g(view, charSequence);
    }

    /* renamed from: Y */
    public static boolean m7243Y(View view) {
        return C1630g.m7330a(view);
    }

    /* renamed from: Y0 */
    public static void m7244Y0(View view, String str) {
        C1636m.m7380o(view, str);
    }

    /* renamed from: Z */
    public static boolean m7245Z(View view) {
        return C1631h.m7337g(view);
    }

    /* renamed from: Z0 */
    public static void m7246Z0(View view, float f11) {
        view.setTranslationY(f11);
    }

    /* renamed from: a */
    public static /* synthetic */ ContentInfoCompat m7247a(ContentInfoCompat contentInfoCompat) {
        return contentInfoCompat;
    }

    /* renamed from: a0 */
    public static boolean m7248a0(View view) {
        return C1631h.m7338h(view);
    }

    /* renamed from: a1 */
    public static void m7249a1(View view, float f11) {
        C1636m.m7381p(view, f11);
    }

    /* renamed from: b */
    public static AbstractC1629f m7250b() {
        return new C1627d(AbstractC19339c.f56651J, Boolean.class, 28);
    }

    /* renamed from: b0 */
    public static boolean m7251b0(View view) {
        Boolean bool = (Boolean) m7250b().m7328f(view);
        return bool != null && bool.booleanValue();
    }

    /* renamed from: b1 */
    public static void m7252b1(View view, WindowInsetsAnimationCompat.Callback callback) {
        WindowInsetsAnimationCompat.m7416d(view, callback);
    }

    /* renamed from: c */
    public static int m7253c(View view, CharSequence charSequence, InterfaceC0082b0 interfaceC0082b0) {
        int iM7297w = m7297w(view, charSequence);
        if (iM7297w != -1) {
            m7256d(view, new C0105y.a(iM7297w, charSequence, interfaceC0082b0));
        }
        return iM7297w;
    }

    /* renamed from: c0 */
    public static boolean m7254c0(View view) {
        return C1634k.m7358b(view);
    }

    /* renamed from: c1 */
    public static void m7255c1(View view, float f11) {
        C1636m.m7382q(view, f11);
    }

    /* renamed from: d */
    public static void m7256d(View view, C0105y.a aVar) {
        m7281o(view);
        m7292t0(aVar.m354b(), view);
        m7295v(view).add(aVar);
        m7268h0(view, 0);
    }

    /* renamed from: d0 */
    public static boolean m7257d0(View view) {
        return C1634k.m7359c(view);
    }

    /* renamed from: d1 */
    public static AbstractC1629f m7258d1() {
        return new C1626c(AbstractC19339c.f56657P, CharSequence.class, 64, 30);
    }

    /* renamed from: e */
    public static C1683i0 m7259e(View view) {
        if (f6297b == null) {
            f6297b = new WeakHashMap();
        }
        C1683i0 c1683i0 = (C1683i0) f6297b.get(view);
        if (c1683i0 != null) {
            return c1683i0;
        }
        C1683i0 c1683i02 = new C1683i0(view);
        f6297b.put(view, c1683i02);
        return c1683i02;
    }

    /* renamed from: e0 */
    public static boolean m7260e0(View view) {
        return C1636m.m7375j(view);
    }

    /* renamed from: e1 */
    public static void m7261e1(View view) {
        C1636m.m7383r(view);
    }

    /* renamed from: f */
    public static boolean m7262f(View view, int i11) {
        return view.canScrollHorizontally(i11);
    }

    /* renamed from: f0 */
    public static boolean m7263f0(View view) {
        return C1632i.m7352f(view);
    }

    /* renamed from: f1 */
    public static void m7264f1(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: g */
    public static boolean m7265g(View view, int i11) {
        return view.canScrollVertically(i11);
    }

    /* renamed from: g0 */
    public static boolean m7266g0(View view) {
        Boolean bool = (Boolean) m7304z0().m7328f(view);
        return bool != null && bool.booleanValue();
    }

    /* renamed from: h */
    public static int m7267h(int i11, int i12) {
        return View.combineMeasuredStates(i11, i12);
    }

    /* renamed from: h0 */
    public static void m7268h0(View view, int i11) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z11 = m7293u(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (m7291t(view) != 0 || z11) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z11 ? 32 : 2048);
                C1634k.m7362f(accessibilityEventObtain, i11);
                if (z11) {
                    accessibilityEventObtain.getText().add(m7293u(view));
                    m7222N0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i11 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                C1634k.m7362f(accessibilityEventObtain2, i11);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(m7293u(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    C1634k.m7360d(view.getParent(), view, view, i11);
                } catch (AbstractMethodError e11) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e11);
                }
            }
        }
    }

    /* renamed from: i */
    public static void m7269i(View view, int i11) {
        view.offsetLeftAndRight(i11);
        if (view.getVisibility() == 0) {
            m7264f1(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                m7264f1((View) parent);
            }
        }
    }

    /* renamed from: i0 */
    public static void m7270i0(View view, int i11) {
        boolean z11;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i11);
            return;
        }
        Rect rectM7199C = m7199C();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectM7199C.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z11 = !rectM7199C.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z11 = false;
        }
        m7269i(view, i11);
        if (z11 && rectM7199C.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectM7199C);
        }
    }

    /* renamed from: j */
    public static void m7271j(View view, int i11) {
        view.offsetTopAndBottom(i11);
        if (view.getVisibility() == 0) {
            m7264f1(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                m7264f1((View) parent);
            }
        }
    }

    /* renamed from: j0 */
    public static void m7272j0(View view, int i11) {
        boolean z11;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i11);
            return;
        }
        Rect rectM7199C = m7199C();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectM7199C.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z11 = !rectM7199C.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z11 = false;
        }
        m7271j(view, i11);
        if (z11 && rectM7199C.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectM7199C);
        }
    }

    /* renamed from: k */
    public static WindowInsetsCompat m7273k(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        return C1636m.m7367b(view, windowInsetsCompat, rect);
    }

    /* renamed from: k0 */
    public static WindowInsetsCompat m7274k0(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsetsM7476w = windowInsetsCompat.m7476w();
        if (windowInsetsM7476w != null) {
            WindowInsets windowInsetsM7364b = C1635l.m7364b(view, windowInsetsM7476w);
            if (!windowInsetsM7364b.equals(windowInsetsM7476w)) {
                return WindowInsetsCompat.m7454y(windowInsetsM7364b, view);
            }
        }
        return windowInsetsCompat;
    }

    /* renamed from: l */
    public static WindowInsetsCompat m7275l(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsetsM7476w = windowInsetsCompat.m7476w();
        if (windowInsetsM7476w != null) {
            WindowInsets windowInsetsM7363a = C1635l.m7363a(view, windowInsetsM7476w);
            if (!windowInsetsM7363a.equals(windowInsetsM7476w)) {
                return WindowInsetsCompat.m7454y(windowInsetsM7363a, view);
            }
        }
        return windowInsetsCompat;
    }

    /* renamed from: l0 */
    public static void m7276l0(View view, C0105y c0105y) {
        view.onInitializeAccessibilityNodeInfo(c0105y.m301V0());
    }

    /* renamed from: m */
    public static boolean m7277m(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C1645v.m7404a(view).m7405b(view, keyEvent);
    }

    /* renamed from: m0 */
    public static AbstractC1629f m7278m0() {
        return new C1625b(AbstractC19339c.f56652K, CharSequence.class, 8, 28);
    }

    /* renamed from: n */
    public static boolean m7279n(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C1645v.m7404a(view).m7409f(keyEvent);
    }

    /* renamed from: n0 */
    public static boolean m7280n0(View view, int i11, Bundle bundle) {
        return C1631h.m7339i(view, i11, bundle);
    }

    /* renamed from: o */
    public static void m7281o(View view) {
        C1665a c1665aM7285q = m7285q(view);
        if (c1665aM7285q == null) {
            c1665aM7285q = new C1665a();
        }
        m7196A0(view, c1665aM7285q);
    }

    /* renamed from: o0 */
    public static ContentInfoCompat m7282o0(View view, ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(contentInfoCompat);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return C1643t.m7402b(view, contentInfoCompat);
        }
        InterfaceC1708v interfaceC1708v = (InterfaceC1708v) view.getTag(AbstractC19339c.f56654M);
        if (interfaceC1708v == null) {
            return m7201D(view).mo1905a(contentInfoCompat);
        }
        ContentInfoCompat contentInfoCompatMo7728a = interfaceC1708v.mo7728a(view, contentInfoCompat);
        if (contentInfoCompatMo7728a == null) {
            return null;
        }
        return m7201D(view).mo1905a(contentInfoCompatMo7728a);
    }

    /* renamed from: p */
    public static int m7283p() {
        return C1632i.m7347a();
    }

    /* renamed from: p0 */
    public static void m7284p0(View view) {
        C1631h.m7340j(view);
    }

    /* renamed from: q */
    public static C1665a m7285q(View view) {
        View.AccessibilityDelegate accessibilityDelegateM7287r = m7287r(view);
        if (accessibilityDelegateM7287r == null) {
            return null;
        }
        return accessibilityDelegateM7287r instanceof C1665a.a ? ((C1665a.a) accessibilityDelegateM7287r).f6389a : new C1665a(accessibilityDelegateM7287r);
    }

    /* renamed from: q0 */
    public static void m7286q0(View view, Runnable runnable) {
        C1631h.m7341k(view, runnable);
    }

    /* renamed from: r */
    public static View.AccessibilityDelegate m7287r(View view) {
        return Build.VERSION.SDK_INT >= 29 ? C1641r.m7396a(view) : m7289s(view);
    }

    /* renamed from: r0 */
    public static void m7288r0(View view, Runnable runnable, long j11) {
        C1631h.m7342l(view, runnable, j11);
    }

    /* renamed from: s */
    public static View.AccessibilityDelegate m7289s(View view) {
        if (f6299d) {
            return null;
        }
        if (f6298c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f6298c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f6299d = true;
                return null;
            }
        }
        try {
            Object obj = f6298c.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f6299d = true;
            return null;
        }
    }

    /* renamed from: s0 */
    public static void m7290s0(View view, int i11) {
        m7292t0(i11, view);
        m7268h0(view, 0);
    }

    /* renamed from: t */
    public static int m7291t(View view) {
        return C1634k.m7357a(view);
    }

    /* renamed from: t0 */
    public static void m7292t0(int i11, View view) {
        List listM7295v = m7295v(view);
        for (int i12 = 0; i12 < listM7295v.size(); i12++) {
            if (((C0105y.a) listM7295v.get(i12)).m354b() == i11) {
                listM7295v.remove(i12);
                return;
            }
        }
    }

    /* renamed from: u */
    public static CharSequence m7293u(View view) {
        return (CharSequence) m7278m0().m7328f(view);
    }

    /* renamed from: u0 */
    public static void m7294u0(View view, C0105y.a aVar, CharSequence charSequence, InterfaceC0082b0 interfaceC0082b0) {
        if (interfaceC0082b0 == null && charSequence == null) {
            m7290s0(view, aVar.m354b());
        } else {
            m7256d(view, aVar.m353a(charSequence, interfaceC0082b0));
        }
    }

    /* renamed from: v */
    public static List m7295v(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(AbstractC19339c.f56649H);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(AbstractC19339c.f56649H, arrayList2);
        return arrayList2;
    }

    /* renamed from: v0 */
    public static void m7296v0(View view) {
        C1635l.m7365c(view);
    }

    /* renamed from: w */
    public static int m7297w(View view, CharSequence charSequence) {
        List listM7295v = m7295v(view);
        for (int i11 = 0; i11 < listM7295v.size(); i11++) {
            if (TextUtils.equals(charSequence, ((C0105y.a) listM7295v.get(i11)).m355c())) {
                return ((C0105y.a) listM7295v.get(i11)).m354b();
            }
        }
        int i12 = 0;
        int i13 = -1;
        while (true) {
            int[] iArr = f6301f;
            if (i12 >= iArr.length || i13 != -1) {
                break;
            }
            int i14 = iArr[i12];
            boolean z11 = true;
            for (int i15 = 0; i15 < listM7295v.size(); i15++) {
                z11 &= ((C0105y.a) listM7295v.get(i15)).m354b() != i14;
            }
            if (z11) {
                i13 = i14;
            }
            i12++;
        }
        return i13;
    }

    /* renamed from: w0 */
    public static View m7298w0(View view, int i11) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) C1640q.m7392d(view, i11);
        }
        View viewFindViewById = view.findViewById(i11);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this View");
    }

    /* renamed from: x */
    public static ColorStateList m7299x(View view) {
        return C1636m.m7368c(view);
    }

    /* renamed from: x0 */
    public static int m7300x0(int i11, int i12, int i13) {
        return View.resolveSizeAndState(i11, i12, i13);
    }

    /* renamed from: y */
    public static PorterDuff.Mode m7301y(View view) {
        return C1636m.m7369d(view);
    }

    /* renamed from: y0 */
    public static void m7302y0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 29) {
            C1641r.m7397b(view, context, iArr, attributeSet, typedArray, i11, i12);
        }
    }

    /* renamed from: z */
    public static Rect m7303z(View view) {
        return C1633j.m7355a(view);
    }

    /* renamed from: z0 */
    public static AbstractC1629f m7304z0() {
        return new C1624a(AbstractC19339c.f56656O, Boolean.class, 28);
    }
}
