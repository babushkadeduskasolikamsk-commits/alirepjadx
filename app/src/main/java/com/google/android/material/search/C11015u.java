package com.google.android.material.search;

import a20.C0076g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC1682i;
import androidx.core.view.ViewCompat;
import androidx.view.BackEventCompat;
import com.google.android.material.internal.AbstractC10938a0;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.C10947f;
import com.google.android.material.internal.C10949g;
import com.google.android.material.internal.C10957o;
import com.google.android.material.internal.C10961s;
import com.google.android.material.internal.C10962t;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import l10.AbstractC18834a;
import p315j$.util.Objects;
import p613t2.AbstractC21672a;

/* renamed from: com.google.android.material.search.u */
/* loaded from: classes5.dex */
public class C11015u {

    /* renamed from: a */
    public final SearchView f34003a;

    /* renamed from: b */
    public final View f34004b;

    /* renamed from: c */
    public final ClippableRoundedCornerLayout f34005c;

    /* renamed from: d */
    public final FrameLayout f34006d;

    /* renamed from: e */
    public final FrameLayout f34007e;

    /* renamed from: f */
    public final Toolbar f34008f;

    /* renamed from: g */
    public final Toolbar f34009g;

    /* renamed from: h */
    public final TextView f34010h;

    /* renamed from: i */
    public final EditText f34011i;

    /* renamed from: j */
    public final ImageButton f34012j;

    /* renamed from: k */
    public final View f34013k;

    /* renamed from: l */
    public final TouchObserverFrameLayout f34014l;

    /* renamed from: m */
    public final C0076g f34015m;

    /* renamed from: n */
    public AnimatorSet f34016n;

    /* renamed from: o */
    public SearchBar f34017o;

    /* renamed from: com.google.android.material.search.u$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C11015u.this.f34005c.setVisibility(8);
            if (!C11015u.this.f34003a.m39389s()) {
                C11015u.this.f34003a.m39386p();
            }
            C11015u.this.f34003a.setTransitionState(SearchView.TransitionState.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C11015u.this.f34003a.setTransitionState(SearchView.TransitionState.HIDING);
        }
    }

    /* renamed from: com.google.android.material.search.u$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C11015u.this.f34005c.setVisibility(8);
            if (!C11015u.this.f34003a.m39389s()) {
                C11015u.this.f34003a.m39386p();
            }
            C11015u.this.f34003a.setTransitionState(SearchView.TransitionState.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C11015u.this.f34003a.setTransitionState(SearchView.TransitionState.HIDING);
        }
    }

    /* renamed from: com.google.android.material.search.u$c */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f34020a;

        public c(boolean z11) {
            this.f34020a = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C11015u.this.m39427P(this.f34020a ? 1.0f : 0.0f);
            C11015u.this.f34005c.m38947a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C11015u.this.m39427P(this.f34020a ? 0.0f : 1.0f);
        }
    }

    public C11015u(SearchView searchView) {
        this.f34003a = searchView;
        this.f34004b = searchView.f33944a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.f33945b;
        this.f34005c = clippableRoundedCornerLayout;
        this.f34006d = searchView.f33948e;
        this.f34007e = searchView.f33949f;
        this.f34008f = searchView.f33950g;
        this.f34009g = searchView.f33951h;
        this.f34010h = searchView.f33952i;
        this.f34011i = searchView.f33953j;
        this.f34012j = searchView.f33954k;
        this.f34013k = searchView.f33955l;
        this.f34014l = searchView.f33956m;
        this.f34015m = new C0076g(clippableRoundedCornerLayout);
    }

    /* renamed from: a */
    public static /* synthetic */ void m39403a(C11015u c11015u) {
        c11015u.f34005c.setTranslationY(r0.getHeight());
        AnimatorSet animatorSetM39421J = c11015u.m39421J(true);
        animatorSetM39421J.addListener(new C11016v(c11015u));
        animatorSetM39421J.start();
    }

    /* renamed from: b */
    public static /* synthetic */ void m39404b(C11015u c11015u, float f11, float f12, Rect rect, ValueAnimator valueAnimator) {
        c11015u.getClass();
        c11015u.f34005c.m38949c(rect, AbstractC18834a.m60534a(f11, f12, valueAnimator.getAnimatedFraction()));
    }

    /* renamed from: d */
    public static /* synthetic */ void m39406d(C11015u c11015u) {
        AnimatorSet animatorSetM39413B = c11015u.m39413B(true);
        animatorSetM39413B.addListener(new C11014t(c11015u));
        animatorSetM39413B.start();
    }

    /* renamed from: A */
    public final Animator m39412A(boolean z11) {
        return m39422K(z11, true, this.f34011i);
    }

    /* renamed from: B */
    public final AnimatorSet m39413B(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.f34016n == null) {
            animatorSet.playTogether(m39448s(z11), m39449t(z11));
        }
        animatorSet.playTogether(m39419H(z11), m39418G(z11), m39450u(z11), m39452w(z11), m39417F(z11), m39455z(z11), m39446q(z11), m39412A(z11), m39420I(z11));
        animatorSet.addListener(new c(z11));
        return animatorSet;
    }

    /* renamed from: C */
    public final int m39414C(View view) {
        int iM7611a = AbstractC1682i.m7611a((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        return AbstractC10946e0.m39128o(this.f34017o) ? this.f34017o.getLeft() - iM7611a : (this.f34017o.getRight() - this.f34003a.getWidth()) + iM7611a;
    }

    /* renamed from: D */
    public final int m39415D(View view) {
        int iM7612b = AbstractC1682i.m7612b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        int iM7221N = ViewCompat.m7221N(this.f34017o);
        return AbstractC10946e0.m39128o(this.f34017o) ? ((this.f34017o.getWidth() - this.f34017o.getRight()) + iM7612b) - iM7221N : (this.f34017o.getLeft() - iM7612b) + iM7221N;
    }

    /* renamed from: E */
    public final int m39416E() {
        return ((this.f34017o.getTop() + this.f34017o.getBottom()) / 2) - ((this.f34007e.getTop() + this.f34007e.getBottom()) / 2);
    }

    /* renamed from: F */
    public final Animator m39417F(boolean z11) {
        return m39422K(z11, false, this.f34006d);
    }

    /* renamed from: G */
    public final Animator m39418G(boolean z11) {
        Rect rectM196m = this.f34015m.m196m();
        Rect rectM195l = this.f34015m.m195l();
        if (rectM196m == null) {
            rectM196m = AbstractC10946e0.m39116c(this.f34003a);
        }
        if (rectM195l == null) {
            rectM195l = AbstractC10946e0.m39115b(this.f34005c, this.f34017o);
        }
        final Rect rect = new Rect(rectM195l);
        final float cornerSize = this.f34017o.getCornerSize();
        final float fMax = Math.max(this.f34005c.getCornerRadius(), this.f34015m.m194k());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C10961s(rect), rectM195l, rectM196m);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C11015u.m39404b(this.f33993a, cornerSize, fMax, rect, valueAnimator);
            }
        });
        valueAnimatorOfObject.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfObject.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54914b));
        return valueAnimatorOfObject;
    }

    /* renamed from: H */
    public final Animator m39419H(boolean z11) {
        TimeInterpolator timeInterpolator = z11 ? AbstractC18834a.f54913a : AbstractC18834a.f54914b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C10962t.m39217a(z11, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(C10957o.m39148e(this.f34004b));
        return valueAnimatorOfFloat;
    }

    /* renamed from: I */
    public final Animator m39420I(boolean z11) {
        return m39422K(z11, true, this.f34010h);
    }

    /* renamed from: J */
    public final AnimatorSet m39421J(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m39423L());
        m39440k(animatorSet);
        animatorSet.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54914b));
        animatorSet.setDuration(z11 ? 350L : 300L);
        return animatorSet;
    }

    /* renamed from: K */
    public final Animator m39422K(boolean z11, boolean z12, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z12 ? m39415D(view) : m39414C(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(C10957o.m39154k(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m39416E(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(C10957o.m39155l(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z11 ? 300L : 250L);
        animatorSet.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54914b));
        return animatorSet;
    }

    /* renamed from: L */
    public final Animator m39423L() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f34005c.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(C10957o.m39155l(this.f34005c));
        return valueAnimatorOfFloat;
    }

    /* renamed from: M */
    public AnimatorSet m39424M() {
        return this.f34017o != null ? m39434W() : m39435X();
    }

    /* renamed from: N */
    public BackEventCompat m39425N() {
        return this.f34015m.m165c();
    }

    /* renamed from: O */
    public final void m39426O(float f11) {
        ActionMenuView actionMenuViewM39000a;
        if (!this.f34003a.m39392v() || (actionMenuViewM39000a = AbstractC10938a0.m39000a(this.f34008f)) == null) {
            return;
        }
        actionMenuViewM39000a.setAlpha(f11);
    }

    /* renamed from: P */
    public final void m39427P(float f11) {
        this.f34012j.setAlpha(f11);
        this.f34013k.setAlpha(f11);
        this.f34014l.setAlpha(f11);
        m39426O(f11);
    }

    /* renamed from: Q */
    public final void m39428Q(Drawable drawable) {
        if (drawable instanceof DrawerArrowDrawable) {
            ((DrawerArrowDrawable) drawable).setProgress(1.0f);
        }
        if (drawable instanceof C10947f) {
            ((C10947f) drawable).setProgress(1.0f);
        }
    }

    /* renamed from: R */
    public final void m39429R(Toolbar toolbar) {
        ActionMenuView actionMenuViewM39000a = AbstractC10938a0.m39000a(toolbar);
        if (actionMenuViewM39000a != null) {
            for (int i11 = 0; i11 < actionMenuViewM39000a.getChildCount(); i11++) {
                View childAt = actionMenuViewM39000a.getChildAt(i11);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    /* renamed from: S */
    public void m39430S(SearchBar searchBar) {
        this.f34017o = searchBar;
    }

    /* renamed from: T */
    public final void m39431T() {
        Menu menu = this.f34009g.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.f34017o.getMenuResId() == -1 || !this.f34003a.m39392v()) {
            this.f34009g.setVisibility(8);
            return;
        }
        this.f34009g.mo2130x(this.f34017o.getMenuResId());
        m39429R(this.f34009g);
        this.f34009g.setVisibility(0);
    }

    /* renamed from: U */
    public void m39432U() {
        if (this.f34017o != null) {
            m39436Y();
        } else {
            m39437Z();
        }
    }

    /* renamed from: V */
    public void m39433V(BackEventCompat backEventCompat) {
        this.f34015m.m202s(backEventCompat, this.f34017o);
    }

    /* renamed from: W */
    public final AnimatorSet m39434W() {
        if (this.f34003a.m39389s()) {
            this.f34003a.m39386p();
        }
        AnimatorSet animatorSetM39413B = m39413B(false);
        animatorSetM39413B.addListener(new a());
        animatorSetM39413B.start();
        return animatorSetM39413B;
    }

    /* renamed from: X */
    public final AnimatorSet m39435X() {
        if (this.f34003a.m39389s()) {
            this.f34003a.m39386p();
        }
        AnimatorSet animatorSetM39421J = m39421J(false);
        animatorSetM39421J.addListener(new b());
        animatorSetM39421J.start();
        return animatorSetM39421J;
    }

    /* renamed from: Y */
    public final void m39436Y() {
        if (this.f34003a.m39389s()) {
            this.f34003a.m39396z();
        }
        this.f34003a.setTransitionState(SearchView.TransitionState.SHOWING);
        m39431T();
        this.f34011i.setText(this.f34017o.getText());
        EditText editText = this.f34011i;
        editText.setSelection(editText.getText().length());
        this.f34005c.setVisibility(4);
        this.f34005c.post(new Runnable() { // from class: com.google.android.material.search.q
            @Override // java.lang.Runnable
            public final void run() {
                C11015u.m39406d(this.f33999a);
            }
        });
    }

    /* renamed from: Z */
    public final void m39437Z() {
        if (this.f34003a.m39389s()) {
            final SearchView searchView = this.f34003a;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new Runnable() { // from class: com.google.android.material.search.r
                @Override // java.lang.Runnable
                public final void run() {
                    searchView.m39396z();
                }
            }, 150L);
        }
        this.f34005c.setVisibility(4);
        this.f34005c.post(new Runnable() { // from class: com.google.android.material.search.s
            @Override // java.lang.Runnable
            public final void run() {
                C11015u.m39403a(this.f34001a);
            }
        });
    }

    /* renamed from: a0 */
    public void m39438a0(BackEventCompat backEventCompat) {
        if (backEventCompat.m1120a() <= 0.0f) {
            return;
        }
        C0076g c0076g = this.f34015m;
        SearchBar searchBar = this.f34017o;
        c0076g.m204u(backEventCompat, searchBar, searchBar.getCornerSize());
        AnimatorSet animatorSet = this.f34016n;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (backEventCompat.m1120a() * this.f34016n.getDuration()));
            return;
        }
        if (this.f34003a.m39389s()) {
            this.f34003a.m39386p();
        }
        if (this.f34003a.m39390t()) {
            AnimatorSet animatorSetM39448s = m39448s(false);
            this.f34016n = animatorSetM39448s;
            animatorSetM39448s.start();
            this.f34016n.pause();
        }
    }

    /* renamed from: j */
    public final void m39439j(AnimatorSet animatorSet) {
        ActionMenuView actionMenuViewM39000a = AbstractC10938a0.m39000a(this.f34008f);
        if (actionMenuViewM39000a == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m39414C(actionMenuViewM39000a), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(C10957o.m39154k(actionMenuViewM39000a));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m39416E(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(C10957o.m39155l(actionMenuViewM39000a));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    /* renamed from: k */
    public final void m39440k(AnimatorSet animatorSet) {
        ImageButton imageButtonM39003d = AbstractC10938a0.m39003d(this.f34008f);
        if (imageButtonM39003d == null) {
            return;
        }
        Drawable drawableM69446q = AbstractC21672a.m69446q(imageButtonM39003d.getDrawable());
        if (!this.f34003a.m39390t()) {
            m39428Q(drawableM69446q);
        } else {
            m39442m(animatorSet, drawableM69446q);
            m39443n(animatorSet, drawableM69446q);
        }
    }

    /* renamed from: l */
    public final void m39441l(AnimatorSet animatorSet) {
        ImageButton imageButtonM39003d = AbstractC10938a0.m39003d(this.f34008f);
        if (imageButtonM39003d == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m39415D(imageButtonM39003d), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(C10957o.m39154k(imageButtonM39003d));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m39416E(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(C10957o.m39155l(imageButtonM39003d));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    /* renamed from: m */
    public final void m39442m(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof DrawerArrowDrawable) {
            final DrawerArrowDrawable drawerArrowDrawable = (DrawerArrowDrawable) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.o
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    drawerArrowDrawable.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    /* renamed from: n */
    public final void m39443n(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof C10947f) {
            final C10947f c10947f = (C10947f) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.p
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    c10947f.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    /* renamed from: o */
    public void m39444o() {
        this.f34015m.m190g(this.f34017o);
        AnimatorSet animatorSet = this.f34016n;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.f34016n = null;
    }

    /* renamed from: p */
    public void m39445p() {
        this.f34015m.m193j(m39424M().getTotalDuration(), this.f34017o);
        if (this.f34016n != null) {
            m39449t(false).start();
            this.f34016n.resume();
        }
        this.f34016n = null;
    }

    /* renamed from: q */
    public final Animator m39446q(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54914b));
        if (this.f34003a.m39392v()) {
            valueAnimatorOfFloat.addUpdateListener(new C10949g(AbstractC10938a0.m39000a(this.f34009g), AbstractC10938a0.m39000a(this.f34008f)));
        }
        return valueAnimatorOfFloat;
    }

    /* renamed from: r */
    public C0076g m39447r() {
        return this.f34015m;
    }

    /* renamed from: s */
    public final AnimatorSet m39448s(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        m39440k(animatorSet);
        animatorSet.setDuration(z11 ? 300L : 250L);
        animatorSet.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54914b));
        return animatorSet;
    }

    /* renamed from: t */
    public final AnimatorSet m39449t(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        m39441l(animatorSet);
        m39439j(animatorSet);
        animatorSet.setDuration(z11 ? 300L : 250L);
        animatorSet.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54914b));
        return animatorSet;
    }

    /* renamed from: u */
    public final Animator m39450u(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 50L : 42L);
        valueAnimatorOfFloat.setStartDelay(z11 ? 250L : 0L);
        valueAnimatorOfFloat.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54913a));
        valueAnimatorOfFloat.addUpdateListener(C10957o.m39148e(this.f34012j));
        return valueAnimatorOfFloat;
    }

    /* renamed from: v */
    public final Animator m39451v(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 150L : 83L);
        valueAnimatorOfFloat.setStartDelay(z11 ? 75L : 0L);
        valueAnimatorOfFloat.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54913a));
        valueAnimatorOfFloat.addUpdateListener(C10957o.m39148e(this.f34013k, this.f34014l));
        return valueAnimatorOfFloat;
    }

    /* renamed from: w */
    public final Animator m39452w(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m39451v(z11), m39454y(z11), m39453x(z11));
        return animatorSet;
    }

    /* renamed from: x */
    public final Animator m39453x(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54914b));
        valueAnimatorOfFloat.addUpdateListener(C10957o.m39149f(this.f34014l));
        return valueAnimatorOfFloat;
    }

    /* renamed from: y */
    public final Animator m39454y(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.f34014l.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C10962t.m39217a(z11, AbstractC18834a.f54914b));
        valueAnimatorOfFloat.addUpdateListener(C10957o.m39155l(this.f34013k));
        return valueAnimatorOfFloat;
    }

    /* renamed from: z */
    public final Animator m39455z(boolean z11) {
        return m39422K(z11, false, this.f34009g);
    }
}
