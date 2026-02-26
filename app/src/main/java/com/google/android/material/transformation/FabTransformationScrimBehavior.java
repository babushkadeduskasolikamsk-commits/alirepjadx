package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import l10.AbstractC18835b;
import l10.C18841h;

@Deprecated
/* loaded from: classes5.dex */
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c */
    public final C18841h f34758c;

    /* renamed from: d */
    public final C18841h f34759d;

    /* renamed from: com.google.android.material.transformation.FabTransformationScrimBehavior$a */
    public class C11123a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f34760a;

        /* renamed from: b */
        public final /* synthetic */ View f34761b;

        public C11123a(boolean z11, View view) {
            this.f34760a = z11;
            this.f34761b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f34760a) {
                return;
            }
            this.f34761b.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f34760a) {
                this.f34761b.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
        this.f34758c = new C18841h(75L, 150L);
        this.f34759d = new C18841h(0L, 150L);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: H */
    public boolean mo6532H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo6532H(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* renamed from: N */
    public AnimatorSet mo40364N(View view, View view2, boolean z11, boolean z12) {
        ArrayList arrayList = new ArrayList();
        m40382O(view2, z11, z12, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        AbstractC18835b.m60537a(animatorSet, arrayList);
        animatorSet.addListener(new C11123a(z11, view2));
        return animatorSet;
    }

    /* renamed from: O */
    public final void m40382O(View view, boolean z11, boolean z12, List list, List list2) {
        ObjectAnimator objectAnimatorOfFloat;
        C18841h c18841h = z11 ? this.f34758c : this.f34759d;
        if (z11) {
            if (!z12) {
                view.setAlpha(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        c18841h.m60558a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: i */
    public boolean mo6537i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34758c = new C18841h(75L, 150L);
        this.f34759d = new C18841h(0L, 150L);
    }
}
