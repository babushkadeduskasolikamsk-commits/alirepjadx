package com.fusion.functions.standard.string;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.string.d */
/* loaded from: classes.dex */
public final class C8759d implements FusionFunction {

    /* renamed from: a */
    public static final C8759d f27061a = new C8759d();

    /* renamed from: b */
    public static final C22840a f27062b = C22295a.f66207d.m71045b1();

    /* renamed from: c */
    public static final boolean f27063c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Long lM60512g;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM60513h = AbstractC18807q.m60513h(args.m32868b(0, fusionScope));
        if (strM60513h == null || (lM60512g = AbstractC18807q.m60512g(args.m32868b(1, fusionScope))) == null) {
            return null;
        }
        return StringsKt.getOrNull(strM60513h, (int) lM60512g.longValue());
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27063c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27062b;
    }
}
