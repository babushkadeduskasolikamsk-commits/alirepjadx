package gu;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: gu.b */
/* loaded from: classes4.dex */
public class C14961b {

    /* renamed from: a */
    public WVCallBackContext f44218a;

    /* renamed from: b */
    public boolean f44219b = false;

    /* renamed from: c */
    public JSONObject f44220c = new JSONObject();

    /* renamed from: d */
    public String f44221d = null;

    public C14961b(WVCallBackContext wVCallBackContext) {
        this.f44218a = null;
        this.f44218a = wVCallBackContext;
    }

    /* renamed from: a */
    public void m52352a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            this.f44220c.put(str, str2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m52353b(String str, JSONArray jSONArray) {
        if (str == null || jSONArray == null) {
            return;
        }
        try {
            this.f44220c.put(str, jSONArray);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public WVCallBackContext m52354c() {
        return this.f44218a;
    }

    /* renamed from: d */
    public boolean m52355d() {
        return this.f44219b;
    }

    /* renamed from: e */
    public void m52356e(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f44220c = jSONObject;
        }
    }

    /* renamed from: f */
    public void m52357f(boolean z11) {
        this.f44219b = z11;
    }

    public String toString() {
        String str = this.f44221d;
        return str != null ? str : this.f44220c.toString();
    }
}
