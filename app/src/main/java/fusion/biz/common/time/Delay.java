package fusion.biz.common.time;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18448n0;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* loaded from: classes3.dex */
public final class Delay implements FusionFunction {

    /* renamed from: a */
    public static final Delay f42981a = new Delay();

    /* renamed from: b */
    public static final C22840a f42982b = C14569a.f43033d.m51168h();

    /* renamed from: c */
    public static final boolean f42983c = true;

    /* renamed from: d */
    public static final InterfaceC18448n0 f42984d = AbstractC18452o0.m59181b();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Long lM60512g = AbstractC18807q.m60512g(args.m32868b(0, fusionScope));
        if (lM60512g != null) {
            AbstractC18431j.m59116d(f42984d, null, null, new Delay$eval$1(lM60512g.longValue(), args, fusionScope, null), 3, null);
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42983c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42982b;
    }
}
