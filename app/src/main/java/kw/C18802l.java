package kw;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import va0.AbstractC22454i;

/* renamed from: kw.l */
/* loaded from: classes.dex */
public final class C18802l {

    /* renamed from: a */
    public static final C18802l f54433a = new C18802l();

    /* renamed from: a */
    public final InterfaceC18801k m60493a(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof InterfaceC18801k) {
            return (InterfaceC18801k) value;
        }
        if (value instanceof Boolean) {
            return new C18793c(((Boolean) value).booleanValue());
        }
        if (value instanceof Integer) {
            return new C18797g(((Number) value).intValue());
        }
        if (value instanceof Long) {
            return new C18797g(((Number) value).longValue());
        }
        if (value instanceof Float) {
            return new C18795e(((Number) value).floatValue());
        }
        if (value instanceof Double) {
            return new C18795e(((Number) value).doubleValue());
        }
        if (value instanceof String) {
            return new C18800j((String) value);
        }
        if (value instanceof List) {
            return m60496d((List) value);
        }
        if (value instanceof Map) {
            return m60498f((Map) value);
        }
        if (value instanceof JsonElement) {
            return m60494b((JsonElement) value);
        }
        return null;
    }

    /* renamed from: b */
    public final InterfaceC18801k m60494b(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        if (jsonElement instanceof JsonPrimitive) {
            return m60495c((JsonPrimitive) jsonElement);
        }
        if (jsonElement instanceof JsonObject) {
            return m60499g((JsonObject) jsonElement);
        }
        if (jsonElement instanceof JsonArray) {
            return m60497e((JsonArray) jsonElement);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: c */
    public final InterfaceC18801k m60495c(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "jsonPrimitive");
        if (jsonPrimitive instanceof C18668a) {
            return null;
        }
        if (jsonPrimitive.mo59972d()) {
            return new C18800j(jsonPrimitive.mo59971b());
        }
        Boolean boolM71702e = AbstractC22454i.m71702e(jsonPrimitive);
        if (boolM71702e != null) {
            return new C18793c(boolM71702e.booleanValue());
        }
        Long lM71713p = AbstractC22454i.m71713p(jsonPrimitive);
        if (lM71713p != null) {
            return new C18797g(lM71713p.longValue());
        }
        Double dM71705h = AbstractC22454i.m71705h(jsonPrimitive);
        if (dM71705h != null) {
            return new C18795e(dM71705h.doubleValue());
        }
        return null;
    }

    /* renamed from: d */
    public final C18796f m60496d(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC18801k interfaceC18801kM60493a = next != null ? f54433a.m60493a(next) : null;
            if (interfaceC18801kM60493a != null) {
                arrayList.add(interfaceC18801kM60493a);
            }
        }
        return new C18796f(arrayList);
    }

    /* renamed from: e */
    public final C18796f m60497e(JsonArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            InterfaceC18801k interfaceC18801kM60494b = f54433a.m60494b(it.next());
            if (interfaceC18801kM60494b != null) {
                arrayList.add(interfaceC18801kM60494b);
            }
        }
        return new C18796f(arrayList);
    }

    /* renamed from: f */
    public final C18798h m60498f(Map map) {
        InterfaceC18801k interfaceC18801kM60493a;
        Intrinsics.checkNotNullParameter(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null && (interfaceC18801kM60493a = f54433a.m60493a(value)) != null) {
                linkedHashMap.put(String.valueOf(entry.getKey()), interfaceC18801kM60493a);
            }
        }
        return new C18798h(linkedHashMap);
    }

    /* renamed from: g */
    public final C18798h m60499g(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            InterfaceC18801k interfaceC18801kM60494b = f54433a.m60494b(entry.getValue());
            if (interfaceC18801kM60494b != null) {
                linkedHashMap.put(entry.getKey(), interfaceC18801kM60494b);
            }
        }
        return new C18798h(linkedHashMap);
    }
}
