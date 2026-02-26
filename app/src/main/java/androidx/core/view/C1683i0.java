package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* renamed from: androidx.core.view.i0 */
/* loaded from: classes.dex */
public final class C1683i0 {

    /* renamed from: a */
    public final WeakReference f6406a;

    /* renamed from: b */
    public Runnable f6407b = null;

    /* renamed from: c */
    public Runnable f6408c = null;

    /* renamed from: d */
    public int f6409d = -1;

    /* renamed from: androidx.core.view.i0$a */
    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC1685j0 f6410a;

        /* renamed from: b */
        public final /* synthetic */ View f6411b;

        public a(InterfaceC1685j0 interfaceC1685j0, View view) {
            this.f6410a = interfaceC1685j0;
            this.f6411b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6410a.mo2147a(this.f6411b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f6410a.mo1474b(this.f6411b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f6410a.mo1475c(this.f6411b);
        }
    }

    /* renamed from: androidx.core.view.i0$b */
    /* loaded from: classes3.dex */
    public static class b {
        /* renamed from: a */
        public static ViewPropertyAnimator m7635a(ViewPropertyAnimator viewPropertyAnimator) {
            return viewPropertyAnimator.withLayer();
        }
    }

    /* renamed from: androidx.core.view.i0$c */
    /* loaded from: classes3.dex */
    public static class c {
        /* renamed from: a */
        public static ViewPropertyAnimator m7636a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    public C1683i0(View view) {
        this.f6406a = new WeakReference(view);
    }

    /* renamed from: b */
    public C1683i0 m7622b(float f11) {
        View view = (View) this.f6406a.get();
        if (view != null) {
            view.animate().alpha(f11);
        }
        return this;
    }

    /* renamed from: c */
    public void m7623c() {
        View view = (View) this.f6406a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: d */
    public long m7624d() {
        View view = (View) this.f6406a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* renamed from: e */
    public C1683i0 m7625e(float f11) {
        View view = (View) this.f6406a.get();
        if (view != null) {
            view.animate().rotationX(f11);
        }
        return this;
    }

    /* renamed from: f */
    public C1683i0 m7626f(long j11) {
        View view = (View) this.f6406a.get();
        if (view != null) {
            view.animate().setDuration(j11);
        }
        return this;
    }

    /* renamed from: g */
    public C1683i0 m7627g(Interpolator interpolator) {
        View view = (View) this.f6406a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: h */
    public C1683i0 m7628h(InterfaceC1685j0 interfaceC1685j0) {
        View view = (View) this.f6406a.get();
        if (view != null) {
            m7629i(view, interfaceC1685j0);
        }
        return this;
    }

    /* renamed from: i */
    public final void m7629i(View view, InterfaceC1685j0 interfaceC1685j0) {
        if (interfaceC1685j0 != null) {
            view.animate().setListener(new a(interfaceC1685j0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: j */
    public C1683i0 m7630j(long j11) {
        View view = (View) this.f6406a.get();
        if (view != null) {
            view.animate().setStartDelay(j11);
        }
        return this;
    }

    /* renamed from: k */
    public C1683i0 m7631k(final InterfaceC1689l0 interfaceC1689l0) {
        final View view = (View) this.f6406a.get();
        if (view != null) {
            c.m7636a(view.animate(), interfaceC1689l0 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.h0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    interfaceC1689l0.mo1615a(view);
                }
            } : null);
        }
        return this;
    }

    /* renamed from: l */
    public void m7632l() {
        View view = (View) this.f6406a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* renamed from: m */
    public C1683i0 m7633m(float f11) {
        View view = (View) this.f6406a.get();
        if (view != null) {
            view.animate().translationY(f11);
        }
        return this;
    }

    /* renamed from: n */
    public C1683i0 m7634n() {
        View view = (View) this.f6406a.get();
        if (view != null) {
            b.m7635a(view.animate());
        }
        return this;
    }
}
