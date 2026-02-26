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

/* renamed from: ly.a */
/* loaded from: classes.dex */
public final class C18997a implements FusionFunction {

    /* renamed from: a */
    public static final C18997a f55364a = new C18997a();

    /* renamed from: b */
    public static final C22840a f55365b = C8791a.f27212d.m33011d();

    /* renamed from: c */
    public static final boolean f55366c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Long lM60512g = AbstractC18807q.m60512g(args.m32868b(0, fusionScope));
        if (lM60512g == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf((int) lM60512g.longValue());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new LottieAnimationNode.InterfaceC8795a.b(numValueOf.intValue());
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f55366c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f55365b;
    }
}
