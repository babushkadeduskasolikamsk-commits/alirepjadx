package p400lw;

import com.fusion.AbstractC8798m;
import com.fusion.C8790l;
import com.fusion.InterfaceC8554b;
import com.fusion.identifiers.C8783b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonPrimitive;
import kw.AbstractC18807q;
import p690vy.AbstractC22596b;

/* renamed from: lw.a */
/* loaded from: classes.dex */
public final class C18987a {

    /* renamed from: c */
    public static final a f55333c = new a(null);

    /* renamed from: a */
    public final Map f55334a = new LinkedHashMap();

    /* renamed from: b */
    public final C8790l f55335b = AbstractC8798m.m33054c(C8783b.f27183a.m32990a());

    /* renamed from: lw.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public final List m60895a(List list) {
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
        return TypeIntrinsics.asMutableList(list);
    }

    /* renamed from: b */
    public final Map m60896b(Map map) {
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        return TypeIntrinsics.asMutableMap(map);
    }

    /* renamed from: c */
    public final Integer m60897c(Object obj) {
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        return null;
    }

    /* renamed from: d */
    public final String m60898d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m60899e(InterfaceC8554b interfaceC8554b) {
        if (this.f55335b.m33009e("1.73.0") < 0) {
            return true;
        }
        return !AbstractC8798m.m33053b(interfaceC8554b.mo32412c(), "1.73.0");
    }

    /* renamed from: f */
    public final Object m60900f(InterfaceC8554b interfaceC8554b, Object obj, List list) {
        Object obj2;
        Object obj3;
        Object obj4 = this.f55334a;
        int i11 = 0;
        while (true) {
            LinkedHashMap linkedHashMap = null;
            if (i11 > CollectionsKt.getLastIndex(list) || (obj2 = list.get(i11)) == null) {
                return null;
            }
            if (i11 == CollectionsKt.getLastIndex(list)) {
                return m60909o(obj4, obj2, obj, interfaceC8554b);
            }
            if (m60904j(obj4)) {
                return null;
            }
            if (TypeIntrinsics.isMutableList(obj4)) {
                Integer numM60897c = m60897c(obj2);
                if (numM60897c == null) {
                    return null;
                }
                int iIntValue = numM60897c.intValue();
                List list2 = (List) obj4;
                obj3 = m60895a(list2).get(iIntValue);
                if (m60904j(obj3)) {
                    if (m60903i(list.get(i11 + 1)) && m60899e(interfaceC8554b)) {
                        linkedHashMap = new LinkedHashMap();
                        m60895a(list2).set(iIntValue, linkedHashMap);
                    }
                    obj4 = linkedHashMap;
                }
                obj4 = obj3;
            } else {
                if (!TypeIntrinsics.isMutableMap(obj4)) {
                    throw new IllegalStateException(("Only mutable collection must present by segment " + obj2 + " but was " + Reflection.getOrCreateKotlinClass(obj4.getClass()) + ".").toString());
                }
                String strM60898d = m60898d(obj2);
                if (strM60898d == null) {
                    return null;
                }
                Map map = (Map) obj4;
                obj3 = m60896b(map).get(strM60898d);
                if (m60904j(obj3)) {
                    if (m60903i(list.get(i11 + 1)) && m60899e(interfaceC8554b)) {
                        linkedHashMap = new LinkedHashMap();
                        m60896b(map).put(strM60898d, linkedHashMap);
                    }
                    obj4 = linkedHashMap;
                }
                obj4 = obj3;
            }
            i11++;
        }
    }

    /* renamed from: g */
    public final Object m60901g(List path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return AbstractC22596b.m71997b(this.f55334a, path);
    }

    /* renamed from: h */
    public final Map m60902h() {
        return MapsKt.toMap(this.f55334a);
    }

    /* renamed from: i */
    public final boolean m60903i(Object obj) {
        return (obj != null ? m60898d(obj) : null) != null;
    }

    /* renamed from: j */
    public final boolean m60904j(Object obj) {
        return obj == null || Intrinsics.areEqual(obj, C18668a.INSTANCE);
    }

    /* renamed from: k */
    public final Object m60905k(Map map, String str, Object obj) {
        try {
            return m60896b(map).put(str, obj);
        } catch (UnsupportedOperationException e11) {
            throw new IllegalArgumentException("Unable to put value " + obj + " by key " + str + " because this map is not actually mutable", e11);
        }
    }

    /* renamed from: l */
    public final Map m60906l(Map map) {
        Map map2 = MapsKt.toMap(this.f55334a);
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if ((key instanceof String) && value != null) {
                this.f55334a.put(key, value);
            }
        }
        return map2;
    }

    /* renamed from: m */
    public final Object m60907m(Object obj) {
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(m60907m(it.next()));
            }
            return new ArrayList(arrayList);
        }
        if (obj instanceof Map) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any?, kotlin.Any?>");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                linkedHashMap.put(key != null ? key.toString() : null, m60907m(entry.getValue()));
            }
            return linkedHashMap;
        }
        if (Intrinsics.areEqual(obj, C18668a.INSTANCE)) {
            return null;
        }
        if (!(obj instanceof JsonPrimitive)) {
            return obj;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
        if (jsonPrimitive.mo59972d()) {
            return jsonPrimitive.mo59971b();
        }
        String strMo59971b = jsonPrimitive.mo59971b();
        Object booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(strMo59971b);
        return (booleanStrictOrNull == null && (booleanStrictOrNull = StringsKt.toLongOrNull(strMo59971b)) == null) ? AbstractC18807q.m60516k(strMo59971b) : booleanStrictOrNull;
    }

    /* renamed from: n */
    public final Object m60908n(InterfaceC8554b context, Object obj, List path) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Object objM60907m = m60907m(obj);
        if (!path.isEmpty()) {
            return m60900f(context, objM60907m, path);
        }
        if (path.isEmpty() && (objM60907m instanceof Map)) {
            return m60906l((Map) objM60907m);
        }
        return null;
    }

    /* renamed from: o */
    public final Object m60909o(Object obj, Object obj2, Object obj3, InterfaceC8554b interfaceC8554b) {
        if (obj == null) {
            return null;
        }
        if (TypeIntrinsics.isMutableList(obj)) {
            Integer numM60897c = m60897c(obj2);
            if (numM60897c != null) {
                return m60910p((List) obj, numM60897c.intValue(), obj3);
            }
            throw new IllegalStateException(("Expected array index but was " + obj2).toString());
        }
        if (TypeIntrinsics.isMutableMap(obj)) {
            String strM60898d = m60898d(obj2);
            if (strM60898d != null) {
                return (AbstractC8798m.m33053b(interfaceC8554b.mo32412c(), "1.73.0") || obj3 != null) ? m60905k((Map) obj, strM60898d, obj3) : TypeIntrinsics.asMutableMap((Map) obj).remove(strM60898d);
            }
            throw new IllegalStateException(("Expected dict key but was " + obj2).toString());
        }
        throw new IllegalStateException(("Expected mutable collection by segment " + obj2 + " but was " + Reflection.getOrCreateKotlinClass(obj.getClass()) + ".").toString());
    }

    /* renamed from: p */
    public final Object m60910p(List list, int i11, Object obj) {
        try {
            return m60895a(list).set(i11, obj);
        } catch (UnsupportedOperationException e11) {
            throw new IllegalArgumentException("Unable to set value " + obj + " by index " + i11 + " because this list is not actually mutable", e11);
        }
    }

    public String toString() {
        return "FusionVariablesMap(currentValues=" + m60902h() + ")";
    }
}
