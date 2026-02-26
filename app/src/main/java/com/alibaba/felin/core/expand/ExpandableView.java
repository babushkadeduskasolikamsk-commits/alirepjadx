package com.alibaba.felin.core.expand;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;

/* loaded from: classes4.dex */
public class ExpandableView extends RelativeLayout {

    /* renamed from: a */
    public float f14675a;

    /* renamed from: b */
    public TextView f14676b;

    /* renamed from: c */
    public RelativeLayout f14677c;

    /* renamed from: d */
    public LinearLayout f14678d;

    /* renamed from: e */
    public ImageView f14679e;

    /* renamed from: f */
    public ImageView f14680f;

    /* renamed from: g */
    public ValueAnimator f14681g;

    /* renamed from: h */
    public RotateAnimation f14682h;

    /* renamed from: i */
    public boolean f14683i;

    /* renamed from: com.alibaba.felin.core.expand.ExpandableView$a */
    public class ViewOnClickListenerC4286a implements View.OnClickListener {
        public ViewOnClickListenerC4286a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ExpandableView.this.f14678d.isShown()) {
                ExpandableView.this.m18092g();
            } else {
                ExpandableView.this.m18093h();
            }
        }
    }

    /* renamed from: com.alibaba.felin.core.expand.ExpandableView$b */
    public class ViewTreeObserverOnPreDrawListenerC4287b implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: com.alibaba.felin.core.expand.ExpandableView$b$a */
        public class a implements Animator.AnimatorListener {
            public a() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ExpandableView.this.f14683i = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ExpandableView.this.f14683i = true;
                ExpandableView.this.requestLayout();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ExpandableView.this.f14683i = false;
            }
        }

        public ViewTreeObserverOnPreDrawListenerC4287b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ExpandableView.this.f14678d.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableView.this.f14678d.setVisibility(8);
            ExpandableView.this.f14678d.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            ExpandableView expandableView = ExpandableView.this;
            expandableView.f14681g = expandableView.m18095j(0, expandableView.f14678d.getMeasuredHeight());
            ExpandableView.this.f14681g.addListener(new a());
            return true;
        }
    }

    /* renamed from: com.alibaba.felin.core.expand.ExpandableView$c */
    public class C4288c implements Animator.AnimatorListener {
        public C4288c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ExpandableView.this.f14678d.setVisibility(8);
            ExpandableView.m18091f(ExpandableView.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: com.alibaba.felin.core.expand.ExpandableView$d */
    public class C4289d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ int f14688a;

        /* renamed from: b */
        public final /* synthetic */ int f14689b;

        public C4289d(int i11, int i12) {
            this.f14688a = i11;
            this.f14689b = i12;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            int i11 = this.f14688a;
            int i12 = this.f14689b;
            if (i11 <= i12) {
                i11 = i12;
            }
            ExpandableView.this.f14678d.setTranslationY(iIntValue - i11);
        }
    }

    /* renamed from: com.alibaba.felin.core.expand.ExpandableView$e */
    public interface InterfaceC4290e {
    }

    public ExpandableView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14683i = false;
        m18094i();
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC4290e m18091f(ExpandableView expandableView) {
        expandableView.getClass();
        return null;
    }

    /* renamed from: g */
    public void m18092g() {
        int height = this.f14678d.getHeight();
        RotateAnimation rotateAnimation = new RotateAnimation(this.f14675a, 0.0f, this.f14680f.getMeasuredWidth() / 2, this.f14680f.getMeasuredHeight() / 2);
        this.f14682h = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f14682h.setRepeatCount(0);
        this.f14682h.setFillAfter(true);
        this.f14682h.setDuration(160L);
        ValueAnimator valueAnimatorM18095j = m18095j(height, 0);
        valueAnimatorM18095j.addListener(new C4288c());
        this.f14680f.startAnimation(this.f14682h);
        valueAnimatorM18095j.start();
    }

    public LinearLayout getContentLayout() {
        return this.f14678d;
    }

    public TextView getTextView() {
        return this.f14676b;
    }

    /* renamed from: h */
    public void m18093h() {
        this.f14678d.setVisibility(0);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, this.f14675a, this.f14680f.getMeasuredWidth() / 2, this.f14680f.getMeasuredHeight() / 2);
        this.f14682h = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f14682h.setRepeatCount(0);
        this.f14682h.setFillAfter(true);
        this.f14682h.setDuration(160L);
        this.f14680f.startAnimation(this.f14682h);
        this.f14681g.start();
    }

    /* renamed from: i */
    public final void m18094i() {
        View.inflate(getContext(), AbstractC21816i.f64448g, this);
        this.f14676b = (TextView) findViewById(AbstractC21814g.f64427n);
        this.f14677c = (RelativeLayout) findViewById(AbstractC21814g.f64423j);
        this.f14678d = (LinearLayout) findViewById(AbstractC21814g.f64424k);
        this.f14679e = (ImageView) findViewById(AbstractC21814g.f64425l);
        this.f14680f = (ImageView) findViewById(AbstractC21814g.f64426m);
        this.f14678d.setVisibility(8);
        this.f14677c.setOnClickListener(new ViewOnClickListenerC4286a());
        this.f14678d.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC4287b());
    }

    /* renamed from: j */
    public final ValueAnimator m18095j(int i11, int i12) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, i12);
        valueAnimatorOfInt.setDuration(160L);
        valueAnimatorOfInt.addUpdateListener(new C4289d(i11, i12));
        return valueAnimatorOfInt;
    }

    public void setExpandListener(InterfaceC4290e interfaceC4290e) {
    }

    public void setVisibleLayoutHeight(int i11) {
        this.f14677c.getLayoutParams().height = i11;
    }
}
