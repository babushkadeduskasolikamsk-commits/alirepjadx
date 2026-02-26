package ru.mail.libverify.p582o0;

import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import kotlin.KotlinVersion;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: ru.mail.libverify.o0.h */
/* loaded from: classes6.dex */
public abstract class AbstractC21224h {
    /* renamed from: a */
    public static int m68252a(int i11, int i12, int i13, int i14, int i15) {
        int i16 = ((i12 & i11) | (i13 & (~i11))) + i15;
        return ((i16 >>> (32 - i14)) | (i16 << i14)) + i11;
    }

    /* renamed from: b */
    public static String m68253b(String str) throws UnsupportedEncodingException {
        byte[] bytes = str.getBytes(Constants.ENCODING);
        int[] iArr = new int[16];
        int[] iArr2 = {1732584193, -271733879, -1732584194, 271733878};
        int[] iArr3 = new int[2];
        byte[] bArr = new byte[64];
        m68254c(bytes, bytes.length, iArr, iArr2, iArr3, bArr);
        byte[] bArrM68256e = m68256e(new byte[16], iArr3, 8);
        byte[] bArr2 = new byte[64];
        bArr2[0] = ByteCompanionObject.MIN_VALUE;
        int i11 = (iArr3[0] >>> 3) & 63;
        m68254c(bArr2, i11 < 56 ? 56 - i11 : 120 - i11, iArr, iArr2, iArr3, bArr);
        m68254c(bArrM68256e, 8, iArr, iArr2, iArr3, bArr);
        return AbstractC21229m.m68278h(m68256e(bArrM68256e, iArr2, 16));
    }

    /* renamed from: c */
    public static void m68254c(byte[] bArr, int i11, int[] iArr, int[] iArr2, int[] iArr3, byte[] bArr2) {
        byte[] bArr3 = new byte[64];
        int i12 = 0;
        int i13 = iArr3[0];
        int i14 = (i13 >>> 3) & 63;
        int i15 = i11 << 3;
        int i16 = i13 + i15;
        iArr3[0] = i16;
        if (i16 < i15) {
            iArr3[1] = iArr3[1] + 1;
        }
        iArr3[1] = iArr3[1] + (i11 >>> 29);
        int i17 = 64 - i14;
        if (i11 >= i17) {
            System.arraycopy(bArr, 0, bArr2, i14, i17);
            m68255d(bArr2, iArr, iArr2);
            while (i17 + 63 < i11) {
                System.arraycopy(bArr, i17, bArr3, 0, 64);
                m68255d(bArr3, iArr, iArr2);
                i17 += 64;
            }
            i12 = i17;
            i14 = 0;
        }
        System.arraycopy(bArr, i12, bArr2, i14, i11 - i12);
    }

    /* renamed from: d */
    public static void m68255d(byte[] bArr, int[] iArr, int[] iArr2) {
        int i11 = -1;
        int i12 = 0;
        do {
            int i13 = (bArr[i11 + 1] & KotlinVersion.MAX_COMPONENT_VALUE) | ((bArr[i11 + 2] & KotlinVersion.MAX_COMPONENT_VALUE) << 8) | ((bArr[i11 + 3] & KotlinVersion.MAX_COMPONENT_VALUE) << 16);
            i11 += 4;
            iArr[i12] = i13 | (bArr[i11] << 24);
            i12++;
        } while (i12 < 16);
        int i14 = iArr2[1];
        int i15 = iArr2[2];
        int iM68252a = m68252a(i14, i15, iArr2[3], 7, (iArr2[0] + iArr[0]) - 680876936);
        int iM68252a2 = m68252a(iM68252a, i14, i15, 12, (r9 + iArr[1]) - 389564586);
        int iM68252a3 = m68252a(iM68252a2, iM68252a, i14, 17, i15 + iArr[2] + 606105819);
        int iM68252a4 = m68252a(iM68252a3, iM68252a2, iM68252a, 22, (i14 + iArr[3]) - 1044525330);
        int iM68252a5 = m68252a(iM68252a4, iM68252a3, iM68252a2, 7, (iM68252a + iArr[4]) - 176418897);
        int iM68252a6 = m68252a(iM68252a5, iM68252a4, iM68252a3, 12, iM68252a2 + iArr[5] + 1200080426);
        int iM68252a7 = m68252a(iM68252a6, iM68252a5, iM68252a4, 17, (iM68252a3 + iArr[6]) - 1473231341);
        int iM68252a8 = m68252a(iM68252a7, iM68252a6, iM68252a5, 22, (iM68252a4 + iArr[7]) - 45705983);
        int iM68252a9 = m68252a(iM68252a8, iM68252a7, iM68252a6, 7, iM68252a5 + iArr[8] + 1770035416);
        int iM68252a10 = m68252a(iM68252a9, iM68252a8, iM68252a7, 12, (iM68252a6 + iArr[9]) - 1958414417);
        int iM68252a11 = m68252a(iM68252a10, iM68252a9, iM68252a8, 17, (iM68252a7 + iArr[10]) - 42063);
        int iM68252a12 = m68252a(iM68252a11, iM68252a10, iM68252a9, 22, (iM68252a8 + iArr[11]) - 1990404162);
        int iM68252a13 = m68252a(iM68252a12, iM68252a11, iM68252a10, 7, iM68252a9 + iArr[12] + 1804603682);
        int iM68252a14 = m68252a(iM68252a13, iM68252a12, iM68252a11, 12, (iM68252a10 + iArr[13]) - 40341101);
        int iM68252a15 = m68252a(iM68252a14, iM68252a13, iM68252a12, 17, (iM68252a11 + iArr[14]) - 1502002290);
        int iM68252a16 = m68252a(iM68252a15, iM68252a14, iM68252a13, 22, iM68252a12 + iArr[15] + 1236535329);
        int iM68257f = m68257f(iM68252a16, iM68252a15, iM68252a14, 5, (iM68252a13 + iArr[1]) - 165796510);
        int iM68257f2 = m68257f(iM68257f, iM68252a16, iM68252a15, 9, (iM68252a14 + iArr[6]) - 1069501632);
        int iM68257f3 = m68257f(iM68257f2, iM68257f, iM68252a16, 14, iM68252a15 + iArr[11] + 643717713);
        int iM68257f4 = m68257f(iM68257f3, iM68257f2, iM68257f, 20, (iM68252a16 + iArr[0]) - 373897302);
        int iM68257f5 = m68257f(iM68257f4, iM68257f3, iM68257f2, 5, (iM68257f + iArr[5]) - 701558691);
        int iM68257f6 = m68257f(iM68257f5, iM68257f4, iM68257f3, 9, iM68257f2 + iArr[10] + 38016083);
        int iM68257f7 = m68257f(iM68257f6, iM68257f5, iM68257f4, 14, (iM68257f3 + iArr[15]) - 660478335);
        int iM68257f8 = m68257f(iM68257f7, iM68257f6, iM68257f5, 20, (iM68257f4 + iArr[4]) - 405537848);
        int iM68257f9 = m68257f(iM68257f8, iM68257f7, iM68257f6, 5, iM68257f5 + iArr[9] + 568446438);
        int iM68257f10 = m68257f(iM68257f9, iM68257f8, iM68257f7, 9, (iM68257f6 + iArr[14]) - 1019803690);
        int iM68257f11 = m68257f(iM68257f10, iM68257f9, iM68257f8, 14, (iM68257f7 + iArr[3]) - 187363961);
        int iM68257f12 = m68257f(iM68257f11, iM68257f10, iM68257f9, 20, iM68257f8 + iArr[8] + 1163531501);
        int iM68257f13 = m68257f(iM68257f12, iM68257f11, iM68257f10, 5, (iM68257f9 + iArr[13]) - 1444681467);
        int iM68257f14 = m68257f(iM68257f13, iM68257f12, iM68257f11, 9, (iM68257f10 + iArr[2]) - 51403784);
        int iM68257f15 = m68257f(iM68257f14, iM68257f13, iM68257f12, 14, iM68257f11 + iArr[7] + 1735328473);
        int iM68257f16 = m68257f(iM68257f15, iM68257f14, iM68257f13, 20, (iM68257f12 + iArr[12]) - 1926607734);
        int iM68258g = m68258g(iM68257f16, iM68257f15, iM68257f14, 4, (iM68257f13 + iArr[5]) - 378558);
        int iM68258g2 = m68258g(iM68258g, iM68257f16, iM68257f15, 11, (iM68257f14 + iArr[8]) - 2022574463);
        int iM68258g3 = m68258g(iM68258g2, iM68258g, iM68257f16, 16, iM68257f15 + iArr[11] + 1839030562);
        int iM68258g4 = m68258g(iM68258g3, iM68258g2, iM68258g, 23, (iM68257f16 + iArr[14]) - 35309556);
        int iM68258g5 = m68258g(iM68258g4, iM68258g3, iM68258g2, 4, (iM68258g + iArr[1]) - 1530992060);
        int iM68258g6 = m68258g(iM68258g5, iM68258g4, iM68258g3, 11, iM68258g2 + iArr[4] + 1272893353);
        int iM68258g7 = m68258g(iM68258g6, iM68258g5, iM68258g4, 16, (iM68258g3 + iArr[7]) - 155497632);
        int iM68258g8 = m68258g(iM68258g7, iM68258g6, iM68258g5, 23, (iM68258g4 + iArr[10]) - 1094730640);
        int iM68258g9 = m68258g(iM68258g8, iM68258g7, iM68258g6, 4, iM68258g5 + iArr[13] + 681279174);
        int iM68258g10 = m68258g(iM68258g9, iM68258g8, iM68258g7, 11, (iM68258g6 + iArr[0]) - 358537222);
        int iM68258g11 = m68258g(iM68258g10, iM68258g9, iM68258g8, 16, (iM68258g7 + iArr[3]) - 722521979);
        int iM68258g12 = m68258g(iM68258g11, iM68258g10, iM68258g9, 23, iM68258g8 + iArr[6] + 76029189);
        int iM68258g13 = m68258g(iM68258g12, iM68258g11, iM68258g10, 4, (iM68258g9 + iArr[9]) - 640364487);
        int iM68258g14 = m68258g(iM68258g13, iM68258g12, iM68258g11, 11, (iM68258g10 + iArr[12]) - 421815835);
        int iM68258g15 = m68258g(iM68258g14, iM68258g13, iM68258g12, 16, iM68258g11 + iArr[15] + 530742520);
        int iM68258g16 = m68258g(iM68258g15, iM68258g14, iM68258g13, 23, (iM68258g12 + iArr[2]) - 995338651);
        int iM68259h = m68259h(iM68258g16, iM68258g15, iM68258g14, 6, (iM68258g13 + iArr[0]) - 198630844);
        int iM68259h2 = m68259h(iM68259h, iM68258g16, iM68258g15, 10, iM68258g14 + iArr[7] + 1126891415);
        int iM68259h3 = m68259h(iM68259h2, iM68259h, iM68258g16, 15, (iM68258g15 + iArr[14]) - 1416354905);
        int iM68259h4 = m68259h(iM68259h3, iM68259h2, iM68259h, 21, (iM68258g16 + iArr[5]) - 57434055);
        int iM68259h5 = m68259h(iM68259h4, iM68259h3, iM68259h2, 6, iM68259h + iArr[12] + 1700485571);
        int iM68259h6 = m68259h(iM68259h5, iM68259h4, iM68259h3, 10, (iM68259h2 + iArr[3]) - 1894986606);
        int iM68259h7 = m68259h(iM68259h6, iM68259h5, iM68259h4, 15, (iM68259h3 + iArr[10]) - 1051523);
        int iM68259h8 = m68259h(iM68259h7, iM68259h6, iM68259h5, 21, (iM68259h4 + iArr[1]) - 2054922799);
        int iM68259h9 = m68259h(iM68259h8, iM68259h7, iM68259h6, 6, iM68259h5 + iArr[8] + 1873313359);
        int iM68259h10 = m68259h(iM68259h9, iM68259h8, iM68259h7, 10, (iM68259h6 + iArr[15]) - 30611744);
        int iM68259h11 = m68259h(iM68259h10, iM68259h9, iM68259h8, 15, (iM68259h7 + iArr[6]) - 1560198380);
        int iM68259h12 = m68259h(iM68259h11, iM68259h10, iM68259h9, 21, iM68259h8 + iArr[13] + 1309151649);
        int iM68259h13 = m68259h(iM68259h12, iM68259h11, iM68259h10, 6, (iM68259h9 + iArr[4]) - 145523070);
        int iM68259h14 = m68259h(iM68259h13, iM68259h12, iM68259h11, 10, (iM68259h10 + iArr[11]) - 1120210379);
        int iM68259h15 = m68259h(iM68259h14, iM68259h13, iM68259h12, 15, iM68259h11 + iArr[2] + 718787259);
        int iM68259h16 = m68259h(iM68259h15, iM68259h14, iM68259h13, 21, (iM68259h12 + iArr[9]) - 343485551);
        iArr2[0] = iArr2[0] + iM68259h13;
        iArr2[1] = iArr2[1] + iM68259h16;
        iArr2[2] = iArr2[2] + iM68259h15;
        iArr2[3] = iArr2[3] + iM68259h14;
    }

    /* renamed from: e */
    public static byte[] m68256e(byte[] bArr, int[] iArr, int i11) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = iArr[i13];
            bArr[i12] = (byte) i14;
            bArr[i12 + 1] = (byte) (i14 >>> 8);
            int i15 = i12 + 3;
            bArr[i12 + 2] = (byte) (i14 >>> 16);
            i12 += 4;
            bArr[i15] = (byte) (i14 >>> 24);
            i13++;
        }
        return bArr;
    }

    /* renamed from: f */
    public static int m68257f(int i11, int i12, int i13, int i14, int i15) {
        int i16 = ((i12 & (~i13)) | (i13 & i11)) + i15;
        return ((i16 >>> (32 - i14)) | (i16 << i14)) + i11;
    }

    /* renamed from: g */
    public static int m68258g(int i11, int i12, int i13, int i14, int i15) {
        int i16 = ((i12 ^ i11) ^ i13) + i15;
        return ((i16 >>> (32 - i14)) | (i16 << i14)) + i11;
    }

    /* renamed from: h */
    public static int m68259h(int i11, int i12, int i13, int i14, int i15) {
        int i16 = (i12 ^ ((~i13) | i11)) + i15;
        return ((i16 >>> (32 - i14)) | (i16 << i14)) + i11;
    }
}
