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

/* renamed from: com.fusion.functions.standard.map.d */
/* loaded from: classes.dex */
public final class C8743d implements FusionFunction {

    /* renamed from: a */
    public static final C8743d f27009a = new C8743d();

    /* renamed from: b */
    public static final C22840a f27010b = C22295a.f66207d.m71106w0();

    /* renamed from: c */
    public static final boolean f27011c = true;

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
        return Boolean.FALSE;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27011c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27010b;
    }
}
