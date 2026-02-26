package com.alipay.alipaysecuritysdk.apdid.attack;

import com.alipay.alipaysecuritysdk.common.p102b.C8253b;
import com.alipay.alipaysecuritysdk.common.p105e.C8263a;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.attack.a */
/* loaded from: classes.dex */
public final class C8223a {

    /* renamed from: a */
    private int f25322a;

    /* renamed from: b */
    private Map<String, List<String>> f25323b = new HashMap();

    public C8223a(int i11) {
        this.f25322a = 0;
        this.f25322a = i11;
    }

    /* renamed from: a */
    public final void m30940a(String str, String str2) {
        if (this.f25323b.containsKey(str)) {
            if (this.f25323b.get(str).contains(str2)) {
                return;
            }
            this.f25323b.get(str).add(str2);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str2);
            this.f25323b.put(str, arrayList);
        }
    }

    /* renamed from: a */
    public final JSONArray m30939a() throws JSONException, NoSuchAlgorithmException, IOException {
        if (this.f25323b.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : this.f25323b.keySet()) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray2 = new JSONArray((Collection) this.f25323b.get(str));
            try {
                byte[] bArrM31122a = C8263a.m31122a(str);
                File file = new File(str);
                long length = file.exists() ? file.length() : 0L;
                File file2 = new File(str);
                long jLastModified = file2.exists() ? file2.lastModified() / 1000 : 0L;
                String strM31031b = C8253b.m31031b(bArrM31122a);
                String strM31030a = C8253b.m31030a(bArrM31122a);
                jSONObject.put("kind", this.f25322a);
                jSONObject.put("plugin", str);
                jSONObject.put("function", jSONArray2);
                jSONObject.put("md5", strM31031b);
                jSONObject.put("sha1", strM31030a);
                jSONObject.put("size", length);
                jSONObject.put("mtime", jLastModified);
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }
}
