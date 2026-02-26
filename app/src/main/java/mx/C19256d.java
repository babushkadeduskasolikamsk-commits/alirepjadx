package mx;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: mx.d */
/* loaded from: classes.dex */
public final class C19256d implements FusionFunction {

    /* renamed from: a */
    public static final C19256d f56401a = new C19256d();

    /* renamed from: b */
    public static final C22840a f56402b = C22295a.f66207d.m71070k0();

    /* renamed from: c */
    public static final boolean f56403c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM33126r;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Integer num = objM32868b instanceof Integer ? (Integer) objM32868b : null;
        if (fusionScope == null || (objM33126r = fusionScope.m33126r(num)) == null) {
            return null;
        }
        return AbstractC18807q.m60518m(objM33126r);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f56403c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f56402b;
    }
}
