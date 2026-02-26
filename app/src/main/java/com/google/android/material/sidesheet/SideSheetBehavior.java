package com.google.android.material.sidesheet;

import a20.C0077h;
import a20.InterfaceC0071b;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1676f;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.view.BackEventCompat;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.p125uc.webview.export.extension.UCCore;
import d20.AbstractC13952c;
import h20.AbstractC15020c;
import h20.AbstractC15021d;
import h20.C15018a;
import h20.C15019b;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import l10.AbstractC18834a;
import p007a3.C0105y;
import p007a3.InterfaceC0082b0;
import p176e3.C14124c;
import p695w2.AbstractC22626a;

/* loaded from: classes5.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC1500c implements InterfaceC0071b {

    /* renamed from: a */
    public AbstractC15020c f34145a;

    /* renamed from: b */
    public float f34146b;

    /* renamed from: c */
    public MaterialShapeDrawable f34147c;

    /* renamed from: d */
    public ColorStateList f34148d;

    /* renamed from: e */
    public C11020a f34149e;

    /* renamed from: f */
    public final C11026c f34150f;

    /* renamed from: g */
    public float f34151g;

    /* renamed from: h */
    public boolean f34152h;

    /* renamed from: i */
    public int f34153i;

    /* renamed from: j */
    public int f34154j;

    /* renamed from: k */
    public C14124c f34155k;

    /* renamed from: l */
    public boolean f34156l;

    /* renamed from: m */
    public float f34157m;

    /* renamed from: n */
    public int f34158n;

    /* renamed from: o */
    public int f34159o;

    /* renamed from: p */
    public int f34160p;

    /* renamed from: q */
    public int f34161q;

    /* renamed from: r */
    public WeakReference f34162r;

    /* renamed from: s */
    public WeakReference f34163s;

    /* renamed from: t */
    public int f34164t;

    /* renamed from: u */
    public VelocityTracker f34165u;

    /* renamed from: v */
    public C0077h f34166v;

    /* renamed from: w */
    public int f34167w;

    /* renamed from: x */
    public final Set f34168x;

    /* renamed from: y */
    public final C14124c.c f34169y;

    /* renamed from: z */
    public static final int f34144z = AbstractC17643k.f51178Y;

    /* renamed from: A */
    public static final int f34143A = AbstractC17644l.f51246w;

    /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$a */
    public class C11024a extends C14124c.c {
        public C11024a() {
        }

        @Override // p176e3.C14124c.c
        /* renamed from: a */
        public int mo9155a(View view, int i11, int i12) {
            return AbstractC22626a.m72048c(i11, SideSheetBehavior.this.f34145a.mo52498g(), SideSheetBehavior.this.f34145a.mo52497f());
        }

        @Override // p176e3.C14124c.c
        /* renamed from: b */
        public int mo9156b(View view, int i11, int i12) {
            return view.getTop();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: d */
        public int mo9157d(View view) {
            return SideSheetBehavior.this.f34158n + SideSheetBehavior.this.m39663k0();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: j */
        public void mo9162j(int i11) {
            if (i11 == 1 && SideSheetBehavior.this.f34152h) {
                SideSheetBehavior.this.m39643G0(1);
            }
        }

        @Override // p176e3.C14124c.c
        /* renamed from: k */
        public void mo9163k(View view, int i11, int i12, int i13, int i14) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewM39658f0 = SideSheetBehavior.this.m39658f0();
            if (viewM39658f0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM39658f0.getLayoutParams()) != null) {
                SideSheetBehavior.this.f34145a.mo52507p(marginLayoutParams, view.getLeft(), view.getRight());
                viewM39658f0.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.m39654a0(view, i11);
        }

        @Override // p176e3.C14124c.c
        /* renamed from: l */
        public void mo9164l(View view, float f11, float f12) {
            int iM39652W = SideSheetBehavior.this.m39652W(view, f11, f12);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.m39624L0(view, iM39652W, sideSheetBehavior.m39646K0());
        }

        @Override // p176e3.C14124c.c
        /* renamed from: m */
        public boolean mo9165m(View view, int i11) {
            return (SideSheetBehavior.this.f34153i == 1 || SideSheetBehavior.this.f34162r == null || SideSheetBehavior.this.f34162r.get() != view) ? false : true;
        }
    }

    /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b */
    public class C11025b extends AnimatorListenerAdapter {
        public C11025b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.m39643G0(5);
            if (SideSheetBehavior.this.f34162r == null || SideSheetBehavior.this.f34162r.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.f34162r.get()).requestLayout();
        }
    }

    /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$c */
    public class C11026c {

        /* renamed from: a */
        public int f34173a;

        /* renamed from: b */
        public boolean f34174b;

        /* renamed from: c */
        public final Runnable f34175c = new Runnable() { // from class: h20.h
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.C11026c.m39681a(this.f44437a);
            }
        };

        public C11026c() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m39681a(C11026c c11026c) {
            c11026c.f34174b = false;
            if (SideSheetBehavior.this.f34155k != null && SideSheetBehavior.this.f34155k.m49987n(true)) {
                c11026c.m39682b(c11026c.f34173a);
            } else if (SideSheetBehavior.this.f34153i == 2) {
                SideSheetBehavior.this.m39643G0(c11026c.f34173a);
            }
        }

        /* renamed from: b */
        public void m39682b(int i11) {
            if (SideSheetBehavior.this.f34162r == null || SideSheetBehavior.this.f34162r.get() == null) {
                return;
            }
            this.f34173a = i11;
            if (this.f34174b) {
                return;
            }
            ViewCompat.m7286q0((View) SideSheetBehavior.this.f34162r.get(), this.f34175c);
            this.f34174b = true;
        }
    }

    public SideSheetBehavior() {
        this.f34150f = new C11026c();
        this.f34152h = true;
        this.f34153i = 5;
        this.f34154j = 5;
        this.f34157m = 0.1f;
        this.f34164t = -1;
        this.f34168x = new LinkedHashSet();
        this.f34169y = new C11024a();
    }

    /* renamed from: A0 */
    private void m39618A0(View view, Runnable runnable) {
        if (m39674v0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: H0 */
    private boolean m39619H0() {
        if (this.f34155k != null) {
            return this.f34152h || this.f34153i == 1;
        }
        return false;
    }

    /* renamed from: I */
    public static /* synthetic */ boolean m39620I(SideSheetBehavior sideSheetBehavior, int i11, View view, InterfaceC0082b0.a aVar) {
        sideSheetBehavior.m39642F0(i11);
        return true;
    }

    /* renamed from: J */
    public static /* synthetic */ void m39621J(SideSheetBehavior sideSheetBehavior, int i11) {
        View view = (View) sideSheetBehavior.f34162r.get();
        if (view != null) {
            sideSheetBehavior.m39624L0(view, i11, false);
        }
    }

    /* renamed from: K */
    public static /* synthetic */ void m39622K(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i11, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.f34145a.mo52506o(marginLayoutParams, AbstractC18834a.m60536c(i11, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public void m39624L0(View view, int i11, boolean z11) {
        if (!m39675w0(view, i11, z11)) {
            m39643G0(i11);
        } else {
            m39643G0(2);
            this.f34150f.m39682b(i11);
        }
    }

    /* renamed from: M0 */
    private void m39626M0() {
        View view;
        WeakReference weakReference = this.f34162r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ViewCompat.m7290s0(view, 262144);
        ViewCompat.m7290s0(view, UCCore.VERIFY_POLICY_WITH_MD5);
        if (this.f34153i != 5) {
            m39637y0(view, C0105y.a.f195y, 5);
        }
        if (this.f34153i != 3) {
            m39637y0(view, C0105y.a.f193w, 3);
        }
    }

    /* renamed from: Y */
    private InterfaceC0082b0 m39634Y(final int i11) {
        return new InterfaceC0082b0() { // from class: h20.f
            @Override // p007a3.InterfaceC0082b0
            /* renamed from: a */
            public final boolean mo229a(View view, InterfaceC0082b0.a aVar) {
                return SideSheetBehavior.m39620I(this.f44431a, i11, view, aVar);
            }
        };
    }

    /* renamed from: Z */
    private void m39635Z(Context context) {
        if (this.f34149e == null) {
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f34149e);
        this.f34147c = materialShapeDrawable;
        materialShapeDrawable.m39485v(context);
        ColorStateList colorStateList = this.f34148d;
        if (colorStateList != null) {
            this.f34147c.setFillColor(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f34147c.setTint(typedValue.data);
    }

    /* renamed from: c0 */
    private int m39636c0(int i11, int i12, int i13, int i14) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, i12, i14);
        if (i13 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i13), UCCore.VERIFY_POLICY_QUICK);
        }
        if (size != 0) {
            i13 = Math.min(size, i13);
        }
        return View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE);
    }

    /* renamed from: y0 */
    private void m39637y0(View view, C0105y.a aVar, int i11) {
        ViewCompat.m7294u0(view, aVar, null, m39634Y(i11));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: B */
    public void mo6526B(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.m7910a() != null) {
            super.mo6526B(coordinatorLayout, view, savedState.m7910a());
        }
        int i11 = savedState.f34170c;
        if (i11 == 1 || i11 == 2) {
            i11 = 5;
        }
        this.f34153i = i11;
        this.f34154j = i11;
    }

    /* renamed from: B0 */
    public void m39638B0(int i11) {
        this.f34164t = i11;
        m39653X();
        WeakReference weakReference = this.f34162r;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i11 == -1 || !ViewCompat.m7257d0(view)) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: C */
    public Parcelable mo6527C(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.mo6527C(coordinatorLayout, view), this);
    }

    /* renamed from: C0 */
    public void m39639C0(boolean z11) {
        this.f34152h = z11;
    }

    /* renamed from: D0 */
    public final void m39640D0(int i11) {
        AbstractC15020c abstractC15020c = this.f34145a;
        if (abstractC15020c == null || abstractC15020c.mo52501j() != i11) {
            if (i11 == 0) {
                this.f34145a = new C15019b(this);
                if (this.f34149e == null || m39671s0()) {
                    return;
                }
                C11020a.b bVarM39514v = this.f34149e.m39514v();
                bVarM39514v.m39539I(0.0f).m39553z(0.0f);
                m39648O0(bVarM39514v.m39541m());
                return;
            }
            if (i11 == 1) {
                this.f34145a = new C15018a(this);
                if (this.f34149e == null || m39670r0()) {
                    return;
                }
                C11020a.b bVarM39514v2 = this.f34149e.m39514v();
                bVarM39514v2.m39535E(0.0f).m39549v(0.0f);
                m39648O0(bVarM39514v2.m39541m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i11 + ". Must be 0 or 1.");
        }
    }

    /* renamed from: E0 */
    public final void m39641E0(View view, int i11) {
        m39640D0(AbstractC1676f.m7584b(((CoordinatorLayout.C1502e) view.getLayoutParams()).f5920c, i11) == 3 ? 1 : 0);
    }

    /* renamed from: F0 */
    public void m39642F0(final int i11) {
        if (i11 == 1 || i11 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i11 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference weakReference = this.f34162r;
        if (weakReference == null || weakReference.get() == null) {
            m39643G0(i11);
        } else {
            m39618A0((View) this.f34162r.get(), new Runnable() { // from class: h20.e
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.m39621J(this.f44429a, i11);
                }
            });
        }
    }

    /* renamed from: G0 */
    public void m39643G0(int i11) {
        View view;
        if (this.f34153i == i11) {
            return;
        }
        this.f34153i = i11;
        if (i11 == 3 || i11 == 5) {
            this.f34154j = i11;
        }
        WeakReference weakReference = this.f34162r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        m39649P0(view);
        Iterator it = this.f34168x.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        m39626M0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: H */
    public boolean mo6532H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f34153i == 1 && actionMasked == 0) {
            return true;
        }
        if (m39619H0()) {
            this.f34155k.m49961G(motionEvent);
        }
        if (actionMasked == 0) {
            m39677z0();
        }
        if (this.f34165u == null) {
            this.f34165u = VelocityTracker.obtain();
        }
        this.f34165u.addMovement(motionEvent);
        if (m39619H0() && actionMasked == 2 && !this.f34156l && m39672t0(motionEvent)) {
            this.f34155k.m49976c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f34156l;
    }

    /* renamed from: I0 */
    public boolean m39644I0(View view, float f11) {
        return this.f34145a.mo52505n(view, f11);
    }

    /* renamed from: J0 */
    public final boolean m39645J0(View view) {
        return (view.isShown() || ViewCompat.m7293u(view) != null) && this.f34152h;
    }

    /* renamed from: K0 */
    public boolean m39646K0() {
        return true;
    }

    /* renamed from: N0 */
    public final void m39647N0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference weakReference = this.f34162r;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f34162r.get();
        View viewM39658f0 = m39658f0();
        if (viewM39658f0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM39658f0.getLayoutParams()) == null) {
            return;
        }
        this.f34145a.mo52506o(marginLayoutParams, (int) ((this.f34158n * view.getScaleX()) + this.f34161q));
        viewM39658f0.requestLayout();
    }

    /* renamed from: O0 */
    public final void m39648O0(C11020a c11020a) {
        MaterialShapeDrawable materialShapeDrawable = this.f34147c;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(c11020a);
        }
    }

    /* renamed from: P0 */
    public final void m39649P0(View view) {
        int i11 = this.f34153i == 5 ? 4 : 0;
        if (view.getVisibility() != i11) {
            view.setVisibility(i11);
        }
    }

    /* renamed from: U */
    public final int m39650U(int i11, View view) {
        int i12 = this.f34153i;
        if (i12 == 1 || i12 == 2) {
            return i11 - this.f34145a.mo52499h(view);
        }
        if (i12 == 3) {
            return 0;
        }
        if (i12 == 5) {
            return this.f34145a.mo52496e();
        }
        throw new IllegalStateException("Unexpected value: " + this.f34153i);
    }

    /* renamed from: V */
    public final float m39651V(float f11, float f12) {
        return Math.abs(f11 - f12);
    }

    /* renamed from: W */
    public final int m39652W(View view, float f11, float f12) {
        if (m39673u0(f11)) {
            return 3;
        }
        if (m39644I0(view, f11)) {
            return (this.f34145a.mo52504m(f11, f12) || this.f34145a.mo52503l(view)) ? 5 : 3;
        }
        if (f11 != 0.0f && AbstractC15021d.m52508a(f11, f12)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - m39659g0()) < Math.abs(left - this.f34145a.mo52496e()) ? 3 : 5;
    }

    /* renamed from: X */
    public final void m39653X() {
        WeakReference weakReference = this.f34163s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f34163s = null;
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: a */
    public void mo168a() {
        C0077h c0077h = this.f34166v;
        if (c0077h == null) {
            return;
        }
        c0077h.m205f();
    }

    /* renamed from: a0 */
    public final void m39654a0(View view, int i11) {
        if (this.f34168x.isEmpty()) {
            return;
        }
        this.f34145a.mo52493b(i11);
        Iterator it = this.f34168x.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: b */
    public void mo169b(BackEventCompat backEventCompat) {
        C0077h c0077h = this.f34166v;
        if (c0077h == null) {
            return;
        }
        c0077h.m209j(backEventCompat);
    }

    /* renamed from: b0 */
    public final void m39655b0(View view) {
        if (ViewCompat.m7293u(view) == null) {
            ViewCompat.m7202D0(view, view.getResources().getString(f34144z));
        }
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: c */
    public void mo170c(BackEventCompat backEventCompat) {
        C0077h c0077h = this.f34166v;
        if (c0077h == null) {
            return;
        }
        c0077h.m211l(backEventCompat, m39660h0());
        m39647N0();
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: d */
    public void mo171d() {
        C0077h c0077h = this.f34166v;
        if (c0077h == null) {
            return;
        }
        BackEventCompat backEventCompatM165c = c0077h.m165c();
        if (backEventCompatM165c == null || Build.VERSION.SDK_INT < 34) {
            m39642F0(5);
        } else {
            this.f34166v.m207h(backEventCompatM165c, m39660h0(), new C11025b(), m39657e0());
        }
    }

    /* renamed from: d0 */
    public int m39656d0() {
        return this.f34158n;
    }

    /* renamed from: e0 */
    public final ValueAnimator.AnimatorUpdateListener m39657e0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewM39658f0 = m39658f0();
        if (viewM39658f0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM39658f0.getLayoutParams()) == null) {
            return null;
        }
        final int iMo52494c = this.f34145a.mo52494c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: h20.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.m39622K(this.f44433a, marginLayoutParams, iMo52494c, viewM39658f0, valueAnimator);
            }
        };
    }

    /* renamed from: f0 */
    public View m39658f0() {
        WeakReference weakReference = this.f34163s;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* renamed from: g0 */
    public int m39659g0() {
        return this.f34145a.mo52495d();
    }

    /* renamed from: h0 */
    public final int m39660h0() {
        AbstractC15020c abstractC15020c = this.f34145a;
        return (abstractC15020c == null || abstractC15020c.mo52501j() == 0) ? 5 : 3;
    }

    /* renamed from: i0 */
    public float m39661i0() {
        return this.f34157m;
    }

    /* renamed from: j0 */
    public float m39662j0() {
        return 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: k */
    public void mo6539k(CoordinatorLayout.C1502e c1502e) {
        super.mo6539k(c1502e);
        this.f34162r = null;
        this.f34155k = null;
        this.f34166v = null;
    }

    /* renamed from: k0 */
    public int m39663k0() {
        return this.f34161q;
    }

    /* renamed from: l0 */
    public int m39664l0(int i11) {
        if (i11 == 3) {
            return m39659g0();
        }
        if (i11 == 5) {
            return this.f34145a.mo52496e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i11);
    }

    /* renamed from: m0 */
    public int m39665m0() {
        return this.f34160p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: n */
    public void mo6542n() {
        super.mo6542n();
        this.f34162r = null;
        this.f34155k = null;
        this.f34166v = null;
    }

    /* renamed from: n0 */
    public int m39666n0() {
        return this.f34159o;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: o */
    public boolean mo6543o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C14124c c14124c;
        if (!m39645J0(view)) {
            this.f34156l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m39677z0();
        }
        if (this.f34165u == null) {
            this.f34165u = VelocityTracker.obtain();
        }
        this.f34165u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f34167w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f34156l) {
            this.f34156l = false;
            return false;
        }
        return (this.f34156l || (c14124c = this.f34155k) == null || !c14124c.m49971Q(motionEvent)) ? false : true;
    }

    /* renamed from: o0 */
    public int m39667o0() {
        return 500;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: p */
    public boolean mo6544p(CoordinatorLayout coordinatorLayout, View view, int i11) {
        if (ViewCompat.m7203E(coordinatorLayout) && !ViewCompat.m7203E(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f34162r == null) {
            this.f34162r = new WeakReference(view);
            this.f34166v = new C0077h(view);
            MaterialShapeDrawable materialShapeDrawable = this.f34147c;
            if (materialShapeDrawable != null) {
                ViewCompat.m7206F0(view, materialShapeDrawable);
                MaterialShapeDrawable materialShapeDrawable2 = this.f34147c;
                float fM7197B = this.f34151g;
                if (fM7197B == -1.0f) {
                    fM7197B = ViewCompat.m7197B(view);
                }
                materialShapeDrawable2.setElevation(fM7197B);
            } else {
                ColorStateList colorStateList = this.f34148d;
                if (colorStateList != null) {
                    ViewCompat.m7208G0(view, colorStateList);
                }
            }
            m39649P0(view);
            m39626M0();
            if (ViewCompat.m7205F(view) == 0) {
                ViewCompat.m7220M0(view, 1);
            }
            m39655b0(view);
        }
        m39641E0(view, i11);
        if (this.f34155k == null) {
            this.f34155k = C14124c.m49954p(coordinatorLayout, this.f34169y);
        }
        int iMo52499h = this.f34145a.mo52499h(view);
        coordinatorLayout.m6493I(view, i11);
        this.f34159o = coordinatorLayout.getWidth();
        this.f34160p = this.f34145a.mo52500i(coordinatorLayout);
        this.f34158n = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f34161q = marginLayoutParams != null ? this.f34145a.mo52492a(marginLayoutParams) : 0;
        ViewCompat.m7270i0(view, m39650U(iMo52499h, view));
        m39676x0(coordinatorLayout);
        Iterator it = this.f34168x.iterator();
        while (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
        }
        return true;
    }

    /* renamed from: p0 */
    public C14124c m39668p0() {
        return this.f34155k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: q */
    public boolean mo6545q(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m39636c0(i11, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, -1, marginLayoutParams.width), m39636c0(i13, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i14, -1, marginLayoutParams.height));
        return true;
    }

    /* renamed from: q0 */
    public final CoordinatorLayout.C1502e m39669q0() {
        View view;
        WeakReference weakReference = this.f34162r;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.C1502e)) {
            return null;
        }
        return (CoordinatorLayout.C1502e) view.getLayoutParams();
    }

    /* renamed from: r0 */
    public final boolean m39670r0() {
        CoordinatorLayout.C1502e c1502eM39669q0 = m39669q0();
        return c1502eM39669q0 != null && ((ViewGroup.MarginLayoutParams) c1502eM39669q0).leftMargin > 0;
    }

    /* renamed from: s0 */
    public final boolean m39671s0() {
        CoordinatorLayout.C1502e c1502eM39669q0 = m39669q0();
        return c1502eM39669q0 != null && ((ViewGroup.MarginLayoutParams) c1502eM39669q0).rightMargin > 0;
    }

    /* renamed from: t0 */
    public final boolean m39672t0(MotionEvent motionEvent) {
        return m39619H0() && m39651V((float) this.f34167w, motionEvent.getX()) > ((float) this.f34155k.m49955A());
    }

    /* renamed from: u0 */
    public final boolean m39673u0(float f11) {
        return this.f34145a.mo52502k(f11);
    }

    /* renamed from: v0 */
    public final boolean m39674v0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && ViewCompat.m7254c0(view);
    }

    /* renamed from: w0 */
    public final boolean m39675w0(View view, int i11, boolean z11) {
        int iM39664l0 = m39664l0(i11);
        C14124c c14124cM39668p0 = m39668p0();
        if (c14124cM39668p0 != null) {
            return z11 ? c14124cM39668p0.m49970P(iM39664l0, view.getTop()) : c14124cM39668p0.m49972R(view, iM39664l0, view.getTop());
        }
        return false;
    }

    /* renamed from: x0 */
    public final void m39676x0(CoordinatorLayout coordinatorLayout) {
        int i11;
        View viewFindViewById;
        if (this.f34163s != null || (i11 = this.f34164t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i11)) == null) {
            return;
        }
        this.f34163s = new WeakReference(viewFindViewById);
    }

    /* renamed from: z0 */
    public final void m39677z0() {
        VelocityTracker velocityTracker = this.f34165u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f34165u = null;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C11023a();

        /* renamed from: c */
        public final int f34170c;

        /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$SavedState$a */
        public class C11023a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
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
            this.f34170c = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f34170c);
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f34170c = sideSheetBehavior.f34153i;
        }
    }

    public SideSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34150f = new C11026c();
        this.f34152h = true;
        this.f34153i = 5;
        this.f34154j = 5;
        this.f34157m = 0.1f;
        this.f34164t = -1;
        this.f34168x = new LinkedHashSet();
        this.f34169y = new C11024a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51786m9);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51814o9)) {
            this.f34148d = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51814o9);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51856r9)) {
            this.f34149e = C11020a.m39497e(context, attributeSet, 0, f34143A).m39541m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51842q9)) {
            m39638B0(typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51842q9, -1));
        }
        m39635Z(context);
        this.f34151g = typedArrayObtainStyledAttributes.getDimension(AbstractC17645m.f51800n9, -1.0f);
        m39639C0(typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51828p9, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f34146b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
