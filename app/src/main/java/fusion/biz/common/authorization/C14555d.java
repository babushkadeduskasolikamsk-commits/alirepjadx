package fusion.biz.common.authorization;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import p724wx.C22840a;

/* renamed from: fusion.biz.common.authorization.d */
/* loaded from: classes3.dex */
public final class C14555d implements FusionFunction {

    /* renamed from: a */
    public static final C14555d f42963a = new C14555d();

    /* renamed from: b */
    public static final C22840a f42964b = C14569a.f43033d.m51181u();

    /* renamed from: c */
    public static final boolean f42965c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42965c;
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
        InterfaceC14552a interfaceC14552aM51123a = AbstractC14553b.m51123a(context);
        return interfaceC14552aM51123a == null ? Boolean.FALSE : Boolean.valueOf(interfaceC14552aM51123a.mo20851a());
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42964b;
    }
}
