package com.fusion.functions.standard.data;

import com.fusion.C8775g;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.network.C8805a;
import com.fusion.network.FusionNetworkRequest;
import com.fusion.network.InterfaceC8806b;
import com.fusion.nodes.FusionScope;
import ea0.C14208h;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import p661ux.C22295a;
import p724wx.C22840a;

/* loaded from: classes.dex */
public final class ExecuteNetworkRequest implements FusionFunction {

    /* renamed from: a */
    public static final ExecuteNetworkRequest f26940a = new ExecuteNetworkRequest();

    /* renamed from: b */
    public static final C22840a f26941b = C22295a.f66207d.m71010K();

    /* renamed from: c */
    public static final boolean f26942c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(final FusionFunction.Args args, InterfaceC8554b context, final FusionScope fusionScope) {
        FusionNetworkRequest fusionNetworkRequestM33076e;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Map map = objM32868b instanceof Map ? (Map) objM32868b : null;
        if (map == null) {
            m32904e("no meta", 0, fusionScope, args);
            return null;
        }
        try {
            fusionNetworkRequestM33076e = FusionNetworkRequest.f27250m.m33076e(map);
        } catch (Throwable th2) {
            C14208h.m50248g(context.getLogger(), "Fusion request meta parsing error: " + th2, null, null, null, 14, null);
            fusionNetworkRequestM33076e = null;
        }
        if (fusionNetworkRequestM33076e == null) {
            m32904e("no request", 0, fusionScope, args);
            return null;
        }
        Object objMo32426r = context.mo32426r(Reflection.getOrCreateKotlinClass(InterfaceC8806b.class));
        InterfaceC8806b interfaceC8806b = objMo32426r != null ? (InterfaceC8806b) objMo32426r : null;
        if (interfaceC8806b == null) {
            m32904e("no network service", 0, fusionScope, args);
            return null;
        }
        interfaceC8806b.mo20807a(fusionNetworkRequestM33076e, new Function1<C8805a, Unit>() { // from class: com.fusion.functions.standard.data.ExecuteNetworkRequest$eval$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C8805a c8805a) {
                invoke2(c8805a);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C8805a response) {
                Intrinsics.checkNotNullParameter(response, "response");
                FusionScope fusionScope2 = fusionScope;
                FusionFunction.Args args2 = args;
                C8775g c8775gM32936b = C8775g.f27107e.m32936b(false);
                try {
                    ExecuteNetworkRequest.f26940a.m32905f(response, fusionScope2, args2);
                    Unit unit = Unit.INSTANCE;
                    c8775gM32936b.m32932f();
                } finally {
                    c8775gM32936b.m32930a();
                }
            }
        });
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26942c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: e */
    public final void m32904e(String str, int i11, FusionScope fusionScope, FusionFunction.Args args) {
        FusionScope.C8809a c8809a = FusionScope.f27302j;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("reason", str);
        mapCreateMapBuilder.put("failureType", Integer.valueOf(i11));
        Unit unit = Unit.INSTANCE;
        args.m32868b(2, c8809a.m33138b(fusionScope, MapsKt.build(mapCreateMapBuilder)));
    }

    /* renamed from: f */
    public final void m32905f(C8805a c8805a, FusionScope fusionScope, FusionFunction.Args args) {
        C8805a.a aVarM33103a = c8805a.m33103a();
        if (aVarM33103a instanceof C8805a.a.e) {
            args.m32868b(1, FusionScope.f27302j.m33138b(fusionScope, ((C8805a.a.e) c8805a.m33103a()).m33106a()));
            return;
        }
        if (aVarM33103a instanceof C8805a.a.b) {
            m32904e(((C8805a.a.b) c8805a.m33103a()).m33104a(), 0, fusionScope, args);
            return;
        }
        if (aVarM33103a instanceof C8805a.a.c) {
            m32904e("Internet connection problems", 1, fusionScope, args);
            return;
        }
        if (aVarM33103a instanceof C8805a.a.C23689a) {
            m32904e("Error during deserialization process", 2, fusionScope, args);
        } else if (aVarM33103a instanceof C8805a.a.f) {
            m32904e("Unexpected response code", 3, fusionScope, args);
        } else if (aVarM33103a instanceof C8805a.a.d) {
            m32904e(((C8805a.a.d) c8805a.m33103a()).m33105a(), 4, fusionScope, args);
        }
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26941b;
    }
}
