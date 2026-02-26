package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import mw.C19252a;
import p440nw.C19522a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.q */
/* loaded from: classes.dex */
public final class C8580q implements FusionFunction {

    /* renamed from: a */
    public static final C8580q f26615a = new C8580q();

    /* renamed from: b */
    public static final C22840a f26616b = C19252a.f56374d.m61798s();

    /* renamed from: c */
    public static final boolean f26617c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        C19522a c19522a = objM32868b instanceof C19522a ? (C19522a) objM32868b : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Long lM60512g = objM32868b2 != null ? AbstractC18807q.m60512g(objM32868b2) : null;
        if (c19522a != null && lM60512g != null) {
            long jLongValue = lM60512g.longValue();
            if (jLongValue == 2) {
                return Long.valueOf(C19522a.m62549j(c19522a.m62554o()));
            }
            if (jLongValue == 3) {
                return Long.valueOf(C19522a.m62551l(c19522a.m62554o()));
            }
            if (jLongValue == 4) {
                return Long.valueOf(C19522a.m62550k(c19522a.m62554o()));
            }
            if (jLongValue == 5) {
                return Long.valueOf(C19522a.m62548i(c19522a.m62554o()));
            }
            if (jLongValue == 6) {
                return Long.valueOf(C19522a.m62547h(c19522a.m62554o()));
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26617c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26616b;
    }
}
