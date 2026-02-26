package a20;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import androidx.view.BackEventCompat;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import k10.AbstractC17637e;
import l10.AbstractC18834a;

/* renamed from: a20.g */
/* loaded from: classes5.dex */
public class C0076g extends AbstractC0070a {

    /* renamed from: g */
    public final float f131g;

    /* renamed from: h */
    public final float f132h;

    /* renamed from: i */
    public float f133i;

    /* renamed from: j */
    public Rect f134j;

    /* renamed from: k */
    public Rect f135k;

    /* renamed from: l */
    public Integer f136l;

    /* renamed from: a20.g$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ View f137a;

        public a(View view) {
            this.f137a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = this.f137a;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public C0076g(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f131g = resources.getDimension(AbstractC17637e.f51014u);
        this.f132h = resources.getDimension(AbstractC17637e.f51012t);
    }

    /* renamed from: g */
    public void m190g(View view) {
        if (super.m164b() == null) {
            return;
        }
        AnimatorSet animatorSetM192i = m192i(view);
        View view2 = this.f115b;
        if (view2 instanceof ClippableRoundedCornerLayout) {
            animatorSetM192i.playTogether(m191h((ClippableRoundedCornerLayout) view2));
        }
        animatorSetM192i.setDuration(this.f118e);
        animatorSetM192i.start();
        m200q();
    }

    /* renamed from: h */
    public final ValueAnimator m191h(final ClippableRoundedCornerLayout clippableRoundedCornerLayout) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), m194k());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a20.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                clippableRoundedCornerLayout.m38951e(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        return valueAnimatorOfFloat;
    }

    /* renamed from: i */
    public final AnimatorSet m192i(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f115b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f115b, (Property<View, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.f115b, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.f115b, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new a(view));
        return animatorSet;
    }

    /* renamed from: j */
    public void m193j(long j11, View view) {
        AnimatorSet animatorSetM192i = m192i(view);
        animatorSetM192i.setDuration(j11);
        animatorSetM192i.start();
        m200q();
    }

    /* renamed from: k */
    public int m194k() {
        if (this.f136l == null) {
            this.f136l = Integer.valueOf(m199p() ? m197n() : 0);
        }
        return this.f136l.intValue();
    }

    /* renamed from: l */
    public Rect m195l() {
        return this.f135k;
    }

    /* renamed from: m */
    public Rect m196m() {
        return this.f134j;
    }

    /* renamed from: n */
    public final int m197n() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = this.f115b.getRootWindowInsets()) == null) {
            return 0;
        }
        return Math.max(Math.max(m198o(rootWindowInsets, 0), m198o(rootWindowInsets, 1)), Math.max(m198o(rootWindowInsets, 3), m198o(rootWindowInsets, 2)));
    }

    /* renamed from: o */
    public final int m198o(WindowInsets windowInsets, int i11) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(i11);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return 0;
    }

    /* renamed from: p */
    public final boolean m199p() {
        int[] iArr = new int[2];
        this.f115b.getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    /* renamed from: q */
    public final void m200q() {
        this.f133i = 0.0f;
        this.f134j = null;
        this.f135k = null;
    }

    /* renamed from: r */
    public void m201r(float f11, View view) {
        this.f134j = AbstractC10946e0.m39116c(this.f115b);
        if (view != null) {
            this.f135k = AbstractC10946e0.m39115b(this.f115b, view);
        }
        this.f133i = f11;
    }

    /* renamed from: s */
    public void m202s(BackEventCompat backEventCompat, View view) {
        super.m166d(backEventCompat);
        m201r(backEventCompat.m1122c(), view);
    }

    /* renamed from: t */
    public void m203t(float f11, boolean z11, float f12, float f13) {
        float fM163a = m163a(f11);
        float width = this.f115b.getWidth();
        float height = this.f115b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fM60534a = AbstractC18834a.m60534a(1.0f, 0.9f, fM163a);
        float fM60534a2 = AbstractC18834a.m60534a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - this.f131g), fM163a) * (z11 ? 1 : -1);
        float fMin = Math.min(Math.max(0.0f, ((height - (fM60534a * height)) / 2.0f) - this.f131g), this.f132h);
        float f14 = f12 - this.f133i;
        float fM60534a3 = AbstractC18834a.m60534a(0.0f, fMin, Math.abs(f14) / height) * Math.signum(f14);
        this.f115b.setScaleX(fM60534a);
        this.f115b.setScaleY(fM60534a);
        this.f115b.setTranslationX(fM60534a2);
        this.f115b.setTranslationY(fM60534a3);
        View view = this.f115b;
        if (view instanceof ClippableRoundedCornerLayout) {
            ((ClippableRoundedCornerLayout) view).m38951e(AbstractC18834a.m60534a(m194k(), f13, fM163a));
        }
    }

    /* renamed from: u */
    public void m204u(BackEventCompat backEventCompat, View view, float f11) {
        if (super.m167e(backEventCompat) == null) {
            return;
        }
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
        }
        m203t(backEventCompat.m1120a(), backEventCompat.m1121b() == 0, backEventCompat.m1122c(), f11);
    }
}
