package com.taobao.orange.util;

import android.text.TextUtils;
import com.taobao.orange.OConstant;
import java.security.MessageDigest;

/* loaded from: classes5.dex */
public class MD5Util {
    private static final char[] DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final char[] DIGITS_UPPER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static char[] encodeHex(byte[] bArr) {
        return encodeHex(bArr, true);
    }

    public static String md5(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(encodeHex(MessageDigest.getInstance("MD5").digest(str.getBytes(OConstant.UTF_8))));
        } catch (Throwable th2) {
            OLog.m46631e("MD5Util", "md5", th2, new Object[0]);
            return "";
        }
    }

    public static char[] encodeHex(byte[] bArr, boolean z11) {
        return encodeHex(bArr, z11 ? DIGITS_LOWER : DIGITS_UPPER);
    }

    public static char[] encodeHex(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            cArr2[i11] = cArr[(b11 & 240) >>> 4];
            i11 += 2;
            cArr2[i12] = cArr[b11 & 15];
        }
        return cArr2;
    }
}
