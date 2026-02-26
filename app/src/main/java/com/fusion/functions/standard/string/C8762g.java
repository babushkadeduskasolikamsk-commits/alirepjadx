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

/* renamed from: com.fusion.functions.standard.string.g */
/* loaded from: classes.dex */
public final class C8762g implements FusionFunction {

    /* renamed from: a */
    public static final C8762g f27070a = new C8762g();

    /* renamed from: b */
    public static final C22840a f27071b = C22295a.f66207d.m71053e1();

    /* renamed from: c */
    public static final boolean f27072c = true;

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
        int iLastIndexOf$default = StringsKt.lastIndexOf$default(strM60513h, strM60513h2, 0, objM32868b3 != null ? AbstractC18807q.m60508c(objM32868b3) : false, 2, (Object) null);
        if (iLastIndexOf$default < 0) {
            return null;
        }
        return Integer.valueOf(iLastIndexOf$default);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27072c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27071b;
    }
}
