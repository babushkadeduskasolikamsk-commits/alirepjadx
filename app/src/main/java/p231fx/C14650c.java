package p231fx;

import com.fusion.C8790l;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: fx.c */
/* loaded from: classes.dex */
public final class C14650c implements FusionFunction {

    /* renamed from: a */
    public static final C14650c f43502a = new C14650c();

    /* renamed from: b */
    public static final C22840a f43503b = C22295a.f66207d.m71046c0();

    /* renamed from: c */
    public static final boolean f43504c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f43504c;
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
        C8790l c8790lMo32412c = context.mo32412c();
        if (c8790lMo32412c != null) {
            return c8790lMo32412c.toString();
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f43503b;
    }
}
