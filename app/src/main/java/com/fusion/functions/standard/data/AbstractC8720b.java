package com.fusion.functions.standard.data;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import p400lw.InterfaceC18988b;
import p690vy.AbstractC22595a;
import p690vy.AbstractC22596b;

/* renamed from: com.fusion.functions.standard.data.b */
/* loaded from: classes.dex */
public abstract class AbstractC8720b implements FusionFunction {

    /* renamed from: a */
    public final boolean f26946a = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32876a(this, args, interfaceC8554b, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return this.f26946a;
    }

    /* renamed from: d */
    public final Object m32907d(FusionFunction.Args args, FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        List listM71995a = AbstractC22595a.m71995a(args, fusionScope, 1);
        if (listM71995a == null || listM71995a.isEmpty()) {
            return objM32868b;
        }
        if (objM32868b == null || Intrinsics.areEqual(objM32868b, C18668a.INSTANCE)) {
            return null;
        }
        if (objM32868b instanceof InterfaceC18988b) {
            return ((InterfaceC18988b) objM32868b).mo60911a(listM71995a, context);
        }
        if (objM32868b instanceof List) {
            return AbstractC22596b.m71996a((List) objM32868b, listM71995a);
        }
        if (objM32868b instanceof Map) {
            return AbstractC22596b.m71997b((Map) objM32868b, listM71995a);
        }
        throw new IllegalStateException(("Unexpected value for watch: " + objM32868b).toString());
    }
}
