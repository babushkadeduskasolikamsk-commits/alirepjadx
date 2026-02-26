package com.p118ta.utdid2.android.utils;

/* loaded from: classes.dex */
public class IntUtils {
    public static byte[] getBytes(int i11) {
        return new byte[]{(byte) ((i11 >> 24) % 256), (byte) ((i11 >> 16) % 256), (byte) ((i11 >> 8) % 256), (byte) (i11 % 256)};
    }

    public static byte[] getBytes(byte[] bArr, int i11) {
        if (bArr.length != 4) {
            return null;
        }
        bArr[3] = (byte) (i11 % 256);
        bArr[2] = (byte) ((i11 >> 8) % 256);
        bArr[1] = (byte) ((i11 >> 16) % 256);
        bArr[0] = (byte) ((i11 >> 24) % 256);
        return bArr;
    }
}
