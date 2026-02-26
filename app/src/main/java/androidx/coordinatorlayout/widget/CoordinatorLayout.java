package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.util.AbstractC1609d;
import androidx.core.util.C1613h;
import androidx.core.util.InterfaceC1611f;
import androidx.core.view.AbstractC1676f;
import androidx.core.view.C1704t;
import androidx.core.view.InterfaceC1700r;
import androidx.core.view.InterfaceC1702s;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCExtension;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p380l2.AbstractC18844a;
import p380l2.AbstractC18845b;
import p380l2.AbstractC18846c;
import p406m2.AbstractC19024b;
import p406m2.C19023a;
import p613t2.AbstractC21672a;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC1700r, InterfaceC1702s {

    /* renamed from: u */
    public static final String f5890u;

    /* renamed from: v */
    public static final Class[] f5891v;

    /* renamed from: w */
    public static final ThreadLocal f5892w;

    /* renamed from: x */
    public static final Comparator f5893x;

    /* renamed from: y */
    public static final InterfaceC1611f f5894y;

    /* renamed from: a */
    public final List f5895a;

    /* renamed from: b */
    public final C19023a f5896b;

    /* renamed from: c */
    public final List f5897c;

    /* renamed from: d */
    public final List f5898d;

    /* renamed from: e */
    public Paint f5899e;

    /* renamed from: f */
    public final int[] f5900f;

    /* renamed from: g */
    public final int[] f5901g;

    /* renamed from: h */
    public boolean f5902h;

    /* renamed from: i */
    public boolean f5903i;

    /* renamed from: j */
    public int[] f5904j;

    /* renamed from: k */
    public View f5905k;

    /* renamed from: l */
    public View f5906l;

    /* renamed from: m */
    public ViewTreeObserverOnPreDrawListenerC1503f f5907m;

    /* renamed from: n */
    public boolean f5908n;

    /* renamed from: o */
    public WindowInsetsCompat f5909o;

    /* renamed from: p */
    public boolean f5910p;

    /* renamed from: q */
    public Drawable f5911q;

    /* renamed from: r */
    public ViewGroup.OnHierarchyChangeListener f5912r;

    /* renamed from: s */
    public InterfaceC1706u f5913s;

    /* renamed from: t */
    public final C1704t f5914t;

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface DefaultBehavior {
        Class value();
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface DispatchChangeEvent {
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    public class C1498a implements InterfaceC1706u {
        public C1498a() {
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
            return CoordinatorLayout.this.m6502W(windowInsetsCompat);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    public interface InterfaceC1499b {
        AbstractC1500c getBehavior();
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    public static abstract class AbstractC1500c {
        public AbstractC1500c() {
        }

        /* renamed from: A */
        public boolean mo6525A(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z11) {
            return false;
        }

        /* renamed from: B */
        public void mo6526B(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        /* renamed from: C */
        public Parcelable mo6527C(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        /* renamed from: D */
        public boolean mo6528D(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11) {
            return false;
        }

        /* renamed from: E */
        public boolean mo6529E(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11, int i12) {
            if (i12 == 0) {
                return mo6528D(coordinatorLayout, view, view2, view3, i11);
            }
            return false;
        }

        /* renamed from: F */
        public void mo6530F(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* renamed from: G */
        public void mo6531G(CoordinatorLayout coordinatorLayout, View view, View view2, int i11) {
            if (i11 == 0) {
                mo6530F(coordinatorLayout, view, view2);
            }
        }

        /* renamed from: H */
        public boolean mo6532H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: e */
        public boolean m6533e(CoordinatorLayout coordinatorLayout, View view) {
            return m6536h(coordinatorLayout, view) > 0.0f;
        }

        /* renamed from: f */
        public boolean mo6534f(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        /* renamed from: g */
        public int m6535g(CoordinatorLayout coordinatorLayout, View view) {
            return UCExtension.EXTEND_INPUT_TYPE_MASK;
        }

        /* renamed from: h */
        public float m6536h(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        /* renamed from: i */
        public boolean mo6537i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* renamed from: j */
        public WindowInsetsCompat m6538j(CoordinatorLayout coordinatorLayout, View view, WindowInsetsCompat windowInsetsCompat) {
            return windowInsetsCompat;
        }

        /* renamed from: k */
        public void mo6539k(C1502e c1502e) {
        }

        /* renamed from: l */
        public boolean mo6540l(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* renamed from: m */
        public void mo6541m(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* renamed from: n */
        public void mo6542n() {
        }

        /* renamed from: o */
        public boolean mo6543o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: p */
        public boolean mo6544p(CoordinatorLayout coordinatorLayout, View view, int i11) {
            return false;
        }

        /* renamed from: q */
        public boolean mo6545q(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13, int i14) {
            return false;
        }

        /* renamed from: r */
        public boolean mo6546r(CoordinatorLayout coordinatorLayout, View view, View view2, float f11, float f12, boolean z11) {
            return false;
        }

        /* renamed from: s */
        public boolean mo6547s(CoordinatorLayout coordinatorLayout, View view, View view2, float f11, float f12) {
            return false;
        }

        /* renamed from: t */
        public void mo6548t(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int[] iArr) {
        }

        /* renamed from: u */
        public void mo6549u(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int[] iArr, int i13) {
            if (i13 == 0) {
                mo6548t(coordinatorLayout, view, view2, i11, i12, iArr);
            }
        }

        /* renamed from: v */
        public void m6550v(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int i13, int i14) {
        }

        /* renamed from: w */
        public void m6551w(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int i13, int i14, int i15) {
            if (i15 == 0) {
                m6550v(coordinatorLayout, view, view2, i11, i12, i13, i14);
            }
        }

        /* renamed from: x */
        public void mo6552x(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
            iArr[0] = iArr[0] + i13;
            iArr[1] = iArr[1] + i14;
            m6551w(coordinatorLayout, view, view2, i11, i12, i13, i14, i15);
        }

        /* renamed from: y */
        public void m6553y(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11) {
        }

        /* renamed from: z */
        public void m6554z(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11, int i12) {
            if (i12 == 0) {
                m6553y(coordinatorLayout, view, view2, view3, i11);
            }
        }

        public AbstractC1500c(Context context, AttributeSet attributeSet) {
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    public class ViewGroupOnHierarchyChangeListenerC1501d implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroupOnHierarchyChangeListenerC1501d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f5912r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m6492H(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f5912r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    /* loaded from: classes3.dex */
    public class ViewTreeObserverOnPreDrawListenerC1503f implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC1503f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m6492H(0);
            return true;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    public static class C1504g implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM7239W = ViewCompat.m7239W(view);
            float fM7239W2 = ViewCompat.m7239W(view2);
            if (fM7239W > fM7239W2) {
                return -1;
            }
            return fM7239W < fM7239W2 ? 1 : 0;
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f5890u = r02 != null ? r02.getName() : null;
        f5893x = new C1504g();
        f5891v = new Class[]{Context.class, AttributeSet.class};
        f5892w = new ThreadLocal();
        f5894y = new C1613h(12);
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18844a.f54934a);
    }

    /* renamed from: K */
    public static AbstractC1500c m6478K(Context context, AttributeSet attributeSet, String str) throws NoSuchMethodException, SecurityException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f5890u;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal threadLocal = f5892w;
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f5891v);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (AbstractC1500c) constructor.newInstance(context, attributeSet);
        } catch (Exception e11) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e11);
        }
    }

    /* renamed from: O */
    public static void m6479O(Rect rect) {
        rect.setEmpty();
        f5894y.mo7159a(rect);
    }

    /* renamed from: R */
    public static int m6480R(int i11) {
        if (i11 == 0) {
            return 17;
        }
        return i11;
    }

    /* renamed from: S */
    private static int m6481S(int i11) {
        if ((i11 & 7) == 0) {
            i11 |= 8388611;
        }
        return (i11 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) == 0 ? i11 | 48 : i11;
    }

    /* renamed from: T */
    public static int m6482T(int i11) {
        if (i11 == 0) {
            return 8388661;
        }
        return i11;
    }

    /* renamed from: b */
    public static Rect m6483b() {
        Rect rect = (Rect) f5894y.mo7160b();
        return rect == null ? new Rect() : rect;
    }

    /* renamed from: d */
    private static int m6484d(int i11, int i12, int i13) {
        return i11 < i12 ? i12 : i11 > i13 ? i13 : i11;
    }

    /* renamed from: A */
    public final boolean m6485A(View view) {
        return this.f5896b.m61012j(view);
    }

    /* renamed from: B */
    public boolean m6486B(View view, int i11, int i12) {
        Rect rectM6483b = m6483b();
        m6515t(view, rectM6483b);
        try {
            return rectM6483b.contains(i11, i12);
        } finally {
            m6479O(rectM6483b);
        }
    }

    /* renamed from: C */
    public final void m6487C(View view, int i11) {
        C1502e c1502e = (C1502e) view.getLayoutParams();
        Rect rectM6483b = m6483b();
        rectM6483b.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1502e).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1502e).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c1502e).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c1502e).bottomMargin);
        if (this.f5909o != null && ViewCompat.m7203E(this) && !ViewCompat.m7203E(view)) {
            rectM6483b.left += this.f5909o.m7464j();
            rectM6483b.top += this.f5909o.m7466l();
            rectM6483b.right -= this.f5909o.m7465k();
            rectM6483b.bottom -= this.f5909o.m7463i();
        }
        Rect rectM6483b2 = m6483b();
        AbstractC1676f.m7583a(m6481S(c1502e.f5920c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectM6483b, rectM6483b2, i11);
        view.layout(rectM6483b2.left, rectM6483b2.top, rectM6483b2.right, rectM6483b2.bottom);
        m6479O(rectM6483b);
        m6479O(rectM6483b2);
    }

    /* renamed from: D */
    public final void m6488D(View view, View view2, int i11) {
        Rect rectM6483b = m6483b();
        Rect rectM6483b2 = m6483b();
        try {
            m6515t(view2, rectM6483b);
            m6516u(view, i11, rectM6483b, rectM6483b2);
            view.layout(rectM6483b2.left, rectM6483b2.top, rectM6483b2.right, rectM6483b2.bottom);
        } finally {
            m6479O(rectM6483b);
            m6479O(rectM6483b2);
        }
    }

    /* renamed from: E */
    public final void m6489E(View view, int i11, int i12) {
        C1502e c1502e = (C1502e) view.getLayoutParams();
        int iM7584b = AbstractC1676f.m7584b(m6482T(c1502e.f5920c), i12);
        int i13 = iM7584b & 7;
        int i14 = iM7584b & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i12 == 1) {
            i11 = width - i11;
        }
        int iM6518w = m6518w(i11) - measuredWidth;
        if (i13 == 1) {
            iM6518w += measuredWidth / 2;
        } else if (i13 == 5) {
            iM6518w += measuredWidth;
        }
        int i15 = i14 != 16 ? i14 != 80 ? 0 : measuredHeight : measuredHeight / 2;
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1502e).leftMargin, Math.min(iM6518w, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c1502e).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1502e).topMargin, Math.min(i15, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c1502e).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* renamed from: F */
    public final void m6490F(View view, Rect rect, int i11) {
        boolean z11;
        boolean z12;
        int width;
        int i12;
        int i13;
        int i14;
        int height;
        int i15;
        int i16;
        int i17;
        if (ViewCompat.m7257d0(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C1502e c1502e = (C1502e) view.getLayoutParams();
            AbstractC1500c abstractC1500cM6560f = c1502e.m6560f();
            Rect rectM6483b = m6483b();
            Rect rectM6483b2 = m6483b();
            rectM6483b2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (abstractC1500cM6560f == null || !abstractC1500cM6560f.mo6534f(this, view, rectM6483b)) {
                rectM6483b.set(rectM6483b2);
            } else if (!rectM6483b2.contains(rectM6483b)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM6483b.toShortString() + " | Bounds:" + rectM6483b2.toShortString());
            }
            m6479O(rectM6483b2);
            if (rectM6483b.isEmpty()) {
                m6479O(rectM6483b);
                return;
            }
            int iM7584b = AbstractC1676f.m7584b(c1502e.f5925h, i11);
            boolean z13 = true;
            if ((iM7584b & 48) != 48 || (i16 = (rectM6483b.top - ((ViewGroup.MarginLayoutParams) c1502e).topMargin) - c1502e.f5927j) >= (i17 = rect.top)) {
                z11 = false;
            } else {
                m6501V(view, i17 - i16);
                z11 = true;
            }
            if ((iM7584b & 80) == 80 && (height = ((getHeight() - rectM6483b.bottom) - ((ViewGroup.MarginLayoutParams) c1502e).bottomMargin) + c1502e.f5927j) < (i15 = rect.bottom)) {
                m6501V(view, height - i15);
                z11 = true;
            }
            if (!z11) {
                m6501V(view, 0);
            }
            if ((iM7584b & 3) != 3 || (i13 = (rectM6483b.left - ((ViewGroup.MarginLayoutParams) c1502e).leftMargin) - c1502e.f5926i) >= (i14 = rect.left)) {
                z12 = false;
            } else {
                m6500U(view, i14 - i13);
                z12 = true;
            }
            if ((iM7584b & 5) != 5 || (width = ((getWidth() - rectM6483b.right) - ((ViewGroup.MarginLayoutParams) c1502e).rightMargin) + c1502e.f5926i) >= (i12 = rect.right)) {
                z13 = z12;
            } else {
                m6500U(view, width - i12);
            }
            if (!z13) {
                m6500U(view, 0);
            }
            m6479O(rectM6483b);
        }
    }

    /* renamed from: G */
    public void m6491G(View view, int i11) {
        AbstractC1500c abstractC1500cM6560f;
        C1502e c1502e = (C1502e) view.getLayoutParams();
        if (c1502e.f5928k != null) {
            Rect rectM6483b = m6483b();
            Rect rectM6483b2 = m6483b();
            Rect rectM6483b3 = m6483b();
            m6515t(c1502e.f5928k, rectM6483b);
            m6512q(view, false, rectM6483b2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m6517v(view, i11, rectM6483b, rectM6483b3, c1502e, measuredWidth, measuredHeight);
            boolean z11 = (rectM6483b3.left == rectM6483b2.left && rectM6483b3.top == rectM6483b2.top) ? false : true;
            m6505e(c1502e, rectM6483b3, measuredWidth, measuredHeight);
            int i12 = rectM6483b3.left - rectM6483b2.left;
            int i13 = rectM6483b3.top - rectM6483b2.top;
            if (i12 != 0) {
                ViewCompat.m7270i0(view, i12);
            }
            if (i13 != 0) {
                ViewCompat.m7272j0(view, i13);
            }
            if (z11 && (abstractC1500cM6560f = c1502e.m6560f()) != null) {
                abstractC1500cM6560f.mo6540l(this, view, c1502e.f5928k);
            }
            m6479O(rectM6483b);
            m6479O(rectM6483b2);
            m6479O(rectM6483b3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6492H(int r18) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m6492H(int):void");
    }

    /* renamed from: I */
    public void m6493I(View view, int i11) {
        C1502e c1502e = (C1502e) view.getLayoutParams();
        if (c1502e.m6555a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = c1502e.f5928k;
        if (view2 != null) {
            m6488D(view, view2, i11);
            return;
        }
        int i12 = c1502e.f5922e;
        if (i12 >= 0) {
            m6489E(view, i12, i11);
        } else {
            m6487C(view, i11);
        }
    }

    /* renamed from: J */
    public void m6494J(View view, int i11, int i12, int i13, int i14) {
        measureChildWithMargins(view, i11, i12, i13, i14);
    }

    /* renamed from: L */
    public final boolean m6495L(MotionEvent motionEvent, int i11) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f5897c;
        m6521z(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zMo6543o = false;
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) list.get(i12);
            C1502e c1502e = (C1502e) view.getLayoutParams();
            AbstractC1500c abstractC1500cM6560f = c1502e.m6560f();
            if (!(zMo6543o || z11) || actionMasked == 0) {
                if (!zMo6543o && abstractC1500cM6560f != null) {
                    if (i11 == 0) {
                        zMo6543o = abstractC1500cM6560f.mo6543o(this, view, motionEvent);
                    } else if (i11 == 1) {
                        zMo6543o = abstractC1500cM6560f.mo6532H(this, view, motionEvent);
                    }
                    if (zMo6543o) {
                        this.f5905k = view;
                    }
                }
                boolean zM6557c = c1502e.m6557c();
                boolean zM6563i = c1502e.m6563i(this, view);
                z11 = zM6563i && !zM6557c;
                if (zM6563i && !z11) {
                    break;
                }
            } else if (abstractC1500cM6560f != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i11 == 0) {
                    abstractC1500cM6560f.mo6543o(this, view, motionEventObtain);
                } else if (i11 == 1) {
                    abstractC1500cM6560f.mo6532H(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zMo6543o;
    }

    /* renamed from: M */
    public final void m6496M() {
        this.f5895a.clear();
        this.f5896b.m61005c();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C1502e c1502eM6520y = m6520y(childAt);
            c1502eM6520y.m6558d(this, childAt);
            this.f5896b.m61004b(childAt);
            for (int i12 = 0; i12 < childCount; i12++) {
                if (i12 != i11) {
                    View childAt2 = getChildAt(i12);
                    if (c1502eM6520y.m6556b(this, childAt, childAt2)) {
                        if (!this.f5896b.m61006d(childAt2)) {
                            this.f5896b.m61004b(childAt2);
                        }
                        this.f5896b.m61003a(childAt2, childAt);
                    }
                }
            }
        }
        this.f5895a.addAll(this.f5896b.m61011i());
        Collections.reverse(this.f5895a);
    }

    /* renamed from: N */
    public void m6497N(View view, Rect rect) {
        ((C1502e) view.getLayoutParams()).m6571q(rect);
    }

    /* renamed from: P */
    public void m6498P() {
        if (this.f5903i && this.f5907m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f5907m);
        }
        this.f5908n = false;
    }

    /* renamed from: Q */
    public final void m6499Q(boolean z11) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            AbstractC1500c abstractC1500cM6560f = ((C1502e) childAt.getLayoutParams()).m6560f();
            if (abstractC1500cM6560f != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z11) {
                    abstractC1500cM6560f.mo6543o(this, childAt, motionEventObtain);
                } else {
                    abstractC1500cM6560f.mo6532H(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            ((C1502e) getChildAt(i12).getLayoutParams()).m6567m();
        }
        this.f5905k = null;
        this.f5902h = false;
    }

    /* renamed from: U */
    public final void m6500U(View view, int i11) {
        C1502e c1502e = (C1502e) view.getLayoutParams();
        int i12 = c1502e.f5926i;
        if (i12 != i11) {
            ViewCompat.m7270i0(view, i11 - i12);
            c1502e.f5926i = i11;
        }
    }

    /* renamed from: V */
    public final void m6501V(View view, int i11) {
        C1502e c1502e = (C1502e) view.getLayoutParams();
        int i12 = c1502e.f5927j;
        if (i12 != i11) {
            ViewCompat.m7272j0(view, i11 - i12);
            c1502e.f5927j = i11;
        }
    }

    /* renamed from: W */
    public final WindowInsetsCompat m6502W(WindowInsetsCompat windowInsetsCompat) {
        if (AbstractC1609d.m7151a(this.f5909o, windowInsetsCompat)) {
            return windowInsetsCompat;
        }
        this.f5909o = windowInsetsCompat;
        boolean z11 = false;
        boolean z12 = windowInsetsCompat != null && windowInsetsCompat.m7466l() > 0;
        this.f5910p = z12;
        if (!z12 && getBackground() == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        WindowInsetsCompat windowInsetsCompatM6506f = m6506f(windowInsetsCompat);
        requestLayout();
        return windowInsetsCompatM6506f;
    }

    /* renamed from: X */
    public final void m6503X() {
        if (!ViewCompat.m7203E(this)) {
            ViewCompat.m7230R0(this, null);
            return;
        }
        if (this.f5913s == null) {
            this.f5913s = new C1498a();
        }
        ViewCompat.m7230R0(this, this.f5913s);
        setSystemUiVisibility(1280);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: a */
    public void mo1819a(View view, View view2, int i11, int i12) {
        AbstractC1500c abstractC1500cM6560f;
        View view3;
        View view4;
        int i13;
        int i14;
        this.f5914t.m7701c(view, view2, i11, i12);
        this.f5906l = view2;
        int childCount = getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            C1502e c1502e = (C1502e) childAt.getLayoutParams();
            if (c1502e.m6564j(i12) && (abstractC1500cM6560f = c1502e.m6560f()) != null) {
                view3 = view;
                view4 = view2;
                i13 = i11;
                i14 = i12;
                abstractC1500cM6560f.m6554z(this, childAt, view3, view4, i13, i14);
            } else {
                view3 = view;
                view4 = view2;
                i13 = i11;
                i14 = i12;
            }
            i15++;
            view = view3;
            view2 = view4;
            i11 = i13;
            i12 = i14;
        }
    }

    /* renamed from: c */
    public void m6504c() {
        if (this.f5903i) {
            if (this.f5907m == null) {
                this.f5907m = new ViewTreeObserverOnPreDrawListenerC1503f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f5907m);
        }
        this.f5908n = true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C1502e) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0090  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean drawChild(android.graphics.Canvas r17, android.view.View r18, long r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$e r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C1502e) r2
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r3 = r2.f5918a
            if (r3 == 0) goto L90
            float r3 = r3.m6536h(r0, r1)
            r4 = 0
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 <= 0) goto L90
            android.graphics.Paint r4 = r0.f5899e
            if (r4 != 0) goto L22
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r0.f5899e = r4
        L22:
            android.graphics.Paint r4 = r0.f5899e
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r2 = r2.f5918a
            int r2 = r2.m6535g(r0, r1)
            r4.setColor(r2)
            android.graphics.Paint r2 = r0.f5899e
            r4 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 * r4
            int r3 = java.lang.Math.round(r3)
            r4 = 0
            r5 = 255(0xff, float:3.57E-43)
            int r3 = m6484d(r3, r4, r5)
            r2.setAlpha(r3)
            int r2 = r17.save()
            boolean r3 = r1.isOpaque()
            if (r3 == 0) goto L66
            int r3 = r1.getLeft()
            float r5 = (float) r3
            int r3 = r1.getTop()
            float r6 = (float) r3
            int r3 = r1.getRight()
            float r7 = (float) r3
            int r3 = r1.getBottom()
            float r8 = (float) r3
            android.graphics.Region$Op r9 = android.graphics.Region.Op.DIFFERENCE
            r4 = r17
            r4.clipRect(r5, r6, r7, r8, r9)
        L66:
            int r3 = r0.getPaddingLeft()
            float r11 = (float) r3
            int r3 = r0.getPaddingTop()
            float r12 = (float) r3
            int r3 = r0.getWidth()
            int r4 = r0.getPaddingRight()
            int r3 = r3 - r4
            float r13 = (float) r3
            int r3 = r0.getHeight()
            int r4 = r0.getPaddingBottom()
            int r3 = r3 - r4
            float r14 = (float) r3
            android.graphics.Paint r15 = r0.f5899e
            r10 = r17
            r10.drawRect(r11, r12, r13, r14, r15)
            r4 = r10
            r4.restoreToCount(r2)
            goto L92
        L90:
            r4 = r17
        L92:
            boolean r1 = super.drawChild(r17, r18, r19)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f5911q;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m6505e(C1502e c1502e, Rect rect, int i11, int i12) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1502e).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i11) - ((ViewGroup.MarginLayoutParams) c1502e).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1502e).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i12) - ((ViewGroup.MarginLayoutParams) c1502e).bottomMargin));
        rect.set(iMax, iMax2, i11 + iMax, i12 + iMax2);
    }

    /* renamed from: f */
    public final WindowInsetsCompat m6506f(WindowInsetsCompat windowInsetsCompat) {
        AbstractC1500c abstractC1500cM6560f;
        if (windowInsetsCompat.m7469p()) {
            return windowInsetsCompat;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (ViewCompat.m7203E(childAt) && (abstractC1500cM6560f = ((C1502e) childAt.getLayoutParams()).m6560f()) != null) {
                windowInsetsCompat = abstractC1500cM6560f.m6538j(this, childAt, windowInsetsCompat);
                if (windowInsetsCompat.m7469p()) {
                    return windowInsetsCompat;
                }
            }
        }
        return windowInsetsCompat;
    }

    /* renamed from: g */
    public void m6507g(View view) {
        List listM61009g = this.f5896b.m61009g(view);
        if (listM61009g == null || listM61009g.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < listM61009g.size(); i11++) {
            View view2 = (View) listM61009g.get(i11);
            AbstractC1500c abstractC1500cM6560f = ((C1502e) view2.getLayoutParams()).m6560f();
            if (abstractC1500cM6560f != null) {
                abstractC1500cM6560f.mo6540l(this, view2, view);
            }
        }
    }

    @VisibleForTesting
    public final List<View> getDependencySortedChildren() {
        m6496M();
        return Collections.unmodifiableList(this.f5895a);
    }

    @RestrictTo
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f5909o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f5914t.m7699a();
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.f5911q;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    /* renamed from: h */
    public void m6508h() {
        int childCount = getChildCount();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            if (m6485A(getChildAt(i11))) {
                z11 = true;
                break;
            }
            i11++;
        }
        if (z11 != this.f5908n) {
            if (z11) {
                m6504c();
            } else {
                m6498P();
            }
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public C1502e generateDefaultLayoutParams() {
        return new C1502e(-2, -2);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: j */
    public void mo1828j(View view, int i11) {
        this.f5914t.m7703e(view, i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            C1502e c1502e = (C1502e) childAt.getLayoutParams();
            if (c1502e.m6564j(i11)) {
                AbstractC1500c abstractC1500cM6560f = c1502e.m6560f();
                if (abstractC1500cM6560f != null) {
                    abstractC1500cM6560f.mo6531G(this, childAt, view, i11);
                }
                c1502e.m6566l(i11);
                c1502e.m6565k();
            }
        }
        this.f5906l = null;
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: k */
    public void mo1829k(View view, int i11, int i12, int[] iArr, int i13) {
        AbstractC1500c abstractC1500cM6560f;
        int childCount = getChildCount();
        boolean z11 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C1502e c1502e = (C1502e) childAt.getLayoutParams();
                if (c1502e.m6564j(i13) && (abstractC1500cM6560f = c1502e.m6560f()) != null) {
                    int[] iArr2 = this.f5900f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC1500cM6560f.mo6549u(this, childAt, view, i11, i12, iArr2, i13);
                    int[] iArr3 = this.f5900f;
                    iMax = i11 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f5900f;
                    iMax2 = i12 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z11 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z11) {
            m6492H(1);
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C1502e generateLayoutParams(AttributeSet attributeSet) {
        return new C1502e(getContext(), attributeSet);
    }

    @Override // androidx.core.view.InterfaceC1702s
    /* renamed from: m */
    public void mo1831m(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        AbstractC1500c abstractC1500cM6560f;
        int childCount = getChildCount();
        boolean z11 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                C1502e c1502e = (C1502e) childAt.getLayoutParams();
                if (c1502e.m6564j(i15) && (abstractC1500cM6560f = c1502e.m6560f()) != null) {
                    int[] iArr2 = this.f5900f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC1500cM6560f.mo6552x(this, childAt, view, i11, i12, i13, i14, i15, iArr2);
                    int[] iArr3 = this.f5900f;
                    iMax = i13 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f5900f;
                    iMax2 = i14 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z11 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z11) {
            m6492H(1);
        }
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: n */
    public void mo1832n(View view, int i11, int i12, int i13, int i14, int i15) {
        mo1831m(view, i11, i12, i13, i14, 0, this.f5901g);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: o */
    public boolean mo1833o(View view, View view2, int i11, int i12) {
        int childCount = getChildCount();
        boolean z11 = false;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C1502e c1502e = (C1502e) childAt.getLayoutParams();
                AbstractC1500c abstractC1500cM6560f = c1502e.m6560f();
                if (abstractC1500cM6560f != null) {
                    boolean zMo6529E = abstractC1500cM6560f.mo6529E(this, childAt, view, view2, i11, i12);
                    z11 |= zMo6529E;
                    c1502e.m6572r(i12, zMo6529E);
                } else {
                    c1502e.m6572r(i12, false);
                }
            }
        }
        return z11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m6499Q(false);
        if (this.f5908n) {
            if (this.f5907m == null) {
                this.f5907m = new ViewTreeObserverOnPreDrawListenerC1503f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f5907m);
        }
        if (this.f5909o == null && ViewCompat.m7203E(this)) {
            ViewCompat.m7296v0(this);
        }
        this.f5903i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m6499Q(false);
        if (this.f5908n && this.f5907m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f5907m);
        }
        View view = this.f5906l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f5903i = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f5910p || this.f5911q == null) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.f5909o;
        int iM7466l = windowInsetsCompat != null ? windowInsetsCompat.m7466l() : 0;
        if (iM7466l > 0) {
            this.f5911q.setBounds(0, 0, getWidth(), iM7466l);
            this.f5911q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m6499Q(true);
        }
        boolean zM6495L = m6495L(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM6495L;
        }
        m6499Q(true);
        return zM6495L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        AbstractC1500c abstractC1500cM6560f;
        int iM7209H = ViewCompat.m7209H(this);
        int size = this.f5895a.size();
        for (int i15 = 0; i15 < size; i15++) {
            View view = (View) this.f5895a.get(i15);
            if (view.getVisibility() != 8 && ((abstractC1500cM6560f = ((C1502e) view.getLayoutParams()).m6560f()) == null || !abstractC1500cM6560f.mo6544p(this, view, iM7209H))) {
                m6493I(view, iM7209H);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onNestedFling(android.view.View r12, float r13, float r14, boolean r15) {
        /*
            r11 = this;
            int r0 = r11.getChildCount()
            r1 = 0
            r2 = 0
            r3 = 0
        L7:
            if (r2 >= r0) goto L3f
            android.view.View r6 = r11.getChildAt(r2)
            int r4 = r6.getVisibility()
            r5 = 8
            if (r4 != r5) goto L1b
        L15:
            r5 = r11
            r7 = r12
            r8 = r13
            r9 = r14
            r10 = r15
            goto L38
        L1b:
            android.view.ViewGroup$LayoutParams r4 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$e r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C1502e) r4
            boolean r5 = r4.m6564j(r1)
            if (r5 != 0) goto L28
            goto L15
        L28:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r4 = r4.m6560f()
            if (r4 == 0) goto L15
            r5 = r11
            r7 = r12
            r8 = r13
            r9 = r14
            r10 = r15
            boolean r12 = r4.mo6546r(r5, r6, r7, r8, r9, r10)
            r3 = r3 | r12
        L38:
            int r2 = r2 + 1
            r12 = r7
            r13 = r8
            r14 = r9
            r15 = r10
            goto L7
        L3f:
            r5 = r11
            if (r3 == 0) goto L46
            r12 = 1
            r11.m6492H(r12)
        L46:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onNestedFling(android.view.View, float, float, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onNestedPreFling(android.view.View r11, float r12, float r13) {
        /*
            r10 = this;
            int r0 = r10.getChildCount()
            r1 = 0
            r2 = 0
            r3 = 0
        L7:
            if (r2 >= r0) goto L3b
            android.view.View r6 = r10.getChildAt(r2)
            int r4 = r6.getVisibility()
            r5 = 8
            if (r4 != r5) goto L19
        L15:
            r7 = r11
            r8 = r12
            r9 = r13
            goto L35
        L19:
            android.view.ViewGroup$LayoutParams r4 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$e r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C1502e) r4
            boolean r5 = r4.m6564j(r1)
            if (r5 != 0) goto L26
            goto L15
        L26:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r4 = r4.m6560f()
            if (r4 == 0) goto L15
            r5 = r10
            r7 = r11
            r8 = r12
            r9 = r13
            boolean r11 = r4.mo6547s(r5, r6, r7, r8, r9)
            r3 = r3 | r11
        L35:
            int r2 = r2 + 1
            r11 = r7
            r12 = r8
            r13 = r9
            goto L7
        L3b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onNestedPreFling(android.view.View, float, float):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
        mo1829k(view, i11, i12, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        mo1832n(view, i11, i12, i13, i14, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i11) {
        mo1819a(view, view2, i11, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        SparseArray sparseArray = savedState.f5915c;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id2 = childAt.getId();
            AbstractC1500c abstractC1500cM6560f = m6520y(childAt).m6560f();
            if (id2 != -1 && abstractC1500cM6560f != null && (parcelable2 = (Parcelable) sparseArray.get(id2)) != null) {
                abstractC1500cM6560f.mo6526B(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableMo6527C;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id2 = childAt.getId();
            AbstractC1500c abstractC1500cM6560f = ((C1502e) childAt.getLayoutParams()).m6560f();
            if (id2 != -1 && abstractC1500cM6560f != null && (parcelableMo6527C = abstractC1500cM6560f.mo6527C(this, childAt)) != null) {
                sparseArray.append(id2, parcelableMo6527C);
            }
        }
        savedState.f5915c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i11) {
        return mo1833o(view, view2, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo1828j(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.getActionMasked()
            android.view.View r3 = r0.f5905k
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.m6495L(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = 0
            goto L2c
        L17:
            r3 = 0
        L18:
            android.view.View r6 = r0.f5905k
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$e r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C1502e) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.m6560f()
            if (r6 == 0) goto L15
            android.view.View r7 = r0.f5905k
            boolean r6 = r6.mo6532H(r0, r7, r1)
        L2c:
            android.view.View r7 = r0.f5905k
            r8 = 0
            if (r7 != 0) goto L37
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L4a
        L37:
            if (r3 == 0) goto L4a
            long r9 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r11 = r9
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L4a:
            if (r8 == 0) goto L4f
            r8.recycle()
        L4f:
            if (r2 == r4) goto L56
            r1 = 3
            if (r2 != r1) goto L55
            goto L56
        L55:
            return r6
        L56:
            r0.m6499Q(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C1502e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1502e ? new C1502e((C1502e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1502e((ViewGroup.MarginLayoutParams) layoutParams) : new C1502e(layoutParams);
    }

    /* renamed from: q */
    public void m6512q(View view, boolean z11, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z11) {
            m6515t(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: r */
    public List m6513r(View view) {
        List listM61010h = this.f5896b.m61010h(view);
        this.f5898d.clear();
        if (listM61010h != null) {
            this.f5898d.addAll(listM61010h);
        }
        return this.f5898d;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z11) {
        AbstractC1500c abstractC1500cM6560f = ((C1502e) view.getLayoutParams()).m6560f();
        if (abstractC1500cM6560f == null || !abstractC1500cM6560f.mo6525A(this, view, rect, z11)) {
            return super.requestChildRectangleOnScreen(view, rect, z11);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        super.requestDisallowInterceptTouchEvent(z11);
        if (!z11 || this.f5902h) {
            return;
        }
        m6499Q(false);
        this.f5902h = true;
    }

    /* renamed from: s */
    public List m6514s(View view) {
        List listM61009g = this.f5896b.m61009g(view);
        this.f5898d.clear();
        if (listM61009g != null) {
            this.f5898d.addAll(listM61009g);
        }
        return this.f5898d;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z11) {
        super.setFitsSystemWindows(z11);
        m6503X();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f5912r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Drawable drawable2 = this.f5911q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f5911q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f5911q.setState(getDrawableState());
                }
                AbstractC21672a.m69442m(this.f5911q, ViewCompat.m7209H(this));
                this.f5911q.setVisible(getVisibility() == 0, false);
                this.f5911q.setCallback(this);
            }
            ViewCompat.m7284p0(this);
        }
    }

    public void setStatusBarBackgroundColor(@ColorInt int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setStatusBarBackground(new ColorDrawable(i11));
    }

    public void setStatusBarBackgroundResource(@DrawableRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setStatusBarBackground(i11 != 0 ? ContextCompat.m6903g(getContext(), i11) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z11 = i11 == 0;
        Drawable drawable = this.f5911q;
        if (drawable == null || drawable.isVisible() == z11) {
            return;
        }
        this.f5911q.setVisible(z11, false);
    }

    /* renamed from: t */
    public void m6515t(View view, Rect rect) {
        AbstractC19024b.m61014a(this, view, rect);
    }

    /* renamed from: u */
    public void m6516u(View view, int i11, Rect rect, Rect rect2) {
        C1502e c1502e = (C1502e) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m6517v(view, i11, rect, rect2, c1502e, measuredWidth, measuredHeight);
        m6505e(c1502e, rect2, measuredWidth, measuredHeight);
    }

    /* renamed from: v */
    public final void m6517v(View view, int i11, Rect rect, Rect rect2, C1502e c1502e, int i12, int i13) {
        int iM7584b = AbstractC1676f.m7584b(m6480R(c1502e.f5920c), i11);
        int iM7584b2 = AbstractC1676f.m7584b(m6481S(c1502e.f5921d), i11);
        int i14 = iM7584b & 7;
        int i15 = iM7584b & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
        int i16 = iM7584b2 & 7;
        int i17 = iM7584b2 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
        int iWidth = i16 != 1 ? i16 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i17 != 16 ? i17 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i14 == 1) {
            iWidth -= i12 / 2;
        } else if (i14 != 5) {
            iWidth -= i12;
        }
        if (i15 == 16) {
            iHeight -= i13 / 2;
        } else if (i15 != 80) {
            iHeight -= i13;
        }
        rect2.set(iWidth, iHeight, i12 + iWidth, i13 + iHeight);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f5911q;
    }

    /* renamed from: w */
    public final int m6518w(int i11) {
        int[] iArr = this.f5904j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i11);
            return 0;
        }
        if (i11 >= 0 && i11 < iArr.length) {
            return iArr[i11];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i11 + " out of range for " + this);
        return 0;
    }

    /* renamed from: x */
    public void m6519x(View view, Rect rect) {
        rect.set(((C1502e) view.getLayoutParams()).m6562h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    public C1502e m6520y(View view) {
        C1502e c1502e = (C1502e) view.getLayoutParams();
        if (!c1502e.f5919b) {
            if (view instanceof InterfaceC1499b) {
                AbstractC1500c behavior = ((InterfaceC1499b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c1502e.m6569o(behavior);
                c1502e.f5919b = true;
                return c1502e;
            }
            DefaultBehavior defaultBehavior = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                defaultBehavior = (DefaultBehavior) superclass.getAnnotation(DefaultBehavior.class);
                if (defaultBehavior != null) {
                    break;
                }
            }
            if (defaultBehavior != null) {
                try {
                    c1502e.m6569o((AbstractC1500c) defaultBehavior.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e11) {
                    Log.e("CoordinatorLayout", "Default behavior class " + defaultBehavior.value().getName() + " could not be instantiated. Did you forget a default constructor?", e11);
                }
            }
            c1502e.f5919b = true;
        }
        return c1502e;
    }

    /* renamed from: z */
    public final void m6521z(List list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i11) : i11));
        }
        Comparator comparator = f5893x;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i11);
        this.f5895a = new ArrayList();
        this.f5896b = new C19023a();
        this.f5897c = new ArrayList();
        this.f5898d = new ArrayList();
        this.f5900f = new int[2];
        this.f5901g = new int[2];
        this.f5914t = new C1704t(this);
        TypedArray typedArrayObtainStyledAttributes = i11 == 0 ? context.obtainStyledAttributes(attributeSet, AbstractC18846c.f54937b, 0, AbstractC18845b.f54935a) : context.obtainStyledAttributes(attributeSet, AbstractC18846c.f54937b, i11, 0);
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i11 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, AbstractC18846c.f54937b, attributeSet, typedArrayObtainStyledAttributes, 0, AbstractC18845b.f54935a);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, AbstractC18846c.f54937b, attributeSet, typedArrayObtainStyledAttributes, i11, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC18846c.f54938c, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f5904j = resources.getIntArray(resourceId);
            float f11 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f5904j.length;
            for (int i12 = 0; i12 < length; i12++) {
                coordinatorLayout.f5904j[i12] = (int) (r12[i12] * f11);
            }
        }
        coordinatorLayout.f5911q = typedArrayObtainStyledAttributes.getDrawable(AbstractC18846c.f54939d);
        typedArrayObtainStyledAttributes.recycle();
        m6503X();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC1501d());
        if (ViewCompat.m7205F(this) == 0) {
            ViewCompat.m7220M0(this, 1);
        }
    }

    /* loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1497a();

        /* renamed from: c */
        public SparseArray f5915c;

        /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState$a */
        public static class C1497a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i11 = parcel.readInt();
            int[] iArr = new int[i11];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f5915c = new SparseArray(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                this.f5915c.append(iArr[i12], parcelableArray[i12]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            SparseArray sparseArray = this.f5915c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i12 = 0; i12 < size; i12++) {
                iArr[i12] = this.f5915c.keyAt(i12);
                parcelableArr[i12] = (Parcelable) this.f5915c.valueAt(i12);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i11);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    public static class C1502e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public AbstractC1500c f5918a;

        /* renamed from: b */
        public boolean f5919b;

        /* renamed from: c */
        public int f5920c;

        /* renamed from: d */
        public int f5921d;

        /* renamed from: e */
        public int f5922e;

        /* renamed from: f */
        public int f5923f;

        /* renamed from: g */
        public int f5924g;

        /* renamed from: h */
        public int f5925h;

        /* renamed from: i */
        public int f5926i;

        /* renamed from: j */
        public int f5927j;

        /* renamed from: k */
        public View f5928k;

        /* renamed from: l */
        public View f5929l;

        /* renamed from: m */
        public boolean f5930m;

        /* renamed from: n */
        public boolean f5931n;

        /* renamed from: o */
        public boolean f5932o;

        /* renamed from: p */
        public boolean f5933p;

        /* renamed from: q */
        public final Rect f5934q;

        /* renamed from: r */
        public Object f5935r;

        public C1502e(int i11, int i12) {
            super(i11, i12);
            this.f5919b = false;
            this.f5920c = 0;
            this.f5921d = 0;
            this.f5922e = -1;
            this.f5923f = -1;
            this.f5924g = 0;
            this.f5925h = 0;
            this.f5934q = new Rect();
        }

        /* renamed from: a */
        public boolean m6555a() {
            return this.f5928k == null && this.f5923f != -1;
        }

        /* renamed from: b */
        public boolean m6556b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f5929l || m6573s(view2, ViewCompat.m7209H(coordinatorLayout))) {
                return true;
            }
            AbstractC1500c abstractC1500c = this.f5918a;
            return abstractC1500c != null && abstractC1500c.mo6537i(coordinatorLayout, view, view2);
        }

        /* renamed from: c */
        public boolean m6557c() {
            if (this.f5918a == null) {
                this.f5930m = false;
            }
            return this.f5930m;
        }

        /* renamed from: d */
        public View m6558d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f5923f == -1) {
                this.f5929l = null;
                this.f5928k = null;
                return null;
            }
            if (this.f5928k == null || !m6574t(view, coordinatorLayout)) {
                m6568n(view, coordinatorLayout);
            }
            return this.f5928k;
        }

        /* renamed from: e */
        public int m6559e() {
            return this.f5923f;
        }

        /* renamed from: f */
        public AbstractC1500c m6560f() {
            return this.f5918a;
        }

        /* renamed from: g */
        public boolean m6561g() {
            return this.f5933p;
        }

        /* renamed from: h */
        public Rect m6562h() {
            return this.f5934q;
        }

        /* renamed from: i */
        public boolean m6563i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z11 = this.f5930m;
            if (z11) {
                return true;
            }
            AbstractC1500c abstractC1500c = this.f5918a;
            boolean zM6533e = (abstractC1500c != null ? abstractC1500c.m6533e(coordinatorLayout, view) : false) | z11;
            this.f5930m = zM6533e;
            return zM6533e;
        }

        /* renamed from: j */
        public boolean m6564j(int i11) {
            if (i11 == 0) {
                return this.f5931n;
            }
            if (i11 != 1) {
                return false;
            }
            return this.f5932o;
        }

        /* renamed from: k */
        public void m6565k() {
            this.f5933p = false;
        }

        /* renamed from: l */
        public void m6566l(int i11) {
            m6572r(i11, false);
        }

        /* renamed from: m */
        public void m6567m() {
            this.f5930m = false;
        }

        /* renamed from: n */
        public final void m6568n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f5923f);
            this.f5928k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f5929l = null;
                    this.f5928k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f5923f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f5929l = null;
                this.f5928k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f5929l = null;
                    this.f5928k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f5929l = viewFindViewById;
        }

        /* renamed from: o */
        public void m6569o(AbstractC1500c abstractC1500c) {
            AbstractC1500c abstractC1500c2 = this.f5918a;
            if (abstractC1500c2 != abstractC1500c) {
                if (abstractC1500c2 != null) {
                    abstractC1500c2.mo6542n();
                }
                this.f5918a = abstractC1500c;
                this.f5935r = null;
                this.f5919b = true;
                if (abstractC1500c != null) {
                    abstractC1500c.mo6539k(this);
                }
            }
        }

        /* renamed from: p */
        public void m6570p(boolean z11) {
            this.f5933p = z11;
        }

        /* renamed from: q */
        public void m6571q(Rect rect) {
            this.f5934q.set(rect);
        }

        /* renamed from: r */
        public void m6572r(int i11, boolean z11) {
            if (i11 == 0) {
                this.f5931n = z11;
            } else {
                if (i11 != 1) {
                    return;
                }
                this.f5932o = z11;
            }
        }

        /* renamed from: s */
        public final boolean m6573s(View view, int i11) {
            int iM7584b = AbstractC1676f.m7584b(((C1502e) view.getLayoutParams()).f5924g, i11);
            return iM7584b != 0 && (AbstractC1676f.m7584b(this.f5925h, i11) & iM7584b) == iM7584b;
        }

        /* renamed from: t */
        public final boolean m6574t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f5928k.getId() != this.f5923f) {
                return false;
            }
            View view2 = this.f5928k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f5929l = null;
                    this.f5928k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f5929l = view2;
            return true;
        }

        public C1502e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5919b = false;
            this.f5920c = 0;
            this.f5921d = 0;
            this.f5922e = -1;
            this.f5923f = -1;
            this.f5924g = 0;
            this.f5925h = 0;
            this.f5934q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18846c.f54940e);
            this.f5920c = typedArrayObtainStyledAttributes.getInteger(AbstractC18846c.f54941f, 0);
            this.f5923f = typedArrayObtainStyledAttributes.getResourceId(AbstractC18846c.f54942g, -1);
            this.f5921d = typedArrayObtainStyledAttributes.getInteger(AbstractC18846c.f54943h, 0);
            this.f5922e = typedArrayObtainStyledAttributes.getInteger(AbstractC18846c.f54947l, -1);
            this.f5924g = typedArrayObtainStyledAttributes.getInt(AbstractC18846c.f54946k, 0);
            this.f5925h = typedArrayObtainStyledAttributes.getInt(AbstractC18846c.f54945j, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(AbstractC18846c.f54944i);
            this.f5919b = zHasValue;
            if (zHasValue) {
                this.f5918a = CoordinatorLayout.m6478K(context, attributeSet, typedArrayObtainStyledAttributes.getString(AbstractC18846c.f54944i));
            }
            typedArrayObtainStyledAttributes.recycle();
            AbstractC1500c abstractC1500c = this.f5918a;
            if (abstractC1500c != null) {
                abstractC1500c.mo6539k(this);
            }
        }

        public C1502e(C1502e c1502e) {
            super((ViewGroup.MarginLayoutParams) c1502e);
            this.f5919b = false;
            this.f5920c = 0;
            this.f5921d = 0;
            this.f5922e = -1;
            this.f5923f = -1;
            this.f5924g = 0;
            this.f5925h = 0;
            this.f5934q = new Rect();
        }

        public C1502e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5919b = false;
            this.f5920c = 0;
            this.f5921d = 0;
            this.f5922e = -1;
            this.f5923f = -1;
            this.f5924g = 0;
            this.f5925h = 0;
            this.f5934q = new Rect();
        }

        public C1502e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5919b = false;
            this.f5920c = 0;
            this.f5921d = 0;
            this.f5922e = -1;
            this.f5923f = -1;
            this.f5924g = 0;
            this.f5925h = 0;
            this.f5934q = new Rect();
        }
    }
}
