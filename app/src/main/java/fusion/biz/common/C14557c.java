package fusion.biz.common;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: fusion.biz.common.c */
/* loaded from: classes3.dex */
public final class C14557c implements FusionFunction {

    /* renamed from: a */
    public static final C14557c f42966a = new C14557c();

    /* renamed from: b */
    public static final C22840a f42967b = C14569a.f43033d.m51166f();

    /* renamed from: c */
    public static final boolean f42968c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM32868b;
        Object objM60518m;
        String string;
        String string2;
        Object objM60518m2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC14551a interfaceC14551aM51125a = AbstractC14556b.m51125a(context);
        if (interfaceC14551aM51125a != null && (objM32868b = args.m32868b(0, fusionScope)) != null && (objM60518m = AbstractC18807q.m60518m(objM32868b)) != null && (string = objM60518m.toString()) != null) {
            Object objM32868b2 = args.m32868b(1, fusionScope);
            if (objM32868b2 == null || (objM60518m2 = AbstractC18807q.m60518m(objM32868b2)) == null || (string2 = objM60518m2.toString()) == null) {
                string2 = "";
            }
            interfaceC14551aM51125a.mo20866a(string, string2);
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42968c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42967b;
    }
}
