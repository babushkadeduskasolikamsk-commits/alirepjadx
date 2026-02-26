package g90;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import java.util.Map;
import k90.AbstractC17708a;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import kw.C18802l;
import p724wx.C22840a;

/* renamed from: g90.c */
/* loaded from: classes3.dex */
public final class C14794c implements FusionFunction {

    /* renamed from: a */
    public static final C14794c f43742a = new C14794c();

    /* renamed from: b */
    public static final C22840a f43743b = C14569a.f43033d.m51177q();

    /* renamed from: c */
    public static final boolean f43744c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Map mutableMap;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        boolean z11 = objM32868b instanceof Map;
        if ((z11 ? (Map) objM32868b : null) != null) {
            Map mapEmptyMap = z11 ? (Map) objM32868b : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            mutableMap = MapsKt.toMutableMap(C18802l.f54433a.m60498f(mapEmptyMap).m60488d());
        } else {
            String strM60513h = AbstractC18807q.m60513h(objM32868b);
            Object objM32868b2 = args.m32868b(1, fusionScope);
            Map mapEmptyMap2 = objM32868b2 instanceof Map ? (Map) objM32868b2 : null;
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt.emptyMap();
            }
            mutableMap = MapsKt.toMutableMap(C18802l.f54433a.m60498f(mapEmptyMap2).m60488d());
            if (strM60513h == null) {
                strM60513h = "";
            }
            mutableMap.put("name", strM60513h);
        }
        AbstractC14797f.m51971a(mutableMap, context);
        AbstractC17708a.m57665a(context).mo51969a(mutableMap);
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f43744c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f43743b;
    }
}
