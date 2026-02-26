package gg;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kw.AbstractC18807q;
import va0.AbstractC22454i;

/* renamed from: gg.a */
/* loaded from: classes.dex */
public abstract class AbstractC14837a {
    /* renamed from: a */
    public static final Boolean m52028a(JsonObject jsonObject, String key) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement jsonElement = (JsonElement) jsonObject.get(key);
        if (jsonElement != null) {
            return Boolean.valueOf(AbstractC18807q.m60508c(jsonElement));
        }
        return null;
    }

    /* renamed from: b */
    public static final String m52029b(JsonObject jsonObject, String key) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement jsonElement = (JsonElement) jsonObject.get(key);
        if (jsonElement != null) {
            return AbstractC18807q.m60513h(jsonElement);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Boolean] */
    /* renamed from: c */
    public static final Object m52030c(JsonElement jsonElement) {
        String strM71703f;
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof C18668a) {
            return null;
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            JsonElement jsonElement2 = jsonElement;
            if (!jsonPrimitive.mo59972d()) {
                jsonElement2 = null;
            }
            JsonPrimitive jsonPrimitive2 = (JsonPrimitive) jsonElement2;
            if (jsonPrimitive2 != null && (strM71703f = AbstractC22454i.m71703f(jsonPrimitive2)) != null) {
                return strM71703f;
            }
            String strM71703f2 = AbstractC22454i.m71703f(jsonPrimitive);
            jsonElement = strM71703f2 != null ? StringsKt.toBooleanStrictOrNull(strM71703f2) : null;
            if (jsonElement == null) {
                String strM71703f3 = AbstractC22454i.m71703f(jsonPrimitive);
                jsonElement = strM71703f3 != null ? StringsKt.toLongOrNull(strM71703f3) : null;
                if (jsonElement == null) {
                    String strM71703f4 = AbstractC22454i.m71703f(jsonPrimitive);
                    Double doubleOrNull = strM71703f4 != null ? StringsKt.toDoubleOrNull(strM71703f4) : null;
                    return doubleOrNull == null ? AbstractC22454i.m71703f(jsonPrimitive) : doubleOrNull;
                }
            }
        }
        return jsonElement;
    }
}
