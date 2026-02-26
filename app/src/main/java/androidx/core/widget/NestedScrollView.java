package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AbstractC1694o;
import androidx.core.view.C1665a;
import androidx.core.view.C1698q;
import androidx.core.view.C1704t;
import androidx.core.view.InterfaceC1696p;
import androidx.core.view.InterfaceC1702s;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCCore;
import p007a3.AbstractC0080a0;
import p007a3.C0105y;
import p421n2.AbstractC19337a;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC1702s, InterfaceC1696p {

    /* renamed from: B */
    public static final float f6440B = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: C */
    public static final C1714a f6441C = new C1714a();

    /* renamed from: D */
    public static final int[] f6442D = {R.attr.fillViewport};

    /* renamed from: A */
    public InterfaceC1716c f6443A;

    /* renamed from: a */
    public final float f6444a;

    /* renamed from: b */
    public long f6445b;

    /* renamed from: c */
    public final Rect f6446c;

    /* renamed from: d */
    public OverScroller f6447d;

    /* renamed from: e */
    public EdgeEffect f6448e;

    /* renamed from: f */
    public EdgeEffect f6449f;

    /* renamed from: g */
    public int f6450g;

    /* renamed from: h */
    public boolean f6451h;

    /* renamed from: i */
    public boolean f6452i;

    /* renamed from: j */
    public View f6453j;

    /* renamed from: k */
    public boolean f6454k;

    /* renamed from: l */
    public VelocityTracker f6455l;

    /* renamed from: m */
    public boolean f6456m;

    /* renamed from: n */
    public boolean f6457n;

    /* renamed from: o */
    public int f6458o;

    /* renamed from: p */
    public int f6459p;

    /* renamed from: q */
    public int f6460q;

    /* renamed from: r */
    public int f6461r;

    /* renamed from: s */
    public final int[] f6462s;

    /* renamed from: t */
    public final int[] f6463t;

    /* renamed from: u */
    public int f6464u;

    /* renamed from: v */
    public int f6465v;

    /* renamed from: w */
    public SavedState f6466w;

    /* renamed from: x */
    public final C1704t f6467x;

    /* renamed from: y */
    public final C1698q f6468y;

    /* renamed from: z */
    public float f6469z;

    /* loaded from: classes3.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1713a();

        /* renamed from: a */
        public int f6470a;

        /* renamed from: androidx.core.widget.NestedScrollView$SavedState$a */
        public class C1713a implements Parcelable.Creator {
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
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f6470a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f6470a);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f6470a = parcel.readInt();
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$a */
    public static class C1714a extends C1665a {
        @Override // androidx.core.view.C1665a
        /* renamed from: f */
        public void mo7530f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo7530f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AbstractC0080a0.m219a(accessibilityEvent, nestedScrollView.getScrollX());
            AbstractC0080a0.m220b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            int scrollRange;
            super.mo7531g(view, c0105y);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            c0105y.m331o0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            c0105y.m281L0(true);
            if (nestedScrollView.getScrollY() > 0) {
                c0105y.m307b(C0105y.a.f188r);
                c0105y.m307b(C0105y.a.f155C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                c0105y.m307b(C0105y.a.f187q);
                c0105y.m307b(C0105y.a.f157E);
            }
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: j */
        public boolean mo7534j(View view, int i11, Bundle bundle) {
            if (super.mo7534j(view, i11, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i11 != 4096) {
                if (i11 == 8192 || i11 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.m7757W(0, iMax, true);
                    return true;
                }
                if (i11 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m7757W(0, iMin, true);
            return true;
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$b */
    /* loaded from: classes3.dex */
    public static class C1715b {
        /* renamed from: a */
        public static boolean m7782a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$c */
    public interface InterfaceC1716c {
        /* renamed from: a */
        void mo1329a(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC19337a.f56639c);
    }

    /* renamed from: E */
    public static boolean m7734E(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m7734E((View) parent, view2);
    }

    /* renamed from: f */
    private static int m7735f(int i11, int i12, int i13) {
        if (i12 >= i13 || i11 < 0) {
            return 0;
        }
        return i12 + i11 > i13 ? i13 - i12 : i11;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f6469z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f6469z = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f6469z;
    }

    /* renamed from: A */
    public final void m7736A() {
        this.f6447d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f6458o = viewConfiguration.getScaledTouchSlop();
        this.f6459p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6460q = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* renamed from: B */
    public final void m7737B() {
        if (this.f6455l == null) {
            this.f6455l = VelocityTracker.obtain();
        }
    }

    /* renamed from: C */
    public final void m7738C(int i11, int i12) {
        this.f6450g = i11;
        this.f6461r = i12;
        m7758X(2, 0);
    }

    /* renamed from: D */
    public final boolean m7739D(View view) {
        return !m7740F(view, 0, getHeight());
    }

    /* renamed from: F */
    public final boolean m7740F(View view, int i11, int i12) {
        view.getDrawingRect(this.f6446c);
        offsetDescendantRectToMyCoords(view, this.f6446c);
        return this.f6446c.bottom + i11 >= getScrollY() && this.f6446c.top - i11 <= getScrollY() + i12;
    }

    /* renamed from: G */
    public final void m7741G(int i11, int i12, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i11);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f6468y.m7682e(0, scrollY2, 0, i11 - scrollY2, null, i12, iArr);
    }

    /* renamed from: H */
    public final void m7742H(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6461r) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f6450g = (int) motionEvent.getY(i11);
            this.f6461r = motionEvent.getPointerId(i11);
            VelocityTracker velocityTracker = this.f6455l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084 A[ADDED_TO_REGION] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m7743I(int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, boolean r20) {
        /*
            r11 = this;
            int r0 = r11.getOverScrollMode()
            int r1 = r11.computeHorizontalScrollRange()
            int r2 = r11.computeHorizontalScrollExtent()
            r3 = 0
            r4 = 1
            if (r1 <= r2) goto L12
            r1 = 1
            goto L13
        L12:
            r1 = 0
        L13:
            int r2 = r11.computeVerticalScrollRange()
            int r5 = r11.computeVerticalScrollExtent()
            if (r2 <= r5) goto L1f
            r2 = 1
            goto L20
        L1f:
            r2 = 0
        L20:
            if (r0 == 0) goto L29
            if (r0 != r4) goto L27
            if (r1 == 0) goto L27
            goto L29
        L27:
            r1 = 0
            goto L2a
        L29:
            r1 = 1
        L2a:
            if (r0 == 0) goto L33
            if (r0 != r4) goto L31
            if (r2 == 0) goto L31
            goto L33
        L31:
            r0 = 0
            goto L34
        L33:
            r0 = 1
        L34:
            int r2 = r14 + r12
            if (r1 != 0) goto L3a
            r1 = 0
            goto L3c
        L3a:
            r1 = r18
        L3c:
            int r5 = r15 + r13
            if (r0 != 0) goto L42
            r0 = 0
            goto L44
        L42:
            r0 = r19
        L44:
            int r6 = -r1
            int r1 = r1 + r16
            int r7 = -r0
            int r0 = r0 + r17
            if (r2 <= r1) goto L4f
            r2 = r1
        L4d:
            r1 = 1
            goto L54
        L4f:
            if (r2 >= r6) goto L53
            r2 = r6
            goto L4d
        L53:
            r1 = 0
        L54:
            if (r5 <= r0) goto L59
            r5 = r0
        L57:
            r0 = 1
            goto L5e
        L59:
            if (r5 >= r7) goto L5d
            r5 = r7
            goto L57
        L5d:
            r0 = 0
        L5e:
            if (r0 == 0) goto L7e
            boolean r6 = r11.m7777x(r4)
            if (r6 != 0) goto L7e
            android.widget.OverScroller r6 = r11.f6447d
            r7 = 0
            int r8 = r11.getScrollRange()
            r9 = 0
            r10 = 0
            r13 = r2
            r14 = r5
            r12 = r6
            r18 = r8
            r15 = 0
            r16 = 0
            r17 = 0
            r12.springBack(r13, r14, r15, r16, r17, r18)
            r6 = r13
            goto L7f
        L7e:
            r6 = r2
        L7f:
            r11.onOverScrolled(r6, r5, r1, r0)
            if (r1 != 0) goto L88
            if (r0 == 0) goto L87
            goto L88
        L87:
            return r3
        L88:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m7743I(int, int, int, int, int, int, int, int, boolean):boolean");
    }

    /* renamed from: J */
    public boolean m7744J(int i11) {
        boolean z11 = i11 == 130;
        int height = getHeight();
        if (z11) {
            this.f6446c.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f6446c;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f6446c.top = getScrollY() - height;
            Rect rect2 = this.f6446c;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f6446c;
        int i12 = rect3.top;
        int i13 = height + i12;
        rect3.bottom = i13;
        return m7748N(i11, i12, i13);
    }

    /* renamed from: K */
    public final void m7745K() {
        VelocityTracker velocityTracker = this.f6455l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6455l = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m7746L(int r4, float r5) {
        /*
            r3 = this;
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r4 = (float) r4
            int r0 = r3.getHeight()
            float r0 = (float) r0
            float r4 = r4 / r0
            android.widget.EdgeEffect r0 = r3.f6448e
            float r0 = androidx.core.widget.AbstractC1727d.m7882b(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L31
            android.widget.EdgeEffect r0 = r3.f6448e
            float r4 = -r4
            float r4 = androidx.core.widget.AbstractC1727d.m7884d(r0, r4, r5)
            float r4 = -r4
            android.widget.EdgeEffect r5 = r3.f6448e
            float r5 = androidx.core.widget.AbstractC1727d.m7882b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L2f
            android.widget.EdgeEffect r5 = r3.f6448e
            r5.onRelease()
        L2f:
            r1 = r4
            goto L54
        L31:
            android.widget.EdgeEffect r0 = r3.f6449f
            float r0 = androidx.core.widget.AbstractC1727d.m7882b(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L54
            android.widget.EdgeEffect r0 = r3.f6449f
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r5
            float r4 = androidx.core.widget.AbstractC1727d.m7884d(r0, r4, r2)
            android.widget.EdgeEffect r5 = r3.f6449f
            float r5 = androidx.core.widget.AbstractC1727d.m7882b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L2f
            android.widget.EdgeEffect r5 = r3.f6449f
            r5.onRelease()
            goto L2f
        L54:
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r1 = r1 * r4
            int r4 = java.lang.Math.round(r1)
            if (r4 == 0) goto L64
            r3.invalidate()
        L64:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m7746L(int, float):int");
    }

    /* renamed from: M */
    public final void m7747M(boolean z11) {
        if (z11) {
            m7758X(2, 1);
        } else {
            m7760Z(1);
        }
        this.f6465v = getScrollY();
        ViewCompat.m7284p0(this);
    }

    /* renamed from: N */
    public final boolean m7748N(int i11, int i12, int i13) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i14 = height + scrollY;
        boolean z11 = false;
        boolean z12 = i11 == 33;
        View viewM7773t = m7773t(z12, i12, i13);
        if (viewM7773t == null) {
            viewM7773t = this;
        }
        if (i12 < scrollY || i13 > i14) {
            m7749O(z12 ? i12 - scrollY : i13 - i14, 0, 1, true);
            z11 = true;
        }
        if (viewM7773t != findFocus()) {
            viewM7773t.requestFocus(i11);
        }
        return z11;
    }

    /* renamed from: O */
    public final int m7749O(int i11, int i12, int i13, boolean z11) {
        int i14;
        int i15;
        if (i13 == 1) {
            m7758X(2, i13);
        }
        boolean z12 = false;
        if (m7767i(0, i11, this.f6463t, this.f6462s, i13)) {
            int i16 = i11 - this.f6463t[1];
            i15 = this.f6462s[1];
            i14 = i16;
        } else {
            i14 = i11;
            i15 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z13 = m7763d() && !z11;
        int i17 = i14;
        boolean z14 = m7743I(0, i14, 0, scrollY, 0, scrollRange, 0, 0, true) && !m7777x(i13);
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.f6463t;
        iArr[1] = 0;
        m7768l(0, scrollY2, 0, i17 - scrollY2, this.f6462s, i13, iArr);
        int i18 = i15 + this.f6462s[1];
        int i19 = i17 - this.f6463t[1];
        int i21 = scrollY + i19;
        if (i21 < 0) {
            if (z13) {
                AbstractC1727d.m7884d(this.f6448e, (-i19) / getHeight(), i12 / getWidth());
                if (!this.f6449f.isFinished()) {
                    this.f6449f.onRelease();
                }
            }
        } else if (i21 > scrollRange && z13) {
            AbstractC1727d.m7884d(this.f6449f, i19 / getHeight(), 1.0f - (i12 / getWidth()));
            if (!this.f6448e.isFinished()) {
                this.f6448e.onRelease();
            }
        }
        if (this.f6448e.isFinished() && this.f6449f.isFinished()) {
            z12 = z14;
        } else {
            ViewCompat.m7284p0(this);
        }
        if (z12 && i13 == 0) {
            this.f6455l.clear();
        }
        if (i13 == 1) {
            m7760Z(i13);
            this.f6448e.onRelease();
            this.f6449f.onRelease();
        }
        return i18;
    }

    /* renamed from: P */
    public final void m7750P(View view) {
        view.getDrawingRect(this.f6446c);
        offsetDescendantRectToMyCoords(view, this.f6446c);
        int iM7765g = m7765g(this.f6446c);
        if (iM7765g != 0) {
            scrollBy(0, iM7765g);
        }
    }

    /* renamed from: Q */
    public final boolean m7751Q(Rect rect, boolean z11) {
        int iM7765g = m7765g(rect);
        boolean z12 = iM7765g != 0;
        if (z12) {
            if (z11) {
                scrollBy(0, iM7765g);
                return z12;
            }
            m7753S(0, iM7765g);
        }
        return z12;
    }

    /* renamed from: R */
    public final boolean m7752R(EdgeEffect edgeEffect, int i11) {
        if (i11 > 0) {
            return true;
        }
        return m7776w(-i11) < AbstractC1727d.m7882b(edgeEffect) * ((float) getHeight());
    }

    /* renamed from: S */
    public final void m7753S(int i11, int i12) {
        m7754T(i11, i12, 250, false);
    }

    /* renamed from: T */
    public final void m7754T(int i11, int i12, int i13, boolean z11) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f6445b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f6447d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i12 + scrollY, Math.max(0, height - height2))) - scrollY, i13);
            m7747M(z11);
        } else {
            if (!this.f6447d.isFinished()) {
                m7761b();
            }
            scrollBy(i11, i12);
        }
        this.f6445b = AnimationUtils.currentAnimationTimeMillis();
    }

    /* renamed from: U */
    public final void m7755U(int i11, int i12, int i13) {
        m7756V(i11, i12, i13, false);
    }

    /* renamed from: V */
    public void m7756V(int i11, int i12, int i13, boolean z11) {
        m7754T(i11 - getScrollX(), i12 - getScrollY(), i13, z11);
    }

    /* renamed from: W */
    public void m7757W(int i11, int i12, boolean z11) {
        m7756V(i11, i12, 250, z11);
    }

    /* renamed from: X */
    public boolean m7758X(int i11, int i12) {
        return this.f6468y.m7693p(i11, i12);
    }

    /* renamed from: Y */
    public final boolean m7759Y(MotionEvent motionEvent) {
        boolean z11;
        if (AbstractC1727d.m7882b(this.f6448e) != 0.0f) {
            AbstractC1727d.m7884d(this.f6448e, 0.0f, motionEvent.getX() / getWidth());
            z11 = true;
        } else {
            z11 = false;
        }
        if (AbstractC1727d.m7882b(this.f6449f) == 0.0f) {
            return z11;
        }
        AbstractC1727d.m7884d(this.f6449f, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* renamed from: Z */
    public void m7760Z(int i11) {
        this.f6468y.m7695r(i11);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: a */
    public void mo1819a(View view, View view2, int i11, int i12) {
        this.f6467x.m7701c(view, view2, i11, i12);
        m7758X(2, i12);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    /* renamed from: b */
    public final void m7761b() {
        this.f6447d.abortAnimation();
        m7760Z(1);
    }

    /* renamed from: c */
    public boolean m7762c(int i11) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i11);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m7740F(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i11 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i11 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i11 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m7749O(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.f6446c);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f6446c);
            m7749O(m7765g(this.f6446c), 0, 1, true);
            viewFindNextFocus.requestFocus(i11);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && m7739D(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        int i11;
        if (this.f6447d.isFinished()) {
            return;
        }
        this.f6447d.computeScrollOffset();
        int currY = this.f6447d.getCurrY();
        int iM7766h = m7766h(currY - this.f6465v);
        this.f6465v = currY;
        int[] iArr = this.f6463t;
        iArr[1] = 0;
        m7767i(0, iM7766h, iArr, null, 1);
        int i12 = iM7766h - this.f6463t[1];
        int scrollRange = getScrollRange();
        if (i12 != 0) {
            int scrollY = getScrollY();
            m7743I(0, i12, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            i11 = scrollRange;
            int scrollY2 = getScrollY() - scrollY;
            int i13 = i12 - scrollY2;
            int[] iArr2 = this.f6463t;
            iArr2[1] = 0;
            m7768l(0, scrollY2, 0, i13, this.f6462s, 1, iArr2);
            i12 = i13 - this.f6463t[1];
        } else {
            i11 = scrollRange;
        }
        if (i12 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && i11 > 0)) {
                if (i12 < 0) {
                    if (this.f6448e.isFinished()) {
                        this.f6448e.onAbsorb((int) this.f6447d.getCurrVelocity());
                    }
                } else if (this.f6449f.isFinished()) {
                    this.f6449f.onAbsorb((int) this.f6447d.getCurrVelocity());
                }
            }
            m7761b();
        }
        if (this.f6447d.isFinished()) {
            m7760Z(1);
        } else {
            ViewCompat.m7284p0(this);
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    /* renamed from: d */
    public final boolean m7763d() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m7772s(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f11, float f12, boolean z11) {
        return this.f6468y.m7678a(f11, f12, z11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f11, float f12) {
        return this.f6468y.m7679b(f11, f12);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return m7767i(i11, i12, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return this.f6468y.m7683f(i11, i12, i13, i14, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.f6448e.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (C1715b.m7782a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (C1715b.m7782a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.f6448e.setSize(width, height);
            if (this.f6448e.draw(canvas)) {
                ViewCompat.m7284p0(this);
            }
            canvas.restoreToCount(iSave);
        }
        if (this.f6449f.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (C1715b.m7782a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (C1715b.m7782a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f6449f.setSize(width2, height2);
        if (this.f6449f.draw(canvas)) {
            ViewCompat.m7284p0(this);
        }
        canvas.restoreToCount(iSave2);
    }

    /* renamed from: e */
    public final boolean m7764e() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public int m7765g(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i11 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i12 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i11 - verticalFadingEdgeLength : i11;
        int i13 = rect.bottom;
        if (i13 > i12 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i12, (childAt.getBottom() + layoutParams.bottomMargin) - i11);
        }
        if (rect.top >= scrollY || i13 >= i12) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i12 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f6467x.m7699a();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    /* renamed from: h */
    public int m7766h(int i11) {
        int height = getHeight();
        if (i11 > 0 && AbstractC1727d.m7882b(this.f6448e) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * AbstractC1727d.m7884d(this.f6448e, ((-i11) * 4.0f) / height, 0.5f));
            if (iRound != i11) {
                this.f6448e.finish();
            }
            return i11 - iRound;
        }
        if (i11 >= 0 || AbstractC1727d.m7882b(this.f6449f) == 0.0f) {
            return i11;
        }
        float f11 = height;
        int iRound2 = Math.round((f11 / 4.0f) * AbstractC1727d.m7884d(this.f6449f, (i11 * 4.0f) / f11, 0.5f));
        if (iRound2 != i11) {
            this.f6449f.finish();
        }
        return i11 - iRound2;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m7777x(0);
    }

    /* renamed from: i */
    public boolean m7767i(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        return this.f6468y.m7681d(i11, i12, iArr, iArr2, i13);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f6468y.m7689l();
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: j */
    public void mo1828j(View view, int i11) {
        this.f6467x.m7703e(view, i11);
        m7760Z(i11);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: k */
    public void mo1829k(View view, int i11, int i12, int[] iArr, int i13) {
        m7767i(i11, i12, iArr, null, i13);
    }

    /* renamed from: l */
    public void m7768l(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        this.f6468y.m7682e(i11, i12, i13, i14, iArr, i15, iArr2);
    }

    @Override // androidx.core.view.InterfaceC1702s
    /* renamed from: m */
    public void mo1831m(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        m7741G(i14, i15, iArr);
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

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: n */
    public void mo1832n(View view, int i11, int i12, int i13, int i14, int i15) {
        m7741G(i14, i15, null);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: o */
    public boolean mo1833o(View view, View view2, int i11, int i12) {
        return (i11 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6452i = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        int width;
        if (motionEvent.getAction() != 8 || this.f6454k) {
            return false;
        }
        if (AbstractC1694o.m7675g(motionEvent, 2)) {
            axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
        } else if (AbstractC1694o.m7675g(motionEvent, UCCore.VERIFY_POLICY_WITH_SHA256)) {
            float axisValue2 = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            axisValue = axisValue2;
        } else {
            axisValue = 0.0f;
            width = 0;
        }
        if (axisValue == 0.0f) {
            return false;
        }
        m7749O(-((int) (axisValue * getVerticalScrollFactorCompat())), width, 1, AbstractC1694o.m7675g(motionEvent, 8194));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        int measuredHeight = 0;
        this.f6451h = false;
        View view = this.f6453j;
        if (view != null && m7734E(view, this)) {
            m7750P(this.f6453j);
        }
        this.f6453j = null;
        if (!this.f6452i) {
            if (this.f6466w != null) {
                scrollTo(getScrollX(), this.f6466w.f6470a);
                this.f6466w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i14 - i12) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iM7735f = m7735f(scrollY, paddingTop, measuredHeight);
            if (iM7735f != scrollY) {
                scrollTo(getScrollX(), iM7735f);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f6452i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f6456m && View.MeasureSpec.getMode(i12) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, UCCore.VERIFY_POLICY_QUICK));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f11, float f12, boolean z11) {
        if (z11) {
            return false;
        }
        dispatchNestedFling(0.0f, f12, true);
        m7774u((int) f12);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f11, float f12) {
        return dispatchNestedPreFling(f11, f12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
        mo1829k(view, i11, i12, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        m7741G(i14, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i11) {
        mo1819a(view, view2, i11, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i11, int i12, boolean z11, boolean z12) {
        super.scrollTo(i11, i12);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i11, Rect rect) {
        if (i11 == 2) {
            i11 = 130;
        } else if (i11 == 1) {
            i11 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i11) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i11);
        if (viewFindNextFocus == null || m7739D(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i11, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f6466w = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6470a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
        InterfaceC1716c interfaceC1716c = this.f6443A;
        if (interfaceC1716c != null) {
            interfaceC1716c.mo1329a(this, i11, i12, i13, i14);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m7740F(viewFindFocus, 0, i14)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f6446c);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f6446c);
        m7769p(m7765g(this.f6446c));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i11) {
        return mo1833o(view, view2, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo1828j(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        m7737B();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f6464u = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f6464u);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f6455l;
                velocityTracker.computeCurrentVelocity(1000, this.f6460q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f6461r);
                if (Math.abs(yVelocity) >= this.f6459p) {
                    if (!m7770q(yVelocity)) {
                        int i11 = -yVelocity;
                        float f11 = i11;
                        if (!dispatchNestedPreFling(0.0f, f11)) {
                            dispatchNestedFling(0.0f, f11, true);
                            m7774u(i11);
                        }
                    }
                } else if (this.f6447d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m7284p0(this);
                }
                m7771r();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f6461r);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f6461r + " in onTouchEvent");
                } else {
                    int y11 = (int) motionEvent.getY(iFindPointerIndex);
                    int i12 = this.f6450g - y11;
                    int iM7746L = i12 - m7746L(i12, motionEvent.getX(iFindPointerIndex));
                    if (!this.f6454k && Math.abs(iM7746L) > this.f6458o) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f6454k = true;
                        iM7746L = iM7746L > 0 ? iM7746L - this.f6458o : iM7746L + this.f6458o;
                    }
                    if (this.f6454k) {
                        int iM7749O = m7749O(iM7746L, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f6450g = y11 - iM7749O;
                        this.f6464u += iM7749O;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f6454k && getChildCount() > 0 && this.f6447d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m7284p0(this);
                }
                m7771r();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f6450g = (int) motionEvent.getY(actionIndex);
                this.f6461r = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m7742H(motionEvent);
                this.f6450g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f6461r));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f6454k && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f6447d.isFinished()) {
                m7761b();
            }
            m7738C((int) motionEvent.getY(), motionEvent.getPointerId(0));
        }
        VelocityTracker velocityTracker2 = this.f6455l;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* renamed from: p */
    public final void m7769p(int i11) {
        if (i11 != 0) {
            if (this.f6457n) {
                m7753S(0, i11);
            } else {
                scrollBy(0, i11);
            }
        }
    }

    /* renamed from: q */
    public final boolean m7770q(int i11) {
        if (AbstractC1727d.m7882b(this.f6448e) != 0.0f) {
            if (m7752R(this.f6448e, i11)) {
                this.f6448e.onAbsorb(i11);
                return true;
            }
            m7774u(-i11);
            return true;
        }
        if (AbstractC1727d.m7882b(this.f6449f) == 0.0f) {
            return false;
        }
        int i12 = -i11;
        if (m7752R(this.f6449f, i12)) {
            this.f6449f.onAbsorb(i12);
            return true;
        }
        m7774u(i12);
        return true;
    }

    /* renamed from: r */
    public final void m7771r() {
        this.f6461r = -1;
        this.f6454k = false;
        m7745K();
        m7760Z(0);
        this.f6448e.onRelease();
        this.f6449f.onRelease();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f6451h) {
            this.f6453j = view2;
        } else {
            m7750P(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z11) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m7751Q(rect, z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        if (z11) {
            m7745K();
        }
        super.requestDisallowInterceptTouchEvent(z11);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f6451h = true;
        super.requestLayout();
    }

    /* renamed from: s */
    public boolean m7772s(KeyEvent keyEvent) {
        this.f6446c.setEmpty();
        if (!m7764e()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? m7775v(33) : m7762c(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? m7775v(130) : m7762c(130);
            }
            if (keyCode == 62) {
                m7744J(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
            if (keyCode == 92) {
                return m7775v(33);
            }
            if (keyCode == 93) {
                return m7775v(130);
            }
            if (keyCode == 122) {
                m7744J(33);
                return false;
            }
            if (keyCode == 123) {
                m7744J(130);
                return false;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iM7735f = m7735f(i11, width, width2);
            int iM7735f2 = m7735f(i12, height, height2);
            if (iM7735f == getScrollX() && iM7735f2 == getScrollY()) {
                return;
            }
            super.scrollTo(iM7735f, iM7735f2);
        }
    }

    public void setFillViewport(boolean z11) {
        if (z11 != this.f6456m) {
            this.f6456m = z11;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z11) {
        this.f6468y.m7690m(z11);
    }

    public void setOnScrollChangeListener(@Nullable InterfaceC1716c interfaceC1716c) {
        this.f6443A = interfaceC1716c;
    }

    public void setSmoothScrollingEnabled(boolean z11) {
        this.f6457n = z11;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i11) {
        return m7758X(i11, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        m7760Z(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m7773t(boolean r13, int r14, int r15) {
        /*
            r12 = this;
            r0 = 2
            java.util.ArrayList r0 = r12.getFocusables(r0)
            int r1 = r0.size()
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
        Ld:
            if (r4 >= r1) goto L53
            java.lang.Object r6 = r0.get(r4)
            android.view.View r6 = (android.view.View) r6
            int r7 = r6.getTop()
            int r8 = r6.getBottom()
            if (r14 >= r8) goto L50
            if (r7 >= r15) goto L50
            r9 = 1
            if (r14 >= r7) goto L28
            if (r8 >= r15) goto L28
            r10 = 1
            goto L29
        L28:
            r10 = 0
        L29:
            if (r2 != 0) goto L2e
            r2 = r6
            r5 = r10
            goto L50
        L2e:
            if (r13 == 0) goto L36
            int r11 = r2.getTop()
            if (r7 < r11) goto L3e
        L36:
            if (r13 != 0) goto L40
            int r7 = r2.getBottom()
            if (r8 <= r7) goto L40
        L3e:
            r7 = 1
            goto L41
        L40:
            r7 = 0
        L41:
            if (r5 == 0) goto L48
            if (r10 == 0) goto L50
            if (r7 == 0) goto L50
            goto L4f
        L48:
            if (r10 == 0) goto L4d
            r2 = r6
            r5 = 1
            goto L50
        L4d:
            if (r7 == 0) goto L50
        L4f:
            r2 = r6
        L50:
            int r4 = r4 + 1
            goto Ld
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m7773t(boolean, int, int):android.view.View");
    }

    /* renamed from: u */
    public void m7774u(int i11) {
        if (getChildCount() > 0) {
            this.f6447d.fling(getScrollX(), getScrollY(), 0, i11, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m7747M(true);
        }
    }

    /* renamed from: v */
    public boolean m7775v(int i11) {
        int childCount;
        boolean z11 = i11 == 130;
        int height = getHeight();
        Rect rect = this.f6446c;
        rect.top = 0;
        rect.bottom = height;
        if (z11 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f6446c.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f6446c;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f6446c;
        return m7748N(i11, rect3.top, rect3.bottom);
    }

    /* renamed from: w */
    public final float m7776w(int i11) {
        double dLog = Math.log((Math.abs(i11) * 0.35f) / (this.f6444a * 0.015f));
        float f11 = f6440B;
        return (float) (this.f6444a * 0.015f * Math.exp((f11 / (f11 - 1.0d)) * dLog));
    }

    /* renamed from: x */
    public boolean m7777x(int i11) {
        return this.f6468y.m7688k(i11);
    }

    /* renamed from: y */
    public final boolean m7778y(int i11, int i12) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i12 >= childAt.getTop() - scrollY && i12 < childAt.getBottom() - scrollY && i11 >= childAt.getLeft() && i11 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z */
    public final void m7779z() {
        VelocityTracker velocityTracker = this.f6455l;
        if (velocityTracker == null) {
            this.f6455l = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f6446c = new Rect();
        this.f6451h = true;
        this.f6452i = false;
        this.f6453j = null;
        this.f6454k = false;
        this.f6457n = true;
        this.f6461r = -1;
        this.f6462s = new int[2];
        this.f6463t = new int[2];
        this.f6448e = AbstractC1727d.m7881a(context, attributeSet);
        this.f6449f = AbstractC1727d.m7881a(context, attributeSet);
        this.f6444a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        m7736A();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6442D, i11, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f6467x = new C1704t(this);
        this.f6468y = new C1698q(this);
        setNestedScrollingEnabled(true);
        ViewCompat.m7196A0(this, f6441C);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11) {
        if (getChildCount() <= 0) {
            super.addView(view, i11);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i11, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
