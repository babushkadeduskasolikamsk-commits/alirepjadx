package com.fusion.functions.standard.map;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.map.l */
/* loaded from: classes.dex */
public final class C8751l implements FusionFunction {

    /* renamed from: a */
    public static final C8751l f27031a = new C8751l();

    /* renamed from: b */
    public static final C22840a f27032b = C22295a.f66207d.m70990D0();

    /* renamed from: c */
    public static final boolean f27033c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        Map map = objM32870e instanceof Map ? (Map) objM32870e : null;
        if (map == null) {
            return null;
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder(map.size());
        for (Map.Entry entry : map.entrySet()) {
            listCreateListBuilder.add(args.m32868b(1, FusionScope.f27302j.m33142f(fusionScope, entry.getKey(), entry.getValue())));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27033c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27032b;
    }
}
