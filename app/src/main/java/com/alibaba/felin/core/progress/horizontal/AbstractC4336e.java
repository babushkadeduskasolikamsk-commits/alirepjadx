package com.alibaba.felin.core.progress.horizontal;

import android.graphics.Path;
import android.view.animation.Interpolator;
import p031b3.AbstractC3280a;

/* renamed from: com.alibaba.felin.core.progress.horizontal.e */
/* loaded from: classes4.dex */
public abstract class AbstractC4336e {

    /* renamed from: a */
    public static final Path f14947a;

    /* renamed from: b */
    public static final Interpolator f14948b;

    static {
        Path path = new Path();
        f14947a = path;
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.2f, 0.0f);
        path.cubicTo(0.39583334f, 0.0f, 0.47484508f, 0.20679761f, 0.59166664f, 0.41708294f);
        path.cubicTo(0.715161f, 0.6393796f, 0.81625f, 0.9745569f, 1.0f, 1.0f);
        f14948b = AbstractC3280a.m14922b(path);
    }
}
