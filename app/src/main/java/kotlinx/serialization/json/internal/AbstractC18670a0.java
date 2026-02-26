package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonNames;
import kotlinx.serialization.json.internal.C18711v;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;
import va0.AbstractC22443a;
import va0.AbstractC22448c0;
import va0.InterfaceC22468w;

/* renamed from: kotlinx.serialization.json.internal.a0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18670a0 {

    /* renamed from: a */
    public static final C18711v.a f54188a = new C18711v.a();

    /* renamed from: b */
    public static final C18711v.a f54189b = new C18711v.a();

    /* renamed from: b */
    public static final Map m60032b(InterfaceC21492f interfaceC21492f, AbstractC22443a abstractC22443a) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zM60034d = m60034d(abstractC22443a, interfaceC21492f);
        m60043m(interfaceC21492f, abstractC22443a);
        int iMo68982d = interfaceC21492f.mo68982d();
        for (int i11 = 0; i11 < iMo68982d; i11++) {
            List listMo68984f = interfaceC21492f.mo68984f(i11);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo68984f) {
                if (obj instanceof JsonNames) {
                    arrayList.add(obj);
                }
            }
            JsonNames jsonNames = (JsonNames) CollectionsKt.singleOrNull((List) arrayList);
            if (jsonNames != null && (strArrNames = jsonNames.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zM60034d) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    }
                    m60033c(linkedHashMap, interfaceC21492f, lowerCase2, i11);
                }
            }
            if (zM60034d) {
                lowerCase = interfaceC21492f.mo68983e(i11).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                m60033c(linkedHashMap, interfaceC21492f, lowerCase, i11);
            }
        }
        return linkedHashMap.isEmpty() ? MapsKt.emptyMap() : linkedHashMap;
    }

    /* renamed from: c */
    public static final void m60033c(Map map, InterfaceC21492f interfaceC21492f, String str, int i11) {
        String str2 = Intrinsics.areEqual(interfaceC21492f.getKind(), AbstractC21500n.b.f63756a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i11));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for " + str2 + ' ' + interfaceC21492f.mo68983e(i11) + " is already one of the names for " + str2 + ' ' + interfaceC21492f.mo68983e(((Number) MapsKt.getValue(map, str)).intValue()) + " in " + interfaceC21492f);
    }

    /* renamed from: d */
    public static final boolean m60034d(AbstractC22443a abstractC22443a, InterfaceC21492f interfaceC21492f) {
        return abstractC22443a.m71659f().m71684h() && Intrinsics.areEqual(interfaceC21492f.getKind(), AbstractC21500n.b.f63756a);
    }

    /* renamed from: e */
    public static final Map m60035e(final AbstractC22443a abstractC22443a, final InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(abstractC22443a, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (Map) AbstractC22448c0.m71670a(abstractC22443a).m60240b(descriptor, f54188a, new Function0() { // from class: kotlinx.serialization.json.internal.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC18670a0.m60036f(descriptor, abstractC22443a);
            }
        });
    }

    /* renamed from: f */
    public static final Map m60036f(InterfaceC21492f interfaceC21492f, AbstractC22443a abstractC22443a) {
        return m60032b(interfaceC21492f, abstractC22443a);
    }

    /* renamed from: g */
    public static final C18711v.a m60037g() {
        return f54188a;
    }

    /* renamed from: h */
    public static final String m60038h(InterfaceC21492f interfaceC21492f, AbstractC22443a json, int i11) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        m60043m(interfaceC21492f, json);
        return interfaceC21492f.mo68983e(i11);
    }

    /* renamed from: i */
    public static final int m60039i(InterfaceC21492f interfaceC21492f, AbstractC22443a json, String name) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        if (m60034d(json, interfaceC21492f)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return m60042l(interfaceC21492f, json, lowerCase);
        }
        m60043m(interfaceC21492f, json);
        int iMo68981c = interfaceC21492f.mo68981c(name);
        return (iMo68981c == -3 && json.m71659f().m71691o()) ? m60042l(interfaceC21492f, json, name) : iMo68981c;
    }

    /* renamed from: j */
    public static final int m60040j(InterfaceC21492f interfaceC21492f, AbstractC22443a json, String name, String suffix) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        int iM60039i = m60039i(interfaceC21492f, json, name);
        if (iM60039i != -3) {
            return iM60039i;
        }
        throw new SerializationException(interfaceC21492f.mo68986h() + " does not contain element with name '" + name + '\'' + suffix);
    }

    /* renamed from: k */
    public static /* synthetic */ int m60041k(InterfaceC21492f interfaceC21492f, AbstractC22443a abstractC22443a, String str, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        return m60040j(interfaceC21492f, abstractC22443a, str, str2);
    }

    /* renamed from: l */
    public static final int m60042l(InterfaceC21492f interfaceC21492f, AbstractC22443a abstractC22443a, String str) {
        Integer num = (Integer) m60035e(abstractC22443a, interfaceC21492f).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* renamed from: m */
    public static final InterfaceC22468w m60043m(InterfaceC21492f interfaceC21492f, AbstractC22443a json) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        if (Intrinsics.areEqual(interfaceC21492f.getKind(), AbstractC21501o.a.f63757a)) {
            json.m71659f().m71688l();
        }
        return null;
    }
}
