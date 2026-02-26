package com.google.android.material.textfield;

import a20.AbstractC0078i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import k10.AbstractC17635c;
import k10.AbstractC17638f;
import k10.AbstractC17643k;
import l10.AbstractC18834a;

/* renamed from: com.google.android.material.textfield.f */
/* loaded from: classes5.dex */
public class C11082f extends AbstractC11095s {

    /* renamed from: e */
    public final int f34552e;

    /* renamed from: f */
    public final int f34553f;

    /* renamed from: g */
    public final TimeInterpolator f34554g;

    /* renamed from: h */
    public final TimeInterpolator f34555h;

    /* renamed from: i */
    public EditText f34556i;

    /* renamed from: j */
    public final View.OnClickListener f34557j;

    /* renamed from: k */
    public final View.OnFocusChangeListener f34558k;

    /* renamed from: l */
    public AnimatorSet f34559l;

    /* renamed from: m */
    public ValueAnimator f34560m;

    /* renamed from: com.google.android.material.textfield.f$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C11082f.this.f34619b.m40167a0(true);
        }
    }

    /* renamed from: com.google.android.material.textfield.f$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C11082f.this.f34619b.m40167a0(false);
        }
    }

    public C11082f(C11094r c11094r) {
        super(c11094r);
        this.f34557j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11082f.m40081v(this.f34547a, view);
            }
        };
        this.f34558k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                C11082f c11082f = this.f34548a;
                c11082f.m40086A(c11082f.m40090E());
            }
        };
        this.f34552e = AbstractC0078i.m217f(c11094r.getContext(), AbstractC17635c.f50849R, 100);
        this.f34553f = AbstractC0078i.m217f(c11094r.getContext(), AbstractC17635c.f50849R, 150);
        this.f34554g = AbstractC0078i.m218g(c11094r.getContext(), AbstractC17635c.f50854W, AbstractC18834a.f54913a);
        this.f34555h = AbstractC0078i.m218g(c11094r.getContext(), AbstractC17635c.f50853V, AbstractC18834a.f54916d);
    }

    /* renamed from: v */
    public static /* synthetic */ void m40081v(C11082f c11082f, View view) {
        EditText editText = c11082f.f34556i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        c11082f.m40216r();
    }

    /* renamed from: x */
    public static /* synthetic */ void m40083x(C11082f c11082f, ValueAnimator valueAnimator) {
        c11082f.getClass();
        c11082f.f34621d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: y */
    public static /* synthetic */ void m40084y(C11082f c11082f, ValueAnimator valueAnimator) {
        c11082f.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c11082f.f34621d.setScaleX(fFloatValue);
        c11082f.f34621d.setScaleY(fFloatValue);
    }

    /* renamed from: A */
    public final void m40086A(boolean z11) {
        boolean z12 = this.f34619b.m40146F() == z11;
        if (z11 && !this.f34559l.isRunning()) {
            this.f34560m.cancel();
            this.f34559l.start();
            if (z12) {
                this.f34559l.end();
                return;
            }
            return;
        }
        if (z11) {
            return;
        }
        this.f34559l.cancel();
        this.f34560m.start();
        if (z12) {
            this.f34560m.end();
        }
    }

    /* renamed from: B */
    public final ValueAnimator m40087B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f34554g);
        valueAnimatorOfFloat.setDuration(this.f34552e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C11082f.m40083x(this.f34549a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* renamed from: C */
    public final ValueAnimator m40088C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f34555h);
        valueAnimatorOfFloat.setDuration(this.f34553f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C11082f.m40084y(this.f34551a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* renamed from: D */
    public final void m40089D() {
        ValueAnimator valueAnimatorM40088C = m40088C();
        ValueAnimator valueAnimatorM40087B = m40087B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f34559l = animatorSet;
        animatorSet.playTogether(valueAnimatorM40088C, valueAnimatorM40087B);
        this.f34559l.addListener(new a());
        ValueAnimator valueAnimatorM40087B2 = m40087B(1.0f, 0.0f);
        this.f34560m = valueAnimatorM40087B2;
        valueAnimatorM40087B2.addListener(new b());
    }

    /* renamed from: E */
    public final boolean m40090E() {
        EditText editText = this.f34556i;
        if (editText != null) {
            return (editText.hasFocus() || this.f34621d.hasFocus()) && this.f34556i.getText().length() > 0;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: a */
    public void mo40091a(Editable editable) {
        if (this.f34619b.m40205w() != null) {
            return;
        }
        m40086A(m40090E());
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: c */
    public int mo40092c() {
        return AbstractC17643k.f51186h;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: d */
    public int mo40093d() {
        return AbstractC17638f.f51036k;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: e */
    public View.OnFocusChangeListener mo40094e() {
        return this.f34558k;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: f */
    public View.OnClickListener mo40095f() {
        return this.f34557j;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: g */
    public View.OnFocusChangeListener mo40096g() {
        return this.f34558k;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: n */
    public void mo40097n(EditText editText) {
        this.f34556i = editText;
        this.f34618a.setEndIconVisible(m40090E());
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: q */
    public void mo40098q(boolean z11) {
        if (this.f34619b.m40205w() == null) {
            return;
        }
        m40086A(z11);
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: s */
    public void mo40099s() {
        m40089D();
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: u */
    public void mo40100u() {
        EditText editText = this.f34556i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34550a.m40086A(true);
                }
            });
        }
    }
}
