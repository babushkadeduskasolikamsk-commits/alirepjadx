package fusion.biz.common;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p724wx.C22840a;
import va0.AbstractC22443a;

/* renamed from: fusion.biz.common.h */
/* loaded from: classes3.dex */
public final class C14562h implements FusionFunction {

    /* renamed from: a */
    public static final C14562h f42978a = new C14562h();

    /* renamed from: b */
    public static final C22840a f42979b = C14569a.f43033d.m51172l();

    /* renamed from: c */
    public static final boolean f42980c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b != null && (strM60513h = AbstractC18807q.m60513h(objM32868b)) != null) {
            Object objM71661h = AbstractC22443a.f66721d.m71661h(strM60513h);
            if (objM71661h instanceof Map) {
                return (Map) objM71661h;
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42980c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42979b;
    }
}
