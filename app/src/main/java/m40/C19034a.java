package m40;

import android.content.SharedPreferences;
import android.util.Base64;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.firebase.C12096f;
import com.google.firebase.messaging.FirebaseMessaging;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import kotlin.KotlinVersion;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: m40.a */
/* loaded from: classes5.dex */
public class C19034a {

    /* renamed from: c */
    public static final String[] f55479c = {"*", FirebaseMessaging.INSTANCE_ID_SCOPE, "GCM", ""};

    /* renamed from: a */
    public final SharedPreferences f55480a;

    /* renamed from: b */
    public final String f55481b;

    public C19034a(C12096f c12096f) {
        this.f55480a = c12096f.m43498l().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f55481b = m61028b(c12096f);
    }

    /* renamed from: b */
    public static String m61028b(C12096f c12096f) {
        String strM43629d = c12096f.m43500p().m43629d();
        if (strM43629d != null) {
            return strM43629d;
        }
        String strM43628c = c12096f.m43500p().m43628c();
        if (!strM43628c.startsWith("1:") && !strM43628c.startsWith("2:")) {
            return strM43628c;
        }
        String[] strArrSplit = strM43628c.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* renamed from: c */
    public static String m61029c(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) & KotlinVersion.MAX_COMPONENT_VALUE);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final String m61030a(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    /* renamed from: d */
    public final String m61031d(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public final PublicKey m61032e(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e11) {
            e11.toString();
            return null;
        }
    }

    /* renamed from: f */
    public String m61033f() {
        synchronized (this.f55480a) {
            try {
                String strM61034g = m61034g();
                if (strM61034g != null) {
                    return strM61034g;
                }
                return m61035h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public final String m61034g() {
        String string;
        synchronized (this.f55480a) {
            string = this.f55480a.getString("|S|id", null);
        }
        return string;
    }

    /* renamed from: h */
    public final String m61035h() {
        synchronized (this.f55480a) {
            try {
                String string = this.f55480a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyM61032e = m61032e(string);
                if (publicKeyM61032e == null) {
                    return null;
                }
                return m61029c(publicKeyM61032e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public String m61036i() {
        synchronized (this.f55480a) {
            try {
                for (String str : f55479c) {
                    String string = this.f55480a.getString(m61030a(this.f55481b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = m61031d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
