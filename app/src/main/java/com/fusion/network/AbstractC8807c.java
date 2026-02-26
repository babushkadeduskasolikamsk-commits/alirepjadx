package com.fusion.network;

import com.fusion.FusionContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: com.fusion.network.c */
/* loaded from: classes.dex */
public abstract class AbstractC8807c {
    /* renamed from: a */
    public static final void m33108a(FusionContext fusionContext, InterfaceC8806b service) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        fusionContext.mo32423o(Reflection.getOrCreateKotlinClass(InterfaceC8806b.class), service);
    }
}
