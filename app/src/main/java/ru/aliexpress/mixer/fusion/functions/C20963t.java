package ru.aliexpress.mixer.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import kw.AbstractC18807q;
import ne0.AbstractC19432a;
import p661ux.C22296b;
import p724wx.C22840a;

/* renamed from: ru.aliexpress.mixer.fusion.functions.t */
/* loaded from: classes3.dex */
public final class C20963t implements FusionFunction {

    /* renamed from: a */
    public static final C20963t f62209a = new C20963t();

    /* renamed from: b */
    public static final C22840a f62210b = C22296b.f66285d.m71138r();

    /* renamed from: c */
    public static final boolean f62211c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC19432a.m62329a(context).mo32864d("mixer.reloadTemplate", C18668a.INSTANCE, AbstractC18807q.m60513h(args.m32868b(0, fusionScope)));
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f62211c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f62210b;
    }
}
