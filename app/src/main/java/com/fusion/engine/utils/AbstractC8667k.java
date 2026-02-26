package com.fusion.engine.utils;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.internal.Intrinsics;
import p690vy.AbstractC22598d;
import uy.AbstractC22301e;
import uy.C22300d;

/* renamed from: com.fusion.engine.utils.k */
/* loaded from: classes.dex */
public abstract class AbstractC8667k {
    /* renamed from: a */
    public static final void m32814a(GradientDrawable gradientDrawable, Context context, C22300d c22300d) {
        AbstractC22301e.b bVarM71171c;
        AbstractC22301e.b bVarM71169a;
        AbstractC22301e.b bVarM71172d;
        AbstractC22301e.b bVarM71170b;
        Intrinsics.checkNotNullParameter(gradientDrawable, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        float fM32804f = 0.0f;
        float fM32804f2 = (c22300d == null || (bVarM71170b = c22300d.m71170b()) == null) ? 0.0f : AbstractC8661e.m32804f(bVarM71170b, context);
        float fM32804f3 = (c22300d == null || (bVarM71172d = c22300d.m71172d()) == null) ? 0.0f : AbstractC8661e.m32804f(bVarM71172d, context);
        float fM32804f4 = (c22300d == null || (bVarM71169a = c22300d.m71169a()) == null) ? 0.0f : AbstractC8661e.m32804f(bVarM71169a, context);
        if (c22300d != null && (bVarM71171c = c22300d.m71171c()) != null) {
            fM32804f = AbstractC8661e.m32804f(bVarM71171c, context);
        }
        float[] fArr = {fM32804f2, fM32804f2, fM32804f3, fM32804f3, fM32804f, fM32804f, fM32804f4, fM32804f4};
        if (AbstractC22598d.m72002b(fM32804f2, fM32804f3) && AbstractC22598d.m72002b(fM32804f2, fM32804f4) && AbstractC22598d.m72002b(fM32804f2, fM32804f)) {
            gradientDrawable.setCornerRadius(fM32804f4);
        } else {
            gradientDrawable.setCornerRadii(fArr);
        }
    }
}
