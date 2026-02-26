package ru.aliexpress.mixer.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kw.AbstractC18807q;
import kw.C18798h;
import kw.C18802l;
import ne0.AbstractC19432a;
import ne0.AbstractC19433b;
import p661ux.C22296b;
import p724wx.C22840a;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

/* loaded from: classes3.dex */
public final class HandleDeepLink implements FusionFunction {

    /* renamed from: a */
    public static final HandleDeepLink f62145a = new HandleDeepLink();

    /* renamed from: b */
    public static final C22840a f62146b = C22296b.f66285d.m71131k();

    /* renamed from: c */
    public static final boolean f62147c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(final FusionFunction.Args args, InterfaceC8554b context, final FusionScope fusionScope) {
        C18798h c18798hM60498f;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM67173d = m67173d(args, fusionScope);
        Map mapM67174e = m67174e(args, fusionScope);
        Map mapM60488d = (mapM67174e == null || (c18798hM60498f = C18802l.f54433a.m60498f(mapM67174e)) == null) ? null : c18798hM60498f.m60488d();
        if (mapM60488d == null) {
            mapM60488d = MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapM60488d.size()));
        for (Map.Entry entry : mapM60488d.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof List ? true : value instanceof Map) {
                JsonElement jsonElementM60506a = AbstractC18807q.m60506a(value);
                if (jsonElementM60506a == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                value = AbstractC22443a.f66721d.mo65388b(JsonElement.INSTANCE.serializer(), jsonElementM60506a);
            }
            linkedHashMap.put(key, value);
        }
        if (strM67173d != null) {
            AbstractC19433b.m62332a(context).mo20779a(strM67173d, linkedHashMap, AbstractC19432a.m62329a(context), new Function1<Boolean, Unit>() { // from class: ru.aliexpress.mixer.fusion.functions.HandleDeepLink$eval$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z11) {
                    args.m32868b(2, FusionScope.f27302j.m33138b(fusionScope, AbstractC22454i.m71698a(Boolean.valueOf(z11))));
                }
            });
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f62147c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final String m67173d(FusionFunction.Args args, FusionScope fusionScope) {
        Object objM32868b = args.m32868b(0, fusionScope);
        Object objM60518m = objM32868b != null ? AbstractC18807q.m60518m(objM32868b) : null;
        if (objM60518m instanceof String) {
            return (String) objM60518m;
        }
        return null;
    }

    /* renamed from: e */
    public final Map m67174e(FusionFunction.Args args, FusionScope fusionScope) {
        Object objM32868b = args.m32868b(1, fusionScope);
        if (objM32868b instanceof Map) {
            return (Map) objM32868b;
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f62146b;
    }
}
