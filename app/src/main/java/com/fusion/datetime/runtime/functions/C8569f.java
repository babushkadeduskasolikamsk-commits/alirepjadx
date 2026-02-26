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

/* renamed from: com.fusion.datetime.runtime.functions.f */
/* loaded from: classes.dex */
public final class C8569f implements FusionFunction {

    /* renamed from: a */
    public static final C8569f f26584a = new C8569f();

    /* renamed from: b */
    public static final C22840a f26585b = C19252a.f56374d.m61788i();

    /* renamed from: c */
    public static final boolean f26586c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Instant instantM32495a;
        Long lM60512g;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Long lM60512g2 = objM32868b != null ? AbstractC18807q.m60512g(objM32868b) : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Boolean boolValueOf = objM32868b2 != null ? Boolean.valueOf(AbstractC18807q.m60508c(objM32868b2)) : null;
        if (lM60512g2 == null || boolValueOf == null) {
            return null;
        }
        if (boolValueOf.booleanValue()) {
            Object objM32868b3 = args.m32868b(2, fusionScope);
            instantM32495a = com.fusion.datetime.runtime.instant.Instant.f26639b.m32496b(lM60512g2.longValue(), (objM32868b3 == null || (lM60512g = AbstractC18807q.m60512g(objM32868b3)) == null) ? 0L : lM60512g.longValue());
        } else {
            instantM32495a = com.fusion.datetime.runtime.instant.Instant.f26639b.m32495a(lM60512g2.longValue());
        }
        return com.fusion.datetime.runtime.instant.Instant.m32482a(instantM32495a);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26586c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26585b;
    }
}
