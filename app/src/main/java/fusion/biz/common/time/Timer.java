package fusion.biz.common.time;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* loaded from: classes3.dex */
public final class Timer implements FusionFunction {

    /* renamed from: a */
    public static final Timer f42985a = new Timer();

    /* renamed from: b */
    public static final C22840a f42986b = C14569a.f43033d.m51175o();

    /* renamed from: c */
    public static final boolean f42987c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Long lM60512g = AbstractC18807q.m60512g(args.m32868b(0, fusionScope));
        Long lM60512g2 = AbstractC18807q.m60512g(args.m32868b(2, fusionScope));
        long jLongValue = lM60512g2 != null ? lM60512g2.longValue() : 0L;
        Long lM60512g3 = AbstractC18807q.m60512g(args.m32868b(3, fusionScope));
        long jLongValue2 = lM60512g3 != null ? lM60512g3.longValue() : LongCompanionObject.MAX_VALUE;
        InterfaceC18448n0 interfaceC18448n0Mo32417h = context.mo32417h();
        if (lM60512g != null && interfaceC18448n0Mo32417h != null) {
            AbstractC18431j.m59116d(interfaceC18448n0Mo32417h, null, null, new Timer$eval$1(jLongValue, interfaceC18448n0Mo32417h, jLongValue2, lM60512g, args, fusionScope, null), 3, null);
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42987c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42986b;
    }
}
