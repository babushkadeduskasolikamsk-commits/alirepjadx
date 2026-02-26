package com.google.android.material.search;

import android.animation.Animator;
import android.view.View;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: com.google.android.material.search.b */
/* loaded from: classes5.dex */
public class C10996b {

    /* renamed from: d */
    public Animator f33977d;

    /* renamed from: e */
    public Animator f33978e;

    /* renamed from: a */
    public final Set f33974a = new LinkedHashSet();

    /* renamed from: b */
    public final Set f33975b = new LinkedHashSet();

    /* renamed from: c */
    public final Set f33976c = new LinkedHashSet();

    /* renamed from: f */
    public boolean f33979f = true;

    /* renamed from: g */
    public Animator f33980g = null;

    /* renamed from: a */
    public void m39401a(boolean z11) {
        this.f33979f = z11;
    }

    /* renamed from: b */
    public void m39402b(SearchBar searchBar) {
        Animator animator = this.f33977d;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.f33978e;
        if (animator2 != null) {
            animator2.end();
        }
        View centerView = searchBar.getCenterView();
        if (centerView != null) {
            centerView.setAlpha(0.0f);
        }
    }
}
