package p239g4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: g4.a */
/* loaded from: classes3.dex */
public abstract class AbstractC14717a {
    /* renamed from: a */
    public static void m51831a(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        animator.addPauseListener(animatorListenerAdapter);
    }

    /* renamed from: b */
    public static void m51832b(Animator animator) {
        animator.pause();
    }

    /* renamed from: c */
    public static void m51833c(Animator animator) {
        animator.resume();
    }
}
