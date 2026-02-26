package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.array.i */
/* loaded from: classes.dex */
public final class C8696i implements FusionFunction {

    /* renamed from: a */
    public static final C8696i f26870a = new C8696i();

    /* renamed from: b */
    public static final C22840a f26871b = C22295a.f66207d.m71087q();

    /* renamed from: c */
    public static final boolean f26872c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        if ((objM32870e instanceof List ? (List) objM32870e : null) == null) {
            return 0L;
        }
        return Long.valueOf(r2.size());
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26872c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26871b;
    }
}
