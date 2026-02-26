package p199ex;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;
import uy.AbstractC22301e;
import uy.C22300d;

/* renamed from: ex.b */
/* loaded from: classes.dex */
public final class C14311b implements FusionFunction {

    /* renamed from: a */
    public static final C14311b f42234a = new C14311b();

    /* renamed from: b */
    public static final C22840a f42235b = C22295a.f66207d.m71097t0();

    /* renamed from: c */
    public static final boolean f42236c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42236c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C22300d mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        AbstractC22301e.b bVarM33479c = c8855a.m33479c(args.m32868b(0, fusionScope));
        AbstractC22301e.b bVarM33479c2 = c8855a.m33479c(args.m32868b(1, fusionScope));
        if (bVarM33479c2 == null) {
            bVarM33479c2 = bVarM33479c;
        }
        AbstractC22301e.b bVarM33479c3 = c8855a.m33479c(args.m32868b(2, fusionScope));
        if (bVarM33479c3 == null) {
            bVarM33479c3 = bVarM33479c;
        }
        AbstractC22301e.b bVarM33479c4 = c8855a.m33479c(args.m32868b(3, fusionScope));
        if (bVarM33479c4 == null) {
            bVarM33479c4 = bVarM33479c;
        }
        AbstractC22301e.b bVarM33479c5 = c8855a.m33479c(args.m32868b(4, fusionScope));
        if (bVarM33479c5 != null) {
            bVarM33479c = bVarM33479c5;
        }
        return new C22300d(bVarM33479c2, bVarM33479c3, bVarM33479c4, bVarM33479c);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42235b;
    }
}
