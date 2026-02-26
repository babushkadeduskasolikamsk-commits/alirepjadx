package com.taobao.accs.utl;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class JsonUtility {

    /* loaded from: classes.dex */
    public static class JsonObjectBuilder {
        JSONObject jObject = new JSONObject();

        public JSONObject build() {
            return this.jObject;
        }

        public JsonObjectBuilder put(String str, String str2) throws JSONException {
            if (str2 != null && str != null) {
                try {
                    this.jObject.put(str, str2);
                } catch (JSONException unused) {
                }
            }
            return this;
        }

        public JsonObjectBuilder put(String str, Integer num) throws JSONException {
            if (num != null) {
                try {
                    this.jObject.put(str, num);
                } catch (JSONException unused) {
                }
            }
            return this;
        }

        public JsonObjectBuilder put(String str, Boolean bool) throws JSONException {
            if (bool != null) {
                try {
                    this.jObject.put(str, bool);
                } catch (JSONException unused) {
                }
            }
            return this;
        }

        public JsonObjectBuilder put(String str, Long l11) throws JSONException {
            if (l11 != null) {
                try {
                    this.jObject.put(str, l11);
                } catch (JSONException unused) {
                }
            }
            return this;
        }

        public JsonObjectBuilder put(String str, JSONArray jSONArray) throws JSONException {
            if (jSONArray != null) {
                try {
                    this.jObject.put(str, jSONArray);
                } catch (JSONException unused) {
                }
            }
            return this;
        }
    }

    public static String getString(JSONObject jSONObject, String str, String str2) throws JSONException {
        return (jSONObject != null && jSONObject.has(str)) ? jSONObject.getString(str) : str2;
    }
}
