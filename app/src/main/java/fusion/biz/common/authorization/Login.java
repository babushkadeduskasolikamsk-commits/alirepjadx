package fusion.biz.common.authorization;

import com.fusion.C8775g;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import p724wx.C22840a;

/* loaded from: classes3.dex */
public final class Login implements FusionFunction {

    /* renamed from: a */
    public static final Login f42957a = new Login();

    /* renamed from: b */
    public static final C22840a f42958b = C14569a.f43033d.m51173m();

    /* renamed from: c */
    public static final boolean f42959c = false;

    /* renamed from: e */
    public static final void m51122e(FusionScope fusionScope, FusionFunction.Args args, boolean z11) {
        FusionScope fusionScopeM33138b = FusionScope.f27302j.m33138b(fusionScope, Boolean.valueOf(z11));
        C8775g c8775gM32936b = C8775g.f27107e.m32936b(false);
        try {
            args.m32868b(0, fusionScopeM33138b);
            c8775gM32936b.m32932f();
        } finally {
            c8775gM32936b.m32930a();
        }
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC14552a interfaceC14552aM51123a = AbstractC14553b.m51123a(context);
        if (interfaceC14552aM51123a == null) {
            m51122e(fusionScope, args, false);
            return null;
        }
        if (interfaceC14552aM51123a.mo20851a()) {
            m51122e(fusionScope, args, true);
            return null;
        }
        interfaceC14552aM51123a.mo20852b(new Login$eval$1(fusionScope, args));
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42959c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42958b;
    }
}
