package com.fusion.functions.standard.map;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.map.p */
/* loaded from: classes.dex */
public final class C8755p implements FusionFunction {

    /* renamed from: a */
    public static final C8755p f27043a = new C8755p();

    /* renamed from: b */
    public static final C22840a f27044b = C22295a.f66207d.m71035W0();

    /* renamed from: c */
    public static final boolean f27045c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Map map = TypeIntrinsics.isMutableMap(objM32868b) ? (Map) objM32868b : null;
        if (map == null) {
            return null;
        }
        Object objM32868b2 = args.m32868b(1, fusionScope);
        String str = objM32868b2 instanceof String ? (String) objM32868b2 : null;
        if (str == null) {
            return null;
        }
        return TypeIntrinsics.asMutableMap(map).remove(str);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27045c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27044b;
    }
}
