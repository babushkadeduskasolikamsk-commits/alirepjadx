package cy;

import com.fusion.json.identifiers.InterfaceC8787a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* renamed from: cy.c */
/* loaded from: classes4.dex */
public abstract class AbstractC13852c {
    /* renamed from: a */
    public static final List m49140a(JsonArray jsonArray, Map structs, InterfaceC8787a.b schema) {
        Intrinsics.checkNotNullParameter(jsonArray, "<this>");
        Intrinsics.checkNotNullParameter(structs, "structs");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(m49142c(it.next(), structs, schema.m32999a()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final Map m49141b(JsonObject jsonObject, Map structs, InterfaceC8787a.c schema) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(structs, "structs");
        Intrinsics.checkNotNullParameter(schema, "schema");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC8787a interfaceC8787aM33000a = schema.m33000a();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            linkedHashMap.put(entry.getKey(), m49142c(entry.getValue(), structs, interfaceC8787aM33000a));
        }
        return linkedHashMap;
    }

    /* renamed from: c */
    public static final Object m49142c(JsonElement jsonElement, Map structs, InterfaceC8787a schema) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        Intrinsics.checkNotNullParameter(structs, "structs");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (schema instanceof InterfaceC8787a.b) {
            if (jsonElement instanceof JsonArray) {
                return m49140a((JsonArray) jsonElement, structs, (InterfaceC8787a.b) schema);
            }
            return null;
        }
        if (!(schema instanceof InterfaceC8787a.d)) {
            if (schema instanceof InterfaceC8787a.c) {
                if (jsonElement instanceof JsonObject) {
                    return m49141b((JsonObject) jsonElement, structs, (InterfaceC8787a.c) schema);
                }
                return null;
            }
            if (schema instanceof InterfaceC8787a.e) {
                if (jsonElement instanceof JsonObject) {
                    return m49143d((JsonObject) jsonElement, structs, (InterfaceC8787a.e) schema);
                }
                return null;
            }
            if (schema instanceof InterfaceC8787a.a) {
                return jsonElement;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (jsonElement instanceof JsonPrimitive) {
            byte bM33002b = ((InterfaceC8787a.d) schema).m33002b();
            if (bM33002b == 0) {
                return AbstractC13854e.m49148d((JsonPrimitive) jsonElement);
            }
            if (bM33002b == 2) {
                return AbstractC13854e.m49149e((JsonPrimitive) jsonElement);
            }
            if (bM33002b == 3) {
                return AbstractC13854e.m49145a((JsonPrimitive) jsonElement);
            }
            if (bM33002b == 1) {
                return AbstractC13854e.m49147c((JsonPrimitive) jsonElement);
            }
            if (bM33002b == 4) {
                return AbstractC13854e.m49146b((JsonPrimitive) jsonElement);
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final Map m49143d(JsonObject jsonObject, Map structs, InterfaceC8787a.e schema) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(structs, "structs");
        Intrinsics.checkNotNullParameter(schema, "schema");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            Map map = (Map) structs.get(schema.m33003a());
            if (map == null) {
                throw new IllegalStateException(("Schema of struct " + schema.m33003a() + " must exist").toString());
            }
            InterfaceC8787a interfaceC8787a = (InterfaceC8787a) map.get(key);
            if (interfaceC8787a != null) {
                linkedHashMap.put(key, m49142c(value, structs, interfaceC8787a));
            }
        }
        return linkedHashMap;
    }
}
