package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kw.AbstractC18807q;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.h */
/* loaded from: classes.dex */
public final class C8571h implements FusionFunction {

    /* renamed from: a */
    public static final C8571h f26590a = new C8571h();

    /* renamed from: b */
    public static final boolean f26591b = true;

    /* renamed from: c */
    public static final C22840a f26592c = C19252a.f56374d.m61790k();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        LocalDateTime localDateTimeM32529b;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Long lM60512g = objM32868b != null ? AbstractC18807q.m60512g(objM32868b) : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Long lM60512g2 = objM32868b2 != null ? AbstractC18807q.m60512g(objM32868b2) : null;
        Object objM32868b3 = args.m32868b(2, fusionScope);
        Long lM60512g3 = objM32868b3 != null ? AbstractC18807q.m60512g(objM32868b3) : null;
        Object objM32868b4 = args.m32868b(3, fusionScope);
        Long lM60512g4 = objM32868b4 != null ? AbstractC18807q.m60512g(objM32868b4) : null;
        Object objM32868b5 = args.m32868b(4, fusionScope);
        Long lM60512g5 = objM32868b5 != null ? AbstractC18807q.m60512g(objM32868b5) : null;
        Object objM32868b6 = args.m32868b(5, fusionScope);
        Long lM60512g6 = objM32868b6 != null ? AbstractC18807q.m60512g(objM32868b6) : null;
        Object objM32868b7 = args.m32868b(6, fusionScope);
        Long lM60512g7 = objM32868b7 != null ? AbstractC18807q.m60512g(objM32868b7) : null;
        if (lM60512g == null || lM60512g2 == null || lM60512g3 == null || lM60512g4 == null || lM60512g5 == null || lM60512g6 == null || lM60512g7 == null || (localDateTimeM32529b = com.fusion.datetime.runtime.units.LocalDateTime.f26643b.m32529b(lM60512g.longValue(), lM60512g2.longValue(), lM60512g3.longValue(), lM60512g4.longValue(), lM60512g5.longValue(), lM60512g6.longValue(), lM60512g7.longValue())) == null) {
            return null;
        }
        return com.fusion.datetime.runtime.units.LocalDateTime.m32511a(localDateTimeM32529b);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26591b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26592c;
    }
}
