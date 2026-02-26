package y10;

import android.animation.Animator;

/* renamed from: y10.a */
/* loaded from: classes5.dex */
public class C23103a {

    /* renamed from: a */
    public Animator f68497a;

    /* renamed from: a */
    public void m73083a() {
        Animator animator = this.f68497a;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: b */
    public void m73084b() {
        this.f68497a = null;
    }

    /* renamed from: c */
    public void m73085c(Animator animator) {
        m73083a();
        this.f68497a = animator;
    }
}
