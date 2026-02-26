package com.fusion.functions.standard.data;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p690vy.AbstractC22595a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.data.h */
/* loaded from: classes.dex */
public final class C8726h implements FusionFunction {

    /* renamed from: a */
    public static final C8726h f26960a = new C8726h();

    /* renamed from: b */
    public static final C22840a f26961b = C22295a.f66207d.m71013L0();

    /* renamed from: c */
    public static final boolean f26962c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        List listM71995a = AbstractC22595a.m71995a(args, fusionScope, 1);
        if (listM71995a == null) {
            return null;
        }
        if (context.mo32421m().m60475c().m60920j(context, listM71995a, args.m32868b(0, fusionScope), CollectionsKt.emptyList())) {
            context.mo32410a();
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26962c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26961b;
    }
}
