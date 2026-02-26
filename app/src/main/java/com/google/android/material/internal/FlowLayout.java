package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.AbstractC1682i;
import androidx.core.view.ViewCompat;
import k10.AbstractC17639g;
import k10.AbstractC17645m;

@RestrictTo
/* loaded from: classes5.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: a */
    public int f33607a;

    /* renamed from: b */
    public int f33608b;

    /* renamed from: c */
    public boolean f33609c;

    /* renamed from: d */
    public int f33610d;

    public FlowLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f33609c = false;
        m38954d(context, attributeSet);
    }

    /* renamed from: a */
    public static int m38952a(int i11, int i12, int i13) {
        return i12 != Integer.MIN_VALUE ? i12 != 1073741824 ? i13 : i11 : Math.min(i13, i11);
    }

    /* renamed from: b */
    public int m38953b(View view) {
        Object tag = view.getTag(AbstractC17639g.f51082i0);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    /* renamed from: c */
    public boolean mo38508c() {
        return this.f33609c;
    }

    /* renamed from: d */
    public final void m38954d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC17645m.f51464P3, 0, 0);
        this.f33607a = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51492R3, 0);
        this.f33608b = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51478Q3, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getItemSpacing() {
        return this.f33608b;
    }

    public int getLineSpacing() {
        return this.f33607a;
    }

    public int getRowCount() {
        return this.f33610d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int iM7611a;
        int iM7612b;
        if (getChildCount() == 0) {
            this.f33610d = 0;
            return;
        }
        this.f33610d = 1;
        boolean z12 = ViewCompat.m7209H(this) == 1;
        int paddingRight = z12 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z12 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i15 = (i13 - i11) - paddingLeft;
        int measuredWidth = paddingRight;
        int i16 = paddingTop;
        for (int i17 = 0; i17 < getChildCount(); i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(AbstractC17639g.f51082i0, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iM7612b = AbstractC1682i.m7612b(marginLayoutParams);
                    iM7611a = AbstractC1682i.m7611a(marginLayoutParams);
                } else {
                    iM7611a = 0;
                    iM7612b = 0;
                }
                int measuredWidth2 = measuredWidth + iM7612b + childAt.getMeasuredWidth();
                if (!this.f33609c && measuredWidth2 > i15) {
                    i16 = this.f33607a + paddingTop;
                    this.f33610d++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(AbstractC17639g.f51082i0, Integer.valueOf(this.f33610d - 1));
                int i18 = measuredWidth + iM7612b;
                int measuredWidth3 = childAt.getMeasuredWidth() + i18;
                int measuredHeight = childAt.getMeasuredHeight() + i16;
                if (z12) {
                    childAt.layout(i15 - measuredWidth3, i16, (i15 - measuredWidth) - iM7612b, measuredHeight);
                } else {
                    childAt.layout(i18, i16, measuredWidth3, measuredHeight);
                }
                measuredWidth += iM7612b + iM7611a + childAt.getMeasuredWidth() + this.f33608b;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        int i14;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i12);
        int i15 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i15 - getPaddingRight();
        int i16 = paddingTop;
        int i17 = 0;
        for (int i18 = 0; i18 < getChildCount(); i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i11, i12);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i13 = marginLayoutParams.leftMargin;
                    i14 = marginLayoutParams.rightMargin;
                } else {
                    i13 = 0;
                    i14 = 0;
                }
                int i19 = paddingLeft2;
                if (paddingLeft2 + i13 + childAt.getMeasuredWidth() <= paddingRight || mo38508c()) {
                    paddingLeft = i19;
                } else {
                    paddingLeft = getPaddingLeft();
                    i16 = this.f33607a + paddingTop;
                }
                int measuredWidth = paddingLeft + i13 + childAt.getMeasuredWidth();
                int measuredHeight = i16 + childAt.getMeasuredHeight();
                if (measuredWidth > i17) {
                    i17 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i13 + i14 + childAt.getMeasuredWidth() + this.f33608b;
                if (i18 == getChildCount() - 1) {
                    i17 += i14;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(m38952a(size, mode, i17 + getPaddingRight()), m38952a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    public void setItemSpacing(int i11) {
        this.f33608b = i11;
    }

    public void setLineSpacing(int i11) {
        this.f33607a = i11;
    }

    public void setSingleLine(boolean z11) {
        this.f33609c = z11;
    }
}
