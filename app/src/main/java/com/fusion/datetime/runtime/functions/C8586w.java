package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;
import mw.C19252a;
import p440nw.C19522a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.w */
/* loaded from: classes.dex */
public final class C8586w implements FusionFunction {

    /* renamed from: a */
    public static final C8586w f26633a = new C8586w();

    /* renamed from: b */
    public static final C22840a f26634b = C19252a.f56374d.m61804y();

    /* renamed from: c */
    public static final boolean f26635c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Instant instantM32494m = objM32868b instanceof com.fusion.datetime.runtime.instant.Instant ? ((com.fusion.datetime.runtime.instant.Instant) objM32868b).m32494m() : null;
        if (instantM32494m == null) {
            return null;
        }
        Object objM32868b2 = args.m32868b(1, fusionScope);
        C19522a c19522a = objM32868b2 instanceof C19522a ? (C19522a) objM32868b2 : null;
        return c19522a != null ? com.fusion.datetime.runtime.instant.Instant.m32482a(com.fusion.datetime.runtime.instant.Instant.m32490i(instantM32494m, c19522a.m62554o())) : com.fusion.datetime.runtime.instant.Instant.m32482a(instantM32494m);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26635c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26634b;
    }
}
