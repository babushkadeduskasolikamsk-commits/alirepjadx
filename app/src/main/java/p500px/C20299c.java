package p500px;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: px.c */
/* loaded from: classes.dex */
public final class C20299c implements FusionFunction {

    /* renamed from: a */
    public static final C20299c f59745a = new C20299c();

    /* renamed from: b */
    public static final C22840a f59746b = C22295a.f66207d.m71113y1();

    /* renamed from: c */
    public static final boolean f59747c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f59747c;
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
        String strM60513h = AbstractC18807q.m60513h(args.m32868b(0, fusionScope));
        if (strM60513h == null) {
            return null;
        }
        return AbstractC20300d.m64983a(strM60513h);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f59746b;
    }
}
