package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.datetime.runtime.units.LocalDateTime;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalTime;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.d */
/* loaded from: classes.dex */
public final class C8567d implements FusionFunction {

    /* renamed from: a */
    public static final C8567d f26578a = new C8567d();

    /* renamed from: b */
    public static final boolean f26579b = true;

    /* renamed from: c */
    public static final C22840a f26580c = C19252a.f56374d.m61786g();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        LocalDate localDateM32508k = objM32868b instanceof com.fusion.datetime.runtime.units.LocalDate ? ((com.fusion.datetime.runtime.units.LocalDate) objM32868b).m32508k() : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        LocalTime localTimeM32541l = objM32868b2 instanceof com.fusion.datetime.runtime.units.LocalTime ? ((com.fusion.datetime.runtime.units.LocalTime) objM32868b2).m32541l() : null;
        if (localDateM32508k == null || localTimeM32541l == null) {
            return null;
        }
        return LocalDateTime.m32511a(com.fusion.datetime.runtime.units.LocalDate.m32505h(localDateM32508k, localTimeM32541l));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26579b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26580c;
    }
}
