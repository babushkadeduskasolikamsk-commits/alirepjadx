package p346jx;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: jx.f */
/* loaded from: classes.dex */
public final class C17563f implements FusionFunction {

    /* renamed from: a */
    public static final C17563f f50718a = new C17563f();

    /* renamed from: b */
    public static final C22840a f50719b = C22295a.f66207d.m71040Z();

    /* renamed from: c */
    public static final boolean f50720c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32876a(this, args, interfaceC8554b, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f50720c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String mo15833c(FusionFunction.Args args, FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return AbstractC17564g.m57359a().getValue();
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f50719b;
    }
}
