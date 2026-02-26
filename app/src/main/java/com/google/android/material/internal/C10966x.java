package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.Transition;
import java.util.Map;
import p239g4.C14727k;

/* renamed from: com.google.android.material.internal.x */
/* loaded from: classes.dex */
public class C10966x extends Transition {

    /* renamed from: com.google.android.material.internal.x$a */
    /* loaded from: classes5.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f33823a;

        public a(TextView textView) {
            this.f33823a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f33823a.setScaleX(fFloatValue);
            this.f33823a.setScaleY(fFloatValue);
        }
    }

    /* renamed from: h0 */
    private void m39233h0(C14727k c14727k) {
        View view = c14727k.f43593b;
        if (view instanceof TextView) {
            c14727k.f43592a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: h */
    public void mo13309h(C14727k c14727k) {
        m39233h0(c14727k);
    }

    @Override // androidx.transition.Transition
    /* renamed from: m */
    public void mo13312m(C14727k c14727k) {
        m39233h0(c14727k);
    }

    @Override // androidx.transition.Transition
    /* renamed from: q */
    public Animator mo13316q(ViewGroup viewGroup, C14727k c14727k, C14727k c14727k2) {
        if (c14727k == null || c14727k2 == null || !(c14727k.f43593b instanceof TextView)) {
            return null;
        }
        View view = c14727k2.f43593b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map map = c14727k.f43592a;
        Map map2 = c14727k2.f43592a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(textView));
        return valueAnimatorOfFloat;
    }
}
