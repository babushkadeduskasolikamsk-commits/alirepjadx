package ru.aliexpress.mixer.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22296b;
import p724wx.C22840a;
import ru.aliexpress.mixer.experimental.AbstractC20907b;

/* renamed from: ru.aliexpress.mixer.fusion.functions.c */
/* loaded from: classes3.dex */
public final class C20946c implements FusionFunction {

    /* renamed from: a */
    public static final C20946c f62160a = new C20946c();

    /* renamed from: b */
    public static final C22840a f62161b = C22296b.f66285d.m71123G();

    /* renamed from: c */
    public static final boolean f62162c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return Boolean.valueOf(AbstractC20907b.m66953b(context).m66950j(context.mo32414e()));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f62162c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f62161b;
    }
}
