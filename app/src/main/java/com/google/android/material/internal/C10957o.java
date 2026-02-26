package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: com.google.android.material.internal.o */
/* loaded from: classes5.dex */
public class C10957o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final a f33761a;

    /* renamed from: b */
    public final View[] f33762b;

    /* renamed from: com.google.android.material.internal.o$a */
    public interface a {
        /* renamed from: a */
        void mo39143a(ValueAnimator valueAnimator, View view);
    }

    public C10957o(a aVar, View... viewArr) {
        this.f33761a = aVar;
        this.f33762b = viewArr;
    }

    /* renamed from: e */
    public static C10957o m39148e(View... viewArr) {
        return new C10957o(new a() { // from class: com.google.android.material.internal.n
            @Override // com.google.android.material.internal.C10957o.a
            /* renamed from: a */
            public final void mo39143a(ValueAnimator valueAnimator, View view) {
                C10957o.m39150g(valueAnimator, view);
            }
        }, viewArr);
    }

    /* renamed from: f */
    public static C10957o m39149f(View... viewArr) {
        return new C10957o(new a() { // from class: com.google.android.material.internal.m
            @Override // com.google.android.material.internal.C10957o.a
            /* renamed from: a */
            public final void mo39143a(ValueAnimator valueAnimator, View view) {
                C10957o.m39151h(valueAnimator, view);
            }
        }, viewArr);
    }

    /* renamed from: g */
    public static void m39150g(ValueAnimator valueAnimator, View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: h */
    public static void m39151h(ValueAnimator valueAnimator, View view) {
        Float f11 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f11.floatValue());
        view.setScaleY(f11.floatValue());
    }

    /* renamed from: i */
    public static void m39152i(ValueAnimator valueAnimator, View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: j */
    public static void m39153j(ValueAnimator valueAnimator, View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: k */
    public static C10957o m39154k(View... viewArr) {
        return new C10957o(new a() { // from class: com.google.android.material.internal.k
            @Override // com.google.android.material.internal.C10957o.a
            /* renamed from: a */
            public final void mo39143a(ValueAnimator valueAnimator, View view) {
                C10957o.m39152i(valueAnimator, view);
            }
        }, viewArr);
    }

    /* renamed from: l */
    public static C10957o m39155l(View... viewArr) {
        return new C10957o(new a() { // from class: com.google.android.material.internal.l
            @Override // com.google.android.material.internal.C10957o.a
            /* renamed from: a */
            public final void mo39143a(ValueAnimator valueAnimator, View view) {
                C10957o.m39153j(valueAnimator, view);
            }
        }, viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.f33762b) {
            this.f33761a.mo39143a(valueAnimator, view);
        }
    }
}
