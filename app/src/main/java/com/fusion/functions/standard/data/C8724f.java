package com.fusion.functions.standard.data;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.data.f */
/* loaded from: classes.dex */
public final class C8724f implements FusionFunction {

    /* renamed from: a */
    public static final C8724f f26954a = new C8724f();

    /* renamed from: b */
    public static final C22840a f26955b = C22295a.f66207d.m71038Y();

    /* renamed from: c */
    public static final boolean f26956c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return context.mo32421m().m60475c();
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26956c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26955b;
    }
}
