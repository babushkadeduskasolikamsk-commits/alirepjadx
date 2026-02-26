package com.alibaba.felin.core.progress.horizontal;

import android.graphics.Path;
import android.view.animation.Interpolator;
import p031b3.AbstractC3280a;

/* renamed from: com.alibaba.felin.core.progress.horizontal.f */
/* loaded from: classes4.dex */
public abstract class AbstractC4337f {

    /* renamed from: a */
    public static final Path f14949a;

    /* renamed from: b */
    public static final Interpolator f14950b;

    static {
        Path path = new Path();
        f14949a = path;
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(0.06834272f, 0.019925667f, 0.19220331f, 0.15855429f, 0.33333334f, 0.3492616f);
        path.cubicTo(0.38410434f, 0.41477913f, 0.5494579f, 0.6813603f, 0.6666667f, 0.68279964f);
        path.cubicTo(0.75258625f, 0.6817962f, 0.73725396f, 0.8788962f, 1.0f, 1.0f);
        f14950b = AbstractC3280a.m14922b(path);
    }
}
