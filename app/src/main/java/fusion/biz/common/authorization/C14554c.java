package fusion.biz.common.authorization;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: fusion.biz.common.authorization.c */
/* loaded from: classes3.dex */
public final class C14554c implements FusionFunction {

    /* renamed from: a */
    public static final C14554c f42960a = new C14554c();

    /* renamed from: b */
    public static final C22840a f42961b = C14569a.f43033d.m51164d();

    /* renamed from: c */
    public static final boolean f42962c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM32868b;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC14552a interfaceC14552aM51123a = AbstractC14553b.m51123a(context);
        if (interfaceC14552aM51123a != null && (objM32868b = args.m32868b(0, fusionScope)) != null) {
            interfaceC14552aM51123a.mo20853c(AbstractC18807q.m60508c(objM32868b));
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42962c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42961b;
    }
}
