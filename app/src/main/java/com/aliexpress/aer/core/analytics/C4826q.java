package com.aliexpress.aer.core.analytics;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import va0.AbstractC22454i;

/* renamed from: com.aliexpress.aer.core.analytics.q */
/* loaded from: classes4.dex */
public final class C4826q {

    /* renamed from: b */
    public static final a f17294b = new a(null);

    /* renamed from: a */
    public final Map f17295a;

    /* renamed from: com.aliexpress.aer.core.analytics.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C4826q(Map omitFieldsConfig) {
        Intrinsics.checkNotNullParameter(omitFieldsConfig, "omitFieldsConfig");
        this.f17295a = omitFieldsConfig;
    }

    /* renamed from: b */
    public static /* synthetic */ JsonObject m20166b(C4826q c4826q, JsonObject jsonObject, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return c4826q.m20167a(jsonObject, z11);
    }

    /* renamed from: a */
    public final JsonObject m20167a(JsonObject jsonObject, boolean z11) {
        JsonPrimitive jsonPrimitiveM71710m;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JsonElement jsonElement = (JsonElement) jsonObject.get("actionType");
        List list = (List) this.f17295a.get((jsonElement == null || (jsonPrimitiveM71710m = AbstractC22454i.m71710m(jsonElement)) == null) ? null : jsonPrimitiveM71710m.mo59971b());
        if (list == null) {
            return jsonObject;
        }
        Map mutableMap = MapsKt.toMutableMap(jsonObject);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m20168c(mutableMap, StringsKt.split$default((CharSequence) it.next(), new String[]{"."}, false, 0, 6, (Object) null), z11);
        }
        return new JsonObject(mutableMap);
    }

    /* renamed from: c */
    public final void m20168c(Map map, List list, boolean z11) {
        JsonObject jsonObjectM71709l;
        String str = (String) CollectionsKt.firstOrNull(list);
        if (str == null) {
            return;
        }
        if (list.size() == 1) {
            if (z11) {
                map.put(str, AbstractC22454i.m71700c("omitted"));
                return;
            } else {
                map.remove(str);
                return;
            }
        }
        JsonElement jsonElement = (JsonElement) map.get(str);
        Map mutableMap = (jsonElement == null || (jsonObjectM71709l = AbstractC22454i.m71709l(jsonElement)) == null) ? null : MapsKt.toMutableMap(jsonObjectM71709l);
        if (mutableMap != null) {
            m20168c(mutableMap, CollectionsKt.drop(list, 1), z11);
            map.put(str, new JsonObject(mutableMap));
        }
    }
}
