package va0;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractC18710u0;
import kotlinx.serialization.json.internal.C18704r0;
import kotlinx.serialization.json.internal.JsonDecodingException;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ua0.AbstractC22166s0;

/* renamed from: va0.i */
/* loaded from: classes3.dex */
public abstract class AbstractC22454i {

    /* renamed from: a */
    public static final InterfaceC21492f f66773a = AbstractC22166s0.m70646a("kotlinx.serialization.json.JsonUnquotedLiteral", AbstractC20722a.m66287I(StringCompanionObject.INSTANCE));

    /* renamed from: a */
    public static final JsonPrimitive m71698a(Boolean bool) {
        if (bool == null) {
            return C18668a.INSTANCE;
        }
        return new C22466u(bool, false, null, 4, null);
    }

    /* renamed from: b */
    public static final JsonPrimitive m71699b(Number number) {
        if (number == null) {
            return C18668a.INSTANCE;
        }
        return new C22466u(number, false, null, 4, null);
    }

    /* renamed from: c */
    public static final JsonPrimitive m71700c(String str) {
        if (str == null) {
            return C18668a.INSTANCE;
        }
        return new C22466u(str, true, null, 4, null);
    }

    /* renamed from: d */
    public static final Void m71701d(JsonElement jsonElement, String str) {
        throw new IllegalArgumentException("Element " + Reflection.getOrCreateKotlinClass(jsonElement.getClass()) + " is not a " + str);
    }

    /* renamed from: e */
    public static final Boolean m71702e(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return AbstractC18710u0.m60237d(jsonPrimitive.mo59971b());
    }

    /* renamed from: f */
    public static final String m71703f(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        if (jsonPrimitive instanceof C18668a) {
            return null;
        }
        return jsonPrimitive.mo59971b();
    }

    /* renamed from: g */
    public static final double m71704g(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return Double.parseDouble(jsonPrimitive.mo59971b());
    }

    /* renamed from: h */
    public static final Double m71705h(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return StringsKt.toDoubleOrNull(jsonPrimitive.mo59971b());
    }

    /* renamed from: i */
    public static final float m71706i(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return Float.parseFloat(jsonPrimitive.mo59971b());
    }

    /* renamed from: j */
    public static final int m71707j(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        try {
            long jM60020m = new C18704r0(jsonPrimitive.mo59971b()).m60020m();
            if (-2147483648L <= jM60020m && jM60020m <= 2147483647L) {
                return (int) jM60020m;
            }
            throw new NumberFormatException(jsonPrimitive.mo59971b() + " is not an Int");
        } catch (JsonDecodingException e11) {
            throw new NumberFormatException(e11.getMessage());
        }
    }

    /* renamed from: k */
    public static final JsonArray m71708k(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArray != null) {
            return jsonArray;
        }
        m71701d(jsonElement, "JsonArray");
        throw new KotlinNothingValueException();
    }

    /* renamed from: l */
    public static final JsonObject m71709l(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject != null) {
            return jsonObject;
        }
        m71701d(jsonElement, "JsonObject");
        throw new KotlinNothingValueException();
    }

    /* renamed from: m */
    public static final JsonPrimitive m71710m(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive;
        }
        m71701d(jsonElement, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    /* renamed from: n */
    public static final InterfaceC21492f m71711n() {
        return f66773a;
    }

    /* renamed from: o */
    public static final long m71712o(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        try {
            return new C18704r0(jsonPrimitive.mo59971b()).m60020m();
        } catch (JsonDecodingException e11) {
            throw new NumberFormatException(e11.getMessage());
        }
    }

    /* renamed from: p */
    public static final Long m71713p(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        try {
            return Long.valueOf(new C18704r0(jsonPrimitive.mo59971b()).m60020m());
        } catch (JsonDecodingException unused) {
            return null;
        }
    }
}
