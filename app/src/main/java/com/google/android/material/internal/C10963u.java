package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* renamed from: com.google.android.material.internal.u */
/* loaded from: classes5.dex */
public final class C10963u {

    /* renamed from: a */
    public final ArrayList f33808a = new ArrayList();

    /* renamed from: b */
    public b f33809b = null;

    /* renamed from: c */
    public ValueAnimator f33810c = null;

    /* renamed from: d */
    public final Animator.AnimatorListener f33811d = new a();

    /* renamed from: com.google.android.material.internal.u$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C10963u c10963u = C10963u.this;
            if (c10963u.f33810c == animator) {
                c10963u.f33810c = null;
            }
        }
    }

    /* renamed from: com.google.android.material.internal.u$b */
    public static class b {

        /* renamed from: a */
        public final int[] f33813a;

        /* renamed from: b */
        public final ValueAnimator f33814b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.f33813a = iArr;
            this.f33814b = valueAnimator;
        }
    }

    /* renamed from: a */
    public void m39218a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f33811d);
        this.f33808a.add(bVar);
    }
}
