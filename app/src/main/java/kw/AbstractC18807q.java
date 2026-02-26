package kw;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import p690vy.AbstractC22598d;
import uy.AbstractC22301e;
import va0.AbstractC22454i;

/* renamed from: kw.q */
/* loaded from: classes.dex */
public abstract class AbstractC18807q {
    /* renamed from: a */
    public static final JsonElement m60506a(Object obj) {
        if (obj instanceof Number) {
            return AbstractC22454i.m71699b((Number) obj);
        }
        if (obj instanceof String) {
            return AbstractC22454i.m71700c((String) obj);
        }
        if (obj instanceof Boolean) {
            return AbstractC22454i.m71698a((Boolean) obj);
        }
        if (obj instanceof CharSequence) {
            return AbstractC22454i.m71700c(obj.toString());
        }
        if (obj instanceof Character) {
            return AbstractC22454i.m71700c(obj.toString());
        }
        if (obj instanceof AbstractC22301e) {
            return AbstractC22454i.m71700c(obj.toString());
        }
        if (obj instanceof JsonElement) {
            return (JsonElement) obj;
        }
        if (obj instanceof Map) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                JsonElement jsonElementM60506a = m60506a(entry.getValue());
                Pair pairM57998to = jsonElementM60506a != null ? TuplesKt.m57998to(String.valueOf(key), jsonElementM60506a) : null;
                if (pairM57998to != null) {
                    arrayList.add(pairM57998to);
                }
            }
            return new JsonObject(MapsKt.toMap(arrayList));
        }
        if (!(obj instanceof List)) {
            if (obj == null) {
                return C18668a.INSTANCE;
            }
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            JsonElement jsonElementM60506a2 = m60506a(it.next());
            if (jsonElementM60506a2 != null) {
                arrayList2.add(jsonElementM60506a2);
            }
        }
        return new JsonArray(arrayList2);
    }

    /* renamed from: b */
    public static final boolean m60507b(char c11) {
        return c11 != '0';
    }

    /* renamed from: c */
    public static final boolean m60508c(Object obj) {
        if (obj instanceof C18668a) {
            return false;
        }
        if (obj instanceof JsonPrimitive) {
            return m60509d(((JsonPrimitive) obj).mo59971b());
        }
        if (obj instanceof Map) {
            return !((Map) obj).isEmpty();
        }
        if (obj instanceof List) {
            return !((Collection) obj).isEmpty();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return m60509d((String) obj);
        }
        if (obj instanceof Character) {
            return m60507b(((Character) obj).charValue());
        }
        if (obj instanceof Integer) {
            return !Intrinsics.areEqual(obj, (Object) 0);
        }
        if (obj instanceof Long) {
            return !Intrinsics.areEqual(obj, (Object) 0L);
        }
        if (obj instanceof Double) {
            Number number = (Number) obj;
            return (Double.isNaN(number.doubleValue()) || AbstractC22598d.m72001a(number.doubleValue(), 0.0d)) ? false : true;
        }
        if (!(obj instanceof Float)) {
            return (obj instanceof AbstractC22301e.b) && !AbstractC22598d.m72001a(((AbstractC22301e.b) obj).mo71177a(), 0.0d);
        }
        Number number2 = (Number) obj;
        return (Float.isNaN(number2.floatValue()) || AbstractC22598d.m72002b(number2.floatValue(), 0.0f)) ? false : true;
    }

    /* renamed from: d */
    public static final boolean m60509d(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iHashCode = str.hashCode();
        if (iHashCode != 0) {
            if (iHashCode != 48) {
                if (iHashCode != 47602) {
                    if (iHashCode != 78043) {
                        if (iHashCode != 3569038) {
                            if (iHashCode == 97196323 && str.equals("false")) {
                                return false;
                            }
                        } else if (str.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                            return true;
                        }
                    } else if (str.equals("NaN")) {
                        return false;
                    }
                } else if (str.equals("0.0")) {
                    return false;
                }
            } else if (str.equals("0")) {
                return false;
            }
        } else if (str.equals("")) {
            return false;
        }
        Double dM60516k = m60516k(str);
        if (dM60516k != null) {
            return (Double.isNaN(dM60516k.doubleValue()) || AbstractC22598d.m72001a(dM60516k.doubleValue(), 0.0d)) ? false : true;
        }
        AbstractC22301e.b bVarM71175b = AbstractC22301e.f66330a.m71175b(str);
        return bVarM71175b == null || !AbstractC22598d.m72001a(bVarM71175b.mo71177a(), 0.0d);
    }

    /* renamed from: e */
    public static final Character m60510e(Object obj) {
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (obj instanceof String) {
            if (((String) obj).length() == 1) {
                return StringsKt.getOrNull((CharSequence) obj, 0);
            }
            return null;
        }
        if (obj == null) {
            return null;
        }
        return m60510e(m60513h(obj));
    }

    /* renamed from: f */
    public static final Double m60511f(Object obj) {
        if (obj instanceof C18668a) {
            return null;
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof JsonPrimitive) {
            return AbstractC22454i.m71705h((JsonPrimitive) obj);
        }
        if (obj instanceof String) {
            return m60516k((String) obj);
        }
        return null;
    }

    /* renamed from: g */
    public static final Long m60512g(Object obj) {
        if (obj instanceof C18668a) {
            return null;
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
            Long lM71713p = AbstractC22454i.m71713p(jsonPrimitive);
            if (lM71713p != null) {
                return lM71713p;
            }
            Double dM71705h = AbstractC22454i.m71705h(jsonPrimitive);
            if (dM71705h != null) {
                return Long.valueOf((long) dM71705h.doubleValue());
            }
            return null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        Long longOrNull = StringsKt.toLongOrNull(str);
        if (longOrNull != null) {
            return longOrNull;
        }
        Double dM60516k = m60516k(str);
        if (dM60516k != null) {
            return Long.valueOf((long) dM60516k.doubleValue());
        }
        return null;
    }

    /* renamed from: h */
    public static final String m60513h(Object obj) {
        if (obj instanceof C18668a) {
            return null;
        }
        if (obj instanceof JsonPrimitive) {
            return ((JsonPrimitive) obj).mo59971b();
        }
        if (obj instanceof JsonObject) {
            return obj.toString();
        }
        if (obj instanceof JsonArray) {
            return obj.toString();
        }
        if (obj instanceof Map) {
            return m60515j((Map) obj);
        }
        if (obj instanceof List) {
            return m60514i((List) obj);
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof CharSequence) {
            return obj.toString();
        }
        if (obj instanceof Character) {
            return obj.toString();
        }
        if (obj instanceof Integer) {
            return obj.toString();
        }
        if (obj instanceof Long) {
            return obj.toString();
        }
        if (obj instanceof Double) {
            return obj.toString();
        }
        if (obj instanceof Float) {
            return obj.toString();
        }
        if (obj instanceof AbstractC22301e.b) {
            return String.valueOf(((AbstractC22301e.b) obj).mo71177a());
        }
        if (obj instanceof InterfaceC18806p) {
            return obj.toString();
        }
        return null;
    }

    /* renamed from: i */
    public static final String m60514i(List list) {
        return String.valueOf(m60506a(list));
    }

    /* renamed from: j */
    public static final String m60515j(Map map) {
        return String.valueOf(m60506a(map));
    }

    /* renamed from: k */
    public static final Double m60516k(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return StringsKt.toDoubleOrNull(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static final Object m60517l(JsonElement jsonElement) {
        Boolean booleanStrictOrNull;
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof C18668a) {
            return null;
        }
        if (!(jsonElement instanceof JsonPrimitive)) {
            return jsonElement;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
        String strM71703f = AbstractC22454i.m71703f(jsonPrimitive);
        if (strM71703f != null && (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(strM71703f)) != null) {
            return booleanStrictOrNull;
        }
        String strM71703f2 = AbstractC22454i.m71703f(jsonPrimitive);
        Object longOrNull = strM71703f2 != null ? StringsKt.toLongOrNull(strM71703f2) : null;
        if (longOrNull == null) {
            String strM71703f3 = AbstractC22454i.m71703f(jsonPrimitive);
            longOrNull = strM71703f3 != null ? StringsKt.toDoubleOrNull(strM71703f3) : null;
            if (longOrNull == null) {
                if (!jsonPrimitive.mo59972d()) {
                    jsonElement = null;
                }
                JsonPrimitive jsonPrimitive2 = (JsonPrimitive) jsonElement;
                if (jsonPrimitive2 != null) {
                    return AbstractC22454i.m71703f(jsonPrimitive2);
                }
                return null;
            }
        }
        return longOrNull;
    }

    /* renamed from: m */
    public static final Object m60518m(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return obj instanceof JsonElement ? m60517l((JsonElement) obj) : m60519n(obj);
    }

    /* renamed from: n */
    public static final Object m60519n(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return obj instanceof Float ? Double.valueOf(((Number) obj).floatValue()) : obj instanceof Short ? Long.valueOf(((Number) obj).shortValue()) : obj instanceof Byte ? Long.valueOf(((Number) obj).byteValue()) : obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : obj;
    }
}
