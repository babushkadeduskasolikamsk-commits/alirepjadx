package a20;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.BackEventCompat;
import k10.AbstractC17637e;
import l10.AbstractC18834a;
import p422n3.C19370b;

/* renamed from: a20.e */
/* loaded from: classes.dex */
public class C0074e extends AbstractC0070a {

    /* renamed from: g */
    public final float f127g;

    /* renamed from: h */
    public final float f128h;

    /* renamed from: a20.e$a */
    /* loaded from: classes5.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C0074e.this.f115b.setTranslationY(0.0f);
            C0074e.this.m187k(0.0f);
        }
    }

    public C0074e(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f127g = resources.getDimension(AbstractC17637e.f51008r);
        this.f128h = resources.getDimension(AbstractC17637e.f51010s);
    }

    /* renamed from: f */
    public void m182f() {
        if (super.m164b() == null) {
            return;
        }
        Animator animatorM183g = m183g();
        animatorM183g.setDuration(this.f118e);
        animatorM183g.start();
    }

    /* renamed from: g */
    public final Animator m183g() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f115b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f115b, (Property<View, Float>) View.SCALE_Y, 1.0f));
        View view = this.f115b;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i11), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new C19370b());
        return animatorSet;
    }

    /* renamed from: h */
    public void m184h(BackEventCompat backEventCompat, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f115b, (Property<View, Float>) View.TRANSLATION_Y, this.f115b.getHeight() * this.f115b.getScaleY());
        objectAnimatorOfFloat.setInterpolator(new C19370b());
        objectAnimatorOfFloat.setDuration(AbstractC18834a.m60536c(this.f116c, this.f117d, backEventCompat.m1120a()));
        objectAnimatorOfFloat.addListener(new a());
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    /* renamed from: i */
    public void m185i(BackEventCompat backEventCompat, Animator.AnimatorListener animatorListener) {
        Animator animatorM183g = m183g();
        animatorM183g.setDuration(AbstractC18834a.m60536c(this.f116c, this.f117d, backEventCompat.m1120a()));
        if (animatorListener != null) {
            animatorM183g.addListener(animatorListener);
        }
        animatorM183g.start();
    }

    /* renamed from: j */
    public void m186j(BackEventCompat backEventCompat) {
        super.m166d(backEventCompat);
    }

    /* renamed from: k */
    public void m187k(float f11) {
        float fM163a = m163a(f11);
        float width = this.f115b.getWidth();
        float height = this.f115b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f12 = this.f127g / width;
        float f13 = this.f128h / height;
        float fM60534a = 1.0f - AbstractC18834a.m60534a(0.0f, f12, fM163a);
        float fM60534a2 = 1.0f - AbstractC18834a.m60534a(0.0f, f13, fM163a);
        this.f115b.setScaleX(fM60534a);
        this.f115b.setPivotY(height);
        this.f115b.setScaleY(fM60534a2);
        View view = this.f115b;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View childAt = viewGroup.getChildAt(i11);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fM60534a2 != 0.0f ? fM60534a / fM60534a2 : 1.0f);
            }
        }
    }

    /* renamed from: l */
    public void m188l(BackEventCompat backEventCompat) {
        if (super.m167e(backEventCompat) == null) {
            return;
        }
        m187k(backEventCompat.m1120a());
    }
}
