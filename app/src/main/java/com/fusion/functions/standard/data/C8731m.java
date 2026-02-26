package com.fusion.functions.standard.data;

import com.fusion.FusionContext;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.data.m */
/* loaded from: classes.dex */
public final class C8731m extends AbstractC8720b {

    /* renamed from: b */
    public static final C8731m f26972b = new C8731m();

    /* renamed from: c */
    public static final C22840a f26973c = C22295a.f66207d.m70991D1();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return AbstractC18807q.m60512g(m32907d(args, context, fusionScope));
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26973c;
    }
}
