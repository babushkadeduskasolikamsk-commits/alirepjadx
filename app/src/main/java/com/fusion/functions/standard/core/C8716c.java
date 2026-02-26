package com.fusion.functions.standard.core;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.functions.InterfaceC8684c;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kw.AbstractC18807q;
import kw.InterfaceC18801k;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.core.c */
/* loaded from: classes.dex */
public final class C8716c implements FusionFunction {

    /* renamed from: a */
    public static final C8716c f26931a = new C8716c();

    /* renamed from: b */
    public static final C22840a f26932b = C22295a.f66207d.m71017N0();

    /* renamed from: c */
    public static final boolean f26933c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        InterfaceC8684c interfaceC8684cM32902a;
        InterfaceC18801k interfaceC18801kMo20860a;
        JsonElement jsonElementMo60470a;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b == null || (strM60513h = AbstractC18807q.m60513h(objM32868b)) == null || (interfaceC8684cM32902a = AbstractC8718e.m32902a(context, strM60513h)) == null || (interfaceC18801kMo20860a = interfaceC8684cM32902a.mo20860a(new InterfaceC8684c.a(args.m32867a(1), context, fusionScope), new InterfaceC8684c.b())) == null || (jsonElementMo60470a = interfaceC18801kMo20860a.mo60470a()) == null) {
            return null;
        }
        return AbstractC18807q.m60517l(jsonElementMo60470a);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26933c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26932b;
    }
}
