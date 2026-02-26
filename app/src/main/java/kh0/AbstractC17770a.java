package kh0;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: kh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC17770a {
    /* renamed from: a */
    public static final String m57897a(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02X", Byte.valueOf(b11)));
            }
            return sb2.toString().toLowerCase();
        } catch (Exception unused) {
            return null;
        }
    }
}
