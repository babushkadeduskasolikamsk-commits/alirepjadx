package com.fusion.functions.standard.core;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.core.d */
/* loaded from: classes.dex */
public final class C8717d implements FusionFunction {

    /* renamed from: a */
    public static final C8717d f26934a = new C8717d();

    /* renamed from: b */
    public static final C22840a f26935b = C22295a.f66207d.m71009J1();

    /* renamed from: c */
    public static final boolean f26936c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26936c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Boolean mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b == null || (strM60513h = AbstractC18807q.m60513h(objM32868b)) == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(AbstractC8718e.m32902a(context, strM60513h) != null);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26935b;
    }
}
