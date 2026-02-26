package p231fx;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;
import p796yx.AbstractC23266b;

/* renamed from: fx.d */
/* loaded from: classes.dex */
public final class C14651d implements FusionFunction {

    /* renamed from: a */
    public static final C14651d f43505a = new C14651d();

    /* renamed from: b */
    public static final C22840a f43506b = C22295a.f66207d.m71000G1();

    /* renamed from: c */
    public static final boolean f43507c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f43507c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Boolean mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM60513h = AbstractC18807q.m60513h(args.m32868b(0, fusionScope));
        if (strM60513h == null) {
            strM60513h = "";
        }
        String strM60513h2 = AbstractC18807q.m60513h(args.m32868b(1, fusionScope));
        return Boolean.valueOf(AbstractC23266b.m73634b(strM60513h, strM60513h2 != null ? strM60513h2 : ""));
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f43506b;
    }
}
