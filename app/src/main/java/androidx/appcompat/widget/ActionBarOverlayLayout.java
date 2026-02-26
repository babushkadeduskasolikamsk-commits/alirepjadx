package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.core.view.C1704t;
import androidx.core.view.InterfaceC1700r;
import androidx.core.view.InterfaceC1702s;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18820f;
import p598s2.C21374c;

@SuppressLint({"UnknownNullness"})
@RestrictTo
/* loaded from: classes3.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0672t, InterfaceC1700r, InterfaceC1702s {

    /* renamed from: G */
    public static final int[] f1829G = {AbstractC18815a.f54461b, R.attr.windowContentOverlay};

    /* renamed from: H */
    public static final WindowInsetsCompat f1830H = new WindowInsetsCompat.C1653b().m7488d(C21374c.m68588b(0, 1, 0, 1)).m7485a();

    /* renamed from: I */
    public static final Rect f1831I = new Rect();

    /* renamed from: A */
    public ViewPropertyAnimator f1832A;

    /* renamed from: B */
    public final AnimatorListenerAdapter f1833B;

    /* renamed from: C */
    public final Runnable f1834C;

    /* renamed from: D */
    public final Runnable f1835D;

    /* renamed from: E */
    public final C1704t f1836E;

    /* renamed from: F */
    public final C0560f f1837F;

    /* renamed from: a */
    public int f1838a;

    /* renamed from: b */
    public int f1839b;

    /* renamed from: c */
    public ContentFrameLayout f1840c;

    /* renamed from: d */
    public ActionBarContainer f1841d;

    /* renamed from: e */
    public InterfaceC0674u f1842e;

    /* renamed from: f */
    public Drawable f1843f;

    /* renamed from: g */
    public boolean f1844g;

    /* renamed from: h */
    public boolean f1845h;

    /* renamed from: i */
    public boolean f1846i;

    /* renamed from: j */
    public boolean f1847j;

    /* renamed from: k */
    public int f1848k;

    /* renamed from: l */
    public int f1849l;

    /* renamed from: m */
    public final Rect f1850m;

    /* renamed from: n */
    public final Rect f1851n;

    /* renamed from: o */
    public final Rect f1852o;

    /* renamed from: p */
    public final Rect f1853p;

    /* renamed from: q */
    public final Rect f1854q;

    /* renamed from: r */
    public final Rect f1855r;

    /* renamed from: s */
    public final Rect f1856s;

    /* renamed from: t */
    public final Rect f1857t;

    /* renamed from: u */
    public WindowInsetsCompat f1858u;

    /* renamed from: v */
    public WindowInsetsCompat f1859v;

    /* renamed from: w */
    public WindowInsetsCompat f1860w;

    /* renamed from: x */
    public WindowInsetsCompat f1861x;

    /* renamed from: y */
    public InterfaceC0558d f1862y;

    /* renamed from: z */
    public OverScroller f1863z;

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    public class C0555a extends AnimatorListenerAdapter {
        public C0555a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1832A = null;
            actionBarOverlayLayout.f1847j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1832A = null;
            actionBarOverlayLayout.f1847j = false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$b */
    public class RunnableC0556b implements Runnable {
        public RunnableC0556b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m1840v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1832A = actionBarOverlayLayout.f1841d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f1833B);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    public class RunnableC0557c implements Runnable {
        public RunnableC0557c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m1840v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1832A = actionBarOverlayLayout.f1841d.animate().translationY(-ActionBarOverlayLayout.this.f1841d.getHeight()).setListener(ActionBarOverlayLayout.this.f1833B);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    public interface InterfaceC0558d {
        /* renamed from: a */
        void mo1610a();

        /* renamed from: b */
        void mo1611b();

        /* renamed from: c */
        void mo1612c(boolean z11);

        /* renamed from: d */
        void mo1613d();

        /* renamed from: e */
        void mo1614e();

        void onWindowVisibilityChanged(int i11);
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$e */
    public static class C0559e extends ViewGroup.MarginLayoutParams {
        public C0559e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0559e(int i11, int i12) {
            super(i11, i12);
        }

        public C0559e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$f */
    public static final class C0560f extends View {
        public C0560f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1839b = 0;
        this.f1850m = new Rect();
        this.f1851n = new Rect();
        this.f1852o = new Rect();
        this.f1853p = new Rect();
        this.f1854q = new Rect();
        this.f1855r = new Rect();
        this.f1856s = new Rect();
        this.f1857t = new Rect();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.f6353b;
        this.f1858u = windowInsetsCompat;
        this.f1859v = windowInsetsCompat;
        this.f1860w = windowInsetsCompat;
        this.f1861x = windowInsetsCompat;
        this.f1833B = new C0555a();
        this.f1834C = new RunnableC0556b();
        this.f1835D = new RunnableC0557c();
        m1815w(context);
        this.f1836E = new C1704t(this);
        C0560f c0560f = new C0560f(context);
        this.f1837F = c0560f;
        addView(c0560f);
    }

    /* renamed from: w */
    private void m1815w(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f1829G);
        this.f1838a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1843f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1863z = new OverScroller(context);
    }

    /* renamed from: A */
    public void m1816A() {
        if (this.f1840c == null) {
            this.f1840c = (ContentFrameLayout) findViewById(AbstractC18820f.f54576b);
            this.f1841d = (ActionBarContainer) findViewById(AbstractC18820f.f54577c);
            this.f1842e = m1839u(findViewById(AbstractC18820f.f54575a));
        }
    }

    /* renamed from: B */
    public final void m1817B() {
        m1840v();
        this.f1834C.run();
    }

    /* renamed from: C */
    public final boolean m1818C(float f11) {
        this.f1863z.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f1863z.getFinalY() > this.f1841d.getHeight();
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: a */
    public void mo1819a(View view, View view2, int i11, int i12) {
        if (i12 == 0) {
            onNestedScrollAccepted(view, view2, i11);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    /* renamed from: b */
    public boolean mo1820b() {
        m1816A();
        return this.f1842e.mo2451b();
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    /* renamed from: c */
    public boolean mo1821c() {
        m1816A();
        return this.f1842e.mo2452c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0559e;
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    /* renamed from: d */
    public boolean mo1822d() {
        m1816A();
        return this.f1842e.mo2453d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1843f != null) {
            int bottom = this.f1841d.getVisibility() == 0 ? (int) (this.f1841d.getBottom() + this.f1841d.getTranslationY() + 0.5f) : 0;
            this.f1843f.setBounds(0, bottom, getWidth(), this.f1843f.getIntrinsicHeight() + bottom);
            this.f1843f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    /* renamed from: e */
    public void mo1823e(Menu menu, InterfaceC0549h.a aVar) {
        m1816A();
        this.f1842e.mo2454e(menu, aVar);
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    /* renamed from: f */
    public boolean mo1824f() {
        m1816A();
        return this.f1842e.mo2455f();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    /* renamed from: g */
    public void mo1825g() {
        m1816A();
        this.f1842e.mo2456g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1841d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1836E.m7699a();
    }

    public CharSequence getTitle() {
        m1816A();
        return this.f1842e.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    /* renamed from: h */
    public boolean mo1826h() {
        m1816A();
        return this.f1842e.mo2457h();
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    /* renamed from: i */
    public void mo1827i(int i11) {
        m1816A();
        if (i11 == 2) {
            this.f1842e.mo2466q();
        } else if (i11 == 5) {
            this.f1842e.mo2474y();
        } else {
            if (i11 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: j */
    public void mo1828j(View view, int i11) {
        if (i11 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: k */
    public void mo1829k(View view, int i11, int i12, int[] iArr, int i13) {
        if (i13 == 0) {
            onNestedPreScroll(view, i11, i12, iArr);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    /* renamed from: l */
    public void mo1830l() {
        m1816A();
        this.f1842e.mo2468s();
    }

    @Override // androidx.core.view.InterfaceC1702s
    /* renamed from: m */
    public void mo1831m(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        mo1832n(view, i11, i12, i13, i14, i15);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: n */
    public void mo1832n(View view, int i11, int i12, int i13, int i14, int i15) {
        if (i15 == 0) {
            onNestedScroll(view, i11, i12, i13, i14);
        }
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: o */
    public boolean mo1833o(View view, View view2, int i11, int i12) {
        return i12 == 0 && onStartNestedScroll(view, view2, i11);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m1816A();
        WindowInsetsCompat windowInsetsCompatM7454y = WindowInsetsCompat.m7454y(windowInsets, this);
        boolean zM1835q = m1835q(this.f1841d, new Rect(windowInsetsCompatM7454y.m7464j(), windowInsetsCompatM7454y.m7466l(), windowInsetsCompatM7454y.m7465k(), windowInsetsCompatM7454y.m7463i()), true, true, false, true);
        ViewCompat.m7273k(this, windowInsetsCompatM7454y, this.f1850m);
        Rect rect = this.f1850m;
        WindowInsetsCompat windowInsetsCompatM7468n = windowInsetsCompatM7454y.m7468n(rect.left, rect.top, rect.right, rect.bottom);
        this.f1858u = windowInsetsCompatM7468n;
        boolean z11 = true;
        if (!this.f1859v.equals(windowInsetsCompatM7468n)) {
            this.f1859v = this.f1858u;
            zM1835q = true;
        }
        if (this.f1851n.equals(this.f1850m)) {
            z11 = zM1835q;
        } else {
            this.f1851n.set(this.f1850m);
        }
        if (z11) {
            requestLayout();
        }
        return windowInsetsCompatM7454y.m7455a().m7457c().m7456b().m7476w();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m1815w(getContext());
        ViewCompat.m7296v0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1840v();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C0559e c0559e = (C0559e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i16 = ((ViewGroup.MarginLayoutParams) c0559e).leftMargin + paddingLeft;
                int i17 = ((ViewGroup.MarginLayoutParams) c0559e).topMargin + paddingTop;
                childAt.layout(i16, i17, measuredWidth + i16, measuredHeight + i17);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int measuredHeight;
        m1816A();
        measureChildWithMargins(this.f1841d, i11, 0, i12, 0);
        C0559e c0559e = (C0559e) this.f1841d.getLayoutParams();
        int iMax = Math.max(0, this.f1841d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0559e).leftMargin + ((ViewGroup.MarginLayoutParams) c0559e).rightMargin);
        int iMax2 = Math.max(0, this.f1841d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0559e).topMargin + ((ViewGroup.MarginLayoutParams) c0559e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1841d.getMeasuredState());
        boolean z11 = (ViewCompat.m7235U(this) & 256) != 0;
        if (z11) {
            measuredHeight = this.f1838a;
            if (this.f1845h && this.f1841d.getTabContainer() != null) {
                measuredHeight += this.f1838a;
            }
        } else {
            measuredHeight = this.f1841d.getVisibility() != 8 ? this.f1841d.getMeasuredHeight() : 0;
        }
        this.f1852o.set(this.f1850m);
        this.f1860w = this.f1858u;
        if (this.f1844g || z11 || !m1836r()) {
            this.f1860w = new WindowInsetsCompat.C1653b(this.f1860w).m7488d(C21374c.m68588b(this.f1860w.m7464j(), this.f1860w.m7466l() + measuredHeight, this.f1860w.m7465k(), this.f1860w.m7463i())).m7485a();
        } else {
            Rect rect = this.f1852o;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f1860w = this.f1860w.m7468n(0, measuredHeight, 0, 0);
        }
        m1835q(this.f1840c, this.f1852o, true, true, true, true);
        if (!this.f1861x.equals(this.f1860w)) {
            WindowInsetsCompat windowInsetsCompat = this.f1860w;
            this.f1861x = windowInsetsCompat;
            ViewCompat.m7275l(this.f1840c, windowInsetsCompat);
        }
        measureChildWithMargins(this.f1840c, i11, 0, i12, 0);
        C0559e c0559e2 = (C0559e) this.f1840c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1840c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0559e2).leftMargin + ((ViewGroup.MarginLayoutParams) c0559e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1840c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0559e2).topMargin + ((ViewGroup.MarginLayoutParams) c0559e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1840c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i11, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i12, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f11, float f12, boolean z11) {
        if (!this.f1846i || !z11) {
            return false;
        }
        if (m1818C(f12)) {
            m1834p();
        } else {
            m1817B();
        }
        this.f1847j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f11, float f12) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        int i15 = this.f1848k + i12;
        this.f1848k = i15;
        setActionBarHideOffset(i15);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i11) {
        this.f1836E.m7700b(view, view2, i11);
        this.f1848k = getActionBarHideOffset();
        m1840v();
        InterfaceC0558d interfaceC0558d = this.f1862y;
        if (interfaceC0558d != null) {
            interfaceC0558d.mo1614e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i11) {
        if ((i11 & 2) == 0 || this.f1841d.getVisibility() != 0) {
            return false;
        }
        return this.f1846i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f1846i && !this.f1847j) {
            if (this.f1848k <= this.f1841d.getHeight()) {
                m1843z();
            } else {
                m1842y();
            }
        }
        InterfaceC0558d interfaceC0558d = this.f1862y;
        if (interfaceC0558d != null) {
            interfaceC0558d.mo1611b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i11) {
        super.onWindowSystemUiVisibilityChanged(i11);
        m1816A();
        int i12 = this.f1849l ^ i11;
        this.f1849l = i11;
        boolean z11 = (i11 & 4) == 0;
        boolean z12 = (i11 & 256) != 0;
        InterfaceC0558d interfaceC0558d = this.f1862y;
        if (interfaceC0558d != null) {
            interfaceC0558d.mo1612c(!z12);
            if (z11 || !z12) {
                this.f1862y.mo1610a();
            } else {
                this.f1862y.mo1613d();
            }
        }
        if ((i12 & 256) == 0 || this.f1862y == null) {
            return;
        }
        ViewCompat.m7296v0(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        this.f1839b = i11;
        InterfaceC0558d interfaceC0558d = this.f1862y;
        if (interfaceC0558d != null) {
            interfaceC0558d.onWindowVisibilityChanged(i11);
        }
    }

    /* renamed from: p */
    public final void m1834p() {
        m1840v();
        this.f1835D.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1835q(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.C0559e) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = 1
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = 1
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = 1
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            return r0
        L35:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.m1835q(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    /* renamed from: r */
    public final boolean m1836r() {
        ViewCompat.m7273k(this.f1837F, f1830H, this.f1853p);
        return !this.f1853p.equals(f1831I);
    }

    @Override // android.view.ViewGroup
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0559e generateDefaultLayoutParams() {
        return new C0559e(-1, -1);
    }

    public void setActionBarHideOffset(int i11) {
        m1840v();
        this.f1841d.setTranslationY(-Math.max(0, Math.min(i11, this.f1841d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0558d interfaceC0558d) {
        this.f1862y = interfaceC0558d;
        if (getWindowToken() != null) {
            this.f1862y.onWindowVisibilityChanged(this.f1839b);
            int i11 = this.f1849l;
            if (i11 != 0) {
                onWindowSystemUiVisibilityChanged(i11);
                ViewCompat.m7296v0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z11) {
        this.f1845h = z11;
    }

    public void setHideOnContentScrollEnabled(boolean z11) {
        if (z11 != this.f1846i) {
            this.f1846i = z11;
            if (z11) {
                return;
            }
            m1840v();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i11) {
        m1816A();
        this.f1842e.setIcon(i11);
    }

    public void setLogo(int i11) {
        m1816A();
        this.f1842e.mo2470u(i11);
    }

    public void setOverlayMode(boolean z11) {
        this.f1844g = z11;
    }

    public void setShowingForActionMode(boolean z11) {
    }

    public void setUiOptions(int i11) {
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    public void setWindowCallback(Window.Callback callback) {
        m1816A();
        this.f1842e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.InterfaceC0672t
    public void setWindowTitle(CharSequence charSequence) {
        m1816A();
        this.f1842e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public C0559e generateLayoutParams(AttributeSet attributeSet) {
        return new C0559e(getContext(), attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final InterfaceC0674u m1839u(View view) {
        if (view instanceof InterfaceC0674u) {
            return (InterfaceC0674u) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    /* renamed from: v */
    public void m1840v() {
        removeCallbacks(this.f1834C);
        removeCallbacks(this.f1835D);
        ViewPropertyAnimator viewPropertyAnimator = this.f1832A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: x */
    public boolean m1841x() {
        return this.f1844g;
    }

    /* renamed from: y */
    public final void m1842y() {
        m1840v();
        postDelayed(this.f1835D, 600L);
    }

    /* renamed from: z */
    public final void m1843z() {
        m1840v();
        postDelayed(this.f1834C, 600L);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0559e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m1816A();
        this.f1842e.setIcon(drawable);
    }
}
