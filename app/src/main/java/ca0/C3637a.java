package ca0;

import ba0.C3340a;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: ca0.a */
/* loaded from: classes3.dex */
public final class C3637a implements FusionFunction {

    /* renamed from: a */
    public static final C3637a f12495a = new C3637a();

    /* renamed from: b */
    public static final C22840a f12496b = C3340a.f11859d.m15101d();

    /* renamed from: c */
    public static final boolean f12497c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM32868b;
        Object objM60518m;
        String string;
        Object objM32868b2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC3638b interfaceC3638bM15835a = AbstractC3639c.m15835a(context);
        if (interfaceC3638bM15835a != null && (objM32868b = args.m32868b(0, fusionScope)) != null && (objM60518m = AbstractC18807q.m60518m(objM32868b)) != null && (string = objM60518m.toString()) != null && (objM32868b2 = args.m32868b(1, fusionScope)) != null) {
            interfaceC3638bM15835a.mo15834a(string, AbstractC18807q.m60508c(objM32868b2));
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f12497c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f12496b;
    }
}
