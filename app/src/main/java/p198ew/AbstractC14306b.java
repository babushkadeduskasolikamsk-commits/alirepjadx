package p198ew;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: ew.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14306b {

    /* renamed from: a */
    public static final char[] f42232a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m50454a(String str) {
        try {
            return m50455b(str.getBytes());
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m50455b(byte[] bArr) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = new char[32];
            int i11 = 0;
            for (int i12 = 0; i12 < 16; i12++) {
                byte b11 = bArrDigest[i12];
                int i13 = i11 + 1;
                char[] cArr2 = f42232a;
                cArr[i11] = cArr2[(b11 >>> 4) & 15];
                i11 += 2;
                cArr[i13] = cArr2[b11 & 15];
            }
            return new String(cArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
