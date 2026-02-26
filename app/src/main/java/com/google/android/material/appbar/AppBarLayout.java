package com.google.android.material.appbar;

import a20.AbstractC0078i;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.util.AbstractC1609d;
import androidx.core.view.C1665a;
import androidx.core.view.InterfaceC1696p;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import g20.AbstractC14700i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17640h;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import l10.AbstractC18834a;
import m10.AbstractC19018c;
import m10.AbstractC19019d;
import m10.AbstractC19022g;
import p007a3.C0105y;
import p007a3.InterfaceC0082b0;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;
import p695w2.AbstractC22626a;
import t10.AbstractC21671a;
import v10.AbstractC22329c;

/* loaded from: classes5.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.InterfaceC1499b {

    /* renamed from: z */
    public static final int f32617z = AbstractC17644l.f51232i;

    /* renamed from: a */
    public int f32618a;

    /* renamed from: b */
    public int f32619b;

    /* renamed from: c */
    public int f32620c;

    /* renamed from: d */
    public int f32621d;

    /* renamed from: e */
    public boolean f32622e;

    /* renamed from: f */
    public int f32623f;

    /* renamed from: g */
    public WindowInsetsCompat f32624g;

    /* renamed from: h */
    public List f32625h;

    /* renamed from: i */
    public boolean f32626i;

    /* renamed from: j */
    public boolean f32627j;

    /* renamed from: k */
    public boolean f32628k;

    /* renamed from: l */
    public boolean f32629l;

    /* renamed from: m */
    public int f32630m;

    /* renamed from: n */
    public WeakReference f32631n;

    /* renamed from: o */
    public final boolean f32632o;

    /* renamed from: p */
    public ValueAnimator f32633p;

    /* renamed from: q */
    public ValueAnimator.AnimatorUpdateListener f32634q;

    /* renamed from: r */
    public final List f32635r;

    /* renamed from: s */
    public final long f32636s;

    /* renamed from: t */
    public final TimeInterpolator f32637t;

    /* renamed from: u */
    public int[] f32638u;

    /* renamed from: v */
    public Drawable f32639v;

    /* renamed from: w */
    public Integer f32640w;

    /* renamed from: x */
    public final float f32641x;

    /* renamed from: y */
    public Behavior f32642y;

    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC19018c {

        /* renamed from: k */
        public int f32643k;

        /* renamed from: l */
        public int f32644l;

        /* renamed from: m */
        public ValueAnimator f32645m;

        /* renamed from: n */
        public SavedState f32646n;

        /* renamed from: o */
        public WeakReference f32647o;

        /* renamed from: p */
        public boolean f32648p;

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        public class C10776a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            public final /* synthetic */ CoordinatorLayout f32654a;

            /* renamed from: b */
            public final /* synthetic */ AppBarLayout f32655b;

            public C10776a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f32654a = coordinatorLayout;
                this.f32655b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.m60987T(this.f32654a, this.f32655b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        public class C10777b extends C1665a {
            public C10777b() {
            }

            @Override // androidx.core.view.C1665a
            /* renamed from: g */
            public void mo7531g(View view, C0105y c0105y) {
                super.mo7531g(view, c0105y);
                c0105y.m281L0(BaseBehavior.this.f32648p);
                c0105y.m331o0(ScrollView.class.getName());
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$c */
        public class C10778c implements InterfaceC0082b0 {

            /* renamed from: a */
            public final /* synthetic */ CoordinatorLayout f32658a;

            /* renamed from: b */
            public final /* synthetic */ AppBarLayout f32659b;

            /* renamed from: c */
            public final /* synthetic */ View f32660c;

            /* renamed from: d */
            public final /* synthetic */ int f32661d;

            public C10778c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11) {
                this.f32658a = coordinatorLayout;
                this.f32659b = appBarLayout;
                this.f32660c = view;
                this.f32661d = i11;
            }

            @Override // p007a3.InterfaceC0082b0
            /* renamed from: a */
            public boolean mo229a(View view, InterfaceC0082b0.a aVar) {
                BaseBehavior.this.mo6549u(this.f32658a, this.f32659b, this.f32660c, 0, this.f32661d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$d */
        public class C10779d implements InterfaceC0082b0 {

            /* renamed from: a */
            public final /* synthetic */ AppBarLayout f32663a;

            /* renamed from: b */
            public final /* synthetic */ boolean f32664b;

            public C10779d(AppBarLayout appBarLayout, boolean z11) {
                this.f32663a = appBarLayout;
                this.f32664b = z11;
            }

            @Override // p007a3.InterfaceC0082b0
            /* renamed from: a */
            public boolean mo229a(View view, InterfaceC0082b0.a aVar) {
                this.f32663a.setExpanded(this.f32664b);
                return true;
            }
        }

        public BaseBehavior() {
        }

        /* renamed from: e0 */
        public static boolean m37771e0(int i11, int i12) {
            return (i11 & i12) == i12;
        }

        /* renamed from: h0 */
        public static View m37772h0(AppBarLayout appBarLayout, int i11) {
            int iAbs = Math.abs(i11);
            int childCount = appBarLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = appBarLayout.getChildAt(i12);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: A0 */
        public final void m37773A0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int topInset = appBarLayout.getTopInset() + appBarLayout.getPaddingTop();
            int iMo37779Q = mo37779Q() - topInset;
            int iM37791i0 = m37791i0(appBarLayout, iMo37779Q);
            if (iM37791i0 >= 0) {
                View childAt = appBarLayout.getChildAt(iM37791i0);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int iM37816c = layoutParams.m37816c();
                if ((iM37816c & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int iM7213J = -childAt.getBottom();
                    if (iM37791i0 == 0 && ViewCompat.m7203E(appBarLayout) && ViewCompat.m7203E(childAt)) {
                        topInset2 -= appBarLayout.getTopInset();
                    }
                    if (m37771e0(iM37816c, 2)) {
                        iM7213J += ViewCompat.m7213J(childAt);
                    } else if (m37771e0(iM37816c, 5)) {
                        int iM7213J2 = ViewCompat.m7213J(childAt) + iM7213J;
                        if (iMo37779Q < iM7213J2) {
                            topInset2 = iM7213J2;
                        } else {
                            iM7213J = iM7213J2;
                        }
                    }
                    if (m37771e0(iM37816c, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        iM7213J -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    m37784Z(coordinatorLayout, appBarLayout, AbstractC22626a.m72048c(m37786b0(iMo37779Q, iM7213J, topInset2) + topInset, -appBarLayout.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* renamed from: B0 */
        public final void m37774B0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            View viewM37792j0;
            ViewCompat.m7290s0(coordinatorLayout, C0105y.a.f187q.m354b());
            ViewCompat.m7290s0(coordinatorLayout, C0105y.a.f188r.m354b());
            if (appBarLayout.getTotalScrollRange() == 0 || (viewM37792j0 = m37792j0(coordinatorLayout)) == null || !m37789f0(appBarLayout)) {
                return;
            }
            if (!ViewCompat.m7241X(coordinatorLayout)) {
                ViewCompat.m7196A0(coordinatorLayout, new C10777b());
            }
            this.f32648p = m37782X(coordinatorLayout, appBarLayout, viewM37792j0);
        }

        /* renamed from: C0 */
        public final void m37775C0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11, int i12, boolean z11) {
            View viewM37772h0 = m37772h0(appBarLayout, i11);
            boolean zM37741D = false;
            if (viewM37772h0 != null) {
                int iM37816c = ((LayoutParams) viewM37772h0.getLayoutParams()).m37816c();
                if ((iM37816c & 1) != 0) {
                    int iM7213J = ViewCompat.m7213J(viewM37772h0);
                    if (i12 <= 0 || (iM37816c & 12) == 0 ? !((iM37816c & 2) == 0 || (-i11) < (viewM37772h0.getBottom() - iM7213J) - appBarLayout.getTopInset()) : (-i11) >= (viewM37772h0.getBottom() - iM7213J) - appBarLayout.getTopInset()) {
                        zM37741D = true;
                    }
                }
            }
            if (appBarLayout.m37759q()) {
                zM37741D = appBarLayout.m37741D(m37790g0(coordinatorLayout));
            }
            boolean zM37738A = appBarLayout.m37738A(zM37741D);
            if (z11 || (zM37738A && m37808z0(coordinatorLayout, appBarLayout))) {
                if (appBarLayout.getBackground() != null) {
                    appBarLayout.getBackground().jumpToCurrentState();
                }
                if (Build.VERSION.SDK_INT >= 23 && appBarLayout.getForeground() != null) {
                    appBarLayout.getForeground().jumpToCurrentState();
                }
                if (appBarLayout.getStateListAnimator() != null) {
                    appBarLayout.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        @Override // m10.AbstractC19018c
        /* renamed from: Q */
        public int mo37779Q() {
            return mo37812I() + this.f32643k;
        }

        /* renamed from: X */
        public final boolean m37782X(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
            boolean z11 = false;
            if (mo37779Q() != (-appBarLayout.getTotalScrollRange())) {
                m37783Y(coordinatorLayout, appBarLayout, C0105y.a.f187q, false);
                z11 = true;
            }
            if (mo37779Q() != 0) {
                if (!view.canScrollVertically(-1)) {
                    m37783Y(coordinatorLayout, appBarLayout, C0105y.a.f188r, true);
                    return true;
                }
                int i11 = -appBarLayout.getDownNestedPreScrollRange();
                if (i11 != 0) {
                    ViewCompat.m7294u0(coordinatorLayout, C0105y.a.f188r, null, new C10778c(coordinatorLayout, appBarLayout, view, i11));
                    return true;
                }
            }
            return z11;
        }

        /* renamed from: Y */
        public final void m37783Y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, C0105y.a aVar, boolean z11) {
            ViewCompat.m7294u0(coordinatorLayout, aVar, null, new C10779d(appBarLayout, z11));
        }

        /* renamed from: Z */
        public final void m37784Z(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11, float f11) {
            int iAbs = Math.abs(mo37779Q() - i11);
            float fAbs = Math.abs(f11);
            m37785a0(coordinatorLayout, appBarLayout, i11, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f));
        }

        /* renamed from: a0 */
        public final void m37785a0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11, int i12) {
            int iMo37779Q = mo37779Q();
            if (iMo37779Q == i11) {
                ValueAnimator valueAnimator = this.f32645m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f32645m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f32645m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f32645m = valueAnimator3;
                valueAnimator3.setInterpolator(AbstractC18834a.f54917e);
                this.f32645m.addUpdateListener(new C10776a(coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f32645m.setDuration(Math.min(i12, 600));
            this.f32645m.setIntValues(iMo37779Q, i11);
            this.f32645m.start();
        }

        /* renamed from: b0 */
        public final int m37786b0(int i11, int i12, int i13) {
            return i11 < (i12 + i13) / 2 ? i12 : i13;
        }

        @Override // m10.AbstractC19018c
        /* renamed from: c0, reason: merged with bridge method [inline-methods] */
        public boolean mo37776L(AppBarLayout appBarLayout) {
            WeakReference weakReference = this.f32647o;
            if (weakReference == null) {
                return true;
            }
            View view = (View) weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* renamed from: d0 */
        public final boolean m37788d0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
            return appBarLayout.m37755m() && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout.getHeight();
        }

        /* renamed from: f0 */
        public final boolean m37789f0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                if (((LayoutParams) appBarLayout.getChildAt(i11).getLayoutParams()).f32666a != 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g0 */
        public final View m37790g0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                if ((childAt instanceof InterfaceC1696p) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: i0 */
        public final int m37791i0(AppBarLayout appBarLayout, int i11) {
            int childCount = appBarLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = appBarLayout.getChildAt(i12);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m37771e0(layoutParams.m37816c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i13 = -i11;
                if (top <= i13 && bottom >= i13) {
                    return i12;
                }
            }
            return -1;
        }

        /* renamed from: j0 */
        public final View m37792j0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                if (((CoordinatorLayout.C1502e) childAt.getLayoutParams()).m6560f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // m10.AbstractC19018c
        /* renamed from: k0, reason: merged with bridge method [inline-methods] */
        public int mo37777O(AppBarLayout appBarLayout) {
            return (-appBarLayout.getDownNestedScrollRange()) + appBarLayout.getTopInset();
        }

        @Override // m10.AbstractC19018c
        /* renamed from: l0, reason: merged with bridge method [inline-methods] */
        public int mo37778P(AppBarLayout appBarLayout) {
            return appBarLayout.getTotalScrollRange();
        }

        /* renamed from: m0 */
        public final int m37795m0(AppBarLayout appBarLayout, int i11) {
            int iAbs = Math.abs(i11);
            int childCount = appBarLayout.getChildCount();
            int topInset = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    break;
                }
                View childAt = appBarLayout.getChildAt(i12);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator interpolatorM37817d = layoutParams.m37817d();
                if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                    i12++;
                } else if (interpolatorM37817d != null) {
                    int iM37816c = layoutParams.m37816c();
                    if ((iM37816c & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        if ((iM37816c & 2) != 0) {
                            topInset -= ViewCompat.m7213J(childAt);
                        }
                    }
                    if (ViewCompat.m7203E(childAt)) {
                        topInset -= appBarLayout.getTopInset();
                    }
                    if (topInset > 0) {
                        float f11 = topInset;
                        return Integer.signum(i11) * (childAt.getTop() + Math.round(f11 * interpolatorM37817d.getInterpolation((iAbs - childAt.getTop()) / f11)));
                    }
                }
            }
            return i11;
        }

        @Override // m10.AbstractC19018c
        /* renamed from: n0, reason: merged with bridge method [inline-methods] */
        public void mo37780R(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            m37773A0(coordinatorLayout, appBarLayout);
            if (appBarLayout.m37759q()) {
                appBarLayout.m37738A(appBarLayout.m37741D(m37790g0(coordinatorLayout)));
            }
        }

        @Override // m10.AbstractC19020e, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: o0, reason: merged with bridge method [inline-methods] */
        public boolean mo6544p(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11) {
            boolean zMo6544p = super.mo6544p(coordinatorLayout, appBarLayout, i11);
            int pendingAction = appBarLayout.getPendingAction();
            SavedState savedState = this.f32646n;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z11 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i12 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z11) {
                            m37784Z(coordinatorLayout, appBarLayout, i12, 0.0f);
                        } else {
                            m60987T(coordinatorLayout, appBarLayout, i12);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z11) {
                            m37784Z(coordinatorLayout, appBarLayout, 0, 0.0f);
                        } else {
                            m60987T(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (savedState.f32649c) {
                m60987T(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (savedState.f32650d) {
                m60987T(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(savedState.f32651e);
                m60987T(coordinatorLayout, appBarLayout, (-childAt.getBottom()) + (this.f32646n.f32653g ? ViewCompat.m7213J(childAt) + appBarLayout.getTopInset() : Math.round(childAt.getHeight() * this.f32646n.f32652f)));
            }
            appBarLayout.m37765w();
            this.f32646n = null;
            mo37813K(AbstractC22626a.m72048c(mo37812I(), -appBarLayout.getTotalScrollRange(), 0));
            m37775C0(coordinatorLayout, appBarLayout, mo37812I(), 0, true);
            appBarLayout.m37761s(mo37812I());
            m37774B0(coordinatorLayout, appBarLayout);
            return zMo6544p;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: p0, reason: merged with bridge method [inline-methods] */
        public boolean mo6545q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11, int i12, int i13, int i14) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C1502e) appBarLayout.getLayoutParams())).height != -2) {
                return super.mo6545q(coordinatorLayout, appBarLayout, i11, i12, i13, i14);
            }
            coordinatorLayout.m6494J(appBarLayout, i11, i12, View.MeasureSpec.makeMeasureSpec(0, 0), i14);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: q0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo6549u(androidx.coordinatorlayout.widget.CoordinatorLayout r7, com.google.android.material.appbar.AppBarLayout r8, android.view.View r9, int r10, int r11, int[] r12, int r13) {
            /*
                r6 = this;
                if (r11 == 0) goto L27
                if (r11 >= 0) goto L11
                int r10 = r8.getTotalScrollRange()
                int r10 = -r10
                int r13 = r8.getDownNestedPreScrollRange()
                int r13 = r13 + r10
                r5 = r13
            Lf:
                r4 = r10
                goto L19
            L11:
                int r10 = r8.getUpNestedPreScrollRange()
                int r10 = -r10
                r13 = 0
                r5 = 0
                goto Lf
            L19:
                if (r4 == r5) goto L27
                r10 = 1
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r11
                int r7 = r0.m60986S(r1, r2, r3, r4, r5)
                r12[r10] = r7
                goto L28
            L27:
                r2 = r8
            L28:
                boolean r7 = r2.m37759q()
                if (r7 == 0) goto L35
                boolean r7 = r2.m37741D(r9)
                r2.m37738A(r7)
            L35:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.mo6549u(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, int, int, int[], int):void");
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: r0, reason: merged with bridge method [inline-methods] */
        public void mo6552x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout2;
            int i16;
            if (i14 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                i16 = i14;
                iArr[1] = m60986S(coordinatorLayout2, appBarLayout2, i16, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                i16 = i14;
            }
            if (i16 == 0) {
                m37774B0(coordinatorLayout2, appBarLayout2);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: s0, reason: merged with bridge method [inline-methods] */
        public void mo6526B(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                m37805w0((SavedState) parcelable, true);
                super.mo6526B(coordinatorLayout, appBarLayout, this.f32646n.m7910a());
            } else {
                super.mo6526B(coordinatorLayout, appBarLayout, parcelable);
                this.f32646n = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: t0, reason: merged with bridge method [inline-methods] */
        public Parcelable mo6527C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable parcelableMo6527C = super.mo6527C(coordinatorLayout, appBarLayout);
            SavedState savedStateM37806x0 = m37806x0(parcelableMo6527C, appBarLayout);
            return savedStateM37806x0 == null ? parcelableMo6527C : savedStateM37806x0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public boolean mo6529E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i11, int i12) {
            ValueAnimator valueAnimator;
            boolean z11 = (i11 & 2) != 0 && (appBarLayout.m37759q() || m37788d0(coordinatorLayout, appBarLayout, view));
            if (z11 && (valueAnimator = this.f32645m) != null) {
                valueAnimator.cancel();
            }
            this.f32647o = null;
            this.f32644l = i12;
            return z11;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: v0, reason: merged with bridge method [inline-methods] */
        public void mo6531G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11) {
            if (this.f32644l == 0 || i11 == 1) {
                m37773A0(coordinatorLayout, appBarLayout);
                if (appBarLayout.m37759q()) {
                    appBarLayout.m37738A(appBarLayout.m37741D(view));
                }
            }
            this.f32647o = new WeakReference(view);
        }

        /* renamed from: w0 */
        public void m37805w0(SavedState savedState, boolean z11) {
            if (this.f32646n == null || z11) {
                this.f32646n = savedState;
            }
        }

        /* renamed from: x0 */
        public SavedState m37806x0(Parcelable parcelable, AppBarLayout appBarLayout) {
            int iMo37812I = mo37812I();
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                int bottom = childAt.getBottom() + iMo37812I;
                if (childAt.getTop() + iMo37812I <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.f6514b;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z11 = iMo37812I == 0;
                    savedState.f32650d = z11;
                    savedState.f32649c = !z11 && (-iMo37812I) >= appBarLayout.getTotalScrollRange();
                    savedState.f32651e = i11;
                    savedState.f32653g = bottom == ViewCompat.m7213J(childAt) + appBarLayout.getTopInset();
                    savedState.f32652f = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        @Override // m10.AbstractC19018c
        /* renamed from: y0, reason: merged with bridge method [inline-methods] */
        public int mo37781U(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11, int i12, int i13) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout2;
            int iMo37779Q = mo37779Q();
            int i14 = 0;
            if (i12 == 0 || iMo37779Q < i12 || iMo37779Q > i13) {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                this.f32643k = 0;
            } else {
                int iM72048c = AbstractC22626a.m72048c(i11, i12, i13);
                if (iMo37779Q != iM72048c) {
                    int iM37795m0 = appBarLayout.m37753k() ? m37795m0(appBarLayout, iM72048c) : iM72048c;
                    boolean zMo37813K = mo37813K(iM37795m0);
                    int i15 = iMo37779Q - iM72048c;
                    this.f32643k = iM72048c - iM37795m0;
                    if (zMo37813K) {
                        while (i14 < appBarLayout.getChildCount()) {
                            LayoutParams layoutParams = (LayoutParams) appBarLayout.getChildAt(i14).getLayoutParams();
                            AbstractC10782c abstractC10782cM37815b = layoutParams.m37815b();
                            if (abstractC10782cM37815b != null && (layoutParams.m37816c() & 1) != 0) {
                                abstractC10782cM37815b.mo37828a(appBarLayout, appBarLayout.getChildAt(i14), mo37812I());
                            }
                            i14++;
                        }
                    }
                    if (!zMo37813K && appBarLayout.m37753k()) {
                        coordinatorLayout.m6507g(appBarLayout);
                    }
                    appBarLayout.m37761s(mo37812I());
                    coordinatorLayout2 = coordinatorLayout;
                    appBarLayout2 = appBarLayout;
                    m37775C0(coordinatorLayout2, appBarLayout2, iM72048c, iM72048c < iMo37779Q ? -1 : 1, false);
                    i14 = i15;
                } else {
                    coordinatorLayout2 = coordinatorLayout;
                    appBarLayout2 = appBarLayout;
                }
            }
            m37774B0(coordinatorLayout2, appBarLayout2);
            return i14;
        }

        /* renamed from: z0 */
        public final boolean m37808z0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            List listM6514s = coordinatorLayout.m6514s(appBarLayout);
            int size = listM6514s.size();
            for (int i11 = 0; i11 < size; i11++) {
                CoordinatorLayout.AbstractC1500c abstractC1500cM6560f = ((CoordinatorLayout.C1502e) ((View) listM6514s.get(i11)).getLayoutParams()).m6560f();
                if (abstractC1500cM6560f instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) abstractC1500cM6560f).m60991O() != 0;
                }
            }
            return false;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new C10775a();

            /* renamed from: c */
            public boolean f32649c;

            /* renamed from: d */
            public boolean f32650d;

            /* renamed from: e */
            public int f32651e;

            /* renamed from: f */
            public float f32652f;

            /* renamed from: g */
            public boolean f32653g;

            /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState$a */
            public class C10775a implements Parcelable.ClassLoaderCreator {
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
                this.f32649c = parcel.readByte() != 0;
                this.f32650d = parcel.readByte() != 0;
                this.f32651e = parcel.readInt();
                this.f32652f = parcel.readFloat();
                this.f32653g = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i11) {
                super.writeToParcel(parcel, i11);
                parcel.writeByte(this.f32649c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f32650d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f32651e);
                parcel.writeFloat(this.f32652f);
                parcel.writeByte(this.f32653g ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // m10.AbstractC19018c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: H */
        public /* bridge */ /* synthetic */ boolean mo6532H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo6532H(coordinatorLayout, view, motionEvent);
        }

        @Override // m10.AbstractC19020e
        /* renamed from: I */
        public /* bridge */ /* synthetic */ int mo37812I() {
            return super.mo37812I();
        }

        @Override // m10.AbstractC19020e
        /* renamed from: K */
        public /* bridge */ /* synthetic */ boolean mo37813K(int i11) {
            return super.mo37813K(i11);
        }

        @Override // m10.AbstractC19018c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: o */
        public /* bridge */ /* synthetic */ boolean mo6543o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo6543o(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: o0 */
        public /* bridge */ /* synthetic */ boolean mo6544p(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11) {
            return super.mo6544p(coordinatorLayout, appBarLayout, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: p0 */
        public /* bridge */ /* synthetic */ boolean mo6545q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11, int i12, int i13, int i14) {
            return super.mo6545q(coordinatorLayout, appBarLayout, i11, i12, i13, i14);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: q0 */
        public /* bridge */ /* synthetic */ void mo6549u(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11, int i12, int[] iArr, int i13) {
            super.mo6549u(coordinatorLayout, appBarLayout, view, i11, i12, iArr, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: r0 */
        public /* bridge */ /* synthetic */ void mo6552x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
            super.mo6552x(coordinatorLayout, appBarLayout, view, i11, i12, i13, i14, i15, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: s0 */
        public /* bridge */ /* synthetic */ void mo6526B(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo6526B(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: t0 */
        public /* bridge */ /* synthetic */ Parcelable mo6527C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo6527C(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: u0 */
        public /* bridge */ /* synthetic */ boolean mo6529E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i11, int i12) {
            return super.mo6529E(coordinatorLayout, appBarLayout, view, view2, i11, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: v0 */
        public /* bridge */ /* synthetic */ void mo6531G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11) {
            super.mo6531G(coordinatorLayout, appBarLayout, view, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends AbstractC19019d {
        public ScrollingViewBehavior() {
        }

        /* renamed from: V */
        public static int m37821V(AppBarLayout appBarLayout) {
            CoordinatorLayout.AbstractC1500c abstractC1500cM6560f = ((CoordinatorLayout.C1502e) appBarLayout.getLayoutParams()).m6560f();
            if (abstractC1500cM6560f instanceof BaseBehavior) {
                return ((BaseBehavior) abstractC1500cM6560f).mo37779Q();
            }
            return 0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: A */
        public boolean mo6525A(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z11) {
            AppBarLayout appBarLayoutMo37822L = mo37822L(coordinatorLayout.m6513r(view));
            if (appBarLayoutMo37822L != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f55407d;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutMo37822L.m37766x(false, !z11);
                    return true;
                }
            }
            return false;
        }

        @Override // m10.AbstractC19019d
        /* renamed from: N */
        public float mo37823N(View view) {
            int i11;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iM37821V = m37821V(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iM37821V > downNestedPreScrollRange) && (i11 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iM37821V / i11) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // m10.AbstractC19019d
        /* renamed from: P */
        public int mo37824P(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo37824P(view);
        }

        @Override // m10.AbstractC19019d
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public AppBarLayout mo37822L(List list) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = (View) list.get(i11);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        /* renamed from: W */
        public final void m37826W(View view, View view2) {
            CoordinatorLayout.AbstractC1500c abstractC1500cM6560f = ((CoordinatorLayout.C1502e) view2.getLayoutParams()).m6560f();
            if (abstractC1500cM6560f instanceof BaseBehavior) {
                ViewCompat.m7272j0(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC1500cM6560f).f32643k) + m60992Q()) - m60990M(view2));
            }
        }

        /* renamed from: X */
        public final void m37827X(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m37759q()) {
                    appBarLayout.m37738A(appBarLayout.m37741D(view));
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: i */
        public boolean mo6537i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: l */
        public boolean mo6540l(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m37826W(view, view2);
            m37827X(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: m */
        public void mo6541m(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                ViewCompat.m7290s0(coordinatorLayout, C0105y.a.f187q.m354b());
                ViewCompat.m7290s0(coordinatorLayout, C0105y.a.f188r.m354b());
                ViewCompat.m7196A0(coordinatorLayout, null);
            }
        }

        @Override // m10.AbstractC19020e, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: p */
        public /* bridge */ /* synthetic */ boolean mo6544p(CoordinatorLayout coordinatorLayout, View view, int i11) {
            return super.mo6544p(coordinatorLayout, view, i11);
        }

        @Override // m10.AbstractC19019d, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: q */
        public /* bridge */ /* synthetic */ boolean mo6545q(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13, int i14) {
            return super.mo6545q(coordinatorLayout, view, i11, i12, i13, i14);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51813o8);
            m60993S(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51827p8, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$a */
    public class C10780a implements InterfaceC1706u {
        public C10780a() {
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
            return AppBarLayout.this.m37762t(windowInsetsCompat);
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$b */
    public interface InterfaceC10781b {
        /* renamed from: a */
        void mo27350a(AppBarLayout appBarLayout, int i11);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$c */
    public static abstract class AbstractC10782c {
        /* renamed from: a */
        public abstract void mo37828a(AppBarLayout appBarLayout, View view, float f11);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$d */
    public static class C10783d extends AbstractC10782c {

        /* renamed from: a */
        public final Rect f32670a = new Rect();

        /* renamed from: b */
        public final Rect f32671b = new Rect();

        /* renamed from: b */
        public static void m37829b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC10782c
        /* renamed from: a */
        public void mo37828a(AppBarLayout appBarLayout, View view, float f11) {
            m37829b(this.f32670a, appBarLayout, view);
            float fAbs = this.f32670a.top - Math.abs(f11);
            if (fAbs > 0.0f) {
                ViewCompat.m7212I0(view, null);
                view.setTranslationY(0.0f);
                return;
            }
            float fM72047b = 1.0f - AbstractC22626a.m72047b(Math.abs(fAbs / this.f32670a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.f32670a.height() * 0.3f) * (1.0f - (fM72047b * fM72047b)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.f32671b);
            this.f32671b.offset(0, (int) (-fHeight));
            ViewCompat.m7212I0(view, this.f32671b);
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$e */
    public interface InterfaceC10784e extends InterfaceC10781b {
    }

    public AppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50858a);
    }

    /* renamed from: a */
    public static /* synthetic */ void m37736a(AppBarLayout appBarLayout, MaterialShapeDrawable materialShapeDrawable, ValueAnimator valueAnimator) {
        appBarLayout.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialShapeDrawable.setElevation(fFloatValue);
        Drawable drawable = appBarLayout.f32639v;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).setElevation(fFloatValue);
        }
        Iterator it = appBarLayout.f32635r.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            materialShapeDrawable.getResolvedTintColor();
            throw null;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m37737b(AppBarLayout appBarLayout, ColorStateList colorStateList, ColorStateList colorStateList2, MaterialShapeDrawable materialShapeDrawable, Integer num, ValueAnimator valueAnimator) {
        Integer num2;
        appBarLayout.getClass();
        int iM69426k = AbstractC21671a.m69426k(colorStateList.getDefaultColor(), colorStateList2.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
        materialShapeDrawable.setFillColor(ColorStateList.valueOf(iM69426k));
        if (appBarLayout.f32639v != null && (num2 = appBarLayout.f32640w) != null && num2.equals(num)) {
            AbstractC21672a.m69443n(appBarLayout.f32639v, iM69426k);
        }
        if (appBarLayout.f32635r.isEmpty()) {
            return;
        }
        Iterator it = appBarLayout.f32635r.iterator();
        while (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            if (materialShapeDrawable.getFillColor() != null) {
                throw null;
            }
        }
    }

    /* renamed from: A */
    public boolean m37738A(boolean z11) {
        return m37739B(z11, !this.f32626i);
    }

    /* renamed from: B */
    public boolean m37739B(boolean z11, boolean z12) {
        if (!z12 || this.f32628k == z11) {
            return false;
        }
        this.f32628k = z11;
        refreshDrawableState();
        if (!m37760r()) {
            return true;
        }
        if (this.f32632o) {
            m37743F(z11 ? 0.0f : 1.0f, z11 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f32629l) {
            return true;
        }
        m37743F(z11 ? 0.0f : this.f32641x, z11 ? this.f32641x : 0.0f);
        return true;
    }

    /* renamed from: C */
    public final boolean m37740C() {
        return this.f32639v != null && getTopInset() > 0;
    }

    /* renamed from: D */
    public boolean m37741D(View view) {
        View viewM37749g = m37749g(view);
        if (viewM37749g != null) {
            view = viewM37749g;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* renamed from: E */
    public final boolean m37742E() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !ViewCompat.m7203E(childAt)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: F */
    public final void m37743F(float f11, float f12) {
        ValueAnimator valueAnimator = this.f32633p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f12);
        this.f32633p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f32636s);
        this.f32633p.setInterpolator(this.f32637t);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f32634q;
        if (animatorUpdateListener != null) {
            this.f32633p.addUpdateListener(animatorUpdateListener);
        }
        this.f32633p.start();
    }

    /* renamed from: G */
    public final void m37744G() {
        setWillNotDraw(!m37740C());
    }

    /* renamed from: c */
    public void m37745c(InterfaceC10781b interfaceC10781b) {
        if (this.f32625h == null) {
            this.f32625h = new ArrayList();
        }
        if (interfaceC10781b == null || this.f32625h.contains(interfaceC10781b)) {
            return;
        }
        this.f32625h.add(interfaceC10781b);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: d */
    public void m37746d(InterfaceC10784e interfaceC10784e) {
        m37745c(interfaceC10784e);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (m37740C()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f32618a);
            this.f32639v.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f32639v;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* renamed from: e */
    public final void m37747e() {
        WeakReference weakReference = this.f32631n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f32631n = null;
    }

    /* renamed from: f */
    public final Integer m37748f() {
        Drawable drawable = this.f32639v;
        if (drawable instanceof MaterialShapeDrawable) {
            return Integer.valueOf(((MaterialShapeDrawable) drawable).getResolvedTintColor());
        }
        ColorStateList colorStateListM71222g = AbstractC22329c.m71222g(drawable);
        if (colorStateListM71222g != null) {
            return Integer.valueOf(colorStateListM71222g.getDefaultColor());
        }
        return null;
    }

    /* renamed from: g */
    public final View m37749g(View view) {
        int i11;
        if (this.f32631n == null && (i11 = this.f32630m) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i11) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f32630m);
            }
            if (viewFindViewById != null) {
                this.f32631n = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.f32631n;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC1499b
    @NonNull
    public CoordinatorLayout.AbstractC1500c getBehavior() {
        Behavior behavior = new Behavior();
        this.f32642y = behavior;
        return behavior;
    }

    public int getDownNestedPreScrollRange() {
        int iMin;
        int iM7213J;
        int i11 = this.f32620c;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.f32666a;
                if ((i13 & 5) != 5) {
                    if (i12 > 0) {
                        break;
                    }
                } else {
                    int i14 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    if ((i13 & 8) != 0) {
                        iM7213J = ViewCompat.m7213J(childAt);
                    } else if ((i13 & 2) != 0) {
                        iM7213J = measuredHeight - ViewCompat.m7213J(childAt);
                    } else {
                        iMin = i14 + measuredHeight;
                        if (childCount == 0 && ViewCompat.m7203E(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i12 += iMin;
                    }
                    iMin = i14 + iM7213J;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i12 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i12);
        this.f32620c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i11 = this.f32621d;
        if (i11 != -1) {
            return i11;
        }
        int childCount = getChildCount();
        int i12 = 0;
        int iM7213J = 0;
        while (true) {
            if (i12 >= childCount) {
                break;
            }
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                int i13 = layoutParams.f32666a;
                if ((i13 & 1) == 0) {
                    break;
                }
                iM7213J += measuredHeight;
                if ((i13 & 2) != 0) {
                    iM7213J -= ViewCompat.m7213J(childAt);
                    break;
                }
            }
            i12++;
        }
        int iMax = Math.max(0, iM7213J);
        this.f32621d = iMax;
        return iMax;
    }

    @IdRes
    public int getLiftOnScrollTargetViewId() {
        return this.f32630m;
    }

    @Nullable
    public MaterialShapeDrawable getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof MaterialShapeDrawable) {
            return (MaterialShapeDrawable) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iM7213J = ViewCompat.m7213J(this);
        if (iM7213J == 0) {
            int childCount = getChildCount();
            iM7213J = childCount >= 1 ? ViewCompat.m7213J(getChildAt(childCount - 1)) : 0;
            if (iM7213J == 0) {
                return getHeight() / 3;
            }
        }
        return (iM7213J * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f32623f;
    }

    @Nullable
    public Drawable getStatusBarForeground() {
        return this.f32639v;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    @VisibleForTesting
    public final int getTopInset() {
        WindowInsetsCompat windowInsetsCompat = this.f32624g;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.m7466l();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i11 = this.f32619b;
        if (i11 != -1) {
            return i11;
        }
        int childCount = getChildCount();
        int i12 = 0;
        int iM7213J = 0;
        while (true) {
            if (i12 >= childCount) {
                break;
            }
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.f32666a;
                if ((i13 & 1) == 0) {
                    break;
                }
                iM7213J += measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                if (i12 == 0 && ViewCompat.m7203E(childAt)) {
                    iM7213J -= getTopInset();
                }
                if ((i13 & 2) != 0) {
                    iM7213J -= ViewCompat.m7213J(childAt);
                    break;
                }
            }
            i12++;
        }
        int iMax = Math.max(0, iM7213J);
        this.f32619b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* renamed from: k */
    public boolean m37753k() {
        return this.f32622e;
    }

    /* renamed from: l */
    public final boolean m37754l() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (((LayoutParams) getChildAt(i11).getLayoutParams()).m37818e()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean m37755m() {
        return getTotalScrollRange() != 0;
    }

    /* renamed from: n */
    public final void m37756n(final MaterialShapeDrawable materialShapeDrawable, final ColorStateList colorStateList, final ColorStateList colorStateList2) {
        final Integer numM69421f = AbstractC21671a.m69421f(getContext(), AbstractC17635c.f50894s);
        this.f32634q = new ValueAnimator.AnimatorUpdateListener() { // from class: m10.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.m37737b(this.f55390a, colorStateList, colorStateList2, materialShapeDrawable, numM69421f, valueAnimator);
            }
        };
        ViewCompat.m7206F0(this, materialShapeDrawable);
    }

    /* renamed from: o */
    public final void m37757o(Context context, final MaterialShapeDrawable materialShapeDrawable) {
        materialShapeDrawable.m39485v(context);
        this.f32634q = new ValueAnimator.AnimatorUpdateListener() { // from class: m10.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.m37736a(this.f55395a, materialShapeDrawable, valueAnimator);
            }
        };
        ViewCompat.m7206F0(this, materialShapeDrawable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC14700i.m51800e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i11) {
        if (this.f32638u == null) {
            this.f32638u = new int[4];
        }
        int[] iArr = this.f32638u;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + iArr.length);
        boolean z11 = this.f32627j;
        int i12 = AbstractC17635c.f50879k0;
        if (!z11) {
            i12 = -i12;
        }
        iArr[0] = i12;
        iArr[1] = (z11 && this.f32628k) ? AbstractC17635c.f50881l0 : -AbstractC17635c.f50881l0;
        int i13 = AbstractC17635c.f50871g0;
        if (!z11) {
            i13 = -i13;
        }
        iArr[2] = i13;
        iArr[3] = (z11 && this.f32628k) ? AbstractC17635c.f50869f0 : -AbstractC17635c.f50869f0;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m37747e();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        boolean z12 = true;
        if (ViewCompat.m7203E(this) && m37742E()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                ViewCompat.m7272j0(getChildAt(childCount), topInset);
            }
        }
        m37758p();
        this.f32622e = false;
        int childCount2 = getChildCount();
        int i15 = 0;
        while (true) {
            if (i15 >= childCount2) {
                break;
            }
            if (((LayoutParams) getChildAt(i15).getLayoutParams()).m37817d() != null) {
                this.f32622e = true;
                break;
            }
            i15++;
        }
        Drawable drawable = this.f32639v;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f32626i) {
            return;
        }
        if (!this.f32629l && !m37754l()) {
            z12 = false;
        }
        m37768z(z12);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i12);
        if (mode != 1073741824 && ViewCompat.m7203E(this) && m37742E()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = AbstractC22626a.m72048c(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i12));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m37758p();
    }

    /* renamed from: p */
    public final void m37758p() {
        Behavior behavior = this.f32642y;
        BaseBehavior.SavedState savedStateM37806x0 = (behavior == null || this.f32619b == -1 || this.f32623f != 0) ? null : behavior.m37806x0(AbsSavedState.f6514b, this);
        this.f32619b = -1;
        this.f32620c = -1;
        this.f32621d = -1;
        if (savedStateM37806x0 != null) {
            this.f32642y.m37805w0(savedStateM37806x0, false);
        }
    }

    /* renamed from: q */
    public boolean m37759q() {
        return this.f32629l;
    }

    /* renamed from: r */
    public final boolean m37760r() {
        return getBackground() instanceof MaterialShapeDrawable;
    }

    /* renamed from: s */
    public void m37761s(int i11) {
        this.f32618a = i11;
        if (!willNotDraw()) {
            ViewCompat.m7284p0(this);
        }
        List list = this.f32625h;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                InterfaceC10781b interfaceC10781b = (InterfaceC10781b) this.f32625h.get(i12);
                if (interfaceC10781b != null) {
                    interfaceC10781b.mo27350a(this, i11);
                }
            }
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f11) {
        super.setElevation(f11);
        AbstractC14700i.m51799d(this, f11);
    }

    public void setExpanded(boolean z11) {
        m37766x(z11, ViewCompat.m7257d0(this));
    }

    public void setLiftOnScroll(boolean z11) {
        this.f32629l = z11;
    }

    public void setLiftOnScrollTargetView(@Nullable View view) {
        this.f32630m = -1;
        if (view == null) {
            m37747e();
        } else {
            this.f32631n = new WeakReference(view);
        }
    }

    public void setLiftOnScrollTargetViewId(@IdRes int i11) {
        this.f32630m = i11;
        m37747e();
    }

    public void setLiftableOverrideEnabled(boolean z11) {
        this.f32626i = z11;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i11) {
        if (i11 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i11);
    }

    public void setStatusBarForeground(@Nullable Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Drawable drawable2 = this.f32639v;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.f32639v = drawable != null ? drawable.mutate() : null;
            this.f32640w = m37748f();
            Drawable drawable3 = this.f32639v;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f32639v.setState(getDrawableState());
                }
                AbstractC21672a.m69442m(this.f32639v, ViewCompat.m7209H(this));
                this.f32639v.setVisible(getVisibility() == 0, false);
                this.f32639v.setCallback(this);
            }
            m37744G();
            ViewCompat.m7284p0(this);
        }
    }

    public void setStatusBarForegroundColor(@ColorInt int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setStatusBarForeground(new ColorDrawable(i11));
    }

    public void setStatusBarForegroundResource(@DrawableRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setStatusBarForeground(AbstractC19008a.m60966b(getContext(), i11));
    }

    @Deprecated
    public void setTargetElevation(float f11) throws Resources.NotFoundException {
        AbstractC19022g.m61001b(this, f11);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z11 = i11 == 0;
        Drawable drawable = this.f32639v;
        if (drawable != null) {
            drawable.setVisible(z11, false);
        }
    }

    /* renamed from: t */
    public WindowInsetsCompat m37762t(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.m7203E(this) ? windowInsetsCompat : null;
        if (!AbstractC1609d.m7151a(this.f32624g, windowInsetsCompat2)) {
            this.f32624g = windowInsetsCompat2;
            m37744G();
            requestLayout();
        }
        return windowInsetsCompat;
    }

    /* renamed from: u */
    public void m37763u(InterfaceC10781b interfaceC10781b) {
        List list = this.f32625h;
        if (list == null || interfaceC10781b == null) {
            return;
        }
        list.remove(interfaceC10781b);
    }

    /* renamed from: v */
    public void m37764v(InterfaceC10784e interfaceC10784e) {
        m37763u(interfaceC10784e);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f32639v;
    }

    /* renamed from: w */
    public void m37765w() {
        this.f32623f = 0;
    }

    /* renamed from: x */
    public void m37766x(boolean z11, boolean z12) {
        m37767y(z11, z12, true);
    }

    /* renamed from: y */
    public final void m37767y(boolean z11, boolean z12, boolean z13) {
        this.f32623f = (z11 ? 1 : 2) | (z12 ? 4 : 0) | (z13 ? 8 : 0);
        requestLayout();
    }

    /* renamed from: z */
    public final boolean m37768z(boolean z11) {
        if (this.f32627j == z11) {
            return false;
        }
        this.f32627j = z11;
        refreshDrawableState();
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i12 = f32617z;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f32619b = -1;
        this.f32620c = -1;
        this.f32621d = -1;
        this.f32623f = 0;
        this.f32635r = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        int i13 = Build.VERSION.SDK_INT;
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            AbstractC19022g.m61000a(this);
        }
        AbstractC19022g.m61002c(this, attributeSet, i11, i12);
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51748k, i11, i12, new int[0]);
        ViewCompat.m7206F0(this, typedArrayM39242i.getDrawable(AbstractC17645m.f51762l));
        ColorStateList colorStateListM49397a = AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51846r);
        this.f32632o = colorStateListM49397a != null;
        ColorStateList colorStateListM71222g = AbstractC22329c.m71222g(getBackground());
        if (colorStateListM71222g != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.setFillColor(colorStateListM71222g);
            if (colorStateListM49397a != null) {
                m37756n(materialShapeDrawable, colorStateListM71222g, colorStateListM49397a);
            } else {
                m37757o(context2, materialShapeDrawable);
            }
        }
        this.f32636s = AbstractC0078i.m217f(context2, AbstractC17635c.f50845N, getResources().getInteger(AbstractC17640h.f51114a));
        this.f32637t = AbstractC0078i.m218g(context2, AbstractC17635c.f50857Z, AbstractC18834a.f54913a);
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51818p)) {
            m37767y(typedArrayM39242i.getBoolean(AbstractC17645m.f51818p, false), false, false);
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51804o)) {
            AbstractC19022g.m61001b(this, typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51804o, 0));
        }
        if (i13 >= 26) {
            if (typedArrayM39242i.hasValue(AbstractC17645m.f51790n)) {
                setKeyboardNavigationCluster(typedArrayM39242i.getBoolean(AbstractC17645m.f51790n, false));
            }
            if (typedArrayM39242i.hasValue(AbstractC17645m.f51776m)) {
                setTouchscreenBlocksFocus(typedArrayM39242i.getBoolean(AbstractC17645m.f51776m, false));
            }
        }
        this.f32641x = getResources().getDimension(AbstractC17637e.f50973a);
        this.f32629l = typedArrayM39242i.getBoolean(AbstractC17645m.f51832q, false);
        this.f32630m = typedArrayM39242i.getResourceId(AbstractC17645m.f51860s, -1);
        setStatusBarForeground(typedArrayM39242i.getDrawable(AbstractC17645m.f51874t));
        typedArrayM39242i.recycle();
        ViewCompat.m7230R0(this, new C10780a());
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* renamed from: a */
        public int f32666a;

        /* renamed from: b */
        public AbstractC10782c f32667b;

        /* renamed from: c */
        public Interpolator f32668c;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface ScrollEffect {
        }

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface ScrollFlags {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f32666a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51902v);
            this.f32666a = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51930x, 0);
            m37819f(typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51916w, 0));
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51944y)) {
                this.f32668c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51944y, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public final AbstractC10782c m37814a(int i11) {
            if (i11 != 1) {
                return null;
            }
            return new C10783d();
        }

        /* renamed from: b */
        public AbstractC10782c m37815b() {
            return this.f32667b;
        }

        /* renamed from: c */
        public int m37816c() {
            return this.f32666a;
        }

        /* renamed from: d */
        public Interpolator m37817d() {
            return this.f32668c;
        }

        /* renamed from: e */
        public boolean m37818e() {
            int i11 = this.f32666a;
            return (i11 & 1) == 1 && (i11 & 10) != 0;
        }

        /* renamed from: f */
        public void m37819f(int i11) {
            this.f32667b = m37814a(i11);
        }

        /* renamed from: g */
        public void m37820g(int i11) {
            this.f32666a = i11;
        }

        public LayoutParams(int i11, int i12) {
            super(i11, i12);
            this.f32666a = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f32666a = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f32666a = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f32666a = 1;
        }
    }
}
