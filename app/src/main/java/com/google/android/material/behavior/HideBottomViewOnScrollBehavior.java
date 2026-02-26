package com.google.android.material.behavior;

import a20.AbstractC0078i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k10.AbstractC17635c;
import l10.AbstractC18834a;

/* loaded from: classes5.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC1500c {

    /* renamed from: j */
    public static final int f32776j = AbstractC17635c.f50843L;

    /* renamed from: k */
    public static final int f32777k = AbstractC17635c.f50846O;

    /* renamed from: l */
    public static final int f32778l = AbstractC17635c.f50853V;

    /* renamed from: a */
    public final LinkedHashSet f32779a;

    /* renamed from: b */
    public int f32780b;

    /* renamed from: c */
    public int f32781c;

    /* renamed from: d */
    public TimeInterpolator f32782d;

    /* renamed from: e */
    public TimeInterpolator f32783e;

    /* renamed from: f */
    public int f32784f;

    /* renamed from: g */
    public int f32785g;

    /* renamed from: h */
    public int f32786h;

    /* renamed from: i */
    public ViewPropertyAnimator f32787i;

    @RestrictTo
    public @interface ScrollState {
    }

    /* renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    public class C10793a extends AnimatorListenerAdapter {
        public C10793a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f32787i = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f32779a = new LinkedHashSet();
        this.f32784f = 0;
        this.f32785g = 2;
        this.f32786h = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: E */
    public boolean mo6529E(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11, int i12) {
        return i11 == 2;
    }

    /* renamed from: J */
    public final void m38024J(View view, int i11, long j11, TimeInterpolator timeInterpolator) {
        this.f32787i = view.animate().translationY(i11).setInterpolator(timeInterpolator).setDuration(j11).setListener(new C10793a());
    }

    /* renamed from: K */
    public boolean m38025K() {
        return this.f32785g == 1;
    }

    /* renamed from: L */
    public boolean m38026L() {
        return this.f32785g == 2;
    }

    /* renamed from: M */
    public void m38027M(View view, int i11) {
        this.f32786h = i11;
        if (this.f32785g == 1) {
            view.setTranslationY(this.f32784f + i11);
        }
    }

    /* renamed from: N */
    public void m38028N(View view) {
        m38029O(view, true);
    }

    /* renamed from: O */
    public void m38029O(View view, boolean z11) {
        if (m38025K()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f32787i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m38032R(view, 1);
        int i11 = this.f32784f + this.f32786h;
        if (z11) {
            m38024J(view, i11, this.f32781c, this.f32783e);
        } else {
            view.setTranslationY(i11);
        }
    }

    /* renamed from: P */
    public void m38030P(View view) {
        m38031Q(view, true);
    }

    /* renamed from: Q */
    public void m38031Q(View view, boolean z11) {
        if (m38026L()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f32787i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m38032R(view, 2);
        if (z11) {
            m38024J(view, 0, this.f32780b, this.f32782d);
        } else {
            view.setTranslationY(0);
        }
    }

    /* renamed from: R */
    public final void m38032R(View view, int i11) {
        this.f32785g = i11;
        Iterator it = this.f32779a.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: p */
    public boolean mo6544p(CoordinatorLayout coordinatorLayout, View view, int i11) {
        this.f32784f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f32780b = AbstractC0078i.m217f(view.getContext(), f32776j, 225);
        this.f32781c = AbstractC0078i.m217f(view.getContext(), f32777k, 175);
        Context context = view.getContext();
        int i12 = f32778l;
        this.f32782d = AbstractC0078i.m218g(context, i12, AbstractC18834a.f54916d);
        this.f32783e = AbstractC0078i.m218g(view.getContext(), i12, AbstractC18834a.f54915c);
        return super.mo6544p(coordinatorLayout, view, i11);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: x */
    public void mo6552x(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        if (i12 > 0) {
            m38028N(view);
        } else if (i12 < 0) {
            m38030P(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32779a = new LinkedHashSet();
        this.f32784f = 0;
        this.f32785g = 2;
        this.f32786h = 0;
    }
}
