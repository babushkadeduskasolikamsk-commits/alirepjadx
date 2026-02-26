package a20;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1676f;
import androidx.core.view.ViewCompat;
import androidx.view.BackEventCompat;
import k10.AbstractC17637e;
import l10.AbstractC18834a;
import p422n3.C19370b;

/* renamed from: a20.h */
/* loaded from: classes5.dex */
public class C0077h extends AbstractC0070a {

    /* renamed from: g */
    public final float f139g;

    /* renamed from: h */
    public final float f140h;

    /* renamed from: i */
    public final float f141i;

    /* renamed from: a20.h$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f142a;

        /* renamed from: b */
        public final /* synthetic */ int f143b;

        public a(boolean z11, int i11) {
            this.f142a = z11;
            this.f143b = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C0077h.this.f115b.setTranslationX(0.0f);
            C0077h.this.m210k(0.0f, this.f142a, this.f143b);
        }
    }

    public C0077h(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f139g = resources.getDimension(AbstractC17637e.f51018w);
        this.f140h = resources.getDimension(AbstractC17637e.f51016v);
        this.f141i = resources.getDimension(AbstractC17637e.f51020x);
    }

    /* renamed from: f */
    public void m205f() {
        if (super.m164b() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f115b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f115b, (Property<View, Float>) View.SCALE_Y, 1.0f));
        View view = this.f115b;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i11), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.f118e);
        animatorSet.start();
    }

    /* renamed from: g */
    public final boolean m206g(int i11, int i12) {
        return (AbstractC1676f.m7584b(i11, ViewCompat.m7209H(this.f115b)) & i12) == i12;
    }

    /* renamed from: h */
    public void m207h(BackEventCompat backEventCompat, int i11, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z11 = backEventCompat.m1121b() == 0;
        boolean zM206g = m206g(i11, 3);
        float width = (this.f115b.getWidth() * this.f115b.getScaleX()) + m208i(zM206g);
        View view = this.f115b;
        Property property = View.TRANSLATION_X;
        if (zM206g) {
            width = -width;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, width);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new C19370b());
        objectAnimatorOfFloat.setDuration(AbstractC18834a.m60536c(this.f116c, this.f117d, backEventCompat.m1120a()));
        objectAnimatorOfFloat.addListener(new a(z11, i11));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    /* renamed from: i */
    public final int m208i(boolean z11) {
        ViewGroup.LayoutParams layoutParams = this.f115b.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z11 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    /* renamed from: j */
    public void m209j(BackEventCompat backEventCompat) {
        super.m166d(backEventCompat);
    }

    /* renamed from: k */
    public void m210k(float f11, boolean z11, int i11) {
        float fM163a = m163a(f11);
        boolean zM206g = m206g(i11, 3);
        boolean z12 = z11 == zM206g;
        int width = this.f115b.getWidth();
        int height = this.f115b.getHeight();
        float f12 = width;
        if (f12 > 0.0f) {
            float f13 = height;
            if (f13 <= 0.0f) {
                return;
            }
            float f14 = this.f139g / f12;
            float f15 = this.f140h / f12;
            float f16 = this.f141i / f13;
            View view = this.f115b;
            if (zM206g) {
                f12 = 0.0f;
            }
            view.setPivotX(f12);
            if (!z12) {
                f15 = -f14;
            }
            float fM60534a = AbstractC18834a.m60534a(0.0f, f15, fM163a);
            float f17 = fM60534a + 1.0f;
            this.f115b.setScaleX(f17);
            float fM60534a2 = 1.0f - AbstractC18834a.m60534a(0.0f, f16, fM163a);
            this.f115b.setScaleY(fM60534a2);
            View view2 = this.f115b;
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                    View childAt = viewGroup.getChildAt(i12);
                    childAt.setPivotX(zM206g ? (width - childAt.getRight()) + childAt.getWidth() : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f18 = z12 ? 1.0f - fM60534a : 1.0f;
                    float f19 = fM60534a2 != 0.0f ? (f17 / fM60534a2) * f18 : 1.0f;
                    childAt.setScaleX(f18);
                    childAt.setScaleY(f19);
                }
            }
        }
    }

    /* renamed from: l */
    public void m211l(BackEventCompat backEventCompat, int i11) {
        if (super.m167e(backEventCompat) == null) {
            return;
        }
        m210k(backEventCompat.m1120a(), backEventCompat.m1121b() == 0, i11);
    }
}
