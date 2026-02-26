package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;
import kw.AbstractC18807q;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.r */
/* loaded from: classes.dex */
public final class C8581r implements FusionFunction {

    /* renamed from: a */
    public static final C8581r f26618a = new C8581r();

    /* renamed from: b */
    public static final C22840a f26619b = C19252a.f56374d.m61799t();

    /* renamed from: c */
    public static final boolean f26620c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Instant instantM32494m = objM32868b instanceof com.fusion.datetime.runtime.instant.Instant ? ((com.fusion.datetime.runtime.instant.Instant) objM32868b).m32494m() : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Long lM60512g = objM32868b2 != null ? AbstractC18807q.m60512g(objM32868b2) : null;
        if (instantM32494m != null && lM60512g != null) {
            long jLongValue = lM60512g.longValue();
            if (jLongValue == 0) {
                return Long.valueOf(com.fusion.datetime.runtime.instant.Instant.m32485d(instantM32494m));
            }
            if (jLongValue == 1) {
                return Long.valueOf(com.fusion.datetime.runtime.instant.Instant.m32486e(instantM32494m));
            }
            if (jLongValue == 2) {
                return Long.valueOf(com.fusion.datetime.runtime.instant.Instant.m32487f(instantM32494m));
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26620c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26619b;
    }
}
