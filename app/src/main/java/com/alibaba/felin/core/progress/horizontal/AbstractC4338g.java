package com.alibaba.felin.core.progress.horizontal;

import android.graphics.Path;
import android.view.animation.Interpolator;
import p031b3.AbstractC3280a;

/* renamed from: com.alibaba.felin.core.progress.horizontal.g */
/* loaded from: classes4.dex */
public abstract class AbstractC4338g {

    /* renamed from: a */
    public static final Path f14951a;

    /* renamed from: b */
    public static final Interpolator f14952b;

    static {
        Path path = new Path();
        f14951a = path;
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(0.0375f, 0.0f, 0.12876461f, 0.0895381f, 0.25f, 0.21855351f);
        path.cubicTo(0.32241032f, 0.2956106f, 0.43666667f, 0.41759142f, 0.48333332f, 0.48982617f);
        path.cubicTo(0.69f, 0.80972296f, 0.79333335f, 0.95001614f, 1.0f, 1.0f);
        f14952b = AbstractC3280a.m14922b(path);
    }
}
