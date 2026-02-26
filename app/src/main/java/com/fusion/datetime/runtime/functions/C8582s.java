package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDate;
import kw.AbstractC18807q;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.s */
/* loaded from: classes.dex */
public final class C8582s implements FusionFunction {

    /* renamed from: a */
    public static final C8582s f26621a = new C8582s();

    /* renamed from: b */
    public static final boolean f26622b = true;

    /* renamed from: c */
    public static final C22840a f26623c = C19252a.f56374d.m61800u();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        LocalDate localDateM32508k = objM32868b instanceof com.fusion.datetime.runtime.units.LocalDate ? ((com.fusion.datetime.runtime.units.LocalDate) objM32868b).m32508k() : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Long lM60512g = objM32868b2 != null ? AbstractC18807q.m60512g(objM32868b2) : null;
        if (localDateM32508k != null && lM60512g != null) {
            long jLongValue = lM60512g.longValue();
            if (jLongValue == 0) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDate.m32503f(localDateM32508k));
            }
            if (jLongValue == 1) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDate.m32502e(localDateM32508k));
            }
            if (jLongValue == 2) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDate.m32501d(localDateM32508k));
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26622b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26623c;
    }
}
