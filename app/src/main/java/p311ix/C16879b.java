package p311ix;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: ix.b */
/* loaded from: classes.dex */
public final class C16879b implements FusionFunction {

    /* renamed from: a */
    public static final C16879b f49315a = new C16879b();

    /* renamed from: b */
    public static final C22840a f49316b = C22295a.f66207d.m71030U();

    /* renamed from: c */
    public static final boolean f49317c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Long lM60512g = AbstractC18807q.m60512g(args.m32868b(0, fusionScope));
        if (lM60512g == null) {
            return null;
        }
        long jLongValue = lM60512g.longValue();
        String strM60513h2 = AbstractC18807q.m60513h(args.m32868b(1, fusionScope));
        if (strM60513h2 == null || (strM60513h = AbstractC18807q.m60513h(args.m32868b(2, fusionScope))) == null) {
            return null;
        }
        return AbstractC16878a.m55874a(jLongValue, strM60513h2, strM60513h);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f49317c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f49316b;
    }
}
