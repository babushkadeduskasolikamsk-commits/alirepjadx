package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.GravityInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p378l0.AbstractC18824j;

/* loaded from: classes3.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: a */
    public boolean f2041a;

    /* renamed from: b */
    public int f2042b;

    /* renamed from: c */
    public int f2043c;

    /* renamed from: d */
    public int f2044d;

    /* renamed from: e */
    public int f2045e;

    /* renamed from: f */
    public int f2046f;

    /* renamed from: g */
    public float f2047g;

    /* renamed from: h */
    public boolean f2048h;

    /* renamed from: i */
    public int[] f2049i;

    /* renamed from: j */
    public int[] f2050j;

    /* renamed from: k */
    public Drawable f2051k;

    /* renamed from: l */
    public int f2052l;

    /* renamed from: m */
    public int f2053m;

    /* renamed from: n */
    public int f2054n;

    /* renamed from: o */
    public int f2055o;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface DividerMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface OrientationMode {
    }

    /* renamed from: androidx.appcompat.widget.LinearLayoutCompat$a */
    public static class C0594a extends LinearLayout.LayoutParams {
        public C0594a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0594a(int i11, int i12) {
            super(i11, i12);
        }

        public C0594a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0594a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m1963g(int r10, int r11) {
        /*
            r9 = this;
            int r0 = r9.getMeasuredWidth()
            r1 = 1073741824(0x40000000, float:2.0)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r1)
            r0 = 0
        Lb:
            if (r0 >= r10) goto L3b
            android.view.View r3 = r9.m1973n(r0)
            int r1 = r3.getVisibility()
            r2 = 8
            if (r1 == r2) goto L36
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r1 = (androidx.appcompat.widget.LinearLayoutCompat.C0594a) r1
            int r2 = r1.width
            r5 = -1
            if (r2 != r5) goto L36
            int r8 = r1.height
            int r2 = r3.getMeasuredHeight()
            r1.height = r2
            r5 = 0
            r7 = 0
            r2 = r9
            r6 = r11
            r2.measureChildWithMargins(r3, r4, r5, r6, r7)
            r1.height = r8
            goto L37
        L36:
            r6 = r11
        L37:
            int r0 = r0 + 1
            r11 = r6
            goto Lb
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m1963g(int, int):void");
    }

    /* renamed from: v */
    private void m1964v(View view, int i11, int i12, int i13, int i14) {
        view.layout(i11, i12, i13 + i11, i14 + i12);
    }

    /* renamed from: b */
    public void m1965b(Canvas canvas) {
        int right;
        int left;
        int i11;
        int virtualChildCount = getVirtualChildCount();
        boolean zM2506b = AbstractC0685z0.m2506b(this);
        for (int i12 = 0; i12 < virtualChildCount; i12++) {
            View viewM1973n = m1973n(i12);
            if (viewM1973n != null && viewM1973n.getVisibility() != 8 && m1974o(i12)) {
                C0594a c0594a = (C0594a) viewM1973n.getLayoutParams();
                m1968e(canvas, zM2506b ? viewM1973n.getRight() + ((LinearLayout.LayoutParams) c0594a).rightMargin : (viewM1973n.getLeft() - ((LinearLayout.LayoutParams) c0594a).leftMargin) - this.f2052l);
            }
        }
        if (m1974o(virtualChildCount)) {
            View viewM1973n2 = m1973n(virtualChildCount - 1);
            if (viewM1973n2 != null) {
                C0594a c0594a2 = (C0594a) viewM1973n2.getLayoutParams();
                if (zM2506b) {
                    left = viewM1973n2.getLeft() - ((LinearLayout.LayoutParams) c0594a2).leftMargin;
                    i11 = this.f2052l;
                    right = left - i11;
                } else {
                    right = viewM1973n2.getRight() + ((LinearLayout.LayoutParams) c0594a2).rightMargin;
                }
            } else if (zM2506b) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i11 = this.f2052l;
                right = left - i11;
            }
            m1968e(canvas, right);
        }
    }

    /* renamed from: c */
    public void m1966c(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i11 = 0; i11 < virtualChildCount; i11++) {
            View viewM1973n = m1973n(i11);
            if (viewM1973n != null && viewM1973n.getVisibility() != 8 && m1974o(i11)) {
                m1967d(canvas, (viewM1973n.getTop() - ((LinearLayout.LayoutParams) ((C0594a) viewM1973n.getLayoutParams())).topMargin) - this.f2053m);
            }
        }
        if (m1974o(virtualChildCount)) {
            View viewM1973n2 = m1973n(virtualChildCount - 1);
            m1967d(canvas, viewM1973n2 == null ? (getHeight() - getPaddingBottom()) - this.f2053m : viewM1973n2.getBottom() + ((LinearLayout.LayoutParams) ((C0594a) viewM1973n2.getLayoutParams())).bottomMargin);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0594a;
    }

    /* renamed from: d */
    public void m1967d(Canvas canvas, int i11) {
        this.f2051k.setBounds(getPaddingLeft() + this.f2055o, i11, (getWidth() - getPaddingRight()) - this.f2055o, this.f2053m + i11);
        this.f2051k.draw(canvas);
    }

    /* renamed from: e */
    public void m1968e(Canvas canvas, int i11) {
        this.f2051k.setBounds(i11, getPaddingTop() + this.f2055o, this.f2052l + i11, (getHeight() - getPaddingBottom()) - this.f2055o);
        this.f2051k.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1969f(int r10, int r11) {
        /*
            r9 = this;
            int r0 = r9.getMeasuredHeight()
            r1 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r1)
            r0 = 0
        Lb:
            if (r0 >= r10) goto L3b
            android.view.View r3 = r9.m1973n(r0)
            int r1 = r3.getVisibility()
            r2 = 8
            if (r1 == r2) goto L36
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r1 = (androidx.appcompat.widget.LinearLayoutCompat.C0594a) r1
            int r2 = r1.height
            r4 = -1
            if (r2 != r4) goto L36
            int r8 = r1.width
            int r2 = r3.getMeasuredWidth()
            r1.width = r2
            r5 = 0
            r7 = 0
            r2 = r9
            r4 = r11
            r2.measureChildWithMargins(r3, r4, r5, r6, r7)
            r1.width = r8
            goto L37
        L36:
            r4 = r11
        L37:
            int r0 = r0 + 1
            r11 = r4
            goto Lb
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m1969f(int, int):void");
    }

    @Override // android.view.View
    public int getBaseline() {
        int i11;
        if (this.f2042b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i12 = this.f2042b;
        if (childCount <= i12) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i12);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f2042b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f2043c;
        if (this.f2044d == 1 && (i11 = this.f2045e & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) != 48) {
            if (i11 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f2046f) / 2;
            } else if (i11 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f2046f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((C0594a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f2042b;
    }

    public Drawable getDividerDrawable() {
        return this.f2051k;
    }

    public int getDividerPadding() {
        return this.f2055o;
    }

    @RestrictTo
    public int getDividerWidth() {
        return this.f2052l;
    }

    @GravityInt
    public int getGravity() {
        return this.f2045e;
    }

    public int getOrientation() {
        return this.f2044d;
    }

    public int getShowDividers() {
        return this.f2054n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f2047g;
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C0594a generateDefaultLayoutParams() {
        int i11 = this.f2044d;
        if (i11 == 0) {
            return new C0594a(-2, -2);
        }
        if (i11 == 1) {
            return new C0594a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public C0594a generateLayoutParams(AttributeSet attributeSet) {
        return new C0594a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public C0594a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0594a ? new C0594a((ViewGroup.MarginLayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0594a((ViewGroup.MarginLayoutParams) layoutParams) : new C0594a(layoutParams);
    }

    /* renamed from: k */
    public int m1970k(View view, int i11) {
        return 0;
    }

    /* renamed from: l */
    public int m1971l(View view) {
        return 0;
    }

    /* renamed from: m */
    public int m1972m(View view) {
        return 0;
    }

    /* renamed from: n */
    public View m1973n(int i11) {
        return getChildAt(i11);
    }

    /* renamed from: o */
    public boolean m1974o(int i11) {
        if (i11 == 0) {
            return (this.f2054n & 1) != 0;
        }
        if (i11 == getChildCount()) {
            return (this.f2054n & 4) != 0;
        }
        if ((this.f2054n & 2) != 0) {
            for (int i12 = i11 - 1; i12 >= 0; i12--) {
                if (getChildAt(i12).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f2051k == null) {
            return;
        }
        if (this.f2044d == 1) {
            m1966c(canvas);
        } else {
            m1965b(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        if (this.f2044d == 1) {
            m1976q(i11, i12, i13, i14);
        } else {
            m1975p(i11, i12, i13, i14);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f2044d == 1) {
            m1980u(i11, i12);
        } else {
            m1978s(i11, i12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1975p(int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m1975p(int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1976q(int r12, int r13, int r14, int r15) {
        /*
            r11 = this;
            int r0 = r11.getPaddingLeft()
            int r14 = r14 - r12
            int r12 = r11.getPaddingRight()
            int r12 = r14 - r12
            int r14 = r14 - r0
            int r1 = r11.getPaddingRight()
            int r14 = r14 - r1
            int r1 = r11.getVirtualChildCount()
            int r2 = r11.f2045e
            r3 = r2 & 112(0x70, float:1.57E-43)
            r4 = 8388615(0x800007, float:1.1754953E-38)
            r2 = r2 & r4
            r4 = 16
            if (r3 == r4) goto L35
            r4 = 80
            if (r3 == r4) goto L2a
            int r13 = r11.getPaddingTop()
            goto L41
        L2a:
            int r3 = r11.getPaddingTop()
            int r3 = r3 + r15
            int r3 = r3 - r13
            int r13 = r11.f2046f
            int r13 = r3 - r13
            goto L41
        L35:
            int r3 = r11.getPaddingTop()
            int r15 = r15 - r13
            int r13 = r11.f2046f
            int r15 = r15 - r13
            int r15 = r15 / 2
            int r13 = r3 + r15
        L41:
            r15 = 0
        L42:
            if (r15 >= r1) goto Lb9
            android.view.View r4 = r11.m1973n(r15)
            r9 = 1
            if (r4 != 0) goto L52
            int r3 = r11.m1979t(r15)
            int r13 = r13 + r3
        L50:
            r3 = r11
            goto Lb7
        L52:
            int r3 = r4.getVisibility()
            r5 = 8
            if (r3 == r5) goto L50
            int r7 = r4.getMeasuredWidth()
            int r8 = r4.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            r10 = r3
            androidx.appcompat.widget.LinearLayoutCompat$a r10 = (androidx.appcompat.widget.LinearLayoutCompat.C0594a) r10
            int r3 = r10.gravity
            if (r3 >= 0) goto L6e
            r3 = r2
        L6e:
            int r5 = r11.getLayoutDirection()
            int r3 = androidx.core.view.AbstractC1676f.m7584b(r3, r5)
            r3 = r3 & 7
            if (r3 == r9) goto L88
            r5 = 5
            if (r3 == r5) goto L82
            int r3 = r10.leftMargin
            int r3 = r3 + r0
        L80:
            r5 = r3
            goto L93
        L82:
            int r3 = r12 - r7
            int r5 = r10.rightMargin
        L86:
            int r3 = r3 - r5
            goto L80
        L88:
            int r3 = r14 - r7
            int r3 = r3 / 2
            int r3 = r3 + r0
            int r5 = r10.leftMargin
            int r3 = r3 + r5
            int r5 = r10.rightMargin
            goto L86
        L93:
            boolean r3 = r11.m1974o(r15)
            if (r3 == 0) goto L9c
            int r3 = r11.f2053m
            int r13 = r13 + r3
        L9c:
            int r3 = r10.topMargin
            int r13 = r13 + r3
            int r3 = r11.m1971l(r4)
            int r6 = r13 + r3
            r3 = r11
            r3.m1964v(r4, r5, r6, r7, r8)
            int r5 = r10.bottomMargin
            int r8 = r8 + r5
            int r5 = r11.m1972m(r4)
            int r8 = r8 + r5
            int r13 = r13 + r8
            int r4 = r11.m1970k(r4, r15)
            int r15 = r15 + r4
        Lb7:
            int r15 = r15 + r9
            goto L42
        Lb9:
            r3 = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m1976q(int, int, int, int):void");
    }

    /* renamed from: r */
    public void m1977r(View view, int i11, int i12, int i13, int i14, int i15) {
        measureChildWithMargins(view, i12, i13, i14, i15);
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0460  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1978s(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 1293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m1978s(int, int):void");
    }

    public void setBaselineAligned(boolean z11) {
        this.f2041a = z11;
    }

    public void setBaselineAlignedChildIndex(int i11) {
        if (i11 >= 0 && i11 < getChildCount()) {
            this.f2042b = i11;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f2051k) {
            return;
        }
        this.f2051k = drawable;
        if (drawable != null) {
            this.f2052l = drawable.getIntrinsicWidth();
            this.f2053m = drawable.getIntrinsicHeight();
        } else {
            this.f2052l = 0;
            this.f2053m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i11) {
        this.f2055o = i11;
    }

    public void setGravity(@GravityInt int i11) {
        if (this.f2045e != i11) {
            if ((8388615 & i11) == 0) {
                i11 |= 8388611;
            }
            if ((i11 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) == 0) {
                i11 |= 48;
            }
            this.f2045e = i11;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i11) {
        int i12 = i11 & 8388615;
        int i13 = this.f2045e;
        if ((8388615 & i13) != i12) {
            this.f2045e = i12 | ((-8388616) & i13);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z11) {
        this.f2048h = z11;
    }

    public void setOrientation(int i11) {
        if (this.f2044d != i11) {
            this.f2044d = i11;
            requestLayout();
        }
    }

    public void setShowDividers(int i11) {
        if (i11 != this.f2054n) {
            requestLayout();
        }
        this.f2054n = i11;
    }

    public void setVerticalGravity(int i11) {
        int i12 = i11 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
        int i13 = this.f2045e;
        if ((i13 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) != i12) {
            this.f2045e = i12 | (i13 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f11) {
        this.f2047g = Math.max(0.0f, f11);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: t */
    public int m1979t(int i11) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015f  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1980u(int r28, int r29) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m1980u(int, int):void");
    }

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2041a = true;
        this.f2042b = -1;
        this.f2043c = 0;
        this.f2045e = 8388659;
        C0663o0 c0663o0M2346v = C0663o0.m2346v(context, attributeSet, AbstractC18824j.f54830k1, i11, 0);
        ViewCompat.m7302y0(this, context, AbstractC18824j.f54830k1, attributeSet, c0663o0M2346v.m2364r(), i11, 0);
        int iM2357k = c0663o0M2346v.m2357k(AbstractC18824j.f54840m1, -1);
        if (iM2357k >= 0) {
            setOrientation(iM2357k);
        }
        int iM2357k2 = c0663o0M2346v.m2357k(AbstractC18824j.f54835l1, -1);
        if (iM2357k2 >= 0) {
            setGravity(iM2357k2);
        }
        boolean zM2347a = c0663o0M2346v.m2347a(AbstractC18824j.f54845n1, true);
        if (!zM2347a) {
            setBaselineAligned(zM2347a);
        }
        this.f2047g = c0663o0M2346v.m2355i(AbstractC18824j.f54855p1, -1.0f);
        this.f2042b = c0663o0M2346v.m2357k(AbstractC18824j.f54850o1, -1);
        this.f2048h = c0663o0M2346v.m2347a(AbstractC18824j.f54870s1, false);
        setDividerDrawable(c0663o0M2346v.m2353g(AbstractC18824j.f54860q1));
        this.f2054n = c0663o0M2346v.m2357k(AbstractC18824j.f54875t1, 0);
        this.f2055o = c0663o0M2346v.m2352f(AbstractC18824j.f54865r1, 0);
        c0663o0M2346v.m2367x();
    }
}
