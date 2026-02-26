package p610t;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p235g0.AbstractC14671l;

/* renamed from: t.b */
/* loaded from: classes3.dex */
public class C21654b {
    public static String getJsonString(HashMap<String, C21653a> map) throws JSONException {
        if (map != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                Set<Map.Entry<String, C21653a>> setEntrySet = map.entrySet();
                if (setEntrySet == null) {
                    return "{}";
                }
                for (Map.Entry<String, C21653a> entry : setEntrySet) {
                    C21653a value = entry.getValue();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("count", value.count);
                    jSONObject2.put("failCount", value.failCount);
                    jSONObject2.put("needReinstall", value.needReinstall);
                    jSONObject2.put("lastAccessTime", value.lastAccessTime);
                    jSONObject2.put("name", value.name);
                    jSONObject.put(entry.getKey(), jSONObject2);
                }
                return jSONObject.toString();
            } catch (Exception e11) {
                e11.printStackTrace();
                AbstractC14671l.m51722d("JsonUtil", "缓存算法模块序列化失败 : " + e11.toString());
            }
        }
        return "{}";
    }
}
