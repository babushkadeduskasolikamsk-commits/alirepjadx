package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.u3 */
/* loaded from: classes5.dex */
public abstract class AbstractC9088u3 {

    /* renamed from: a */
    public static final AbstractC9078s3 f28751a;

    static {
        if (AbstractC9068q3.m34514u() && AbstractC9068q3.m34515v()) {
            int i11 = AbstractC9110z0.f28768a;
        }
        f28751a = new C9083t3();
    }

    /* renamed from: a */
    public static /* bridge */ /* synthetic */ int m34581a(byte[] bArr, int i11, int i12) {
        byte b11 = bArr[i11 - 1];
        int i13 = i12 - i11;
        if (i13 == 0) {
            if (b11 > -12) {
                return -1;
            }
            return b11;
        }
        if (i13 == 1) {
            byte b12 = bArr[i11];
            if (b11 > -12 || b12 > -65) {
                return -1;
            }
            return (b12 << 8) ^ b11;
        }
        if (i13 != 2) {
            throw new AssertionError();
        }
        byte b13 = bArr[i11];
        byte b14 = bArr[i11 + 1];
        if (b11 > -12 || b13 > -65 || b14 > -65) {
            return -1;
        }
        return (b14 << 16) ^ ((b13 << 8) ^ b11);
    }

    /* renamed from: b */
    public static String m34582b(byte[] bArr, int i11, int i12) throws zzfa {
        int length = bArr.length;
        if ((i11 | i12 | ((length - i11) - i12)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        int i13 = i11 + i12;
        char[] cArr = new char[i12];
        int i14 = 0;
        while (i11 < i13) {
            byte b11 = bArr[i11];
            if (!AbstractC9073r3.m34527d(b11)) {
                break;
            }
            i11++;
            cArr[i14] = (char) b11;
            i14++;
        }
        int i15 = i14;
        while (i11 < i13) {
            int i16 = i11 + 1;
            byte b12 = bArr[i11];
            if (AbstractC9073r3.m34527d(b12)) {
                cArr[i15] = (char) b12;
                i15++;
                i11 = i16;
                while (i11 < i13) {
                    byte b13 = bArr[i11];
                    if (!AbstractC9073r3.m34527d(b13)) {
                        break;
                    }
                    i11++;
                    cArr[i15] = (char) b13;
                    i15++;
                }
            } else if (b12 < -32) {
                if (i16 >= i13) {
                    throw zzfa.zzb();
                }
                i11 += 2;
                AbstractC9073r3.m34526c(b12, bArr[i16], cArr, i15);
                i15++;
            } else if (b12 < -16) {
                if (i16 >= i13 - 1) {
                    throw zzfa.zzb();
                }
                int i17 = i11 + 2;
                i11 += 3;
                AbstractC9073r3.m34525b(b12, bArr[i16], bArr[i17], cArr, i15);
                i15++;
            } else {
                if (i16 >= i13 - 2) {
                    throw zzfa.zzb();
                }
                int i18 = i11 + 2;
                int i19 = i11 + 3;
                i11 += 4;
                AbstractC9073r3.m34524a(b12, bArr[i16], bArr[i18], bArr[i19], cArr, i15);
                i15 += 2;
            }
        }
        return new String(cArr, 0, i15);
    }

    /* renamed from: c */
    public static boolean m34583c(byte[] bArr) {
        return f28751a.m34560b(bArr, 0, bArr.length);
    }

    /* renamed from: d */
    public static boolean m34584d(byte[] bArr, int i11, int i12) {
        return f28751a.m34560b(bArr, i11, i12);
    }
}
