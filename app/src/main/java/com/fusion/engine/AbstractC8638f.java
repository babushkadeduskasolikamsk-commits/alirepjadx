package com.fusion.engine;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: com.fusion.engine.f */
/* loaded from: classes4.dex */
public abstract class AbstractC8638f {
    /* renamed from: a */
    public static final void m32740a(FusionContext fusionContext, FusionView view) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        fusionContext.mo32413d(Reflection.getOrCreateKotlinClass(FusionView.class), view);
    }

    /* renamed from: b */
    public static final FusionView m32741b(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32411b = interfaceC8554b.mo32411b(Reflection.getOrCreateKotlinClass(FusionView.class));
        if (objMo32411b != null) {
            return (FusionView) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.fusion.engine.FusionView");
    }

    /* renamed from: c */
    public static final void m32742c(FusionContext fusionContext, FusionView view) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        fusionContext.mo32419k(Reflection.getOrCreateKotlinClass(FusionView.class), view);
    }
}
