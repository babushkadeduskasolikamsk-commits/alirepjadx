package ga;

import android.animation.Animator;

/* renamed from: ga.e */
/* loaded from: classes4.dex */
public abstract class AbstractC14804e implements Animator.AnimatorListener {

    /* renamed from: a */
    public boolean f43788a = false;

    /* renamed from: b */
    public boolean f43789b = false;

    /* renamed from: a */
    public boolean m52006a() {
        return this.f43788a && !this.f43789b;
    }

    /* renamed from: b */
    public abstract void mo52005b(Animator animator);

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f43789b = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        mo52005b(animator);
        this.f43788a = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f43789b = false;
        this.f43788a = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }
}
