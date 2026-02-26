package com.fusion.functions.standard.core;

import com.fusion.FusionContext;
import com.fusion.FusionLoggerKt;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import ea0.C14207g;
import ea0.C14208h;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import p661ux.C22295a;
import p724wx.C22840a;

/* loaded from: classes.dex */
public final class Log implements FusionFunction {

    /* renamed from: a */
    public static final Log f26924a = new Log();

    /* renamed from: b */
    public static final C22840a f26925b = C22295a.f66207d.m71088q0();

    /* renamed from: c */
    public static final boolean f26926c = false;

    /* renamed from: f */
    public static final void m32898f(C14207g c14207g, String str, Object obj) {
        if (obj instanceof Number) {
            c14207g.m50241b(str, (Number) obj);
            return;
        }
        if (obj instanceof String) {
            c14207g.m50242c(str, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            c14207g.m50243d(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof JsonElement) {
            m32898f(c14207g, str, AbstractC18807q.m60517l((JsonElement) obj));
        } else {
            c14207g.m50242c(str, String.valueOf(obj));
        }
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Long lM60512g = AbstractC18807q.m60512g(args.m32868b(0, fusionScope));
        int iLongValue = lM60512g != null ? (int) lM60512g.longValue() : 1;
        String strM60513h = AbstractC18807q.m60513h(args.m32868b(1, fusionScope));
        if (strM60513h == null) {
            strM60513h = "message can't be retrieved";
        }
        String str = strM60513h;
        Object objM32868b = args.m32868b(2, fusionScope);
        final Map map = objM32868b instanceof Map ? (Map) objM32868b : null;
        C14208h.m50249i(FusionLoggerKt.m32443e(context.getLogger(), context, fusionScope), iLongValue, str, null, null, new Function1<C14207g, Unit>() { // from class: com.fusion.functions.standard.core.Log$eval$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C14207g c14207g) {
                invoke2(c14207g);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C14207g it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Map<?, ?> map2 = map;
                if (map2 != null) {
                    Log.f26924a.m32899e(it, map2);
                }
            }
        }, 12, null);
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26926c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: e */
    public final void m32899e(C14207g c14207g, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String strM60513h = AbstractC18807q.m60513h(entry.getKey());
            if (strM60513h != null) {
                m32898f(c14207g, strM60513h, entry.getValue());
            }
        }
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26925b;
    }
}
