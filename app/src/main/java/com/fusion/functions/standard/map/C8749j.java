package com.fusion.functions.standard.map;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.map.j */
/* loaded from: classes.dex */
public final class C8749j implements FusionFunction {

    /* renamed from: a */
    public static final C8749j f27025a = new C8749j();

    /* renamed from: b */
    public static final C22840a f27026b = C22295a.f66207d.m70992E();

    /* renamed from: c */
    public static final boolean f27027c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM33130v;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Integer num = objM32868b instanceof Integer ? (Integer) objM32868b : null;
        if (fusionScope == null || (objM33130v = fusionScope.m33130v(num)) == null) {
            return null;
        }
        return AbstractC18807q.m60518m(objM33130v);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27027c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27026b;
    }
}
