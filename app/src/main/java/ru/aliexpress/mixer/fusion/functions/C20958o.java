package ru.aliexpress.mixer.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import ne0.AbstractC19445n;
import p661ux.C22296b;
import p724wx.C22840a;

/* renamed from: ru.aliexpress.mixer.fusion.functions.o */
/* loaded from: classes3.dex */
public final class C20958o implements FusionFunction {

    /* renamed from: a */
    public static final C20958o f62196a = new C20958o();

    /* renamed from: b */
    public static final C22840a f62197b = C22296b.f66285d.m71129i();

    /* renamed from: c */
    public static final boolean f62198c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f62198c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return (String) AbstractC19445n.m62369b(context).m62365f().m60489a(context);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f62197b;
    }
}
