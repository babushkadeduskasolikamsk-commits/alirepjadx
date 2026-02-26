package com.alibaba.wireless.security.framework;

import com.alibaba.wireless.security.framework.utils.C4548a;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alibaba.wireless.security.framework.b */
/* loaded from: classes.dex */
public class C4545b {

    /* renamed from: h */
    private static String f16394h = "version";

    /* renamed from: i */
    private static String f16395i = "lib_dep_version";

    /* renamed from: j */
    private static String f16396j = "lib_dep_arch";

    /* renamed from: k */
    private static String f16397k = "target_plugin";

    /* renamed from: l */
    private static String f16398l = "sg_version";

    /* renamed from: a */
    private JSONObject f16399a;

    /* renamed from: b */
    private boolean f16400b = true;

    /* renamed from: c */
    private int f16401c = 0;

    /* renamed from: d */
    private boolean f16402d = true;

    /* renamed from: e */
    private String f16403e = "";

    /* renamed from: f */
    private boolean f16404f = true;

    /* renamed from: g */
    private String f16405g = "";

    private C4545b(JSONObject jSONObject) {
        this.f16399a = jSONObject;
    }

    /* renamed from: a */
    public static C4545b m19015a(File file) throws Throwable {
        if (file != null && file.exists()) {
            try {
                String strM19087a = C4548a.m19087a(file);
                if (strM19087a != null && strM19087a.length() > 0) {
                    JSONObject jSONObject = new JSONObject(strM19087a);
                    if ("1.0".equals(jSONObject.getString(f16394h))) {
                        return new C4545b(jSONObject);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public int m19018b() throws NumberFormatException {
        int i11;
        if (this.f16400b) {
            try {
                i11 = Integer.parseInt(m19017a().getString(f16395i));
            } catch (Exception unused) {
                i11 = 0;
            }
            this.f16401c = i11;
            this.f16400b = false;
        }
        return this.f16401c;
    }

    /* renamed from: c */
    public String m19019c() throws JSONException {
        String string;
        if (this.f16402d) {
            try {
                string = m19017a().getString(f16396j);
            } catch (Exception unused) {
                string = "";
            }
            this.f16403e = string;
            this.f16402d = false;
        }
        return this.f16403e;
    }

    /* renamed from: d */
    public HashMap<String, String> m19020d() throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = m19017a().getJSONObject(f16398l);
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }

    /* renamed from: e */
    public String m19021e() throws JSONException {
        String string;
        if (this.f16404f) {
            try {
                string = m19017a().getString(f16397k);
            } catch (Exception unused) {
                string = "";
            }
            this.f16405g = string;
            this.f16404f = false;
        }
        return this.f16405g;
    }

    /* renamed from: a */
    public String m19016a(String str) {
        try {
            return m19017a().getString(str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public JSONObject m19017a() {
        return this.f16399a;
    }
}
