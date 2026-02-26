package m90;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.common.AbstractC14556b;
import fusion.biz.common.InterfaceC14551a;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: m90.a */
/* loaded from: classes3.dex */
public final class C19062a implements FusionFunction {

    /* renamed from: a */
    public static final C19062a f55526a = new C19062a();

    /* renamed from: b */
    public static final C22840a f55527b = C14569a.f43033d.m51165e();

    /* renamed from: c */
    public static final boolean f55528c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM32868b;
        Object objM60518m;
        String string;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC14551a interfaceC14551aM51125a = AbstractC14556b.m51125a(context);
        if (interfaceC14551aM51125a != null && (objM32868b = args.m32868b(0, fusionScope)) != null && (objM60518m = AbstractC18807q.m60518m(objM32868b)) != null && (string = objM60518m.toString()) != null) {
            InterfaceC14551a.a.m51120a(interfaceC14551aM51125a, string, null, 2, null);
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f55528c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f55527b;
    }
}
