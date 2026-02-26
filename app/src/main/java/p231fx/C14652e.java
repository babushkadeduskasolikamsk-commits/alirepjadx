package p231fx;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: fx.e */
/* loaded from: classes.dex */
public final class C14652e implements FusionFunction {

    /* renamed from: a */
    public static final C14652e f43508a = new C14652e();

    /* renamed from: b */
    public static final C22840a f43509b = C22295a.f66207d.m71006I1();

    /* renamed from: c */
    public static final boolean f43510c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f43510c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Boolean mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return Boolean.valueOf(!(args.m32871f(0) instanceof InterfaceC8820b.d));
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f43509b;
    }
}
