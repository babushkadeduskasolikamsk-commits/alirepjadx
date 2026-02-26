package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.y6 */
/* loaded from: classes6.dex */
public final class C16724y6 {

    /* renamed from: a */
    public final C16189cl f48886a = new C16189cl();

    /* renamed from: b */
    public Map f48887b = MapsKt.emptyMap();

    /* renamed from: c */
    public Map f48888c = MapsKt.emptyMap();

    /* renamed from: d */
    public IdentifiersResult f48889d;

    /* renamed from: a */
    public final synchronized void m55578a(IdentifiersResult identifiersResult) {
        HashMap map;
        Map mapEmptyMap;
        List listM54432a;
        String str;
        try {
            IdentifiersResult identifiersResult2 = this.f48889d;
            String str2 = identifiersResult2 != null ? identifiersResult2.f48947id : null;
            if (str2 == null || str2.length() == 0 || ((str = identifiersResult.f48947id) != null && str.length() != 0)) {
                this.f48889d = identifiersResult;
                String str3 = identifiersResult.f48947id;
                if (str3 == null) {
                    map = null;
                } else {
                    map = new HashMap();
                    try {
                        JSONObject jSONObject = new JSONObject(str3);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            try {
                                ArrayList arrayListM54432a = AbstractC16055Xa.m54432a(new JSONArray(jSONObject.optString(next)));
                                if (arrayListM54432a != null) {
                                    map.put(next, arrayListM54432a);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (map != null) {
                    mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                    for (Map.Entry entry : map.entrySet()) {
                        mapEmptyMap.put(entry.getKey(), new IdentifiersResult(String.valueOf(AbstractC16055Xa.m54435a((List) entry.getValue())), identifiersResult.status, identifiersResult.errorExplanation));
                    }
                } else {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                this.f48888c = mapEmptyMap;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapEmptyMap.size()));
                for (Map.Entry entry2 : mapEmptyMap.entrySet()) {
                    Object key = entry2.getKey();
                    String str4 = ((IdentifiersResult) entry2.getValue()).f48947id;
                    if (str4 == null) {
                        listM54432a = null;
                    } else {
                        try {
                            listM54432a = AbstractC16055Xa.m54432a(new JSONArray(str4));
                        } catch (Throwable unused3) {
                        }
                    }
                    if (listM54432a == null) {
                        listM54432a = CollectionsKt.emptyList();
                    }
                    linkedHashMap.put(key, listM54432a);
                }
                this.f48887b = linkedHashMap;
            }
        } finally {
        }
    }

    /* renamed from: a */
    public final synchronized void m55579a(List list, HashMap map) {
        IdentifierStatus identifierStatus;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                List list2 = (List) this.f48887b.get(str);
                if (list2 != null && !list2.isEmpty()) {
                    linkedHashMap.put(str, list2);
                }
            }
            C16189cl c16189cl = this.f48886a;
            String strM54431a = AbstractC16055Xa.m54431a((Map) linkedHashMap);
            IdentifiersResult identifiersResult = this.f48889d;
            if (identifiersResult == null || (identifierStatus = identifiersResult.status) == null) {
                identifierStatus = IdentifierStatus.UNKNOWN;
            }
            map.put("appmetrica_custom_sdk_hosts", c16189cl.m54678a(new IdentifiersResult(strM54431a, identifierStatus, identifiersResult != null ? identifiersResult.errorExplanation : null)));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
