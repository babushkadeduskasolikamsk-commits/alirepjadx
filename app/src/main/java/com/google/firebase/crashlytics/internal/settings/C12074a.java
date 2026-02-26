package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;
import t30.C21734g;
import y30.C23132g;

/* renamed from: com.google.firebase.crashlytics.internal.settings.a */
/* loaded from: classes.dex */
public class C12074a {

    /* renamed from: a */
    public final File f36383a;

    public C12074a(C23132g c23132g) {
        this.f36383a = c23132g.m73243g("com.crashlytics.settings.json");
    }

    /* renamed from: a */
    public final File m43406a() {
        return this.f36383a;
    }

    /* renamed from: b */
    public JSONObject m43407b() throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        C21734g.m69545f().m69547b("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileM43406a = m43406a();
                if (fileM43406a.exists()) {
                    fileInputStream = new FileInputStream(fileM43406a);
                    try {
                        jSONObject = new JSONObject(CommonUtils.m43115B(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e11) {
                        e = e11;
                        C21734g.m69545f().m69550e("Failed to fetch cached settings", e);
                        CommonUtils.m43121f(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    C21734g.m69545f().m69553i("Settings file does not exist.");
                    jSONObject = null;
                }
                CommonUtils.m43121f(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Exception e12) {
                e = e12;
                fileInputStream = null;
            } catch (Throwable th3) {
                th2 = th3;
                CommonUtils.m43121f(null, "Error while closing settings cache file.");
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            CommonUtils.m43121f(null, "Error while closing settings cache file.");
            throw th2;
        }
    }

    /* renamed from: c */
    public void m43408c(long j11, JSONObject jSONObject) throws Throwable {
        C21734g.m69545f().m69553i("Writing settings to cache file...");
        if (jSONObject == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                jSONObject.put("expires_at", j11);
                FileWriter fileWriter2 = new FileWriter(m43406a());
                try {
                    fileWriter2.write(jSONObject.toString());
                    fileWriter2.flush();
                    CommonUtils.m43121f(fileWriter2, "Failed to close settings writer.");
                } catch (Exception e11) {
                    e = e11;
                    fileWriter = fileWriter2;
                    C21734g.m69545f().m69550e("Failed to cache settings", e);
                    CommonUtils.m43121f(fileWriter, "Failed to close settings writer.");
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter = fileWriter2;
                    CommonUtils.m43121f(fileWriter, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
