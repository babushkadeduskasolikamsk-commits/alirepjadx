package com.alibaba.felin.core.drawer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AbstractC1694o;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import kotlin.KotlinVersion;
import p007a3.C0105y;
import p176e3.C14124c;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class BottomDrawerLayout extends ViewGroup {

    /* renamed from: a */
    public int f14636a;

    /* renamed from: b */
    public float f14637b;

    /* renamed from: c */
    public final Paint f14638c;

    /* renamed from: d */
    public int f14639d;

    /* renamed from: e */
    public float f14640e;

    /* renamed from: f */
    public final Paint f14641f;

    /* renamed from: g */
    public final C14124c f14642g;

    /* renamed from: h */
    public final C4279e f14643h;

    /* renamed from: i */
    public int f14644i;

    /* renamed from: j */
    public boolean f14645j;

    /* renamed from: k */
    public boolean f14646k;

    /* renamed from: l */
    public final int f14647l;

    /* renamed from: m */
    public boolean f14648m;

    /* renamed from: n */
    public final int f14649n;

    /* renamed from: o */
    public float f14650o;

    /* renamed from: p */
    public float f14651p;

    /* renamed from: q */
    public Drawable f14652q;

    /* renamed from: r */
    public boolean f14653r;

    /* renamed from: com.alibaba.felin.core.drawer.BottomDrawerLayout$b */
    public class C4276b extends C1665a {

        /* renamed from: d */
        public final Rect f14655d = new Rect();

        public C4276b() {
        }

        /* renamed from: n */
        private void m18078n(C0105y c0105y, C0105y c0105y2) {
            Rect rect = this.f14655d;
            c0105y2.m326m(rect);
            c0105y.m321j0(rect);
            c0105y2.m328n(rect);
            c0105y.m323k0(rect);
            c0105y.m299U0(c0105y2.m305Z());
            c0105y.m267E0(c0105y2.m351z());
            c0105y.m331o0(c0105y2.m334q());
            c0105y.m338s0(c0105y2.m339t());
            c0105y.m342u0(c0105y2.m286O());
            c0105y.m333p0(c0105y2.m282M());
            c0105y.m346w0(c0105y2.m288P());
            c0105y.m348x0(c0105y2.m290Q());
            c0105y.m318h0(c0105y2.m276J());
            c0105y.m283M0(c0105y2.m302W());
            c0105y.m261B0(c0105y2.m296T());
            c0105y.m306a(c0105y2.m322k());
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            C0105y c0105yM254b0 = C0105y.m254b0(c0105y);
            super.mo7531g(view, c0105yM254b0);
            c0105y.m287O0(view);
            Object objM7223O = ViewCompat.m7223O(view);
            if (objM7223O instanceof View) {
                c0105y.m271G0((View) objM7223O);
            }
            m18078n(c0105y, c0105yM254b0);
            c0105yM254b0.m312e0();
            int childCount = BottomDrawerLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = BottomDrawerLayout.this.getChildAt(i11);
                if (!m18079o(childAt)) {
                    c0105y.m308c(childAt);
                }
            }
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: i */
        public boolean mo7533i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (m18079o(view)) {
                return false;
            }
            return super.mo7533i(viewGroup, view, accessibilityEvent);
        }

        /* renamed from: o */
        public boolean m18079o(View view) {
            View viewM18065k = BottomDrawerLayout.this.m18065k();
            return (viewM18065k == null || viewM18065k == view) ? false : true;
        }
    }

    /* renamed from: com.alibaba.felin.core.drawer.BottomDrawerLayout$c */
    public interface InterfaceC4277c {
    }

    /* renamed from: com.alibaba.felin.core.drawer.BottomDrawerLayout$d */
    public static class C4278d extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public float f14657a;

        /* renamed from: b */
        public boolean f14658b;

        public C4278d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C4278d(int i11, int i12) {
            super(i11, i12);
        }

        public C4278d(C4278d c4278d) {
            super((ViewGroup.MarginLayoutParams) c4278d);
        }

        public C4278d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C4278d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    /* renamed from: com.alibaba.felin.core.drawer.BottomDrawerLayout$e */
    public class C4279e extends C14124c.c {

        /* renamed from: a */
        public C14124c f14659a;

        public C4279e() {
        }

        @Override // p176e3.C14124c.c
        /* renamed from: a */
        public int mo9155a(View view, int i11, int i12) {
            return view.getLeft();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: b */
        public int mo9156b(View view, int i11, int i12) {
            int height = view.getHeight();
            int height2 = BottomDrawerLayout.this.getHeight() - BottomDrawerLayout.this.f14647l;
            int height3 = BottomDrawerLayout.this.getHeight() - height;
            return i11 > height2 ? height2 : i11 < height3 ? height3 : i11;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: e */
        public int mo18080e(View view) {
            return view.getHeight() - BottomDrawerLayout.this.f14647l;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: j */
        public void mo9162j(int i11) {
            BottomDrawerLayout.this.m18075v(i11, this.f14659a.m49994w());
        }

        @Override // p176e3.C14124c.c
        /* renamed from: k */
        public void mo9163k(View view, int i11, int i12, int i13, int i14) {
            int height = view.getHeight();
            float height2 = 1.0f - ((i12 - (BottomDrawerLayout.this.getHeight() - height)) / (height - BottomDrawerLayout.this.f14647l));
            BottomDrawerLayout.this.m18074u(view, height2);
            BottomDrawerLayout.this.m18063i().setVisibility((height2 == 1.0f && view.getMeasuredHeight() == BottomDrawerLayout.this.getMeasuredHeight()) ? 4 : 0);
            BottomDrawerLayout.this.invalidate();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: l */
        public void mo9164l(View view, float f11, float f12) {
            float fM18067m = BottomDrawerLayout.this.m18067m(view);
            int height = view.getHeight();
            int height2 = BottomDrawerLayout.this.getHeight();
            int i11 = (f12 < 0.0f || (f12 == 0.0f && fM18067m > (BottomDrawerLayout.this.m18071r(view) ? 0.9f : 0.1f))) ? height2 - height : height2 - BottomDrawerLayout.this.f14647l;
            if (fM18067m < 0.0f) {
                i11 = height2 - BottomDrawerLayout.this.f14647l;
                BottomDrawerLayout.this.m18074u(view, 0.0f);
            }
            this.f14659a.m49970P(view.getLeft(), i11);
            BottomDrawerLayout.this.invalidate();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: m */
        public boolean mo9165m(View view, int i11) {
            return !BottomDrawerLayout.this.m18070q(view);
        }

        /* renamed from: n */
        public void m18081n(C14124c c14124c) {
            this.f14659a = c14124c;
        }
    }

    public BottomDrawerLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14636a = -1728053248;
        this.f14638c = new Paint();
        this.f14639d = -1711276033;
        this.f14641f = new Paint();
        this.f14646k = true;
        float f11 = getResources().getDisplayMetrics().density * 400.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64486C, i11, 0);
        this.f14647l = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64493D, -1);
        typedArrayObtainStyledAttributes.recycle();
        C4279e c4279e = new C4279e();
        this.f14643h = c4279e;
        C14124c c14124cM49953o = C14124c.m49953o(this, 0.5f, c4279e);
        this.f14642g = c14124cM49953o;
        c14124cM49953o.m49968N(2);
        c14124cM49953o.m49969O(f11);
        c4279e.m18081n(c14124cM49953o);
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f14649n = scaledTouchSlop * scaledTouchSlop;
        setFocusableInTouchMode(true);
        ViewCompat.m7196A0(this, new C4276b());
    }

    /* renamed from: n */
    public static boolean m18057n(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C4278d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i11 = 0; i11 < childCount; i11++) {
            fMax = Math.max(fMax, ((C4278d) getChildAt(i11).getLayoutParams()).f14657a);
        }
        this.f14637b = fMax;
        this.f14640e = 1.0f - fMax;
        if (this.f14642g.m49987n(true)) {
            ViewCompat.m7284p0(this);
        }
    }

    /* renamed from: d */
    public void m18058d() {
        View viewM18064j = m18064j();
        if (viewM18064j != null) {
            m18059e(viewM18064j);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j11) {
        int top;
        int width = getWidth();
        boolean zM18070q = m18070q(view);
        int height = getHeight();
        int iSave = canvas.save();
        if (zM18070q) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt != view && childAt.getVisibility() == 0 && m18057n(childAt) && !m18070q(childAt) && childAt.getWidth() >= width && (top = childAt.getTop()) < height) {
                    height = top;
                }
            }
            canvas.clipRect(0, 0, getWidth(), height);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j11);
        canvas.restoreToCount(iSave);
        float f11 = this.f14637b;
        if (f11 <= 0.0f || !zM18070q) {
            Drawable drawable = this.f14652q;
            if (drawable != null) {
                int intrinsicHeight = drawable.getIntrinsicHeight();
                int top2 = view.getTop();
                float fMax = Math.max(0.0f, Math.min((getHeight() - top2) / this.f14642g.m49996y(), 1.0f));
                this.f14652q.setBounds(view.getLeft(), top2 - intrinsicHeight, view.getRight(), top2);
                this.f14652q.setAlpha((int) (fMax * 255.0f));
                this.f14652q.draw(canvas);
            }
        } else {
            this.f14638c.setColor((((int) (((r2 & UCExtension.EXTEND_INPUT_TYPE_MASK) >>> 24) * f11)) << 24) | (this.f14636a & 16777215));
            canvas.drawRect(0.0f, 0, getWidth(), height, this.f14638c);
        }
        boolean zM18070q2 = m18070q(view);
        float f12 = this.f14640e;
        if (f12 > 0.0f && !zM18070q2) {
            this.f14641f.setColor((this.f14639d & 16777215) | (((int) (((r1 & UCExtension.EXTEND_INPUT_TYPE_MASK) >>> 24) * f12)) << 24));
            canvas.drawRect(0.0f, view.getTop() + this.f14647l, getWidth(), view.getBottom(), this.f14641f);
        }
        return zDrawChild;
    }

    /* renamed from: e */
    public final void m18059e(View view) {
        if (m18070q(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        if (this.f14646k) {
            C4278d c4278d = (C4278d) view.getLayoutParams();
            c4278d.f14657a = 0.0f;
            c4278d.f14658b = false;
        } else {
            this.f14642g.m49972R(view, view.getLeft(), getHeight() - this.f14647l);
        }
        invalidate();
    }

    /* renamed from: f */
    public void m18060f(View view) {
        C4278d c4278d = (C4278d) view.getLayoutParams();
        if (c4278d.f14658b) {
            c4278d.f14658b = false;
            sendAccessibilityEvent(32);
        }
    }

    /* renamed from: g */
    public void m18061g(View view) {
        C4278d c4278d = (C4278d) view.getLayoutParams();
        if (c4278d.f14658b) {
            return;
        }
        c4278d.f14658b = true;
        view.sendAccessibilityEvent(32);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C4278d(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4278d ? new C4278d((C4278d) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4278d((ViewGroup.MarginLayoutParams) layoutParams) : new C4278d(layoutParams);
    }

    /* renamed from: h */
    public void m18062h(View view, float f11) {
    }

    /* renamed from: i */
    public View m18063i() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (m18070q(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: j */
    public View m18064j() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (!m18070q(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: k */
    public View m18065k() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((C4278d) childAt.getLayoutParams()).f14658b) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: l */
    public final View m18066l() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (!m18070q(childAt) && m18072s(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: m */
    public float m18067m(View view) {
        return ((C4278d) view.getLayoutParams()).f14657a;
    }

    /* renamed from: o */
    public final boolean m18068o() {
        return m18066l() != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f14646k = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14646k = true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z11;
        boolean zM49971Q = this.f14642g.m49971Q(motionEvent);
        if (AbstractC1694o.m7671c(motionEvent) == 0) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            this.f14650o = x11;
            this.f14651p = y11;
            View viewM49992u = this.f14642g.m49992u((int) x11, (int) y11);
            if (m18070q(viewM49992u)) {
                z11 = this.f14637b > 0.0f;
            } else if (m18069p(viewM49992u, motionEvent)) {
                this.f14653r = true;
            }
        }
        if (zM49971Q && !this.f14653r) {
            zM49971Q = false;
        }
        return zM49971Q || z11;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 != 4 || !m18068o()) {
            return super.onKeyDown(i11, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (i11 != 4) {
            return super.onKeyUp(i11, keyEvent);
        }
        View viewM18066l = m18066l();
        if (viewM18066l != null) {
            m18059e(viewM18066l);
        }
        return viewM18066l != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        this.f14645j = true;
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            C4278d c4278d = (C4278d) childAt.getLayoutParams();
            if (m18070q(childAt)) {
                int i16 = ((ViewGroup.MarginLayoutParams) c4278d).leftMargin;
                childAt.layout(i16, ((ViewGroup.MarginLayoutParams) c4278d).topMargin, childAt.getMeasuredWidth() + i16, ((ViewGroup.MarginLayoutParams) c4278d).topMargin + childAt.getMeasuredHeight());
                View viewM18064j = m18064j();
                if (viewM18064j != null && ((C4278d) viewM18064j.getLayoutParams()).f14657a == 1.0f && viewM18064j.getMeasuredHeight() == getMeasuredHeight()) {
                    childAt.setVisibility(4);
                }
            } else if (c4278d.f14657a == 0.0f) {
                int measuredHeight = getMeasuredHeight() - this.f14647l;
                int i17 = ((ViewGroup.MarginLayoutParams) c4278d).leftMargin;
                childAt.layout(i17, measuredHeight, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + measuredHeight);
            } else {
                int measuredHeight2 = (getMeasuredHeight() - this.f14647l) - ((int) ((childAt.getMeasuredHeight() - this.f14647l) * c4278d.f14657a));
                int i18 = ((ViewGroup.MarginLayoutParams) c4278d).leftMargin;
                childAt.layout(i18, measuredHeight2, childAt.getMeasuredWidth() + i18, childAt.getMeasuredHeight() + measuredHeight2);
            }
        }
        this.f14645j = false;
        this.f14646k = false;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824 || mode2 != 1073741824) {
            throw new IllegalArgumentException("BottomBarDrawerLayout must be measured with MeasureSpec.EXACTLY.");
        }
        setMeasuredDimension(size, size2);
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C4278d c4278d = (C4278d) childAt.getLayoutParams();
                if (m18070q(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) c4278d).leftMargin) - ((ViewGroup.MarginLayoutParams) c4278d).rightMargin, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(((size2 - ((ViewGroup.MarginLayoutParams) c4278d).topMargin) - ((ViewGroup.MarginLayoutParams) c4278d).bottomMargin) - this.f14647l, UCCore.VERIFY_POLICY_QUICK));
                } else {
                    childAt.measure(ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) c4278d).leftMargin + ((ViewGroup.MarginLayoutParams) c4278d).rightMargin, ((ViewGroup.MarginLayoutParams) c4278d).width), ViewGroup.getChildMeasureSpec(i12, ((ViewGroup.MarginLayoutParams) c4278d).topMargin + ((ViewGroup.MarginLayoutParams) c4278d).bottomMargin, ((ViewGroup.MarginLayoutParams) c4278d).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewM18064j;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f14654a || (viewM18064j = m18064j()) == null) {
            return;
        }
        m18073t(viewM18064j);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (!m18070q(childAt) && ((C4278d) childAt.getLayoutParams()).f14658b) {
                savedState.f14654a = true;
                return savedState;
            }
        }
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f14642g.m49961G(motionEvent);
        int action = motionEvent.getAction() & KotlinVersion.MAX_COMPONENT_VALUE;
        if (action == 0) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            this.f14650o = x11;
            this.f14651p = y11;
            this.f14648m = true;
        } else if (action == 1) {
            View viewM49992u = this.f14642g.m49992u((int) motionEvent.getX(), (int) motionEvent.getY());
            if (viewM49992u == null) {
                return false;
            }
            if (m18070q(viewM49992u)) {
                if (this.f14637b > 0.0f) {
                    m18058d();
                }
            } else {
                if (!this.f14653r) {
                    return false;
                }
                this.f14653r = false;
                if (!this.f14648m) {
                    return false;
                }
                if (((C4278d) viewM49992u.getLayoutParams()).f14658b) {
                    m18059e(viewM49992u);
                } else {
                    m18073t(viewM49992u);
                }
            }
        } else {
            if (action == 2) {
                float x12 = motionEvent.getX();
                float y12 = motionEvent.getY();
                int i11 = (int) (x12 - this.f14650o);
                int i12 = (int) (y12 - this.f14651p);
                if ((i11 * i11) + (i12 * i12) > this.f14649n) {
                    this.f14648m = false;
                }
                return false;
            }
            if (action == 3) {
                this.f14653r = false;
            }
        }
        return true;
    }

    /* renamed from: p */
    public final boolean m18069p(View view, MotionEvent motionEvent) {
        if (!m18070q(view)) {
            return motionEvent.getY() - ((float) view.getTop()) < ((float) this.f14647l);
        }
        throw new IllegalArgumentException("View " + view + " is not a Drawer view.");
    }

    /* renamed from: q */
    public final boolean m18070q(View view) {
        return view.getId() == 16908290;
    }

    /* renamed from: r */
    public final boolean m18071r(View view) {
        if (!m18070q(view)) {
            return ((C4278d) view.getLayoutParams()).f14658b;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f14645j) {
            return;
        }
        super.requestLayout();
    }

    /* renamed from: s */
    public final boolean m18072s(View view) {
        if (!m18070q(view)) {
            return ((C4278d) view.getLayoutParams()).f14657a > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void setContentScrimColor(int i11) {
        this.f14636a = i11;
        invalidate();
    }

    public void setDrawerListener(InterfaceC4277c interfaceC4277c) {
    }

    public void setDrawerScrimColor(int i11) {
        this.f14639d = i11;
        invalidate();
    }

    public void setDrawerShadow(Drawable drawable) {
        this.f14652q = drawable;
        invalidate();
    }

    /* renamed from: t */
    public void m18073t(View view) {
        if (m18070q(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        if (this.f14646k) {
            C4278d c4278d = (C4278d) view.getLayoutParams();
            c4278d.f14657a = 1.0f;
            c4278d.f14658b = true;
        } else {
            this.f14642g.m49972R(view, view.getLeft(), getHeight() - view.getHeight());
        }
        invalidate();
    }

    /* renamed from: u */
    public void m18074u(View view, float f11) {
        C4278d c4278d = (C4278d) view.getLayoutParams();
        if (f11 == c4278d.f14657a) {
            return;
        }
        c4278d.f14657a = f11;
        m18062h(view, f11);
    }

    /* renamed from: v */
    public void m18075v(int i11, View view) {
        int iM49956B = this.f14642g.m49956B();
        if (view != null && i11 == 0) {
            float f11 = ((C4278d) view.getLayoutParams()).f14657a;
            if (f11 == 0.0f) {
                m18060f(view);
            } else if (f11 == 1.0f) {
                m18061g(view);
            }
        }
        if (iM49956B != this.f14644i) {
            this.f14644i = iM49956B;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C4278d(getContext(), attributeSet);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4274a();

        /* renamed from: a */
        public boolean f14654a;

        /* renamed from: com.alibaba.felin.core.drawer.BottomDrawerLayout$SavedState$a */
        public static class C4274a implements Parcelable.Creator {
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

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f14654a = false;
            this.f14654a = parcel.readByte() == 1;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeByte(this.f14654a ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f14654a = false;
        }
    }

    public void setDrawerShadow(int i11) {
        setDrawerShadow(getResources().getDrawable(i11));
    }
}
