package qe0;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import ne0.AbstractC19437f;
import ne0.C19441j;
import p661ux.C22296b;
import p724wx.C22840a;

/* renamed from: qe0.a */
/* loaded from: classes3.dex */
public final class C20469a implements FusionFunction {

    /* renamed from: a */
    public static final C20469a f60194a = new C20469a();

    /* renamed from: b */
    public static final C22840a f60195b = C22296b.f66285d.m71126f();

    /* renamed from: c */
    public static final boolean f60196c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM65463d = m65463d(args, fusionScope);
        if (strM65463d == null) {
            return null;
        }
        return AbstractC19437f.m62344b(context).m62339b().m62356a(strM65463d);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f60196c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final String m65463d(FusionFunction.Args args, FusionScope fusionScope) {
        Object objM32868b = args.m32868b(0, fusionScope);
        String str = objM32868b instanceof String ? (String) objM32868b : null;
        if (str != null) {
            return C19441j.m62350b(str);
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f60195b;
    }
}
