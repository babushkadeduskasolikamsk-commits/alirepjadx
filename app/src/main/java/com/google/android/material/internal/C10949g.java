package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: com.google.android.material.internal.g */
/* loaded from: classes5.dex */
public class C10949g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final View f33758a;

    /* renamed from: b */
    public final View f33759b;

    /* renamed from: c */
    public final float[] f33760c = new float[2];

    public C10949g(View view, View view2) {
        this.f33758a = view;
        this.f33759b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        AbstractC10950h.m39137a(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f33760c);
        View view = this.f33758a;
        if (view != null) {
            view.setAlpha(this.f33760c[0]);
        }
        View view2 = this.f33759b;
        if (view2 != null) {
            view2.setAlpha(this.f33760c[1]);
        }
    }
}
