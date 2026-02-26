package p645ue;

import com.alibaba.fastjson.JSON;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

/* renamed from: ue.b */
/* loaded from: classes.dex */
public abstract class AbstractC22211b {
    /* renamed from: a */
    public static final Map m70842a(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Pair pairM57998to = value == null ? null : TuplesKt.m57998to(str, Intrinsics.areEqual(str, "exposure") ? m70846e(value) : m70847f(value));
            if (pairM57998to != null) {
                arrayList.add(pairM57998to);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    /* renamed from: b */
    public static final String m70843b(Map map, String key) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj instanceof JsonPrimitive) {
            return AbstractC22454i.m71710m((JsonElement) obj).mo59971b();
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    /* renamed from: c */
    public static final void m70844c(Map map, Map dictionary) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(dictionary, "dictionary");
        for (Map.Entry entry : dictionary.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (map.get(str) == null) {
                map.put(str, value);
            }
        }
    }

    /* renamed from: d */
    public static final void m70845d(Map map, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map.get(obj) == null) {
            map.put(obj, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0089 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:2:0x0000, B:4:0x0006, B:11:0x001a, B:12:0x0027, B:14:0x002d, B:21:0x005c, B:19:0x0042, B:22:0x0060, B:24:0x0070, B:28:0x008d, B:27:0x0089, B:7:0x0011, B:9:0x0015, B:29:0x0092), top: B:38:0x0000 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String m70846e(java.lang.Object r10) {
        /*
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Le
            boolean r0 = r10 instanceof java.lang.String     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L11
            r0 = r10
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Le
            com.alibaba.fastjson.JSONObject r0 = com.alibaba.fastjson.JSON.parseObject(r0)     // Catch: java.lang.Throwable -> Le
            goto L18
        Le:
            r0 = move-exception
            goto L97
        L11:
            boolean r0 = r10 instanceof java.util.Map     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L92
            r0 = r10
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> Le
        L18:
            if (r0 == 0) goto L89
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Le
            r1.<init>()     // Catch: java.lang.Throwable -> Le
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> Le
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> Le
        L27:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> Le
            if (r2 == 0) goto L60
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> Le
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> Le
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> Le
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> Le
            r4 = 0
            if (r2 != 0) goto L3f
            goto L5a
        L3f:
            if (r3 != 0) goto L42
            goto L5a
        L42:
            java.lang.String r2 = m70847f(r2)     // Catch: java.lang.Throwable -> Le
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le
            r4.<init>()     // Catch: java.lang.Throwable -> Le
            r4.append(r3)     // Catch: java.lang.Throwable -> Le
            java.lang.String r3 = "="
            r4.append(r3)     // Catch: java.lang.Throwable -> Le
            r4.append(r2)     // Catch: java.lang.Throwable -> Le
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Le
        L5a:
            if (r4 == 0) goto L27
            r1.add(r4)     // Catch: java.lang.Throwable -> Le
            goto L27
        L60:
            java.lang.String r2 = ","
            r8 = 62
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L89
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le
            r1.<init>()     // Catch: java.lang.Throwable -> Le
            java.lang.String r2 = "{"
            r1.append(r2)     // Catch: java.lang.Throwable -> Le
            r1.append(r0)     // Catch: java.lang.Throwable -> Le
            java.lang.String r0 = "}"
            r1.append(r0)     // Catch: java.lang.Throwable -> Le
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L89
            goto L8d
        L89:
            java.lang.String r0 = r10.toString()     // Catch: java.lang.Throwable -> Le
        L8d:
            java.lang.Object r0 = kotlin.Result.m74317constructorimpl(r0)     // Catch: java.lang.Throwable -> Le
            goto La1
        L92:
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Le
            return r10
        L97:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m74317constructorimpl(r0)
        La1:
            java.lang.Throwable r1 = kotlin.Result.m74320exceptionOrNullimpl(r0)
            if (r1 != 0) goto La8
            goto Lac
        La8:
            java.lang.String r0 = r10.toString()
        Lac:
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p645ue.AbstractC22211b.m70846e(java.lang.Object):java.lang.String");
    }

    /* renamed from: f */
    public static final String m70847f(Object obj) {
        Object objM74317constructorimpl;
        String jSONString;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (obj instanceof JsonObject) {
                AbstractC22443a.a aVar = AbstractC22443a.f66721d;
                aVar.mo65355a();
                jSONString = aVar.mo65388b(JsonObject.INSTANCE.serializer(), obj);
            } else if (obj instanceof JsonArray) {
                AbstractC22443a.a aVar2 = AbstractC22443a.f66721d;
                aVar2.mo65355a();
                jSONString = aVar2.mo65388b(JsonArray.INSTANCE.serializer(), obj);
            } else {
                jSONString = ((obj instanceof Map) || (obj instanceof List)) ? JSON.toJSONString(obj) : obj instanceof JsonPrimitive ? AbstractC22454i.m71710m((JsonElement) obj).mo59971b() : obj.toString();
            }
            objM74317constructorimpl = Result.m74317constructorimpl(jSONString);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        String str = (String) objM74317constructorimpl;
        return str == null ? obj.toString() : str;
    }
}
