package p601s5;

import com.taobao.orange.OConstant;
import java.security.MessageDigest;

/* renamed from: s5.n */
/* loaded from: classes.dex */
public abstract class AbstractC21441n {

    /* renamed from: a */
    public static final char[] f63477a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m68852a(String str, String str2) {
        return m68856e(str, "://", str2);
    }

    /* renamed from: b */
    public static String m68853b(byte[] bArr) {
        return bArr == null ? "" : m68854c(bArr, f63477a);
    }

    /* renamed from: c */
    public static String m68854c(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            cArr2[i11] = cArr[(b11 & 240) >>> 4];
            i11 += 2;
            cArr2[i12] = cArr[b11 & 15];
        }
        return new String(cArr2);
    }

    /* renamed from: d */
    public static String m68855d(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str.length() + str2.length());
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    /* renamed from: e */
    public static String m68856e(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str.length() + str2.length() + str3.length());
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    /* renamed from: f */
    public static boolean m68857f(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i11 = 0; i11 < length; i11++) {
                if (!Character.isWhitespace(str.charAt(i11))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m68858g(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        return str != null && str.equals(str2);
    }

    /* renamed from: h */
    public static String m68859h(String str) {
        if (str == null) {
            return null;
        }
        try {
            return m68853b(MessageDigest.getInstance("MD5").digest(str.getBytes(OConstant.UTF_8)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static String m68860i(String str) {
        return str == null ? "" : str;
    }
}
