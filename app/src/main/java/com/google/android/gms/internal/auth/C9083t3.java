package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.t3 */
/* loaded from: classes5.dex */
public final class C9083t3 extends AbstractC9078s3 {
    @Override // com.google.android.gms.internal.auth.AbstractC9078s3
    /* renamed from: a */
    public final int mo34559a(int i11, byte[] bArr, int i12, int i13) {
        while (i12 < i13 && bArr[i12] >= 0) {
            i12++;
        }
        if (i12 >= i13) {
            return 0;
        }
        while (i12 < i13) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            if (b11 >= 0) {
                i12 = i14;
            } else {
                if (b11 < -32) {
                    if (i14 >= i13) {
                        return b11;
                    }
                    if (b11 >= -62) {
                        i12 += 2;
                        if (bArr[i14] > -65) {
                        }
                    }
                    return -1;
                }
                if (b11 >= -16) {
                    if (i14 >= i13 - 2) {
                        return AbstractC9088u3.m34581a(bArr, i14, i13);
                    }
                    int i15 = i12 + 2;
                    byte b12 = bArr[i14];
                    if (b12 <= -65 && (((b11 << 28) + (b12 + 112)) >> 30) == 0) {
                        int i16 = i12 + 3;
                        if (bArr[i15] <= -65) {
                            i12 += 4;
                            if (bArr[i16] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i14 >= i13 - 1) {
                    return AbstractC9088u3.m34581a(bArr, i14, i13);
                }
                int i17 = i12 + 2;
                byte b13 = bArr[i14];
                if (b13 > -65 || (b11 == -32 && b13 < -96)) {
                    return -1;
                }
                if (b11 == -19 && b13 >= -96) {
                    return -1;
                }
                i12 += 3;
                if (bArr[i17] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
