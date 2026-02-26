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

/* renamed from: com.fusion.datetime.runtime.functions.x */
/* loaded from: classes.dex */
public final class C8587x implements FusionFunction {

    /* renamed from: a */
    public static final C8587x f26636a = new C8587x();

    /* renamed from: b */
    public static final C22840a f26637b = C19252a.f56374d.m61805z();

    /* renamed from: c */
    public static final boolean f26638c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Long lM60512g = AbstractC18807q.m60512g(args.m32868b(0, fusionScope));
        if (lM60512g != null) {
            long jLongValue = lM60512g.longValue();
            Object objM32868b = args.m32868b(1, fusionScope);
            Long lM60512g2 = objM32868b != null ? AbstractC18807q.m60512g(objM32868b) : null;
            if (lM60512g2 != null && lM60512g2.longValue() == 2) {
                return C19522a.m62540a(C19522a.f57371b.m62557c(jLongValue));
            }
            if (lM60512g2 != null && lM60512g2.longValue() == 3) {
                return C19522a.m62540a(C19522a.f57371b.m62559e(jLongValue));
            }
            if (lM60512g2 != null && lM60512g2.longValue() == 4) {
                return C19522a.m62540a(C19522a.f57371b.m62558d(jLongValue));
            }
            if (lM60512g2 != null && lM60512g2.longValue() == 5) {
                return C19522a.m62540a(C19522a.f57371b.m62556b(jLongValue));
            }
            if (lM60512g2 != null && lM60512g2.longValue() == 6) {
                return C19522a.m62540a(C19522a.f57371b.m62555a(jLongValue));
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26638c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26637b;
    }
}
