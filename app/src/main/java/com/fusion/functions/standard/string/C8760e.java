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

/* renamed from: com.fusion.functions.standard.string.e */
/* loaded from: classes.dex */
public final class C8760e implements FusionFunction {

    /* renamed from: a */
    public static final C8760e f27064a = new C8760e();

    /* renamed from: b */
    public static final C22840a f27065b = C22295a.f66207d.m71047c1();

    /* renamed from: c */
    public static final boolean f27066c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Object objM32868b;
        String strM60513h2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b2 = args.m32868b(0, fusionScope);
        if (objM32868b2 == null || (strM60513h = AbstractC18807q.m60513h(objM32868b2)) == null || (objM32868b = args.m32868b(1, fusionScope)) == null || (strM60513h2 = AbstractC18807q.m60513h(objM32868b)) == null) {
            return null;
        }
        Object objM32868b3 = args.m32868b(2, fusionScope);
        int iIndexOf$default = StringsKt.indexOf$default(strM60513h, strM60513h2, 0, objM32868b3 != null ? AbstractC18807q.m60508c(objM32868b3) : false, 2, (Object) null);
        if (iIndexOf$default < 0) {
            return null;
        }
        return Integer.valueOf(iIndexOf$default);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27066c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27065b;
    }
}
