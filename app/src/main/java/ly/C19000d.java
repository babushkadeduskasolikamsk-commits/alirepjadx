package ly;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.lottie.identifiers.C8791a;
import com.fusion.lottie.runtime.parser.node.LottieAnimationNode;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: ly.d */
/* loaded from: classes.dex */
public final class C19000d implements FusionFunction {

    /* renamed from: a */
    public static final C19000d f55371a = new C19000d();

    /* renamed from: b */
    public static final C22840a f55372b = C8791a.f27212d.m33013f();

    /* renamed from: c */
    public static final boolean f55373c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Double dM60511f = AbstractC18807q.m60511f(args.m32868b(0, fusionScope));
        if (dM60511f != null) {
            double dDoubleValue = dM60511f.doubleValue();
            if (0.0d > dDoubleValue || dDoubleValue > 1.0d) {
                dM60511f = null;
            }
            if (dM60511f != null) {
                return new LottieAnimationNode.InterfaceC8795a.d(dM60511f.doubleValue());
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f55373c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f55372b;
    }
}
