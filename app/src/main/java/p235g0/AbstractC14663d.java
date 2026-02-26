package p235g0;

import com.taobao.orange.OConstant;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;

/* renamed from: g0.d */
/* loaded from: classes3.dex */
public abstract class AbstractC14663d {
    /* renamed from: a */
    public static String m51685a(byte[] bArr, String str) {
        return AbstractC14665f.m51696a(m51686b(bArr, str));
    }

    /* renamed from: b */
    public static byte[] m51686b(byte[] bArr, String str) {
        try {
            return MessageDigest.getInstance(str).digest(bArr);
        } catch (GeneralSecurityException e11) {
            throw new IllegalStateException("Security exception", e11);
        }
    }

    /* renamed from: c */
    public static String m51687c(String str) {
        if (str == null) {
            return null;
        }
        try {
            return m51685a(str.getBytes(OConstant.UTF_8), "MD5");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static String m51688d(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return m51685a(bArr, "MD5");
    }

    /* renamed from: e */
    public static String m51689e(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return m51685a(bArr, "SHA-256");
    }
}
