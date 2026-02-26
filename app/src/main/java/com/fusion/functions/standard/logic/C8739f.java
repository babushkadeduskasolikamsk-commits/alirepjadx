package com.fusion.functions.standard.logic;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.logic.f */
/* loaded from: classes.dex */
public final class C8739f implements FusionFunction {

    /* renamed from: a */
    public static final C8739f f26994a = new C8739f();

    /* renamed from: b */
    public static final C22840a f26995b = C22295a.f66207d.m71023Q0();

    /* renamed from: c */
    public static final boolean f26996c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return AbstractC18807q.m60508c(args.m32868b(0, fusionScope)) ? Boolean.TRUE : Boolean.valueOf(AbstractC18807q.m60508c(args.m32868b(1, fusionScope)));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26996c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26995b;
    }
}
