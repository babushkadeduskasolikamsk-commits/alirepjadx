package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalTime;
import kw.AbstractC18807q;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.u */
/* loaded from: classes.dex */
public final class C8584u implements FusionFunction {

    /* renamed from: a */
    public static final C8584u f26627a = new C8584u();

    /* renamed from: b */
    public static final boolean f26628b = true;

    /* renamed from: c */
    public static final C22840a f26629c = C19252a.f56374d.m61802w();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        LocalTime localTimeM32541l = objM32868b instanceof com.fusion.datetime.runtime.units.LocalTime ? ((com.fusion.datetime.runtime.units.LocalTime) objM32868b).m32541l() : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Long lM60512g = objM32868b2 != null ? AbstractC18807q.m60512g(objM32868b2) : null;
        if (localTimeM32541l != null && lM60512g != null) {
            long jLongValue = lM60512g.longValue();
            if (jLongValue == 0) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalTime.m32534e(localTimeM32541l));
            }
            if (jLongValue == 1) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalTime.m32535f(localTimeM32541l));
            }
            if (jLongValue == 2) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalTime.m32537h(localTimeM32541l));
            }
            if (jLongValue == 3) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalTime.m32536g(localTimeM32541l));
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26628b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26629c;
    }
}
