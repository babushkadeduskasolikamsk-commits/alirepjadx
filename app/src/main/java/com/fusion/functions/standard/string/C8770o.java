package com.fusion.functions.standard.string;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.string.o */
/* loaded from: classes.dex */
public final class C8770o implements FusionFunction {

    /* renamed from: a */
    public static final C8770o f27092a = new C8770o();

    /* renamed from: b */
    public static final C22840a f27093b = C22295a.f66207d.m71068j1();

    /* renamed from: c */
    public static final boolean f27094c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Long lM60512g;
        Long lM60512g2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b == null || (strM60513h = AbstractC18807q.m60513h(objM32868b)) == null) {
            return null;
        }
        Object objM32868b2 = args.m32868b(1, fusionScope);
        if (objM32868b2 == null || (lM60512g = AbstractC18807q.m60512g(objM32868b2)) == null) {
            return strM60513h;
        }
        int iLongValue = (int) lM60512g.longValue();
        int length = strM60513h.length();
        Object objM32868b3 = args.m32868b(2, fusionScope);
        int iLongValue2 = (objM32868b3 == null || (lM60512g2 = AbstractC18807q.m60512g(objM32868b3)) == null) ? length : (int) lM60512g2.longValue();
        if (iLongValue < 0 || iLongValue2 < 0) {
            return null;
        }
        if (iLongValue > length) {
            return "";
        }
        if (iLongValue > iLongValue2) {
            return null;
        }
        if (iLongValue2 > length) {
            String strSubstring = strM60513h.substring(iLongValue);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = strM60513h.substring(iLongValue, iLongValue2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27094c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27093b;
    }
}
