package p231fx;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.identifiers.C8783b;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: fx.b */
/* loaded from: classes.dex */
public final class C14649b implements FusionFunction {

    /* renamed from: a */
    public static final C14649b f43499a = new C14649b();

    /* renamed from: b */
    public static final C22840a f43500b = C22295a.f66207d.m71034W();

    /* renamed from: c */
    public static final boolean f43501c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f43501c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return C8783b.f27183a.m32990a();
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f43500b;
    }
}
