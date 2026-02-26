package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import p239g4.AbstractC14734r;
import p239g4.C14727k;

/* renamed from: androidx.transition.b */
/* loaded from: classes.dex */
public class C2832b extends Visibility {

    /* renamed from: androidx.transition.b$a */
    /* loaded from: classes3.dex */
    public class a extends AbstractC2834d {

        /* renamed from: a */
        public final /* synthetic */ View f10236a;

        public a(View view) {
            this.f10236a = view;
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: d */
        public void mo13329d(Transition transition) {
            AbstractC14734r.m51856g(this.f10236a, 1.0f);
            AbstractC14734r.m51850a(this.f10236a);
            transition.mo13292T(this);
        }
    }

    /* renamed from: androidx.transition.b$b */
    /* loaded from: classes3.dex */
    public static class b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final View f10238a;

        /* renamed from: b */
        public boolean f10239b = false;

        public b(View view) {
            this.f10238a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC14734r.m51856g(this.f10238a, 1.0f);
            if (this.f10239b) {
                this.f10238a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.m7245Z(this.f10238a) && this.f10238a.getLayerType() == 0) {
                this.f10239b = true;
                this.f10238a.setLayerType(2, null);
            }
        }
    }

    public C2832b(int i11) {
        m13337n0(i11);
    }

    /* renamed from: p0 */
    public static float m13357p0(C14727k c14727k, float f11) {
        Float f12;
        return (c14727k == null || (f12 = (Float) c14727k.f43592a.get("android:fade:transitionAlpha")) == null) ? f11 : f12.floatValue();
    }

    @Override // androidx.transition.Visibility
    /* renamed from: j0 */
    public Animator mo13333j0(ViewGroup viewGroup, View view, C14727k c14727k, C14727k c14727k2) {
        float fM13357p0 = m13357p0(c14727k, 0.0f);
        return m13358o0(view, fM13357p0 != 1.0f ? fM13357p0 : 0.0f, 1.0f);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: l0 */
    public Animator mo13335l0(ViewGroup viewGroup, View view, C14727k c14727k, C14727k c14727k2) {
        AbstractC14734r.m51854e(view);
        return m13358o0(view, m13357p0(c14727k, 1.0f), 0.0f);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: m */
    public void mo13312m(C14727k c14727k) {
        super.mo13312m(c14727k);
        c14727k.f43592a.put("android:fade:transitionAlpha", Float.valueOf(AbstractC14734r.m51852c(c14727k.f43593b)));
    }

    /* renamed from: o0 */
    public final Animator m13358o0(View view, float f11, float f12) {
        if (f11 == f12) {
            return null;
        }
        AbstractC14734r.m51856g(view, f11);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) AbstractC14734r.f43603b, f12);
        objectAnimatorOfFloat.addListener(new b(view));
        mo13299a(new a(view));
        return objectAnimatorOfFloat;
    }

    public C2832b() {
    }
}
