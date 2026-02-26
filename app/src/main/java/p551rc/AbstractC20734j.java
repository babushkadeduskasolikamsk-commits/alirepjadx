package p551rc;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;

/* renamed from: rc.j */
/* loaded from: classes4.dex */
public abstract class AbstractC20734j {

    /* renamed from: a */
    public static char[] f61309a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m66392a(byte[] bArr) {
        return m66393b(bArr, null);
    }

    /* renamed from: b */
    public static String m66393b(byte[] bArr, Character ch2) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * (ch2 == null ? 2 : 3));
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = (b11 >>> 4) & 15;
            int i13 = b11 & 15;
            if (i11 > 0 && ch2 != null) {
                stringBuffer.append(ch2.charValue());
            }
            stringBuffer.append(f61309a[i12]);
            stringBuffer.append(f61309a[i13]);
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m66394c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (!Character.isWhitespace(str.charAt(i12))) {
                cArr[i11] = str.charAt(i12);
                i11++;
            }
        }
        return i11 == length ? str : new String(cArr, 0, i11);
    }

    /* renamed from: d */
    public static String m66395d(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* renamed from: e */
    public static byte[] m66396e(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return str.getBytes(charset);
    }

    /* renamed from: f */
    public static byte[] m66397f(String str) {
        return m66396e(str, Charset.forName(Constants.ENCODING));
    }

    /* renamed from: g */
    public static String m66398g(String str) {
        return str == null ? "" : str;
    }
}
