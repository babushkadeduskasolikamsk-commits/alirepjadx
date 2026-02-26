package com.google.firebase.installations.local;

import com.adjust.sdk.Constants;
import com.google.firebase.C12096f;
import com.taobao.tao.log.TLogConstant;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PersistedInstallation {

    /* renamed from: a */
    public File f36488a;

    /* renamed from: b */
    public final C12096f f36489b;

    public enum RegistrationStatus {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public PersistedInstallation(C12096f c12096f) {
        this.f36489b = c12096f;
    }

    /* renamed from: a */
    public final File m43550a() {
        if (this.f36488a == null) {
            synchronized (this) {
                try {
                    if (this.f36488a == null) {
                        this.f36488a = new File(this.f36489b.m43498l().getFilesDir(), "PersistedInstallation." + this.f36489b.m43501q() + ".json");
                    }
                } finally {
                }
            }
        }
        return this.f36488a;
    }

    /* renamed from: b */
    public AbstractC12103b m43551b(AbstractC12103b abstractC12103b) throws JSONException, IOException {
        File fileCreateTempFile;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", abstractC12103b.mo43556d());
            jSONObject.put("Status", abstractC12103b.mo43559g().ordinal());
            jSONObject.put("AuthToken", abstractC12103b.mo43554b());
            jSONObject.put("RefreshToken", abstractC12103b.mo43558f());
            jSONObject.put("TokenCreationEpochInSecs", abstractC12103b.mo43560h());
            jSONObject.put("ExpiresInSecs", abstractC12103b.mo43555c());
            jSONObject.put("FisError", abstractC12103b.mo43557e());
            fileCreateTempFile = File.createTempFile("PersistedInstallation", TLogConstant.RUBBISH_DIR, this.f36489b.m43498l().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes(Constants.ENCODING));
            fileOutputStream.close();
        } catch (IOException | JSONException unused) {
        }
        if (fileCreateTempFile.renameTo(m43550a())) {
            return abstractC12103b;
        }
        throw new IOException("unable to rename the tmpfile to PersistedInstallation");
    }

    /* renamed from: c */
    public final JSONObject m43552c() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m43550a());
            while (true) {
                try {
                    int i11 = fileInputStream.read(bArr, 0, 16384);
                    if (i11 < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    /* renamed from: d */
    public AbstractC12103b m43553d() throws IOException {
        JSONObject jSONObjectM43552c = m43552c();
        String strOptString = jSONObjectM43552c.optString("Fid", null);
        int iOptInt = jSONObjectM43552c.optInt("Status", RegistrationStatus.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectM43552c.optString("AuthToken", null);
        String strOptString3 = jSONObjectM43552c.optString("RefreshToken", null);
        long jOptLong = jSONObjectM43552c.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectM43552c.optLong("ExpiresInSecs", 0L);
        return AbstractC12103b.m43570a().mo43565d(strOptString).mo43568g(RegistrationStatus.values()[iOptInt]).mo43563b(strOptString2).mo43567f(strOptString3).mo43569h(jOptLong).mo43564c(jOptLong2).mo43566e(jSONObjectM43552c.optString("FisError", null)).mo43562a();
    }
}
