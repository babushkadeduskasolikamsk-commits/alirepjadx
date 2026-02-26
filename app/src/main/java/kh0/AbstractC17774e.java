package kh0;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: kh0.e */
/* loaded from: classes6.dex */
public abstract class AbstractC17774e {
    /* renamed from: a */
    public static JSONObject m57926a(String str, String str2) {
        try {
            return new JSONObject().put(str, str2);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }
}
