package p280hx;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;
import uy.AbstractC22301e;

/* renamed from: hx.a */
/* loaded from: classes.dex */
public final class C15215a implements FusionFunction {

    /* renamed from: a */
    public static final C15215a f45050a = new C15215a();

    /* renamed from: b */
    public static final C22840a f45051b = C22295a.f66207d.m71057g();

    /* renamed from: c */
    public static final boolean f45052c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32876a(this, args, interfaceC8554b, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f45052c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC22301e.b.C23849b mo15833c(FusionFunction.Args args, FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Double dM60511f = AbstractC18807q.m60511f(args.m32868b(0, fusionScope));
        if (dM60511f != null) {
            double dDoubleValue = dM60511f.doubleValue();
            Object objM32868b = args.m32868b(1, fusionScope);
            AbstractC22301e.b.a aVar = objM32868b instanceof AbstractC22301e.b.a ? (AbstractC22301e.b.a) objM32868b : null;
            if (aVar != null) {
                return new AbstractC22301e.b.C23849b((aVar.mo71177a() * dDoubleValue) / 375);
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f45051b;
    }
}
