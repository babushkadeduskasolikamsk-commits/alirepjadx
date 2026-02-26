package com.p117my.tracker.personalize;

import android.text.TextUtils;
import androidx.camera.core.impl.AbstractC1030f2;
import com.p117my.tracker.obfuscated.C12728v0;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.my.tracker.personalize.d */
/* loaded from: classes5.dex */
final class C12750d extends AbstractC12748b<List<PersonalizePlacement>> {
    /* renamed from: b */
    public static C12749c<PersonalizeItem> m46520b(JSONObject jSONObject) {
        String strM46519a = m46519a(jSONObject, "sku", "payload", "value", "discount_value", "price", "discount_price");
        if (strM46519a != null) {
            return new C12749c<>(null, strM46519a);
        }
        String strOptString = jSONObject.optString("sku");
        if (TextUtils.isEmpty(strOptString)) {
            return m46518a("Invalid value for key: ", "sku");
        }
        String strOptString2 = jSONObject.optString("payload");
        if (TextUtils.isEmpty(strOptString2)) {
            return m46518a("Invalid value for key: ", "payload");
        }
        return new C12749c<>(new PersonalizeItem(strOptString, strOptString2, jSONObject.optDouble("price"), jSONObject.optDouble("discount_price"), jSONObject.optInt("value"), jSONObject.optInt("discount_value")), null);
    }

    /* renamed from: c */
    public static C12749c<PersonalizeOffer> m46521c(JSONObject jSONObject) {
        String str;
        StringBuilder sb2;
        String strM46519a = m46519a(jSONObject, "offer_id", "subitems");
        if (strM46519a != null) {
            return new C12749c<>(null, strM46519a);
        }
        int iOptInt = jSONObject.optInt("offer_id");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subitems");
        if (jSONArrayOptJSONArray == null) {
            return m46518a("No value for key: ", "subitems");
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            C12749c<PersonalizeItem> c12749cM46520b = m46520b(jSONArrayOptJSONArray.optJSONObject(i11));
            String strM46516a = c12749cM46520b.m46516a();
            if (TextUtils.isEmpty(strM46516a)) {
                PersonalizeItem personalizeItemM46517b = c12749cM46520b.m46517b();
                if (personalizeItemM46517b == null) {
                    str = "Can't parse item " + i11 + " without errors";
                    arrayList2.add(str);
                    sb2 = new StringBuilder();
                } else {
                    arrayList.add(personalizeItemM46517b);
                }
            } else {
                str = "Can't parse item " + i11 + " with errors: " + strM46516a;
                arrayList2.add(str);
                sb2 = new StringBuilder();
            }
            sb2.append("PersonalizePlacementsParser: ");
            sb2.append(str);
            C12728v0.m46439a(sb2.toString());
        }
        return arrayList2.size() > 0 ? new C12749c<>(null, AbstractC1030f2.m4094a(AVFSCacheConstants.COMMA_SEP, arrayList2)) : new C12749c<>(new PersonalizeOffer(iOptInt, arrayList), null);
    }

    /* renamed from: d */
    public static C12749c<PersonalizePlacement> m46522d(JSONObject jSONObject) {
        String strM46519a = m46519a(jSONObject, "placement_id", "test_id", "group_id", "offer");
        if (strM46519a != null) {
            return new C12749c<>(null, strM46519a);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("offer");
        if (jSONObjectOptJSONObject == null) {
            return m46518a("Invalid value for key: ", "offer");
        }
        C12749c<PersonalizeOffer> c12749cM46521c = m46521c(jSONObjectOptJSONObject);
        String strM46516a = c12749cM46521c.m46516a();
        if (strM46516a != null) {
            C12728v0.m46439a("PersonalizePlacementsParser: Can't parse offer's object with error: " + strM46516a);
            return new C12749c<>(null, strM46516a);
        }
        PersonalizeOffer personalizeOfferM46517b = c12749cM46521c.m46517b();
        if (personalizeOfferM46517b == null) {
            return m46518a("Can't parse offer's object without error from parser", null);
        }
        String strOptString = jSONObject.optString("placement_id");
        return TextUtils.isEmpty(strOptString) ? m46518a("Invalid value for key: ", "placement_id") : new C12749c<>(new PersonalizePlacement(strOptString, jSONObject.optInt("group_id"), jSONObject.optInt("test_id"), personalizeOfferM46517b), null);
    }

    @Override // com.p117my.tracker.personalize.AbstractC12748b
    /* renamed from: a */
    public C12749c<List<PersonalizePlacement>> mo46515a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("errors");
        ArrayList arrayList = new ArrayList();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                arrayList.add(next + ": " + jSONObjectOptJSONObject.optString(next));
            }
            return new C12749c<>(null, AbstractC1030f2.m4094a(AVFSCacheConstants.COMMA_SEP, arrayList));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray == null) {
            return m46518a("No value for key: ", "data");
        }
        if (jSONArrayOptJSONArray.length() == 0) {
            return m46518a("No placements in the list");
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            C12749c<PersonalizePlacement> c12749cM46522d = m46522d(jSONArrayOptJSONArray.optJSONObject(i11));
            String strM46516a = c12749cM46522d.m46516a();
            if (strM46516a != null) {
                C12728v0.m46439a("PersonalizePlacementsParser: Placement parsing error: " + strM46516a);
            } else {
                PersonalizePlacement personalizePlacementM46517b = c12749cM46522d.m46517b();
                if (personalizePlacementM46517b != null) {
                    arrayList2.add(personalizePlacementM46517b);
                }
            }
        }
        return arrayList2.isEmpty() ? m46518a("No placements in the list") : new C12749c<>(arrayList2, null);
    }

    /* renamed from: a */
    public static <T> C12749c<T> m46518a(String... strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            sb2.append(str);
        }
        String string = sb2.toString();
        C12728v0.m46439a("PersonalizePlacementsParser: " + string);
        return new C12749c<>(null, string);
    }

    /* renamed from: a */
    public static String m46519a(JSONObject jSONObject, String... strArr) {
        for (String str : strArr) {
            if (!jSONObject.has(str)) {
                String str2 = "No value for key: " + str;
                C12728v0.m46439a("PersonalizePlacementsParser: " + str2);
                return str2;
            }
        }
        return null;
    }
}
