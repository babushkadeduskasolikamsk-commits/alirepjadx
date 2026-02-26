package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.search.SearchView;

/* renamed from: com.google.android.material.search.v */
/* loaded from: classes5.dex */
public class C11016v extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ C11015u f34022a;

    public C11016v(C11015u c11015u) {
        this.f34022a = c11015u;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.f34022a.f34003a.m39389s()) {
            this.f34022a.f34003a.m39396z();
        }
        this.f34022a.f34003a.setTransitionState(SearchView.TransitionState.SHOWN);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f34022a.f34005c.setVisibility(0);
        this.f34022a.f34003a.setTransitionState(SearchView.TransitionState.SHOWING);
    }
}
