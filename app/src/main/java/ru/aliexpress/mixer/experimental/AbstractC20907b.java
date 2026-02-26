package ru.aliexpress.mixer.experimental;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import g90.AbstractC14799h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: ru.aliexpress.mixer.experimental.b */
/* loaded from: classes3.dex */
public abstract class AbstractC20907b {
    /* renamed from: a */
    public static final void m66952a(FusionContext fusionContext, C20906a context) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        fusionContext.mo32423o(Reflection.getOrCreateKotlinClass(C20906a.class), context);
        AbstractC14799h.m51973b(fusionContext, context);
    }

    /* renamed from: b */
    public static final C20906a m66953b(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32411b = interfaceC8554b.mo32411b(Reflection.getOrCreateKotlinClass(C20906a.class));
        if (objMo32411b != null) {
            return (C20906a) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type ru.aliexpress.mixer.experimental.FusionWidgetContext");
    }

    /* renamed from: c */
    public static final C20906a m66954c(FusionContext fusionContext) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Object objMo32411b = fusionContext.mo32411b(Reflection.getOrCreateKotlinClass(C20906a.class));
        if (objMo32411b != null) {
            return (C20906a) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type ru.aliexpress.mixer.experimental.FusionWidgetContext");
    }
}
