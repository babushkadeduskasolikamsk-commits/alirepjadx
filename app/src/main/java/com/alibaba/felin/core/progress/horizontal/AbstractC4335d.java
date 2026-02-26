package com.alibaba.felin.core.progress.horizontal;

import android.graphics.Path;
import android.view.animation.Interpolator;
import p031b3.AbstractC3280a;

/* renamed from: com.alibaba.felin.core.progress.horizontal.d */
/* loaded from: classes4.dex */
public abstract class AbstractC4335d {

    /* renamed from: a */
    public static final Path f14945a;

    /* renamed from: b */
    public static final Interpolator f14946b;

    static {
        Path path = new Path();
        f14945a = path;
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.3665f, 0.0f);
        path.cubicTo(0.4725262f, 0.06240991f, 0.6154161f, 0.5f, 0.68325f, 0.5f);
        path.cubicTo(0.7547506f, 0.5f, 0.7572583f, 0.8145101f, 1.0f, 1.0f);
        f14946b = AbstractC3280a.m14922b(path);
    }
}
