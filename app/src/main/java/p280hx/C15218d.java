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

/* renamed from: hx.d */
/* loaded from: classes.dex */
public final class C15218d implements FusionFunction {

    /* renamed from: a */
    public static final C15218d f45057a = new C15218d();

    /* renamed from: b */
    public static final C22840a f45058b = C22295a.f66207d.m71092r1();

    /* renamed from: c */
    public static final boolean f45059c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f45059c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC22301e.b.a mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Double dM60511f;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b == null || (dM60511f = AbstractC18807q.m60511f(objM32868b)) == null) {
            return null;
        }
        return new AbstractC22301e.b.a(dM60511f.doubleValue());
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f45058b;
    }
}
