package com.google.android.material.textfield;

import a20.AbstractC0078i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.ViewCompat;
import k10.AbstractC17635c;
import k10.AbstractC17638f;
import k10.AbstractC17643k;
import kotlin.jvm.internal.LongCompanionObject;
import l10.AbstractC18834a;
import p007a3.AbstractC0081b;
import p007a3.C0105y;

/* renamed from: com.google.android.material.textfield.p */
/* loaded from: classes5.dex */
public class C11092p extends AbstractC11095s {

    /* renamed from: s */
    public static final boolean f34572s = true;

    /* renamed from: e */
    public final int f34573e;

    /* renamed from: f */
    public final int f34574f;

    /* renamed from: g */
    public final TimeInterpolator f34575g;

    /* renamed from: h */
    public AutoCompleteTextView f34576h;

    /* renamed from: i */
    public final View.OnClickListener f34577i;

    /* renamed from: j */
    public final View.OnFocusChangeListener f34578j;

    /* renamed from: k */
    public final AbstractC0081b.b f34579k;

    /* renamed from: l */
    public boolean f34580l;

    /* renamed from: m */
    public boolean f34581m;

    /* renamed from: n */
    public boolean f34582n;

    /* renamed from: o */
    public long f34583o;

    /* renamed from: p */
    public AccessibilityManager f34584p;

    /* renamed from: q */
    public ValueAnimator f34585q;

    /* renamed from: r */
    public ValueAnimator f34586r;

    /* renamed from: com.google.android.material.textfield.p$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C11092p.this.m40216r();
            C11092p.this.f34586r.start();
        }
    }

    public C11092p(C11094r c11094r) {
        super(c11094r);
        this.f34577i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f34568a.m40123J();
            }
        };
        this.f34578j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                C11092p.m40117y(this.f34569a, view, z11);
            }
        };
        this.f34579k = new AbstractC0081b.b() { // from class: com.google.android.material.textfield.n
            @Override // p007a3.AbstractC0081b.b
            public final void onTouchExplorationStateChanged(boolean z11) {
                C11092p.m40115w(this.f34570a, z11);
            }
        };
        this.f34583o = LongCompanionObject.MAX_VALUE;
        this.f34574f = AbstractC0078i.m217f(c11094r.getContext(), AbstractC17635c.f50849R, 67);
        this.f34573e = AbstractC0078i.m217f(c11094r.getContext(), AbstractC17635c.f50849R, 50);
        this.f34575g = AbstractC0078i.m218g(c11094r.getContext(), AbstractC17635c.f50854W, AbstractC18834a.f54913a);
    }

    /* renamed from: A */
    public static /* synthetic */ void m40109A(C11092p c11092p) {
        c11092p.m40124K();
        c11092p.m40121H(false);
    }

    /* renamed from: D */
    public static AutoCompleteTextView m40112D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* renamed from: F */
    private void m40113F() {
        this.f34586r = m40119E(this.f34574f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorM40119E = m40119E(this.f34573e, 1.0f, 0.0f);
        this.f34585q = valueAnimatorM40119E;
        valueAnimatorM40119E.addListener(new a());
    }

    /* renamed from: v */
    public static /* synthetic */ void m40114v(C11092p c11092p) {
        boolean zIsPopupShowing = c11092p.f34576h.isPopupShowing();
        c11092p.m40121H(zIsPopupShowing);
        c11092p.f34581m = zIsPopupShowing;
    }

    /* renamed from: w */
    public static /* synthetic */ void m40115w(C11092p c11092p, boolean z11) {
        AutoCompleteTextView autoCompleteTextView = c11092p.f34576h;
        if (autoCompleteTextView == null || AbstractC11093q.m40134a(autoCompleteTextView)) {
            return;
        }
        ViewCompat.m7220M0(c11092p.f34621d, z11 ? 2 : 1);
    }

    /* renamed from: x */
    public static /* synthetic */ void m40116x(C11092p c11092p, ValueAnimator valueAnimator) {
        c11092p.getClass();
        c11092p.f34621d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: y */
    public static /* synthetic */ void m40117y(C11092p c11092p, View view, boolean z11) {
        c11092p.f34580l = z11;
        c11092p.m40216r();
        if (z11) {
            return;
        }
        c11092p.m40121H(false);
        c11092p.f34581m = false;
    }

    /* renamed from: z */
    public static /* synthetic */ boolean m40118z(C11092p c11092p, View view, MotionEvent motionEvent) {
        c11092p.getClass();
        if (motionEvent.getAction() == 1) {
            if (c11092p.m40120G()) {
                c11092p.f34581m = false;
            }
            c11092p.m40123J();
            c11092p.m40124K();
        }
        return false;
    }

    /* renamed from: E */
    public final ValueAnimator m40119E(int i11, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f34575g);
        valueAnimatorOfFloat.setDuration(i11);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C11092p.m40116x(this.f34565a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* renamed from: G */
    public final boolean m40120G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f34583o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* renamed from: H */
    public final void m40121H(boolean z11) {
        if (this.f34582n != z11) {
            this.f34582n = z11;
            this.f34586r.cancel();
            this.f34585q.start();
        }
    }

    /* renamed from: I */
    public final void m40122I() {
        this.f34576h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C11092p.m40118z(this.f34566a, view, motionEvent);
            }
        });
        if (f34572s) {
            this.f34576h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    C11092p.m40109A(this.f34567a);
                }
            });
        }
        this.f34576h.setThreshold(0);
    }

    /* renamed from: J */
    public final void m40123J() {
        if (this.f34576h == null) {
            return;
        }
        if (m40120G()) {
            this.f34581m = false;
        }
        if (this.f34581m) {
            this.f34581m = false;
            return;
        }
        if (f34572s) {
            m40121H(!this.f34582n);
        } else {
            this.f34582n = !this.f34582n;
            m40216r();
        }
        if (!this.f34582n) {
            this.f34576h.dismissDropDown();
        } else {
            this.f34576h.requestFocus();
            this.f34576h.showDropDown();
        }
    }

    /* renamed from: K */
    public final void m40124K() {
        this.f34581m = true;
        this.f34583o = System.currentTimeMillis();
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: a */
    public void mo40091a(Editable editable) {
        if (this.f34584p.isTouchExplorationEnabled() && AbstractC11093q.m40134a(this.f34576h) && !this.f34621d.hasFocus()) {
            this.f34576h.dismissDropDown();
        }
        this.f34576h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                C11092p.m40114v(this.f34571a);
            }
        });
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: c */
    public int mo40092c() {
        return AbstractC17643k.f51188j;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: d */
    public int mo40093d() {
        return f34572s ? AbstractC17638f.f51034i : AbstractC17638f.f51035j;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: e */
    public View.OnFocusChangeListener mo40094e() {
        return this.f34578j;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: f */
    public View.OnClickListener mo40095f() {
        return this.f34577i;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: h */
    public AbstractC0081b.b mo40125h() {
        return this.f34579k;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: i */
    public boolean mo40126i(int i11) {
        return i11 != 0;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: j */
    public boolean mo40127j() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: k */
    public boolean mo40128k() {
        return this.f34580l;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: l */
    public boolean mo40129l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: m */
    public boolean mo40130m() {
        return this.f34582n;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: n */
    public void mo40097n(EditText editText) {
        this.f34576h = m40112D(editText);
        m40122I();
        this.f34618a.setErrorIconDrawable((Drawable) null);
        if (!AbstractC11093q.m40134a(editText) && this.f34584p.isTouchExplorationEnabled()) {
            ViewCompat.m7220M0(this.f34621d, 2);
        }
        this.f34618a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: o */
    public void mo40131o(View view, C0105y c0105y) {
        if (!AbstractC11093q.m40134a(this.f34576h)) {
            c0105y.m331o0(Spinner.class.getName());
        }
        if (c0105y.m303X()) {
            c0105y.m352z0(null);
        }
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: p */
    public void mo40132p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f34584p.isEnabled() || AbstractC11093q.m40134a(this.f34576h)) {
            return;
        }
        boolean z11 = accessibilityEvent.getEventType() == 32768 && this.f34582n && !this.f34576h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z11) {
            m40123J();
            m40124K();
        }
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: s */
    public void mo40099s() {
        m40113F();
        this.f34584p = (AccessibilityManager) this.f34620c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: t */
    public boolean mo40133t() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: u */
    public void mo40100u() {
        AutoCompleteTextView autoCompleteTextView = this.f34576h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f34572s) {
                this.f34576h.setOnDismissListener(null);
            }
        }
    }
}
