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

/* renamed from: com.fusion.datetime.runtime.functions.g */
/* loaded from: classes.dex */
public final class C8570g implements FusionFunction {

    /* renamed from: a */
    public static final C8570g f26587a = new C8570g();

    /* renamed from: b */
    public static final boolean f26588b = true;

    /* renamed from: c */
    public static final C22840a f26589c = C19252a.f56374d.m61789j();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        LocalDate localDateM32510b;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Long lM60512g = objM32868b != null ? AbstractC18807q.m60512g(objM32868b) : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Long lM60512g2 = objM32868b2 != null ? AbstractC18807q.m60512g(objM32868b2) : null;
        Object objM32868b3 = args.m32868b(2, fusionScope);
        Long lM60512g3 = objM32868b3 != null ? AbstractC18807q.m60512g(objM32868b3) : null;
        if (lM60512g == null || lM60512g2 == null || lM60512g3 == null || (localDateM32510b = com.fusion.datetime.runtime.units.LocalDate.f26641b.m32510b(lM60512g.longValue(), lM60512g2.longValue(), lM60512g3.longValue())) == null) {
            return null;
        }
        return com.fusion.datetime.runtime.units.LocalDate.m32498a(localDateM32510b);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26588b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26589c;
    }
}
