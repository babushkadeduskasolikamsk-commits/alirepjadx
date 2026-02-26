package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

@Deprecated
/* loaded from: classes5.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: b */
    public AnimatorSet f34744b;

    /* renamed from: com.google.android.material.transformation.ExpandableTransformationBehavior$a */
    public class C11120a extends AnimatorListenerAdapter {
        public C11120a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ExpandableTransformationBehavior.this.f34744b = null;
        }
    }

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: L */
    public boolean mo40362L(View view, View view2, boolean z11, boolean z12) {
        AnimatorSet animatorSet = this.f34744b;
        boolean z13 = animatorSet != null;
        if (z13) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetMo40364N = mo40364N(view, view2, z11, z13);
        this.f34744b = animatorSetMo40364N;
        animatorSetMo40364N.addListener(new C11120a());
        this.f34744b.start();
        if (!z12) {
            this.f34744b.end();
        }
        return true;
    }

    /* renamed from: N */
    public abstract AnimatorSet mo40364N(View view, View view2, boolean z11, boolean z12);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
