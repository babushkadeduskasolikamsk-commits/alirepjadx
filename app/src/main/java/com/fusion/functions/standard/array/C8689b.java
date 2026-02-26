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

/* renamed from: com.fusion.functions.standard.array.b */
/* loaded from: classes.dex */
public final class C8689b implements FusionFunction {

    /* renamed from: a */
    public static final C8689b f26851a = new C8689b();

    /* renamed from: b */
    public static final C22840a f26852b = C22295a.f66207d.m71060h();

    /* renamed from: c */
    public static final boolean f26853c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        List list = objM32870e instanceof List ? (List) objM32870e : null;
        if (list == null) {
            return null;
        }
        Object objM32868b = args.m32868b(1, fusionScope);
        Integer num = objM32868b instanceof Integer ? (Integer) objM32868b : null;
        return (num == null || (iIntValue = num.intValue()) <= 0) ? list : CollectionsKt.chunked(list, iIntValue);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26853c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26852b;
    }
}
