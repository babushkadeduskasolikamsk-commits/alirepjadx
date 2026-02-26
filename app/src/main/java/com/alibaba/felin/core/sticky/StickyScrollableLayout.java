package com.alibaba.felin.core.sticky;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.core.view.AbstractC1675e0;
import androidx.core.view.AbstractC1694o;
import com.p125uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import kotlin.KotlinVersion;
import p454oa.AbstractC19613c;

/* loaded from: classes4.dex */
public class StickyScrollableLayout extends FrameLayout {

    /* renamed from: B */
    public static final Interpolator f15143B = new InterpolatorC4375a();

    /* renamed from: A */
    public ArrayList f15144A;

    /* renamed from: a */
    public ArrayList f15145a;

    /* renamed from: b */
    public StickyLinearlayout f15146b;

    /* renamed from: c */
    public View f15147c;

    /* renamed from: d */
    public View f15148d;

    /* renamed from: e */
    public float f15149e;

    /* renamed from: f */
    public Scroller f15150f;

    /* renamed from: g */
    public Scroller f15151g;

    /* renamed from: h */
    public float f15152h;

    /* renamed from: i */
    public Scroller f15153i;

    /* renamed from: j */
    public float f15154j;

    /* renamed from: k */
    public int f15155k;

    /* renamed from: l */
    public int f15156l;

    /* renamed from: m */
    public int f15157m;

    /* renamed from: n */
    public int f15158n;

    /* renamed from: o */
    public VelocityTracker f15159o;

    /* renamed from: p */
    public int f15160p;

    /* renamed from: q */
    public int f15161q;

    /* renamed from: r */
    public boolean f15162r;

    /* renamed from: s */
    public int f15163s;

    /* renamed from: t */
    public int f15164t;

    /* renamed from: u */
    public int f15165u;

    /* renamed from: v */
    public SavedState f15166v;

    /* renamed from: w */
    public int f15167w;

    /* renamed from: x */
    public int f15168x;

    /* renamed from: y */
    public Integer f15169y;

    /* renamed from: z */
    public boolean f15170z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4374a();

        /* renamed from: a */
        public int f15171a;

        /* renamed from: com.alibaba.felin.core.sticky.StickyScrollableLayout$SavedState$a */
        public static class C4374a implements Parcelable.Creator {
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "ScrollableLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f15171a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f15171a);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f15171a = parcel.readInt();
        }
    }

    /* renamed from: com.alibaba.felin.core.sticky.StickyScrollableLayout$a */
    public static class InterpolatorC4375a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    }

    /* renamed from: com.alibaba.felin.core.sticky.StickyScrollableLayout$b */
    public interface InterfaceC4376b {
    }

    @SuppressLint({"NewApi"})
    public StickyScrollableLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15163s = -1;
        this.f15165u = 0;
        this.f15168x = 0;
        this.f15169y = null;
        this.f15170z = false;
        this.f15144A = new ArrayList();
        m18330e(context);
    }

    /* renamed from: a */
    public final void m18326a() {
        View view = this.f15147c;
        if (view == null) {
            return;
        }
        int iM18329d = (m18329d(view) - getScrollY()) + getPaddingTop();
        if (this.f15169y == null) {
            this.f15169y = Integer.valueOf(iM18329d);
        }
        int i11 = this.f15168x;
        if (iM18329d <= i11) {
            this.f15148d = this.f15147c;
        } else {
            this.f15148d = null;
        }
        this.f15146b.m18325a(this.f15147c, i11);
        int iMin = this.f15148d == null ? this.f15168x : Math.min(this.f15168x, (m18329d(this.f15147c) - getScrollY()) + getPaddingTop());
        if (iMin <= this.f15168x) {
            float f11 = iMin;
            if (this.f15149e != f11) {
                this.f15149e = f11;
                this.f15147c.setTranslationY(r2 - iMin);
            }
        }
        this.f15169y = Integer.valueOf(iM18329d);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        if (!(view instanceof StickyLinearlayout)) {
            throw new IllegalStateException("Child must be StickyLinearLayout");
        }
        super.addView(view);
        m18327b(view);
    }

    /* renamed from: b */
    public final void m18327b(View view) {
        if (view instanceof StickyLinearlayout) {
            this.f15146b = (StickyLinearlayout) view;
            for (int i11 = 0; i11 < this.f15146b.getChildCount(); i11++) {
                String strM18328c = m18328c(this.f15146b.getChildAt(i11));
                if (strM18328c != null && strM18328c.contains("sticky")) {
                    this.f15147c = this.f15146b.getChildAt(i11);
                }
                if (strM18328c != null && strM18328c.contains("tap_stop_fling") && (this.f15146b.getChildAt(i11) instanceof StickyTapToStopFlingLinearLayout)) {
                    this.f15144A.add((StickyTapToStopFlingLinearLayout) this.f15146b.getChildAt(i11));
                }
            }
        }
    }

    /* renamed from: c */
    public final String m18328c(View view) {
        return String.valueOf(view.getTag());
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i11) {
        return getScrollY() > 0 && i11 < 0;
    }

    @Override // android.view.View
    public void computeScroll() {
        boolean z11;
        boolean z12 = true;
        if (this.f15151g.computeScrollOffset()) {
            if (getScrollY() >= getScrollRange()) {
                this.f15151g.forceFinished(true);
                m18336k(0, true);
            } else {
                int currY = this.f15151g.getCurrY();
                getScrollY();
                if (currY < 0) {
                    currY = 0;
                } else if (currY > getScrollRange()) {
                    currY = getScrollRange();
                }
                if (this.f15151g.getFinalY() - currY >= 20) {
                    m18336k(0, true);
                }
                scrollTo(0, currY);
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f15153i.computeScrollOffset()) {
            if (m18332g() && getScrollY() > 0) {
                this.f15155k -= this.f15153i.getCurrY();
                float currVelocity = this.f15153i.getCurrVelocity();
                this.f15153i.forceFinished(true);
                if (this.f15155k > 0) {
                    m18336k(2, true);
                    this.f15150f.fling(0, getScrollY(), 0, -((int) currVelocity), 0, 0, (-getScrollRange()) * 2, getScrollRange());
                }
            }
            z11 = true;
        }
        if (this.f15150f.computeScrollOffset()) {
            int scrollY = getScrollY();
            int currY2 = this.f15150f.getCurrY();
            int finalY = this.f15150f.getFinalY();
            if (finalY < 0) {
                finalY = 0;
            }
            if (scrollY != currY2) {
                if (currY2 <= 0) {
                    this.f15150f.forceFinished(true);
                    currY2 = 0;
                } else if (currY2 > getScrollRange()) {
                    this.f15150f.forceFinished(true);
                    currY2 = getScrollRange();
                }
                scrollTo(0, currY2);
                if (currY2 - finalY <= 20) {
                    m18336k(0, true);
                }
            }
        } else {
            z12 = z11;
        }
        if (z12) {
            postInvalidate();
        }
    }

    /* renamed from: d */
    public int m18329d(View view) {
        int top = view.getTop();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            top += view.getTop();
        }
        return top;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & KotlinVersion.MAX_COMPONENT_VALUE;
        if (action == 0) {
            this.f15170z = (this.f15150f.isFinished() && this.f15151g.isFinished() && this.f15153i.isFinished()) ? false : true;
            this.f15151g.abortAnimation();
            this.f15153i.abortAnimation();
            this.f15150f.abortAnimation();
            this.f15150f.forceFinished(true);
            this.f15151g.forceFinished(true);
            this.f15153i.forceFinished(true);
            m18335j();
            this.f15163s = AbstractC1694o.m7672d(motionEvent, 0);
            this.f15160p = (int) motionEvent.getY();
            this.f15161q = (int) motionEvent.getX();
            m18331f();
            this.f15159o.addMovement(motionEvent);
            this.f15162r = !this.f15150f.isFinished();
            if (m18332g()) {
                m18336k(0, true);
            }
            for (int i11 = 0; i11 < this.f15144A.size(); i11++) {
                StickyTapToStopFlingLinearLayout stickyTapToStopFlingLinearLayout = (StickyTapToStopFlingLinearLayout) this.f15144A.get(i11);
                if (stickyTapToStopFlingLinearLayout != null) {
                    stickyTapToStopFlingLinearLayout.f15172a = this.f15170z;
                }
            }
            super.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (action == 1) {
            VelocityTracker velocityTracker = this.f15159o;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (this.f15162r) {
                VelocityTracker velocityTracker2 = this.f15159o;
                velocityTracker2.computeCurrentVelocity(1000, this.f15157m);
                int yVelocity = (int) velocityTracker2.getYVelocity(this.f15163s);
                int i12 = -yVelocity;
                if (Math.abs(yVelocity) >= this.f15158n) {
                    if (i12 <= 0) {
                        if (!m18332g()) {
                            super.dispatchTouchEvent(motionEvent);
                        }
                        int i13 = -i12;
                        this.f15153i.fling(0, getScrollY(), 0, i13, 0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
                        this.f15154j = i13;
                        this.f15155k = this.f15153i.getFinalY();
                    } else if (m18332g()) {
                        int action2 = motionEvent.getAction();
                        motionEvent.setAction(3);
                        super.dispatchTouchEvent(motionEvent);
                        motionEvent.setAction(action2);
                        this.f15152h = i12;
                        this.f15151g.fling(0, getScrollY(), 0, i12, 0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
                    } else {
                        super.dispatchTouchEvent(motionEvent);
                    }
                    invalidate();
                } else if (m18332g()) {
                    m18336k(0, true);
                }
            } else {
                super.dispatchTouchEvent(motionEvent);
            }
            this.f15162r = false;
            this.f15163s = -1;
            m18335j();
            return true;
        }
        if (action == 2) {
            VelocityTracker velocityTracker3 = this.f15159o;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            int i14 = this.f15163s;
            if (i14 != -1) {
                int iM7669a = AbstractC1694o.m7669a(motionEvent, i14);
                if (iM7669a != -1) {
                    int iM7674f = (int) AbstractC1694o.m7674f(motionEvent, iM7669a);
                    int iM7673e = (int) AbstractC1694o.m7673e(motionEvent, iM7669a);
                    int i15 = this.f15160p - iM7674f;
                    int i16 = this.f15161q - iM7673e;
                    if (!this.f15162r && Math.abs(i15) < Math.abs(i16)) {
                        super.dispatchTouchEvent(motionEvent);
                        requestDisallowInterceptTouchEvent(true);
                        this.f15160p = iM7674f;
                        this.f15161q = iM7673e;
                        return true;
                    }
                    if (!this.f15162r && Math.abs(i15) > this.f15156l) {
                        this.f15160p = iM7674f;
                        this.f15161q = iM7673e;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f15162r = true;
                        i15 = i15 > 0 ? i15 - this.f15156l : i15 + this.f15156l;
                    }
                    if (this.f15162r) {
                        this.f15160p = iM7674f;
                        this.f15161q = iM7673e;
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        if (i15 < 0 && !m18332g()) {
                            super.dispatchTouchEvent(motionEvent);
                            return true;
                        }
                        this.f15162r = true;
                        if (getScrollY() + i15 > getScrollRange()) {
                            super.dispatchTouchEvent(motionEvent);
                            return true;
                        }
                        if (m18332g()) {
                            int action3 = motionEvent.getAction();
                            motionEvent.setAction(3);
                            super.dispatchTouchEvent(motionEvent);
                            motionEvent.setAction(action3);
                        }
                        scrollBy(0, i15);
                        if (m18332g()) {
                            m18336k(1, true);
                        }
                    }
                    return true;
                }
                AbstractC19613c.m62630a("ScrollableLayout", "Invalid pointerId=" + i14 + " in onInterceptTouchEvent");
            }
        } else if (action == 3) {
            m18335j();
            this.f15162r = false;
            this.f15163s = -1;
        } else if (action == 5) {
            VelocityTracker velocityTracker4 = this.f15159o;
            if (velocityTracker4 != null) {
                velocityTracker4.addMovement(motionEvent);
            }
            int iM7670b = AbstractC1694o.m7670b(motionEvent);
            this.f15160p = (int) AbstractC1694o.m7674f(motionEvent, iM7670b);
            this.f15163s = AbstractC1694o.m7672d(motionEvent, iM7670b);
        } else if (action != 6) {
            VelocityTracker velocityTracker5 = this.f15159o;
            if (velocityTracker5 != null) {
                velocityTracker5.addMovement(motionEvent);
            }
        } else {
            VelocityTracker velocityTracker6 = this.f15159o;
            if (velocityTracker6 != null) {
                velocityTracker6.addMovement(motionEvent);
            }
            m18334i(motionEvent);
            this.f15160p = (int) AbstractC1694o.m7674f(motionEvent, AbstractC1694o.m7669a(motionEvent, this.f15163s));
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    /* renamed from: e */
    public final void m18330e(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        Interpolator interpolator = f15143B;
        this.f15150f = new Scroller(context, interpolator);
        this.f15151g = new Scroller(context, interpolator);
        this.f15153i = new Scroller(context, interpolator);
        this.f15156l = AbstractC1675e0.m7576e(viewConfiguration);
        this.f15158n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15157m = viewConfiguration.getScaledMaximumFlingVelocity();
        setMotionEventSplittingEnabled(false);
        this.f15144A.clear();
    }

    /* renamed from: f */
    public final void m18331f() {
        if (this.f15159o == null) {
            this.f15159o = VelocityTracker.obtain();
        }
    }

    /* renamed from: g */
    public final boolean m18332g() {
        return true;
    }

    public int getScrollRange() {
        if (getChildCount() > 0) {
            return Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
        }
        return 0;
    }

    public int getScrolledBottom() {
        return Math.max(getScrollY() + getMeasuredHeight(), 0);
    }

    public int getScrolledTop() {
        return Math.max(getScrollY(), 0);
    }

    public int getViewRectHeight() {
        return this.f15164t;
    }

    /* renamed from: h */
    public final void m18333h() {
        m18327b(getChildAt(0));
        m18326a();
        invalidate();
    }

    /* renamed from: i */
    public final void m18334i(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (AbstractC1694o.m7672d(motionEvent, action) == this.f15163s) {
            int i11 = action == 0 ? 1 : 0;
            this.f15160p = (int) AbstractC1694o.m7674f(motionEvent, i11);
            this.f15163s = AbstractC1694o.m7672d(motionEvent, i11);
            VelocityTracker velocityTracker = this.f15159o;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: j */
    public final void m18335j() {
        VelocityTracker velocityTracker = this.f15159o;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f15159o = null;
        }
    }

    /* renamed from: k */
    public void m18336k(int i11, boolean z11) {
        ArrayList arrayList;
        int size;
        if (i11 == this.f15165u || (arrayList = this.f15145a) == null) {
            return;
        }
        this.f15165u = i11;
        if (!z11 || arrayList.size() - 1 < 0) {
            return;
        }
        AbstractC0272a.m854a(this.f15145a.get(size));
        throw null;
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i11, int i12) {
        view.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        SavedState savedState = this.f15166v;
        if (savedState != null) {
            this.f15167w = savedState.f15171a;
            this.f15166v = null;
        }
        int scrollRange = getScrollRange();
        int i15 = this.f15167w;
        if (i15 > scrollRange) {
            this.f15167w = scrollRange;
        } else if (i15 < 0) {
            this.f15167w = 0;
        }
        m18333h();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (View.MeasureSpec.getMode(i12) == 1073741824) {
            this.f15164t = View.MeasureSpec.getSize(i12);
        } else {
            this.f15164t = -1;
        }
        if (View.MeasureSpec.getMode(i12) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            int measuredHeight = getMeasuredHeight();
            if (childAt.getMeasuredHeight() < measuredHeight) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight(), ((FrameLayout.LayoutParams) childAt.getLayoutParams()).width), View.MeasureSpec.makeMeasureSpec((measuredHeight - getPaddingTop()) - getPaddingBottom(), UCCore.VERIFY_POLICY_QUICK));
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (getContext().getApplicationInfo().targetSdkVersion <= 18) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f15166v = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        if (getContext().getApplicationInfo().targetSdkVersion <= 18) {
            return super.onSaveInstanceState();
        }
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15171a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        ArrayList arrayList;
        int size;
        if (i12 == i14 || (arrayList = this.f15145a) == null || arrayList.size() - 1 < 0) {
            return;
        }
        AbstractC0272a.m854a(this.f15145a.get(size));
        getScrollRange();
        throw null;
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        this.f15147c = null;
        this.f15144A.clear();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        if (view == this.f15147c) {
            this.f15147c = null;
        }
        this.f15144A.remove(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i11) {
        super.removeViewAt(i11);
        if (getChildAt(i11) == this.f15147c) {
            this.f15147c = null;
        }
        this.f15144A.remove(getChildAt(i11));
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        int scrollY = getScrollY();
        if (i12 < 0) {
            i12 = 0;
        }
        if (i12 > getScrollRange()) {
            i12 = getScrollRange();
        }
        if (scrollY != i12) {
            onScrollChanged(0, getScrollY(), 0, scrollY);
            super.scrollTo(i11, i12);
            this.f15167w = getScrollY();
            m18326a();
        }
    }

    public void setCanScrollVerticallyDelegate(InterfaceC4377a interfaceC4377a) {
    }

    public void setStickyPositionY(int i11) {
        this.f15168x = i11;
    }

    public void setStickyViewCallback(InterfaceC4376b interfaceC4376b) {
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11) {
        if (getChildCount() <= 0) {
            if (view instanceof StickyLinearlayout) {
                super.addView(view, i11);
                m18327b(view);
                return;
            }
            throw new IllegalStateException("Child must be StickyLinearLayout");
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            if (view instanceof StickyLinearlayout) {
                super.addView(view, layoutParams);
                m18327b(view);
                return;
            }
            throw new IllegalStateException("Child must be StickyLinearLayout");
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i11, layoutParams);
            m18327b(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
