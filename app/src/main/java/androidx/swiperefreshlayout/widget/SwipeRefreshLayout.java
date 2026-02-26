package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.C1698q;
import androidx.core.view.C1704t;
import androidx.core.view.InterfaceC1696p;
import androidx.core.view.InterfaceC1700r;
import androidx.core.view.InterfaceC1702s;
import androidx.core.view.ViewCompat;
import androidx.core.widget.AbstractC1730g;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.KotlinVersion;

/* loaded from: classes.dex */
public abstract class SwipeRefreshLayout extends ViewGroup implements InterfaceC1702s, InterfaceC1700r, InterfaceC1696p {

    /* renamed from: P */
    public static final String f10073P = "SwipeRefreshLayout";

    /* renamed from: Q */
    public static final int[] f10074Q = {R.attr.enabled};

    /* renamed from: A */
    public int f10075A;

    /* renamed from: B */
    public int f10076B;

    /* renamed from: C */
    public CircularProgressDrawable f10077C;

    /* renamed from: D */
    public Animation f10078D;

    /* renamed from: E */
    public Animation f10079E;

    /* renamed from: F */
    public Animation f10080F;

    /* renamed from: G */
    public Animation f10081G;

    /* renamed from: H */
    public Animation f10082H;

    /* renamed from: I */
    public boolean f10083I;

    /* renamed from: J */
    public int f10084J;

    /* renamed from: K */
    public boolean f10085K;

    /* renamed from: L */
    public boolean f10086L;

    /* renamed from: M */
    public Animation.AnimationListener f10087M;

    /* renamed from: N */
    public final Animation f10088N;

    /* renamed from: O */
    public final Animation f10089O;

    /* renamed from: a */
    public View f10090a;

    /* renamed from: b */
    public InterfaceC2817j f10091b;

    /* renamed from: c */
    public boolean f10092c;

    /* renamed from: d */
    public int f10093d;

    /* renamed from: e */
    public float f10094e;

    /* renamed from: f */
    public float f10095f;

    /* renamed from: g */
    public final C1704t f10096g;

    /* renamed from: h */
    public final C1698q f10097h;

    /* renamed from: i */
    public final int[] f10098i;

    /* renamed from: j */
    public final int[] f10099j;

    /* renamed from: k */
    public final int[] f10100k;

    /* renamed from: l */
    public boolean f10101l;

    /* renamed from: m */
    public int f10102m;

    /* renamed from: n */
    public int f10103n;

    /* renamed from: o */
    public float f10104o;

    /* renamed from: p */
    public float f10105p;

    /* renamed from: q */
    public boolean f10106q;

    /* renamed from: r */
    public int f10107r;

    /* renamed from: s */
    public boolean f10108s;

    /* renamed from: t */
    public boolean f10109t;

    /* renamed from: u */
    public final DecelerateInterpolator f10110u;

    /* renamed from: v */
    public C2818a f10111v;

    /* renamed from: w */
    public int f10112w;

    /* renamed from: x */
    public int f10113x;

    /* renamed from: y */
    public float f10114y;

    /* renamed from: z */
    public int f10115z;

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a */
    public class AnimationAnimationListenerC2808a implements Animation.AnimationListener {
        public AnimationAnimationListenerC2808a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            InterfaceC2817j interfaceC2817j;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f10092c) {
                swipeRefreshLayout.m13239s();
                return;
            }
            swipeRefreshLayout.f10077C.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            SwipeRefreshLayout.this.f10077C.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.f10083I && (interfaceC2817j = swipeRefreshLayout2.f10091b) != null) {
                interfaceC2817j.mo13249a();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f10103n = swipeRefreshLayout3.f10111v.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b */
    /* loaded from: classes3.dex */
    public class C2809b extends Animation {
        public C2809b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f11);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c */
    /* loaded from: classes3.dex */
    public class C2810c extends Animation {
        public C2810c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f11);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d */
    /* loaded from: classes3.dex */
    public class C2811d extends Animation {

        /* renamed from: a */
        public final /* synthetic */ int f10120a;

        /* renamed from: b */
        public final /* synthetic */ int f10121b;

        public C2811d(int i11, int i12) {
            this.f10120a = i11;
            this.f10121b = i12;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            SwipeRefreshLayout.this.f10077C.setAlpha((int) (this.f10120a + ((this.f10121b - r0) * f11)));
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$e */
    /* loaded from: classes3.dex */
    public class AnimationAnimationListenerC2812e implements Animation.AnimationListener {
        public AnimationAnimationListenerC2812e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f10108s) {
                return;
            }
            swipeRefreshLayout.m13245y(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$f */
    public class C2813f extends Animation {
        public C2813f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.f10085K ? swipeRefreshLayout.f10075A - Math.abs(swipeRefreshLayout.f10115z) : swipeRefreshLayout.f10075A;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((swipeRefreshLayout2.f10113x + ((int) ((iAbs - r1) * f11))) - swipeRefreshLayout2.f10111v.getTop());
            SwipeRefreshLayout.this.f10077C.setArrowScale(1.0f - f11);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$g */
    public class C2814g extends Animation {
        public C2814g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            SwipeRefreshLayout.this.m13238q(f11);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$h */
    /* loaded from: classes3.dex */
    public class C2815h extends Animation {
        public C2815h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f12 = swipeRefreshLayout.f10114y;
            swipeRefreshLayout.setAnimationProgress(f12 + ((-f12) * f11));
            SwipeRefreshLayout.this.m13238q(f11);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$i */
    /* loaded from: classes3.dex */
    public interface InterfaceC2816i {
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j */
    public interface InterfaceC2817j {
        /* renamed from: a */
        void mo13249a();
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    /* renamed from: r */
    private void m13226r(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f10107r) {
            this.f10107r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i11) {
        this.f10111v.getBackground().setAlpha(i11);
        this.f10077C.setAlpha(i11);
    }

    /* renamed from: A */
    public final void m13227A(Animation.AnimationListener animationListener) {
        this.f10111v.setVisibility(0);
        this.f10077C.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        C2809b c2809b = new C2809b();
        this.f10078D = c2809b;
        c2809b.setDuration(this.f10102m);
        if (animationListener != null) {
            this.f10111v.m13251b(animationListener);
        }
        this.f10111v.clearAnimation();
        this.f10111v.startAnimation(this.f10078D);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: a */
    public void mo1819a(View view, View view2, int i11, int i12) {
        if (i12 == 0) {
            onNestedScrollAccepted(view, view2, i11);
        }
    }

    /* renamed from: b */
    public final void m13228b(int i11, Animation.AnimationListener animationListener) {
        this.f10113x = i11;
        this.f10088N.reset();
        this.f10088N.setDuration(200L);
        this.f10088N.setInterpolator(this.f10110u);
        if (animationListener != null) {
            this.f10111v.m13251b(animationListener);
        }
        this.f10111v.clearAnimation();
        this.f10111v.startAnimation(this.f10088N);
    }

    /* renamed from: c */
    public final void m13229c(int i11, Animation.AnimationListener animationListener) {
        if (this.f10108s) {
            m13246z(i11, animationListener);
            return;
        }
        this.f10113x = i11;
        this.f10089O.reset();
        this.f10089O.setDuration(200L);
        this.f10089O.setInterpolator(this.f10110u);
        if (animationListener != null) {
            this.f10111v.m13251b(animationListener);
        }
        this.f10111v.clearAnimation();
        this.f10111v.startAnimation(this.f10089O);
    }

    /* renamed from: d */
    public boolean mo13230d() {
        View view = this.f10090a;
        return view instanceof ListView ? AbstractC1730g.m7897a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f11, float f12, boolean z11) {
        return this.f10097h.m7678a(f11, f12, z11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f11, float f12) {
        return this.f10097h.m7679b(f11, f12);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return this.f10097h.m7680c(i11, i12, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return this.f10097h.m7683f(i11, i12, i13, i14, iArr);
    }

    /* renamed from: e */
    public final void m13231e() {
        this.f10111v = new C2818a(getContext());
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(getContext());
        this.f10077C = circularProgressDrawable;
        circularProgressDrawable.setStyle(1);
        this.f10111v.setImageDrawable(this.f10077C);
        this.f10111v.setVisibility(8);
        addView(this.f10111v);
    }

    /* renamed from: f */
    public void m13232f(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        if (i15 == 0) {
            this.f10097h.m7682e(i11, i12, i13, i14, iArr, i15, iArr2);
        }
    }

    /* renamed from: g */
    public final void m13233g() {
        if (this.f10090a == null) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                if (!childAt.equals(this.f10111v)) {
                    this.f10090a = childAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i11, int i12) {
        int i13 = this.f10112w;
        return i13 < 0 ? i12 : i12 == i11 + (-1) ? i13 : i12 >= i13 ? i12 + 1 : i12;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f10096g.m7699a();
    }

    public int getProgressCircleDiameter() {
        return this.f10084J;
    }

    public int getProgressViewEndOffset() {
        return this.f10075A;
    }

    public int getProgressViewStartOffset() {
        return this.f10115z;
    }

    /* renamed from: h */
    public final void m13234h(float f11) {
        if (f11 > this.f10094e) {
            m13240t(true, true);
            return;
        }
        this.f10092c = false;
        this.f10077C.m13184e(0.0f, 0.0f);
        m13229c(this.f10103n, !this.f10108s ? new AnimationAnimationListenerC2812e() : null);
        this.f10077C.setArrowEnabled(false);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f10097h.m7687j();
    }

    /* renamed from: i */
    public final boolean m13235i(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f10097h.m7689l();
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

    /* renamed from: l */
    public boolean m13236l() {
        return this.f10092c;
    }

    @Override // androidx.core.view.InterfaceC1702s
    /* renamed from: m */
    public void mo1831m(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        if (i15 != 0) {
            return;
        }
        int i16 = iArr[1];
        m13232f(i11, i12, i13, i14, this.f10099j, i15, iArr);
        int i17 = i14 - (iArr[1] - i16);
        if ((i17 == 0 ? i14 + this.f10099j[1] : i17) >= 0 || mo13230d()) {
            return;
        }
        float fAbs = this.f10095f + Math.abs(r14);
        this.f10095f = fAbs;
        m13237p(fAbs);
        iArr[1] = iArr[1] + i17;
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: n */
    public void mo1832n(View view, int i11, int i12, int i13, int i14, int i15) {
        mo1831m(view, i11, i12, i13, i14, i15, this.f10100k);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: o */
    public boolean mo1833o(View view, View view2, int i11, int i12) {
        if (i12 == 0) {
            return onStartNestedScroll(view, view2, i11);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m13239s();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            r4.m13233g()
            int r0 = r5.getActionMasked()
            boolean r1 = r4.f10109t
            r2 = 0
            if (r1 == 0) goto L10
            if (r0 != 0) goto L10
            r4.f10109t = r2
        L10:
            boolean r1 = r4.isEnabled()
            if (r1 == 0) goto L81
            boolean r1 = r4.f10109t
            if (r1 != 0) goto L81
            boolean r1 = r4.mo13230d()
            if (r1 != 0) goto L81
            boolean r1 = r4.f10092c
            if (r1 != 0) goto L81
            boolean r1 = r4.f10101l
            if (r1 == 0) goto L29
            goto L81
        L29:
            if (r0 == 0) goto L5d
            r1 = 1
            r3 = -1
            if (r0 == r1) goto L58
            r1 = 2
            if (r0 == r1) goto L3d
            r1 = 3
            if (r0 == r1) goto L58
            r1 = 6
            if (r0 == r1) goto L39
            goto L7e
        L39:
            r4.m13226r(r5)
            goto L7e
        L3d:
            int r0 = r4.f10107r
            if (r0 != r3) goto L49
            java.lang.String r5 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f10073P
            java.lang.String r0 = "Got ACTION_MOVE event but don't have an active pointer id."
            android.util.Log.e(r5, r0)
            return r2
        L49:
            int r0 = r5.findPointerIndex(r0)
            if (r0 >= 0) goto L50
            return r2
        L50:
            float r5 = r5.getY(r0)
            r4.m13242v(r5)
            goto L7e
        L58:
            r4.f10106q = r2
            r4.f10107r = r3
            goto L7e
        L5d:
            int r0 = r4.f10115z
            androidx.swiperefreshlayout.widget.a r1 = r4.f10111v
            int r1 = r1.getTop()
            int r0 = r0 - r1
            r4.setTargetOffsetTopAndBottom(r0)
            int r0 = r5.getPointerId(r2)
            r4.f10107r = r0
            r4.f10106q = r2
            int r0 = r5.findPointerIndex(r0)
            if (r0 >= 0) goto L78
            return r2
        L78:
            float r5 = r5.getY(r0)
            r4.f10105p = r5
        L7e:
            boolean r5 = r4.f10106q
            return r5
        L81:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f10090a == null) {
            m13233g();
        }
        View view = this.f10090a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f10111v.getMeasuredWidth();
        int measuredHeight2 = this.f10111v.getMeasuredHeight();
        int i15 = measuredWidth / 2;
        int i16 = measuredWidth2 / 2;
        int i17 = this.f10103n;
        this.f10111v.layout(i15 - i16, i17, i15 + i16, measuredHeight2 + i17);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f10090a == null) {
            m13233g();
        }
        View view = this.f10090a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), UCCore.VERIFY_POLICY_QUICK));
        this.f10111v.measure(View.MeasureSpec.makeMeasureSpec(this.f10084J, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(this.f10084J, UCCore.VERIFY_POLICY_QUICK));
        this.f10112w = -1;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            if (getChildAt(i13) == this.f10111v) {
                this.f10112w = i13;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f11, float f12, boolean z11) {
        return dispatchNestedFling(f11, f12, z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f11, float f12) {
        return dispatchNestedPreFling(f11, f12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
        if (i12 > 0) {
            float f11 = this.f10095f;
            if (f11 > 0.0f) {
                float f12 = i12;
                if (f12 > f11) {
                    iArr[1] = (int) f11;
                    this.f10095f = 0.0f;
                } else {
                    this.f10095f = f11 - f12;
                    iArr[1] = i12;
                }
                m13237p(this.f10095f);
            }
        }
        if (this.f10085K && i12 > 0 && this.f10095f == 0.0f && Math.abs(i12 - iArr[1]) > 0) {
            this.f10111v.setVisibility(8);
        }
        int[] iArr2 = this.f10098i;
        if (dispatchNestedPreScroll(i11 - iArr[0], i12 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        mo1831m(view, i11, i12, i13, i14, 0, this.f10100k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i11) {
        this.f10096g.m7700b(view, view2, i11);
        startNestedScroll(i11 & 2);
        this.f10095f = 0.0f;
        this.f10101l = true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.f10116a);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.f10092c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i11) {
        return (!isEnabled() || this.f10109t || this.f10092c || (i11 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f10096g.m7702d(view);
        this.f10101l = false;
        float f11 = this.f10095f;
        if (f11 > 0.0f) {
            m13234h(f11);
            this.f10095f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f10109t && actionMasked == 0) {
            this.f10109t = false;
        }
        if (!isEnabled() || this.f10109t || mo13230d() || this.f10092c || this.f10101l) {
            return false;
        }
        if (actionMasked == 0) {
            this.f10107r = motionEvent.getPointerId(0);
            this.f10106q = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f10107r);
                if (iFindPointerIndex < 0) {
                    Log.e(f10073P, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f10106q) {
                    float y11 = (motionEvent.getY(iFindPointerIndex) - this.f10104o) * 0.5f;
                    this.f10106q = false;
                    m13234h(y11);
                }
                this.f10107r = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f10107r);
                if (iFindPointerIndex2 < 0) {
                    Log.e(f10073P, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y12 = motionEvent.getY(iFindPointerIndex2);
                m13242v(y12);
                if (this.f10106q) {
                    float f11 = (y12 - this.f10104o) * 0.5f;
                    if (f11 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m13237p(f11);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f10073P, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f10107r = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    m13226r(motionEvent);
                }
            }
        }
        return true;
    }

    /* renamed from: p */
    public final void m13237p(float f11) {
        this.f10077C.setArrowEnabled(true);
        float fMin = Math.min(1.0f, Math.abs(f11 / this.f10094e));
        float fMax = (((float) Math.max(fMin - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f11) - this.f10094e;
        int i11 = this.f10076B;
        if (i11 <= 0) {
            i11 = this.f10085K ? this.f10075A - this.f10115z : this.f10075A;
        }
        float f12 = i11;
        double dMax = Math.max(0.0f, Math.min(fAbs, f12 * 2.0f) / f12) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i12 = this.f10115z + ((int) ((f12 * fMin) + (f12 * fPow * 2.0f)));
        if (this.f10111v.getVisibility() != 0) {
            this.f10111v.setVisibility(0);
        }
        if (!this.f10108s) {
            this.f10111v.setScaleX(1.0f);
            this.f10111v.setScaleY(1.0f);
        }
        if (this.f10108s) {
            setAnimationProgress(Math.min(1.0f, f11 / this.f10094e));
        }
        if (f11 < this.f10094e) {
            if (this.f10077C.getAlpha() > 76 && !m13235i(this.f10080F)) {
                m13244x();
            }
        } else if (this.f10077C.getAlpha() < 255 && !m13235i(this.f10081G)) {
            m13243w();
        }
        this.f10077C.m13184e(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.f10077C.setArrowScale(Math.min(1.0f, fMax));
        this.f10077C.setProgressRotation((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i12 - this.f10103n);
    }

    /* renamed from: q */
    public void m13238q(float f11) {
        setTargetOffsetTopAndBottom((this.f10113x + ((int) ((this.f10115z - r0) * f11))) - this.f10111v.getTop());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        ViewParent parent;
        View view = this.f10090a;
        if (view == null || ViewCompat.m7260e0(view)) {
            super.requestDisallowInterceptTouchEvent(z11);
        } else {
            if (this.f10086L || (parent = getParent()) == null) {
                return;
            }
            parent.requestDisallowInterceptTouchEvent(z11);
        }
    }

    /* renamed from: s */
    public void m13239s() {
        this.f10111v.clearAnimation();
        this.f10077C.stop();
        this.f10111v.setVisibility(8);
        setColorViewAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        if (this.f10108s) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f10115z - this.f10103n);
        }
        this.f10103n = this.f10111v.getTop();
    }

    public void setAnimationProgress(float f11) {
        this.f10111v.setScaleX(f11);
        this.f10111v.setScaleY(f11);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        m13233g();
        this.f10077C.setColorSchemeColors(iArr);
    }

    public void setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr2[i11] = ContextCompat.m6900d(context, iArr[i11]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i11) {
        this.f10094e = i11;
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        if (z11) {
            return;
        }
        m13239s();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z11) {
        this.f10086L = z11;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z11) {
        this.f10097h.m7690m(z11);
    }

    public void setOnChildScrollUpCallback(@Nullable InterfaceC2816i interfaceC2816i) {
    }

    public void setOnRefreshListener(@Nullable InterfaceC2817j interfaceC2817j) {
        this.f10091b = interfaceC2817j;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i11) {
        setProgressBackgroundColorSchemeResource(i11);
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int i11) {
        this.f10111v.setBackgroundColor(i11);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int i11) {
        setProgressBackgroundColorSchemeColor(ContextCompat.m6900d(getContext(), i11));
    }

    public void setRefreshing(boolean z11) {
        if (!z11 || this.f10092c == z11) {
            m13240t(z11, false);
            return;
        }
        this.f10092c = z11;
        setTargetOffsetTopAndBottom((!this.f10085K ? this.f10075A + this.f10115z : this.f10075A) - this.f10103n);
        this.f10083I = false;
        m13227A(this.f10087M);
    }

    public void setSize(int i11) {
        if (i11 == 0 || i11 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i11 == 0) {
                this.f10084J = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f10084J = (int) (displayMetrics.density * 40.0f);
            }
            this.f10111v.setImageDrawable(null);
            this.f10077C.setStyle(i11);
            this.f10111v.setImageDrawable(this.f10077C);
        }
    }

    public void setSlingshotDistance(@Px int i11) {
        this.f10076B = i11;
    }

    public void setTargetOffsetTopAndBottom(int i11) {
        this.f10111v.bringToFront();
        ViewCompat.m7272j0(this.f10111v, i11);
        this.f10103n = this.f10111v.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i11) {
        return this.f10097h.m7692o(i11);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f10097h.m7694q();
    }

    /* renamed from: t */
    public final void m13240t(boolean z11, boolean z12) {
        if (this.f10092c != z11) {
            this.f10083I = z12;
            m13233g();
            this.f10092c = z11;
            if (z11) {
                m13228b(this.f10103n, this.f10087M);
            } else {
                m13245y(this.f10087M);
            }
        }
    }

    /* renamed from: u */
    public final Animation m13241u(int i11, int i12) {
        C2811d c2811d = new C2811d(i11, i12);
        c2811d.setDuration(300L);
        this.f10111v.m13251b(null);
        this.f10111v.clearAnimation();
        this.f10111v.startAnimation(c2811d);
        return c2811d;
    }

    /* renamed from: v */
    public final void m13242v(float f11) {
        float f12 = this.f10105p;
        float f13 = f11 - f12;
        int i11 = this.f10093d;
        if (f13 <= i11 || this.f10106q) {
            return;
        }
        this.f10104o = f12 + i11;
        this.f10106q = true;
        this.f10077C.setAlpha(76);
    }

    /* renamed from: w */
    public final void m13243w() {
        this.f10081G = m13241u(this.f10077C.getAlpha(), KotlinVersion.MAX_COMPONENT_VALUE);
    }

    /* renamed from: x */
    public final void m13244x() {
        this.f10080F = m13241u(this.f10077C.getAlpha(), 76);
    }

    /* renamed from: y */
    public void m13245y(Animation.AnimationListener animationListener) {
        C2810c c2810c = new C2810c();
        this.f10079E = c2810c;
        c2810c.setDuration(150L);
        this.f10111v.m13251b(animationListener);
        this.f10111v.clearAnimation();
        this.f10111v.startAnimation(this.f10079E);
    }

    /* renamed from: z */
    public final void m13246z(int i11, Animation.AnimationListener animationListener) {
        this.f10113x = i11;
        this.f10114y = this.f10111v.getScaleX();
        C2815h c2815h = new C2815h();
        this.f10082H = c2815h;
        c2815h.setDuration(150L);
        if (animationListener != null) {
            this.f10111v.m13251b(animationListener);
        }
        this.f10111v.clearAnimation();
        this.f10111v.startAnimation(this.f10082H);
    }

    /* loaded from: classes3.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2807a();

        /* renamed from: a */
        public final boolean f10116a;

        /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$SavedState$a */
        public class C2807a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcelable parcelable, boolean z11) {
            super(parcelable);
            this.f10116a = z11;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeByte(this.f10116a ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f10116a = parcel.readByte() != 0;
        }
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10092c = false;
        this.f10094e = -1.0f;
        this.f10098i = new int[2];
        this.f10099j = new int[2];
        this.f10100k = new int[2];
        this.f10107r = -1;
        this.f10112w = -1;
        this.f10087M = new AnimationAnimationListenerC2808a();
        this.f10088N = new C2813f();
        this.f10089O = new C2814g();
        this.f10093d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f10102m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f10110u = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f10084J = (int) (displayMetrics.density * 40.0f);
        m13231e();
        setChildrenDrawingOrderEnabled(true);
        int i11 = (int) (displayMetrics.density * 64.0f);
        this.f10075A = i11;
        this.f10094e = i11;
        this.f10096g = new C1704t(this);
        this.f10097h = new C1698q(this);
        setNestedScrollingEnabled(true);
        int i12 = -this.f10084J;
        this.f10103n = i12;
        this.f10115z = i12;
        m13238q(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f10074Q);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }
}
