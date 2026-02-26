package p326j9;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: j9.l */
/* loaded from: classes4.dex */
public abstract class AbstractC17462l {

    /* renamed from: a */
    public static char[] f50513a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static byte[] m57064a(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m57065b(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrM57064a = m57064a(bArr);
        return bArrM57064a != null ? m57066c(bArrM57064a) : "0000000000000000";
    }

    /* renamed from: c */
    public static String m57066c(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i11 = 0; i11 < bArr.length; i11++) {
            sb2.append(f50513a[(bArr[i11] & 240) >>> 4]);
            sb2.append(f50513a[bArr[i11] & 15]);
        }
        return sb2.toString();
    }
}
