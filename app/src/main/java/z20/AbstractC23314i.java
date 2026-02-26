package z20;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import k30.AbstractC17660f;
import kotlin.UByte;

/* renamed from: z20.i */
/* loaded from: classes5.dex */
public abstract class AbstractC23314i {
    /* renamed from: a */
    public static byte[] m73759a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jM73761c = m73761c(bArr, 0, 0) & 67108863;
        int i11 = 3;
        int i12 = 2;
        long jM73761c2 = m73761c(bArr, 3, 2) & 67108611;
        long jM73761c3 = m73761c(bArr, 6, 4) & 67092735;
        long jM73761c4 = m73761c(bArr, 9, 6) & 66076671;
        long jM73761c5 = m73761c(bArr, 12, 8) & 1048575;
        long j11 = jM73761c2 * 5;
        long j12 = jM73761c3 * 5;
        long j13 = jM73761c4 * 5;
        long j14 = jM73761c5 * 5;
        byte[] bArr3 = new byte[17];
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        long j19 = 0;
        int i13 = 0;
        while (i13 < bArr2.length) {
            m73760b(bArr3, bArr2, i13);
            long jM73761c6 = j19 + m73761c(bArr3, 0, 0);
            long jM73761c7 = j15 + m73761c(bArr3, i11, i12);
            long jM73761c8 = j16 + m73761c(bArr3, 6, 4);
            long jM73761c9 = j17 + m73761c(bArr3, 9, 6);
            long j21 = jM73761c2;
            long jM73761c10 = j18 + (m73761c(bArr3, 12, 8) | (bArr3[16] << 24));
            long j22 = (jM73761c6 * jM73761c) + (jM73761c7 * j14) + (jM73761c8 * j13) + (jM73761c9 * j12) + (jM73761c10 * j11);
            long j23 = (jM73761c6 * j21) + (jM73761c7 * jM73761c) + (jM73761c8 * j14) + (jM73761c9 * j13) + (jM73761c10 * j12);
            long j24 = (jM73761c6 * jM73761c3) + (jM73761c7 * j21) + (jM73761c8 * jM73761c) + (jM73761c9 * j14) + (jM73761c10 * j13);
            long j25 = (jM73761c6 * jM73761c4) + (jM73761c7 * jM73761c3) + (jM73761c8 * j21) + (jM73761c9 * jM73761c) + (jM73761c10 * j14);
            long j26 = (jM73761c6 * jM73761c5) + (jM73761c7 * jM73761c4) + (jM73761c8 * jM73761c3) + (jM73761c9 * j21) + (jM73761c10 * jM73761c);
            long j27 = j23 + (j22 >> 26);
            long j28 = j24 + (j27 >> 26);
            j16 = j28 & 67108863;
            long j29 = j25 + (j28 >> 26);
            j17 = j29 & 67108863;
            long j31 = j26 + (j29 >> 26);
            j18 = j31 & 67108863;
            long j32 = (j22 & 67108863) + ((j31 >> 26) * 5);
            j19 = j32 & 67108863;
            j15 = (j27 & 67108863) + (j32 >> 26);
            i13 += 16;
            jM73761c2 = j21;
            i11 = 3;
            i12 = 2;
        }
        long j33 = j16 + (j15 >> 26);
        long j34 = j33 & 67108863;
        long j35 = j17 + (j33 >> 26);
        long j36 = j35 & 67108863;
        long j37 = j18 + (j35 >> 26);
        long j38 = j37 & 67108863;
        long j39 = j19 + ((j37 >> 26) * 5);
        long j41 = j39 & 67108863;
        long j42 = (j15 & 67108863) + (j39 >> 26);
        long j43 = j41 + 5;
        long j44 = j43 & 67108863;
        long j45 = (j43 >> 26) + j42;
        long j46 = j34 + (j45 >> 26);
        long j47 = j36 + (j46 >> 26);
        long j48 = j47 & 67108863;
        long j49 = (j38 + (j47 >> 26)) - 67108864;
        long j51 = j49 >> 63;
        long j52 = j41 & j51;
        long j53 = j42 & j51;
        long j54 = j34 & j51;
        long j55 = j36 & j51;
        long j56 = j38 & j51;
        long j57 = ~j51;
        long j58 = (j45 & 67108863 & j57) | j53;
        long j59 = (j46 & 67108863 & j57) | j54;
        long j61 = (j48 & j57) | j55;
        long j62 = j56 | (j49 & j57);
        long j63 = (j52 | (j44 & j57) | (j58 << 26)) & 4294967295L;
        long j64 = ((j58 >> 6) | (j59 << 20)) & 4294967295L;
        long j65 = ((j59 >> 12) | (j61 << 14)) & 4294967295L;
        long j66 = ((j61 >> 18) | (j62 << 8)) & 4294967295L;
        long jM73762d = j63 + m73762d(bArr, 16);
        long j67 = jM73762d & 4294967295L;
        long jM73762d2 = j64 + m73762d(bArr, 20) + (jM73762d >> 32);
        long j68 = jM73762d2 & 4294967295L;
        long jM73762d3 = j65 + m73762d(bArr, 24) + (jM73762d2 >> 32);
        long j69 = jM73762d3 & 4294967295L;
        long jM73762d4 = (j66 + m73762d(bArr, 28) + (jM73762d3 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        m73763e(bArr4, j67, 0);
        m73763e(bArr4, j68, 4);
        m73763e(bArr4, j69, 8);
        m73763e(bArr4, jM73762d4, 12);
        return bArr4;
    }

    /* renamed from: b */
    public static void m73760b(byte[] bArr, byte[] bArr2, int i11) {
        int iMin = Math.min(16, bArr2.length - i11);
        System.arraycopy(bArr2, i11, bArr, 0, iMin);
        bArr[iMin] = 1;
        if (iMin != 16) {
            Arrays.fill(bArr, iMin + 1, bArr.length, (byte) 0);
        }
    }

    /* renamed from: c */
    public static long m73761c(byte[] bArr, int i11, int i12) {
        return (m73762d(bArr, i11) >> i12) & 67108863;
    }

    /* renamed from: d */
    public static long m73762d(byte[] bArr, int i11) {
        return (((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 16)) & 4294967295L;
    }

    /* renamed from: e */
    public static void m73763e(byte[] bArr, long j11, int i11) {
        int i12 = 0;
        while (i12 < 4) {
            bArr[i11 + i12] = (byte) (255 & j11);
            i12++;
            j11 >>= 8;
        }
    }

    /* renamed from: f */
    public static void m73764f(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!AbstractC17660f.m57550b(m73759a(bArr, bArr2), bArr3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
