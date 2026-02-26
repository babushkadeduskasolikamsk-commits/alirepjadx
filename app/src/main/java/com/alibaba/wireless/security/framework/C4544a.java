package com.alibaba.wireless.security.framework;

import android.content.pm.PackageInfo;
import com.alibaba.wireless.security.framework.utils.C4548a;
import java.io.File;
import org.json.JSONObject;

/* renamed from: com.alibaba.wireless.security.framework.a */
/* loaded from: classes.dex */
public class C4544a {

    /* renamed from: b */
    private String f16392b;

    /* renamed from: c */
    public PackageInfo f16393c = null;

    /* renamed from: a */
    private JSONObject f16391a = null;

    public C4544a(String str) {
        this.f16392b = str;
    }

    /* renamed from: a */
    public String m19011a(String str) throws Throwable {
        try {
            JSONObject jSONObjectM19012a = m19012a();
            if (jSONObjectM19012a != null) {
                return jSONObjectM19012a.getString(str);
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: b */
    public boolean m19014b() {
        try {
            return new File(this.f16392b).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public JSONObject m19012a() throws Throwable {
        String strM19087a;
        JSONObject jSONObject = this.f16391a;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            strM19087a = C4548a.m19087a(new File(this.f16392b));
        } catch (Exception unused) {
        }
        JSONObject jSONObject2 = (strM19087a == null || strM19087a.length() <= 0) ? null : new JSONObject(strM19087a);
        this.f16391a = jSONObject2;
        return jSONObject2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m19013a(android.content.pm.PackageInfo r12, java.lang.String r13) throws org.json.JSONException, java.io.IOException {
        /*
            r11 = this;
            java.lang.String r0 = "keepaliveprocs"
            java.lang.String r1 = "thirdpartyso"
            java.lang.String r2 = "reversedependencies"
            java.lang.String r3 = "weakdependencies"
            java.lang.String r4 = "dependencies"
            java.lang.String r5 = "pluginclass"
            java.lang.String r6 = "pluginname"
            java.lang.String r7 = "hasso"
            r8 = 0
            if (r12 == 0) goto La6
            if (r13 != 0) goto L17
            goto La6
        L17:
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            java.lang.String r9 = "version"
            java.lang.String r10 = r12.versionName     // Catch: java.lang.Exception -> La5
            r13.put(r9, r10)     // Catch: java.lang.Exception -> La5
            android.content.pm.ApplicationInfo r9 = r12.applicationInfo     // Catch: java.lang.Exception -> La5
            android.os.Bundle r9 = r9.metaData     // Catch: java.lang.Exception -> La5
            boolean r9 = r9.getBoolean(r7, r8)     // Catch: java.lang.Exception -> La5
            r13.put(r7, r9)     // Catch: java.lang.Exception -> La5
            android.content.pm.ApplicationInfo r7 = r12.applicationInfo     // Catch: java.lang.Exception -> La5
            android.os.Bundle r7 = r7.metaData     // Catch: java.lang.Exception -> La5
            java.lang.String r7 = r7.getString(r6)     // Catch: java.lang.Exception -> La5
            r13.put(r6, r7)     // Catch: java.lang.Exception -> La5
            android.content.pm.ApplicationInfo r6 = r12.applicationInfo     // Catch: java.lang.Exception -> La5
            android.os.Bundle r6 = r6.metaData     // Catch: java.lang.Exception -> La5
            java.lang.String r6 = r6.getString(r5)     // Catch: java.lang.Exception -> La5
            r13.put(r5, r6)     // Catch: java.lang.Exception -> La5
            android.content.pm.ApplicationInfo r5 = r12.applicationInfo     // Catch: java.lang.Exception -> La5
            android.os.Bundle r5 = r5.metaData     // Catch: java.lang.Exception -> La5
            java.lang.String r5 = r5.getString(r4)     // Catch: java.lang.Exception -> La5
            r13.put(r4, r5)     // Catch: java.lang.Exception -> La5
            android.content.pm.ApplicationInfo r4 = r12.applicationInfo     // Catch: java.lang.Exception -> La5
            android.os.Bundle r4 = r4.metaData     // Catch: java.lang.Exception -> La5
            java.lang.String r4 = r4.getString(r3)     // Catch: java.lang.Exception -> La5
            r13.put(r3, r4)     // Catch: java.lang.Exception -> La5
            android.content.pm.ApplicationInfo r3 = r12.applicationInfo     // Catch: java.lang.Exception -> La5
            android.os.Bundle r3 = r3.metaData     // Catch: java.lang.Exception -> La5
            java.lang.String r3 = r3.getString(r2)     // Catch: java.lang.Exception -> La5
            r13.put(r2, r3)     // Catch: java.lang.Exception -> La5
            android.content.pm.ApplicationInfo r2 = r12.applicationInfo     // Catch: java.lang.Exception -> La5
            android.os.Bundle r2 = r2.metaData     // Catch: java.lang.Exception -> La5
            boolean r2 = r2.getBoolean(r1)     // Catch: java.lang.Exception -> La5
            r13.put(r1, r2)     // Catch: java.lang.Exception -> La5
            android.content.pm.ApplicationInfo r12 = r12.applicationInfo     // Catch: java.lang.Exception -> La5
            android.os.Bundle r12 = r12.metaData     // Catch: java.lang.Exception -> La5
            java.lang.String r12 = r12.getString(r0)     // Catch: java.lang.Exception -> La5
            r13.put(r0, r12)     // Catch: java.lang.Exception -> La5
            java.io.File r12 = new java.io.File     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = r11.f16392b     // Catch: java.lang.Exception -> L8e
            r12.<init>(r0)     // Catch: java.lang.Exception -> L8e
            boolean r0 = r12.exists()     // Catch: java.lang.Exception -> L8c
            if (r0 != 0) goto L9a
            r12.createNewFile()     // Catch: java.lang.Exception -> L8c
            goto L9a
        L8c:
            goto L8f
        L8e:
            r12 = 0
        L8f:
            boolean r0 = r12.exists()
            if (r0 != 0) goto L9a
            r12.createNewFile()     // Catch: java.lang.Exception -> L99
            goto L9a
        L99:
        L9a:
            java.lang.String r13 = r13.toString()
            boolean r12 = com.alibaba.wireless.security.framework.utils.C4548a.m19088a(r12, r13)
            if (r12 != 0) goto La5
            goto La6
        La5:
            r8 = 1
        La6:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4544a.m19013a(android.content.pm.PackageInfo, java.lang.String):boolean");
    }
}
