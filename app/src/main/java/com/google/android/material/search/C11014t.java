package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.search.SearchView;

/* renamed from: com.google.android.material.search.t */
/* loaded from: classes5.dex */
public class C11014t extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ C11015u f34002a;

    public C11014t(C11015u c11015u) {
        this.f34002a = c11015u;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.f34002a.f34003a.m39389s()) {
            this.f34002a.f34003a.m39396z();
        }
        this.f34002a.f34003a.setTransitionState(SearchView.TransitionState.SHOWN);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f34002a.f34005c.setVisibility(0);
        this.f34002a.f34017o.m39351h0();
    }
}
