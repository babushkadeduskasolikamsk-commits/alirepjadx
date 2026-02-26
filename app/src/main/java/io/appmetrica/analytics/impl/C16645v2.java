package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.v2 */
/* loaded from: classes6.dex */
public final class C16645v2 {
    /* renamed from: a */
    public static void m55485a(C16439ml c16439ml, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject != null) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("deeplink_conditions");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                    String strOptString = jSONObjectOptJSONObject2.optString(ExperimentGroupDO.COLUMN_KEY, null);
                    if (!TextUtils.isEmpty(strOptString)) {
                        String strOptString2 = jSONObjectOptJSONObject2.optString("value", null);
                        arrayList.add(new Pair(strOptString, strOptString2 != null ? new C16570s2(strOptString2) : null));
                    }
                }
            }
            c16439ml.f48186t = new C16595t2(arrayList);
        }
    }
}
