package com.google.android.material.navigation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import l10.AbstractC18834a;
import p598s2.AbstractC21373b;

/* renamed from: com.google.android.material.navigation.b */
/* loaded from: classes5.dex */
public abstract class AbstractC10980b {

    /* renamed from: a */
    public static final int f33871a = Color.alpha(-1728053248);

    /* renamed from: com.google.android.material.navigation.b$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ DrawerLayout f33872a;

        /* renamed from: b */
        public final /* synthetic */ View f33873b;

        public a(DrawerLayout drawerLayout, View view) {
            this.f33872a = drawerLayout;
            this.f33873b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f33872a.m9127e(this.f33873b, false);
            this.f33872a.setScrimColor(-1728053248);
        }
    }

    /* renamed from: b */
    public static Animator.AnimatorListener m39276b(DrawerLayout drawerLayout, View view) {
        return new a(drawerLayout, view);
    }

    /* renamed from: c */
    public static ValueAnimator.AnimatorUpdateListener m39277c(final DrawerLayout drawerLayout) {
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.navigation.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                drawerLayout.setScrimColor(AbstractC21373b.m68586k(-1728053248, AbstractC18834a.m60536c(AbstractC10980b.f33871a, 0, valueAnimator.getAnimatedFraction())));
            }
        };
    }
}
