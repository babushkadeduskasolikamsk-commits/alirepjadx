package com.fusion.functions.standard.string;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.string.f */
/* loaded from: classes.dex */
public final class C8761f implements FusionFunction {

    /* renamed from: a */
    public static final C8761f f27067a = new C8761f();

    /* renamed from: b */
    public static final C22840a f27068b = C22295a.f66207d.m71050d1();

    /* renamed from: c */
    public static final boolean f27069c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Character chM60510e = AbstractC18807q.m60510e(args.m32868b(0, fusionScope));
        return chM60510e != null ? Boolean.valueOf(CharsKt.isWhitespace(chM60510e.charValue())) : Boolean.FALSE;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27069c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27068b;
    }
}
