package com.aliexpress.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes4.dex */
public class AppBarBehavior extends AppBarLayout.Behavior {
    public AppBarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public boolean mo6546r(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f11, float f12, boolean z11) {
        return super.mo6546r(coordinatorLayout, appBarLayout, view, f11, f12, true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public void mo6548t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11, int i12, int[] iArr) {
        super.mo6548t(coordinatorLayout, appBarLayout, view, i11, i12 / 6, iArr);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public void mo6530F(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
        super.mo6530F(coordinatorLayout, appBarLayout, view);
    }
}
