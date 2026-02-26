package com.aliexpress.service.utils;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.aliexpress.service.utils.c */
/* loaded from: classes.dex */
public abstract class AbstractC8184c {

    /* renamed from: a */
    public static final char[] f25211a;

    /* renamed from: b */
    public static final Map f25212b;

    static {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '-', '_'};
        f25211a = cArr;
        f25212b = new HashMap(cArr.length);
        int i11 = 0;
        while (true) {
            char[] cArr2 = f25211a;
            if (i11 >= cArr2.length) {
                return;
            }
            f25212b.put(Character.valueOf(cArr2[i11]), Integer.valueOf(i11));
            i11++;
        }
    }

    /* renamed from: a */
    public static String m30850a(long j11) {
        int i11 = 0;
        if (j11 == 0) {
            return new String(new char[]{f25211a[0]});
        }
        byte[] bArrM30851b = m30851b(j11);
        char[] cArr = new char[((bArrM30851b.length * 8) + 5) / 6];
        int i12 = 0;
        while (i11 < bArrM30851b.length) {
            char[] cArr2 = f25211a;
            byte b11 = bArrM30851b[i11];
            cArr[i12] = cArr2[(b11 & 252) >>> 2];
            int i13 = i11 + 1;
            if (bArrM30851b.length > i13) {
                byte b12 = bArrM30851b[i13];
                cArr[i12 + 1] = cArr2[((b11 & 3) << 4) | ((b12 & 240) >>> 4)];
                int i14 = i11 + 2;
                if (bArrM30851b.length > i14) {
                    byte b13 = bArrM30851b[i14];
                    cArr[i12 + 2] = cArr2[((b12 & 15) << 2) | ((b13 & 192) >>> 6)];
                    cArr[i12 + 3] = cArr2[b13 & 63];
                } else {
                    cArr[i12 + 2] = cArr2[(b12 & 15) << 2];
                }
            } else {
                cArr[i12 + 1] = cArr2[(b11 & 3) << 4];
            }
            i11 += 3;
            i12 += 4;
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static byte[] m30851b(long j11) {
        if (j11 == 0) {
            return new byte[]{0};
        }
        byte[] bArr = new byte[8];
        int i11 = -1;
        for (int i12 = 0; i12 < 8; i12++) {
            byte b11 = (byte) (j11 >>> (56 - (i12 * 8)));
            bArr[i12] = b11;
            if (i11 == -1 && b11 != 0) {
                i11 = i12;
            }
        }
        int i13 = 8 - i11;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i11, bArr2, 0, i13);
        return bArr2;
    }
}
