package n90;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: n90.c */
/* loaded from: classes3.dex */
public final class C19410c implements FusionFunction {

    /* renamed from: a */
    public static final C19410c f56933a = new C19410c();

    /* renamed from: b */
    public static final C22840a f56934b = C14569a.f43033d.m51174n();

    /* renamed from: c */
    public static final boolean f56935c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM60518m;
        String string;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC19408a interfaceC19408aM62195a = AbstractC19409b.m62195a(context);
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b != null && (objM60518m = AbstractC18807q.m60518m(objM32868b)) != null && (string = objM60518m.toString()) != null && interfaceC19408aM62195a != null) {
            interfaceC19408aM62195a.mo49634a(string);
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f56935c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f56934b;
    }
}
