package com.fusion.functions.standard.map;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.map.n */
/* loaded from: classes.dex */
public final class C8753n implements FusionFunction {

    /* renamed from: a */
    public static final C8753n f27037a = new C8753n();

    /* renamed from: b */
    public static final C22840a f27038b = C22295a.f66207d.m70998G();

    /* renamed from: c */
    public static final boolean f27039c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        if ((objM32870e instanceof Map ? (Map) objM32870e : null) == null) {
            return 0L;
        }
        return Long.valueOf(r2.size());
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27039c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27038b;
    }
}
