package com.taobao.tao.log.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes5.dex */
public class HashUtils {
    private static final char[] HEX = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int MD5_BIT16 = 1;
    public static final int MD5_BIT32 = 0;

    public static String convertToHex(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder(length * 2);
        for (int i11 = 0; i11 < length; i11++) {
            char[] cArr = HEX;
            sb2.append(cArr[(bArr[i11] >> 4) & 15]);
            sb2.append(cArr[bArr[i11] & 15]);
        }
        return sb2.toString();
    }

    public static String hash(String str, String str2) throws NoSuchAlgorithmException {
        if (str == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(str.getBytes());
            return convertToHex(messageDigest.digest());
        } catch (Exception unused) {
            return "";
        }
    }

    public static String md5(String str, int i11) throws NoSuchAlgorithmException {
        if (i11 == 0) {
            return hash(str, "MD5");
        }
        if (i11 != 1) {
            return "";
        }
        String strHash = hash(str, "MD5");
        return strHash.length() == 32 ? strHash.substring(8, 24) : "";
    }
}
