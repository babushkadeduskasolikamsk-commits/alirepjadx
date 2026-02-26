package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.array.l */
/* loaded from: classes.dex */
public final class C8699l implements FusionFunction {

    /* renamed from: a */
    public static final C8699l f26878a = new C8699l();

    /* renamed from: b */
    public static final C22840a f26879b = C22295a.f66207d.m71093s();

    /* renamed from: c */
    public static final boolean f26880c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        List list = objM32868b instanceof List ? (List) objM32868b : null;
        if (list == null) {
            return null;
        }
        int size = list.size();
        Long lM60512g = AbstractC18807q.m60512g(args.m32868b(1, fusionScope));
        int iLongValue = lM60512g != null ? (int) lM60512g.longValue() : 0;
        Long lM60512g2 = AbstractC18807q.m60512g(args.m32868b(2, fusionScope));
        int iLongValue2 = lM60512g2 != null ? (int) lM60512g2.longValue() : size;
        if (iLongValue < 0) {
            iLongValue = 0;
        }
        int i11 = iLongValue2 >= 0 ? iLongValue2 > size ? size : iLongValue2 : 0;
        return iLongValue >= i11 ? CollectionsKt.emptyList() : CollectionsKt.toMutableList((Collection) list.subList(iLongValue, i11));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26880c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26879b;
    }
}
