package n00;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p00.C20001d;

/* renamed from: n00.a */
/* loaded from: classes.dex */
public abstract class AbstractC19267a {

    /* renamed from: a */
    public static final Object f56481a = new Object();

    /* renamed from: a */
    public static byte[] m61898a(Context context, String str) {
        MessageDigest messageDigestM61899b;
        PackageInfo packageInfoM64265e = C20001d.m64268a(context).m64265e(str, 64);
        Signature[] signatureArr = packageInfoM64265e.signatures;
        if (signatureArr == null || signatureArr.length != 1 || (messageDigestM61899b = m61899b("SHA1")) == null) {
            return null;
        }
        return messageDigestM61899b.digest(packageInfoM64265e.signatures[0].toByteArray());
    }

    /* renamed from: b */
    public static MessageDigest m61899b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        for (int i11 = 0; i11 < 2; i11++) {
            try {
                messageDigest = MessageDigest.getInstance(str);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }
}
