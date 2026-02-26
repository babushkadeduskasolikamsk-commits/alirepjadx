package com.alibaba.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import p422n3.C19370b;

/* loaded from: classes4.dex */
public class FooterBehavior extends CoordinatorLayout.AbstractC1500c {

    /* renamed from: b */
    public static final Interpolator f16350b = new C19370b();

    /* renamed from: a */
    public int f16351a;

    public FooterBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: D */
    public boolean mo6528D(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11) {
        return (i11 & 2) != 0;
    }

    /* renamed from: I */
    public final void m18959I(View view) {
        ViewCompat.m7259e(view).m7633m(view.getHeight()).m7622b(0.0f).m7627g(f16350b).m7626f(200L).m7632l();
    }

    /* renamed from: J */
    public final void m18960J(View view) {
        ViewCompat.m7259e(view).m7633m(0.0f).m7622b(1.0f).m7627g(f16350b).m7626f(200L).m7632l();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: t */
    public void mo6548t(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int[] iArr) {
        if ((i12 > 0 && this.f16351a < 0) || (i12 < 0 && this.f16351a > 0)) {
            view.animate().cancel();
            this.f16351a = 0;
        }
        int i13 = this.f16351a + i12;
        this.f16351a = i13;
        if (i13 > 30) {
            m18959I(view);
        } else if (i13 < 0) {
            m18960J(view);
        }
    }
}
