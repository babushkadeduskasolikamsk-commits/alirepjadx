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

/* renamed from: com.fusion.functions.standard.string.j */
/* loaded from: classes.dex */
public final class C8765j implements FusionFunction {

    /* renamed from: a */
    public static final C8765j f27079a = new C8765j();

    /* renamed from: b */
    public static final C22840a f27080b = C22295a.f66207d.m71059g1();

    /* renamed from: c */
    public static final boolean f27081c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        String strM60513h2;
        Object objM32868b;
        String strM60513h3;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b2 = args.m32868b(0, fusionScope);
        if (objM32868b2 == null || (strM60513h = AbstractC18807q.m60513h(objM32868b2)) == null) {
            return null;
        }
        Object objM32868b3 = args.m32868b(1, fusionScope);
        if (objM32868b3 == null || (strM60513h2 = AbstractC18807q.m60513h(objM32868b3)) == null || (objM32868b = args.m32868b(2, fusionScope)) == null || (strM60513h3 = AbstractC18807q.m60513h(objM32868b)) == null) {
            return strM60513h;
        }
        Object objM32868b4 = args.m32868b(3, fusionScope);
        return StringsKt.replace(strM60513h, strM60513h2, strM60513h3, objM32868b4 != null ? AbstractC18807q.m60508c(objM32868b4) : false);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27081c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27080b;
    }
}
