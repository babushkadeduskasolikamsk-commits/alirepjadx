package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.array.u */
/* loaded from: classes.dex */
public final class C8708u implements FusionFunction {

    /* renamed from: a */
    public static final C8708u f26906a = new C8708u();

    /* renamed from: b */
    public static final C22840a f26907b = C22295a.f66207d.m71084p();

    /* renamed from: c */
    public static final boolean f26908c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM32868b;
        int iLastIndexOf;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        List list = objM32870e instanceof List ? (List) objM32870e : null;
        if (list == null || (objM32868b = args.m32868b(1, fusionScope)) == null || (iLastIndexOf = CollectionsKt.lastIndexOf((List<? extends Object>) list, objM32868b)) < 0) {
            return null;
        }
        return Integer.valueOf(iLastIndexOf);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26908c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26907b;
    }
}
