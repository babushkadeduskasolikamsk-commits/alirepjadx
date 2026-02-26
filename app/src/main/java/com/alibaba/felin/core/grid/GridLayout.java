package com.alibaba.felin.core.grid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;

/* loaded from: classes4.dex */
public class GridLayout extends ViewGroup {

    /* renamed from: a */
    public int f14719a;

    /* renamed from: b */
    public int f14720b;

    /* renamed from: c */
    public int f14721c;

    /* renamed from: d */
    public int f14722d;

    /* renamed from: e */
    public int f14723e;

    /* renamed from: f */
    public int f14724f;

    /* renamed from: g */
    public int f14725g;

    /* renamed from: h */
    public Paint f14726h;

    /* renamed from: i */
    public Drawable f14727i;

    /* renamed from: j */
    public int f14728j;

    /* renamed from: k */
    public int f14729k;

    /* renamed from: l */
    public int f14730l;

    /* renamed from: m */
    public int f14731m;

    /* renamed from: n */
    public boolean f14732n;

    /* renamed from: com.alibaba.felin.core.grid.GridLayout$a */
    public static class C4295a extends ViewGroup.MarginLayoutParams {
        public C4295a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C4295a(int i11, int i12) {
            super(i11, i12);
        }

        public C4295a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14719a = -1;
        this.f14723e = 2;
        this.f14724f = 0;
        this.f14725g = 0;
        this.f14731m = 0;
        this.f14732n = true;
    }

    /* renamed from: a */
    public static int m18123a(float f11) {
        int i11 = (int) f11;
        return f11 == ((float) i11) ? i11 : i11 + 1;
    }

    /* renamed from: b */
    public final boolean m18124b(int i11) {
        int i12 = this.f14725g;
        int i13 = this.f14723e;
        int i14 = this.f14721c;
        int i15 = this.f14722d;
        if (i15 != -1) {
            this.f14719a = i15;
        } else if (i14 > 0) {
            this.f14719a = (i11 + i12) / (i14 + i12);
        } else {
            this.f14719a = 2;
        }
        if (this.f14719a <= 0) {
            this.f14719a = 1;
        }
        if (i13 == 0) {
            this.f14720b = i14;
            this.f14725g = i12;
            return false;
        }
        if (i13 == 4) {
            int i16 = this.f14719a;
            int i17 = (i11 - ((i16 - 1) * i12)) / i16;
            if (i14 > i17) {
                i14 = i17;
            }
            this.f14720b = i14;
            this.f14725g = i12;
            return false;
        }
        int i18 = this.f14719a;
        int i19 = (i11 - (i18 * i14)) - ((i18 - 1) * i12);
        boolean z11 = i19 < 0;
        if (i13 == 1) {
            this.f14720b = i14;
            if (i18 > 1) {
                this.f14725g = i12 + (i19 / (i18 - 1));
                return z11;
            }
            this.f14725g = i12 + i19;
            return z11;
        }
        if (i13 == 2) {
            this.f14720b = i14 + (i19 / i18);
            this.f14725g = i12;
            return z11;
        }
        if (i13 != 3) {
            return z11;
        }
        this.f14720b = i14;
        if (i18 > 1) {
            this.f14725g = i12 + (i19 / (i18 + 1));
            return z11;
        }
        this.f14725g = i12 + i19;
        return z11;
    }

    /* renamed from: c */
    public final void m18125c(Canvas canvas) {
        int i11;
        int i12;
        if (this.f14731m != 0) {
            if (this.f14727i == null && this.f14726h == null) {
                return;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int childCount = getChildCount();
            if (childCount > 0) {
                int i13 = this.f14719a;
                int iM18123a = m18123a(childCount / i13);
                int i14 = 0;
                while (i14 < iM18123a) {
                    int i15 = paddingLeft;
                    int i16 = 0;
                    int i17 = 0;
                    while (i16 < i13) {
                        int i18 = (i14 * i13) + i16;
                        if (i18 >= childCount) {
                            break;
                        }
                        View childAt = getChildAt(i18);
                        if (childAt.getVisibility() == 8) {
                            i11 = paddingLeft;
                            i12 = paddingTop;
                        } else {
                            int measuredWidth = childAt.getMeasuredWidth();
                            int measuredHeight = childAt.getMeasuredHeight();
                            if (i17 < measuredHeight) {
                                i17 = measuredHeight;
                            }
                            if (m18132j(i14, i16, iM18123a)) {
                                C4295a c4295a = (C4295a) childAt.getLayoutParams();
                                int top = (childAt.getTop() - ((ViewGroup.MarginLayoutParams) c4295a).topMargin) - this.f14730l;
                                i11 = paddingLeft;
                                if (top < getTop()) {
                                    top = getTop();
                                }
                                m18126d(canvas, top, i15 - ((ViewGroup.MarginLayoutParams) c4295a).leftMargin, measuredWidth);
                            } else {
                                i11 = paddingLeft;
                            }
                            if (i14 == iM18123a - 1 && m18132j(i14, i16, iM18123a)) {
                                C4295a c4295a2 = (C4295a) childAt.getLayoutParams();
                                int bottom = (childAt.getBottom() - ((ViewGroup.MarginLayoutParams) c4295a2).bottomMargin) - this.f14730l;
                                i12 = paddingTop;
                                if (bottom < getBottom() - this.f14730l) {
                                    bottom = getBottom() - this.f14730l;
                                }
                                m18126d(canvas, bottom, i15 - ((ViewGroup.MarginLayoutParams) c4295a2).leftMargin, measuredWidth);
                            } else {
                                i12 = paddingTop;
                            }
                            if (m18131i(i14, i16)) {
                                C4295a c4295a3 = (C4295a) childAt.getLayoutParams();
                                m18127e(canvas, i12 - ((ViewGroup.MarginLayoutParams) c4295a3).topMargin, (childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c4295a3).leftMargin) - this.f14729k, measuredHeight);
                            }
                            if (i16 == i13 - 1 && m18131i(i14, i13)) {
                                C4295a c4295a4 = (C4295a) childAt.getLayoutParams();
                                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c4295a4).rightMargin;
                                int i19 = i12 - ((ViewGroup.MarginLayoutParams) c4295a4).topMargin;
                                if (right >= getWidth() - this.f14729k) {
                                    right = getWidth() - this.f14729k;
                                }
                                m18127e(canvas, i19, right, measuredHeight);
                            }
                            i15 += measuredWidth + this.f14724f;
                        }
                        i16++;
                        paddingLeft = i11;
                        paddingTop = i12;
                    }
                    int i21 = paddingLeft;
                    paddingTop += i17 + this.f14725g;
                    i14++;
                    paddingLeft = i21;
                }
                m18128f(canvas, iM18123a);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4295a;
    }

    /* renamed from: d */
    public final void m18126d(Canvas canvas, int i11, int i12, int i13) {
        this.f14727i.setBounds(i12, i11, i13 + i12 + this.f14729k, this.f14730l + i11);
        this.f14727i.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        m18125c(canvas);
    }

    /* renamed from: e */
    public final void m18127e(Canvas canvas, int i11, int i12, int i13) {
        this.f14727i.setBounds(i12, i11, this.f14729k + i12, i13 + i11 + this.f14730l);
        this.f14727i.draw(canvas);
    }

    /* renamed from: f */
    public final void m18128f(Canvas canvas, int i11) {
        int i12;
        int childCount;
        int childCount2;
        if (!this.f14732n || i11 < 1 || (childCount2 = (childCount = getChildCount()) % (i12 = this.f14719a)) == 0) {
            return;
        }
        View childAt = getChildAt(childCount - 1);
        int paddingLeft = getPaddingLeft();
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i13 = paddingLeft + ((this.f14724f + measuredWidth) * childCount2);
        C4295a c4295a = (C4295a) childAt.getLayoutParams();
        m18127e(canvas, childAt.getTop() - ((ViewGroup.MarginLayoutParams) c4295a).topMargin, (i13 - ((ViewGroup.MarginLayoutParams) c4295a).leftMargin) - this.f14729k, measuredHeight);
        while (childCount2 < i12) {
            m18126d(canvas, (childAt.getTop() - ((ViewGroup.MarginLayoutParams) c4295a).topMargin) - this.f14730l, i13 - ((ViewGroup.MarginLayoutParams) c4295a).leftMargin, measuredWidth);
            i13 += this.f14724f + measuredWidth;
            childCount2++;
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C4295a generateDefaultLayoutParams() {
        return new C4295a(-1, -1);
    }

    public int getColumnWidth() {
        return this.f14720b;
    }

    public int getDividerWidth() {
        return this.f14729k;
    }

    public int getHorizontalSpacing() {
        return this.f14724f;
    }

    public int getNumColumns() {
        return this.f14719a;
    }

    public int getRequestedNumColumns() {
        return this.f14722d;
    }

    public int getShowDividers() {
        return this.f14731m;
    }

    public int getStretchMode() {
        return this.f14723e;
    }

    public int getVerticalSpacing() {
        return this.f14725g;
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C4295a generateLayoutParams(AttributeSet attributeSet) {
        return new C4295a(getContext(), attributeSet);
    }

    /* renamed from: i */
    public final boolean m18131i(int i11, int i12) {
        return i12 == 0 ? (this.f14731m & 1) != 0 : i12 == this.f14719a ? (this.f14731m & 4) != 0 : (this.f14731m & 2) != 0;
    }

    /* renamed from: j */
    public final boolean m18132j(int i11, int i12, int i13) {
        return i11 == 0 ? (this.f14731m & 1) != 0 : i11 == i13 ? (this.f14731m & 4) != 0 : (this.f14731m & 2) != 0;
    }

    /* renamed from: k */
    public final void m18133k() {
        if (getChildCount() > 0) {
            requestLayout();
            invalidate();
        }
    }

    /* renamed from: l */
    public void m18134l(int i11, int i12, int i13) {
        if (this.f14728j == i11) {
            return;
        }
        this.f14728j = i11;
        this.f14727i = new ColorDrawable(this.f14728j);
        this.f14729k = i12;
        this.f14730l = i13;
        setWillNotDraw(false);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        if (childCount > 0) {
            int i15 = this.f14719a;
            int i16 = paddingLeft;
            int i17 = 0;
            int i18 = 0;
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt = getChildAt(i19);
                if (childAt.getVisibility() != 8) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    childAt.layout(i16, paddingTop, i16 + measuredWidth, paddingTop + measuredHeight);
                    if (i17 < measuredHeight) {
                        i17 = measuredHeight;
                    }
                    i16 += measuredWidth + this.f14725g;
                    i18++;
                    if (i18 >= i15) {
                        paddingTop += this.f14724f + i17;
                        i16 = paddingLeft;
                        i18 = 0;
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        boolean z11;
        int i17;
        int i18;
        int paddingLeft;
        int paddingRight;
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode == 0) {
            int i19 = this.f14720b;
            if (i19 > 0) {
                paddingLeft = i19 + getPaddingLeft();
                paddingRight = getPaddingRight();
            } else {
                paddingLeft = getPaddingLeft();
                paddingRight = getPaddingRight();
            }
            size = paddingLeft + paddingRight + getVerticalScrollbarWidth();
        }
        int paddingLeft2 = (size - getPaddingLeft()) - getPaddingRight();
        boolean zM18124b = m18124b(paddingLeft2);
        int childCount = getChildCount();
        if (childCount > 0) {
            int i21 = this.f14719a;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i22 < childCount) {
                View childAt = getChildAt(i22);
                if (childAt.getVisibility() == 8) {
                    i24++;
                    if (i24 <= i21 && i25 != 0) {
                        i23 = i23 + i25 + this.f14725g;
                        i25 = 0;
                    }
                    if (i24 >= i21 || i22 == childCount - 1) {
                        i26++;
                        i16 = size2;
                        i17 = paddingLeft2;
                        z11 = zM18124b;
                        i24 = 0;
                        i25 = 0;
                    } else {
                        i16 = size2;
                        i17 = paddingLeft2;
                        z11 = zM18124b;
                    }
                } else {
                    C4295a c4295aGenerateDefaultLayoutParams = (C4295a) childAt.getLayoutParams();
                    if (c4295aGenerateDefaultLayoutParams == null) {
                        c4295aGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                        childAt.setLayoutParams(c4295aGenerateDefaultLayoutParams);
                    }
                    int i27 = ((ViewGroup.MarginLayoutParams) c4295aGenerateDefaultLayoutParams).width;
                    int i28 = ((ViewGroup.MarginLayoutParams) c4295aGenerateDefaultLayoutParams).height;
                    i16 = size2;
                    z11 = zM18124b;
                    if (this.f14723e == 4 && (((i27 > (i18 = this.f14720b) && childCount > 1) || i27 > paddingLeft2) && i27 > 0)) {
                        if (i28 > 0) {
                            i28 = (int) ((i18 / i27) * i28);
                        }
                        i27 = -1;
                    }
                    i17 = paddingLeft2;
                    childAt.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(this.f14720b, UCCore.VERIFY_POLICY_QUICK), 0, i27), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, i28));
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (i25 < measuredHeight) {
                        i25 = measuredHeight;
                    }
                    i24++;
                    if (i24 >= i21 || i22 == childCount - 1) {
                        i23 += i25;
                        if (i26 > 0) {
                            i23 += this.f14725g;
                        }
                        i26++;
                        i24 = 0;
                        i25 = 0;
                    }
                }
                i22++;
                paddingLeft2 = i17;
                size2 = i16;
                zM18124b = z11;
            }
            i13 = size2;
            i14 = i23;
        } else {
            i13 = size2;
            i14 = 0;
        }
        boolean z12 = zM18124b;
        int paddingTop2 = mode2 == 0 ? getPaddingTop() + getPaddingBottom() + i14 + (getVerticalFadingEdgeLength() * 2) : i13;
        if (mode2 == Integer.MIN_VALUE && paddingTop2 > (paddingTop = getPaddingTop() + getPaddingBottom() + i14 + (getVerticalFadingEdgeLength() * 2))) {
            paddingTop2 = paddingTop;
        }
        if (mode == Integer.MIN_VALUE && (i15 = this.f14722d) != -1 && ((this.f14720b * i15) + ((i15 - 1) * this.f14725g) + getPaddingLeft() + getPaddingRight() > size || z12)) {
            size |= UCExtension.EXTEND_INPUT_TYPE_DIGIT;
        }
        setMeasuredDimension(size, paddingTop2);
    }

    public void setColumnWidth(int i11) {
        if (i11 != this.f14721c) {
            this.f14721c = i11;
            m18133k();
        }
    }

    public void setDividerColor(int i11) {
        float f11 = getResources().getDisplayMetrics().density * 1.0f;
        m18134l(i11, m18123a(f11), m18123a(f11));
    }

    public void setFixLastRowDivider(boolean z11) {
        this.f14732n = z11;
    }

    public void setHorizontalSpacing(int i11) {
        if (i11 != this.f14724f) {
            this.f14724f = i11;
            m18133k();
        }
    }

    public void setNumColumns(int i11) {
        if (i11 != this.f14722d) {
            this.f14722d = i11;
            m18133k();
        }
    }

    public void setShowDividers(int i11) {
        if (i11 != this.f14731m) {
            requestLayout();
        }
        this.f14731m = i11;
    }

    public void setStretchMode(int i11) {
        if (i11 != this.f14723e) {
            this.f14723e = i11;
            m18133k();
        }
    }

    public void setVerticalSpacing(int i11) {
        if (i11 != this.f14725g) {
            this.f14725g = i11;
            m18133k();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C4295a(layoutParams);
    }
}
