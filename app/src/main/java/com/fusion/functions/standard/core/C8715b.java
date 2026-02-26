package com.fusion.functions.standard.core;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.core.b */
/* loaded from: classes.dex */
public final class C8715b implements FusionFunction {

    /* renamed from: a */
    public static final C8715b f26928a = new C8715b();

    /* renamed from: b */
    public static final C22840a f26929b = C22295a.f66207d.m71007J();

    /* renamed from: c */
    public static final boolean f26930c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        int iM32872g = args.m32872g();
        if (iM32872g < 0) {
            return null;
        }
        int i11 = 0;
        while (true) {
            Object objM32868b = args.m32868b(i11, fusionScope);
            if (i11 == iM32872g) {
                return objM32868b;
            }
            i11++;
        }
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26930c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26929b;
    }
}
