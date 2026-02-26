package com.alibaba.felin.core.progress.horizontal;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Path;

/* renamed from: com.alibaba.felin.core.progress.horizontal.a */
/* loaded from: classes4.dex */
public abstract class AbstractC4332a {

    /* renamed from: a */
    public static final Path f14936a;

    /* renamed from: b */
    public static final Path f14937b;

    /* renamed from: c */
    public static final Path f14938c;

    /* renamed from: d */
    public static final Path f14939d;

    static {
        Path path = new Path();
        f14936a = path;
        path.moveTo(-522.6f, 0.0f);
        path.rCubicTo(48.89972f, 0.0f, 166.02657f, 0.0f, 301.2173f, 0.0f);
        path.rCubicTo(197.58128f, 0.0f, 420.9827f, 0.0f, 420.9827f, 0.0f);
        Path path2 = new Path();
        f14937b = path2;
        path2.moveTo(0.0f, 0.1f);
        path2.lineTo(1.0f, 0.8268492f);
        path2.lineTo(2.0f, 0.1f);
        Path path3 = new Path();
        f14938c = path3;
        path3.moveTo(-197.6f, 0.0f);
        path3.rCubicTo(14.28182f, 0.0f, 85.07782f, 0.0f, 135.54689f, 0.0f);
        path3.rCubicTo(54.26191f, 0.0f, 90.42461f, 0.0f, 168.24332f, 0.0f);
        path3.rCubicTo(144.72154f, 0.0f, 316.40982f, 0.0f, 316.40982f, 0.0f);
        Path path4 = new Path();
        f14939d = path4;
        path4.moveTo(0.0f, 0.1f);
        path4.lineTo(1.0f, 0.5713795f);
        path4.lineTo(2.0f, 0.90995026f);
        path4.lineTo(3.0f, 0.1f);
    }

    /* renamed from: a */
    public static Animator m18248a(Object obj) {
        ObjectAnimator objectAnimatorM18251a = AbstractC4340i.m18251a(obj, "translateX", null, f14936a);
        objectAnimatorM18251a.setDuration(2000L);
        objectAnimatorM18251a.setInterpolator(AbstractC4336e.f14948b);
        objectAnimatorM18251a.setRepeatCount(-1);
        ObjectAnimator objectAnimatorM18251a2 = AbstractC4340i.m18251a(obj, null, "scaleX", f14937b);
        objectAnimatorM18251a2.setDuration(2000L);
        objectAnimatorM18251a2.setInterpolator(AbstractC4335d.f14946b);
        objectAnimatorM18251a2.setRepeatCount(-1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorM18251a, objectAnimatorM18251a2);
        return animatorSet;
    }

    /* renamed from: b */
    public static Animator m18249b(Object obj) {
        ObjectAnimator objectAnimatorM18251a = AbstractC4340i.m18251a(obj, "translateX", null, f14938c);
        objectAnimatorM18251a.setDuration(2000L);
        objectAnimatorM18251a.setInterpolator(AbstractC4338g.f14952b);
        objectAnimatorM18251a.setRepeatCount(-1);
        ObjectAnimator objectAnimatorM18251a2 = AbstractC4340i.m18251a(obj, null, "scaleX", f14939d);
        objectAnimatorM18251a2.setDuration(2000L);
        objectAnimatorM18251a2.setInterpolator(AbstractC4337f.f14950b);
        objectAnimatorM18251a2.setRepeatCount(-1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorM18251a, objectAnimatorM18251a2);
        return animatorSet;
    }
}
