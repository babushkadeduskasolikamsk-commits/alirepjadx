package com.fusion.functions.standard.string;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.string.n */
/* loaded from: classes.dex */
public final class C8769n implements FusionFunction {

    /* renamed from: a */
    public static final C8769n f27089a = new C8769n();

    /* renamed from: b */
    public static final C22840a f27090b = C22295a.f66207d.m71062h1();

    /* renamed from: c */
    public static final boolean f27091c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32876a(this, args, interfaceC8554b, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27091c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long mo15833c(FusionFunction.Args args, FusionContext context, FusionScope fusionScope) {
        String strM60513h;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        return Long.valueOf((objM32868b == null || (strM60513h = AbstractC18807q.m60513h(objM32868b)) == null) ? 0L : strM60513h.length());
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27090b;
    }
}
