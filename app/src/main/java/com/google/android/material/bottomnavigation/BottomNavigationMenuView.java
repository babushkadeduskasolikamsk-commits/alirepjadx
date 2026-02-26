package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.C0545d;
import androidx.core.view.ViewCompat;
import com.google.android.material.navigation.AbstractC10981c;
import com.google.android.material.navigation.AbstractC10983e;
import com.p125uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.List;
import k10.AbstractC17637e;

@RestrictTo
/* loaded from: classes.dex */
public class BottomNavigationMenuView extends AbstractC10983e {
    private final int activeItemMaxWidth;
    private final int activeItemMinWidth;
    private final int inactiveItemMaxWidth;
    private final int inactiveItemMinWidth;
    private boolean itemHorizontalTranslationEnabled;
    private final List<Integer> tempChildWidths;

    public BottomNavigationMenuView(@NonNull Context context) {
        super(context);
        this.tempChildWidths = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.inactiveItemMaxWidth = resources.getDimensionPixelSize(AbstractC17637e.f50980d);
        this.inactiveItemMinWidth = resources.getDimensionPixelSize(AbstractC17637e.f50982e);
        this.activeItemMaxWidth = resources.getDimensionPixelSize(AbstractC17637e.f50976b);
        this.activeItemMinWidth = resources.getDimensionPixelSize(AbstractC17637e.f50978c);
    }

    @Override // com.google.android.material.navigation.AbstractC10983e
    @NonNull
    public AbstractC10981c createNavigationBarItemView(@NonNull Context context) {
        return new BottomNavigationItemView(context);
    }

    public boolean isItemHorizontalTranslationEnabled() {
        return this.itemHorizontalTranslationEnabled;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        int measuredWidth = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                if (ViewCompat.m7209H(this) == 1) {
                    int i18 = i15 - measuredWidth;
                    childAt.layout(i18 - childAt.getMeasuredWidth(), 0, i18, i16);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i16);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        int i14;
        C0545d menu = getMenu();
        int size = View.MeasureSpec.getSize(i11);
        int size2 = menu.m1705G().size();
        int childCount = getChildCount();
        this.tempChildWidths.clear();
        int size3 = View.MeasureSpec.getSize(i12);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, UCCore.VERIFY_POLICY_QUICK);
        if (isShifting(getLabelVisibilityMode(), size2) && isItemHorizontalTranslationEnabled()) {
            View childAt = getChildAt(getSelectedItemPosition());
            int iMax = this.activeItemMinWidth;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.activeItemMaxWidth, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i15 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.inactiveItemMinWidth * i15), Math.min(iMax, this.activeItemMaxWidth));
            int i16 = size - iMin;
            int iMin2 = Math.min(i16 / (i15 != 0 ? i15 : 1), this.inactiveItemMaxWidth);
            int i17 = i16 - (i15 * iMin2);
            int i18 = 0;
            while (i18 < childCount) {
                if (getChildAt(i18).getVisibility() != 8) {
                    i14 = i18 == getSelectedItemPosition() ? iMin : iMin2;
                    if (i17 > 0) {
                        i14++;
                        i17--;
                    }
                } else {
                    i14 = 0;
                }
                this.tempChildWidths.add(Integer.valueOf(i14));
                i18++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 != 0 ? size2 : 1), this.activeItemMaxWidth);
            int i19 = size - (size2 * iMin3);
            for (int i21 = 0; i21 < childCount; i21++) {
                if (getChildAt(i21).getVisibility() == 8) {
                    i13 = 0;
                } else if (i19 > 0) {
                    i13 = iMin3 + 1;
                    i19--;
                } else {
                    i13 = iMin3;
                }
                this.tempChildWidths.add(Integer.valueOf(i13));
            }
        }
        int measuredWidth = 0;
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt2 = getChildAt(i22);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.tempChildWidths.get(i22).intValue(), UCCore.VERIFY_POLICY_QUICK), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(measuredWidth, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z11) {
        this.itemHorizontalTranslationEnabled = z11;
    }
}
