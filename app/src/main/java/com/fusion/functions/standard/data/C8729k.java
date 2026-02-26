package com.fusion.functions.standard.data;

import com.fusion.FusionContext;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.data.k */
/* loaded from: classes.dex */
public final class C8729k extends AbstractC8720b {

    /* renamed from: b */
    public static final C8729k f26968b = new C8729k();

    /* renamed from: c */
    public static final C22840a f26969c = C22295a.f66207d.m70982A1();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32907d = m32907d(args, context, fusionScope);
        if (objM32907d != null) {
            return Boolean.valueOf(AbstractC18807q.m60508c(objM32907d));
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26969c;
    }
}
