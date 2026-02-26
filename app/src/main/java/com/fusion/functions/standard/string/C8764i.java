package com.fusion.functions.standard.string;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.string.i */
/* loaded from: classes.dex */
public final class C8764i implements FusionFunction {

    /* renamed from: a */
    public static final C8764i f27076a = new C8764i();

    /* renamed from: b */
    public static final C22840a f27077b = C22295a.f66207d.m70996F0();

    /* renamed from: c */
    public static final boolean f27078c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM60513h2 = AbstractC18807q.m60513h(args.m32868b(0, fusionScope));
        if (strM60513h2 == null || (strM60513h = AbstractC18807q.m60513h(args.m32868b(1, fusionScope))) == null) {
            return null;
        }
        return Boolean.valueOf(new Regex(strM60513h).matches(strM60513h2));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27078c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27077b;
    }
}
