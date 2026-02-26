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

/* renamed from: com.fusion.functions.standard.string.c */
/* loaded from: classes.dex */
public final class C8758c implements FusionFunction {

    /* renamed from: a */
    public static final C8758c f27058a = new C8758c();

    /* renamed from: b */
    public static final C22840a f27059b = C22295a.f66207d.m70986C();

    /* renamed from: c */
    public static final boolean f27060c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM60513h2 = AbstractC18807q.m60513h(args.m32868b(0, fusionScope));
        if (strM60513h2 == null || (strM60513h = AbstractC18807q.m60513h(args.m32868b(1, fusionScope))) == null) {
            return null;
        }
        return Boolean.valueOf(StringsKt.contains(strM60513h2, strM60513h, AbstractC18807q.m60508c(args.m32868b(2, fusionScope))));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27060c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27059b;
    }
}
