package com.fusion.functions.standard.map;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.map.c */
/* loaded from: classes.dex */
public final class C8742c implements FusionFunction {

    /* renamed from: a */
    public static final C8742c f27006a = new C8742c();

    /* renamed from: b */
    public static final C22840a f27007b = C22295a.f66207d.m71103v0();

    /* renamed from: c */
    public static final boolean f27008c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        Map map = objM32870e instanceof Map ? (Map) objM32870e : null;
        if (map == null) {
            return Boolean.FALSE;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!AbstractC18807q.m60508c(args.m32868b(1, FusionScope.f27302j.m33142f(fusionScope, entry.getKey(), entry.getValue())))) {
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27008c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27007b;
    }
}
