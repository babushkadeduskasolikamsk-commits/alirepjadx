package fusion.biz.common;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: fusion.biz.common.d */
/* loaded from: classes3.dex */
public final class C14558d implements FusionFunction {

    /* renamed from: a */
    public static final C14558d f42969a = new C14558d();

    /* renamed from: b */
    public static final C22840a f42970b = C14569a.f43033d.m51167g();

    /* renamed from: c */
    public static final boolean f42971c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Object objM32868b;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b2 = args.m32868b(0, fusionScope);
        if (objM32868b2 == null || (strM60513h = AbstractC18807q.m60513h(objM32868b2)) == null || (objM32868b = args.m32868b(1, fusionScope)) == null) {
            return null;
        }
        boolean zM60508c = AbstractC18807q.m60508c(objM32868b);
        int length = strM60513h.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = strM60513h.charAt(i11);
            if (cCharAt == '%' || (zM60508c && cCharAt == '+')) {
                return AbstractC14559e.m51128c(strM60513h, i11, zM60508c);
            }
        }
        return strM60513h;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42971c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42970b;
    }
}
