package com.alibaba.felin.core.viewgroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class AutoFitLayout extends ViewGroup {
    public AutoFitLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C4393a generateDefaultLayoutParams() {
        return new C4393a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4393a generateLayoutParams(AttributeSet attributeSet) {
        return new C4393a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C4393a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int childCount = getChildCount();
        if (ViewCompat.m7209H(this) == 1) {
            i15 = childCount - 1;
            i16 = -1;
        } else {
            i15 = 0;
            i16 = 1;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt((i16 * i17) + i15);
            if (childAt.getVisibility() != 8) {
                C4393a c4393a = (C4393a) childAt.getLayoutParams();
                int i18 = paddingLeft + ((ViewGroup.MarginLayoutParams) c4393a).leftMargin;
                int i19 = c4393a.f15293b & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
                int measuredHeight2 = i19 == 16 ? (measuredHeight - childAt.getMeasuredHeight()) >>> 1 : i19 == 80 ? measuredHeight - childAt.getMeasuredHeight() : 0;
                childAt.layout(i18, ((ViewGroup.MarginLayoutParams) c4393a).topMargin + paddingTop + measuredHeight2, childAt.getMeasuredWidth() + i18, ((ViewGroup.MarginLayoutParams) c4393a).topMargin + paddingTop + measuredHeight2 + childAt.getMeasuredHeight());
                paddingLeft = i18 + ((ViewGroup.MarginLayoutParams) c4393a).rightMargin + childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int suggestedMinimumWidth;
        int i13;
        int i14;
        int childCount = getChildCount();
        View view = null;
        int i15 = 0;
        int measuredWidth = 0;
        int iMax = 0;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() == 8) {
                i13 = i11;
                i14 = i12;
            } else {
                C4393a c4393a = (C4393a) childAt.getLayoutParams();
                if (!c4393a.f15292a) {
                    i13 = i11;
                    i14 = i12;
                    measureChildWithMargins(childAt, i13, measuredWidth, i14, 0);
                    measuredWidth += ((ViewGroup.MarginLayoutParams) c4393a).leftMargin + ((ViewGroup.MarginLayoutParams) c4393a).rightMargin + childAt.getMeasuredWidth();
                    iMax = Math.max(((ViewGroup.MarginLayoutParams) c4393a).topMargin + ((ViewGroup.MarginLayoutParams) c4393a).bottomMargin + childAt.getMeasuredHeight(), iMax);
                } else {
                    if (view != null) {
                        throw new IllegalStateException("AutoFitLayout Only Contain One Child which autoFit value True");
                    }
                    i13 = i11;
                    i14 = i12;
                    view = childAt;
                }
            }
            i15++;
            i11 = i13;
            i12 = i14;
        }
        int i16 = i11;
        int i17 = i12;
        if (view != null) {
            int size = View.MeasureSpec.getSize(i16);
            int mode = View.MeasureSpec.getMode(i16);
            C4393a c4393a2 = (C4393a) view.getLayoutParams();
            if (mode == 0) {
                measureChild(view, i16, i17);
            } else {
                measureChild(view, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((size - measuredWidth) - ((ViewGroup.MarginLayoutParams) c4393a2).leftMargin) - ((ViewGroup.MarginLayoutParams) c4393a2).rightMargin), Integer.MIN_VALUE), i17);
            }
            iMax = Math.max(((ViewGroup.MarginLayoutParams) c4393a2).topMargin + ((ViewGroup.MarginLayoutParams) c4393a2).bottomMargin + view.getMeasuredHeight(), iMax);
            suggestedMinimumWidth = Math.max(measuredWidth + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c4393a2).leftMargin + ((ViewGroup.MarginLayoutParams) c4393a2).rightMargin + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth());
        } else {
            suggestedMinimumWidth = childCount == 0 ? getSuggestedMinimumWidth() : measuredWidth + getPaddingLeft() + getPaddingRight();
        }
        setMeasuredDimension(View.resolveSize(suggestedMinimumWidth, i16), View.resolveSize(iMax + getPaddingTop() + getPaddingBottom(), i17));
    }

    /* renamed from: com.alibaba.felin.core.viewgroup.AutoFitLayout$a */
    public static class C4393a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public boolean f15292a;

        /* renamed from: b */
        public int f15293b;

        public C4393a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64762s);
            this.f15293b = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64769t, 17);
            this.f15292a = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64776u, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C4393a(int i11, int i12) {
            super(i11, i12);
        }
    }
}
