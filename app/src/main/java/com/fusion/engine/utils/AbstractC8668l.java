package com.fusion.engine.utils;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.internal.Intrinsics;
import p690vy.AbstractC22598d;
import uy.InterfaceC22299c;

/* renamed from: com.fusion.engine.utils.l */
/* loaded from: classes4.dex */
public abstract class AbstractC8668l {
    /* renamed from: a */
    public static final int[] m32815a(InterfaceC22299c.c.C23848c c23848c) {
        Intrinsics.checkNotNullParameter(c23848c, "<this>");
        return new int[]{(int) c23848c.m71162e().m71188a(), (int) c23848c.m71161d().m71188a()};
    }

    /* renamed from: b */
    public static final GradientDrawable.Orientation m32816b(InterfaceC22299c.c.C23848c c23848c) {
        Intrinsics.checkNotNullParameter(c23848c, "<this>");
        return AbstractC22598d.m72001a(c23848c.m71162e().m71189b(), c23848c.m71161d().m71189b()) ? c23848c.m71162e().m71190c() <= c23848c.m71161d().m71190c() ? GradientDrawable.Orientation.TOP_BOTTOM : GradientDrawable.Orientation.BOTTOM_TOP : AbstractC22598d.m72001a(c23848c.m71162e().m71190c(), c23848c.m71161d().m71190c()) ? c23848c.m71162e().m71189b() <= c23848c.m71161d().m71189b() ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.RIGHT_LEFT : (c23848c.m71162e().m71189b() >= c23848c.m71161d().m71189b() || c23848c.m71162e().m71190c() >= c23848c.m71161d().m71190c()) ? (c23848c.m71162e().m71189b() >= c23848c.m71161d().m71189b() || c23848c.m71162e().m71190c() <= c23848c.m71161d().m71190c()) ? (c23848c.m71162e().m71189b() <= c23848c.m71161d().m71189b() || c23848c.m71162e().m71190c() >= c23848c.m71161d().m71190c()) ? (c23848c.m71162e().m71189b() <= c23848c.m71161d().m71189b() || c23848c.m71162e().m71190c() <= c23848c.m71161d().m71190c()) ? GradientDrawable.Orientation.TL_BR : GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.TR_BL : GradientDrawable.Orientation.BL_TR : GradientDrawable.Orientation.TL_BR;
    }
}
