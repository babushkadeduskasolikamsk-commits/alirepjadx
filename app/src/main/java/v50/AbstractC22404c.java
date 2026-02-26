package v50;

import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.C12620g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.KotlinVersion;
import kotlin.UByte;
import r50.C20665a;
import t50.C21768a;
import t50.C21771d;

/* renamed from: v50.c */
/* loaded from: classes5.dex */
public abstract class AbstractC22404c {

    /* renamed from: a */
    public static final int[] f66575a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* renamed from: v50.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f66576a;

        static {
            int[] iArr = new int[Mode.values().length];
            f66576a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66576a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66576a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66576a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static void m71409a(String str, C20665a c20665a, String str2) throws WriterException, UnsupportedEncodingException {
        try {
            for (byte b11 : str.getBytes(str2)) {
                c20665a.m66117d(b11, 8);
            }
        } catch (UnsupportedEncodingException e11) {
            throw new WriterException(e11);
        }
    }

    /* renamed from: b */
    public static void m71410b(CharSequence charSequence, C20665a c20665a) throws WriterException {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iM71424p = m71424p(charSequence.charAt(i11));
            if (iM71424p == -1) {
                throw new WriterException();
            }
            int i12 = i11 + 1;
            if (i12 < length) {
                int iM71424p2 = m71424p(charSequence.charAt(i12));
                if (iM71424p2 == -1) {
                    throw new WriterException();
                }
                c20665a.m66117d((iM71424p * 45) + iM71424p2, 11);
                i11 += 2;
            } else {
                c20665a.m66117d(iM71424p, 6);
                i11 = i12;
            }
        }
    }

    /* renamed from: c */
    public static void m71411c(String str, Mode mode, C20665a c20665a, String str2) throws WriterException, UnsupportedEncodingException {
        int i11 = a.f66576a[mode.ordinal()];
        if (i11 == 1) {
            m71416h(str, c20665a);
            return;
        }
        if (i11 == 2) {
            m71410b(str, c20665a);
        } else if (i11 == 3) {
            m71409a(str, c20665a, str2);
        } else {
            if (i11 != 4) {
                throw new WriterException("Invalid mode: ".concat(String.valueOf(mode)));
            }
            m71413e(str, c20665a);
        }
    }

    /* renamed from: d */
    public static void m71412d(CharacterSetECI characterSetECI, C20665a c20665a) {
        c20665a.m66117d(Mode.ECI.getBits(), 4);
        c20665a.m66117d(characterSetECI.getValue(), 8);
    }

    /* renamed from: e */
    public static void m71413e(String str, C20665a c20665a) throws WriterException, UnsupportedEncodingException {
        int i11;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i12 = 0; i12 < length; i12 += 2) {
                int i13 = ((bytes[i12] & UByte.MAX_VALUE) << 8) | (bytes[i12 + 1] & UByte.MAX_VALUE);
                int i14 = 33088;
                if (i13 >= 33088 && i13 <= 40956) {
                    i11 = i13 - i14;
                } else if (i13 < 57408 || i13 > 60351) {
                    i11 = -1;
                } else {
                    i14 = 49472;
                    i11 = i13 - i14;
                }
                if (i11 == -1) {
                    throw new WriterException("Invalid byte sequence");
                }
                c20665a.m66117d(((i11 >> 8) * 192) + (i11 & KotlinVersion.MAX_COMPONENT_VALUE), 13);
            }
        } catch (UnsupportedEncodingException e11) {
            throw new WriterException(e11);
        }
    }

    /* renamed from: f */
    public static void m71414f(int i11, C12620g c12620g, Mode mode, C20665a c20665a) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(c12620g);
        int i12 = 1 << characterCountBits;
        if (i11 < i12) {
            c20665a.m66117d(i11, characterCountBits);
            return;
        }
        throw new WriterException(i11 + " is bigger than " + (i12 - 1));
    }

    /* renamed from: g */
    public static void m71415g(Mode mode, C20665a c20665a) {
        c20665a.m66117d(mode.getBits(), 4);
    }

    /* renamed from: h */
    public static void m71416h(CharSequence charSequence, C20665a c20665a) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iCharAt = charSequence.charAt(i11) - '0';
            int i12 = i11 + 2;
            if (i12 < length) {
                c20665a.m66117d((iCharAt * 100) + ((charSequence.charAt(i11 + 1) - '0') * 10) + (charSequence.charAt(i12) - '0'), 10);
                i11 += 3;
            } else {
                i11++;
                if (i11 < length) {
                    c20665a.m66117d((iCharAt * 10) + (charSequence.charAt(i11) - '0'), 7);
                    i11 = i12;
                } else {
                    c20665a.m66117d(iCharAt, 4);
                }
            }
        }
    }

    /* renamed from: i */
    public static int m71417i(Mode mode, C20665a c20665a, C20665a c20665a2, C12620g c12620g) {
        return c20665a.m66121j() + mode.getCharacterCountBits(c12620g) + c20665a2.m66121j();
    }

    /* renamed from: j */
    public static int m71418j(C22403b c22403b) {
        return AbstractC22405d.m71431a(c22403b) + AbstractC22405d.m71433c(c22403b) + AbstractC22405d.m71434d(c22403b) + AbstractC22405d.m71435e(c22403b);
    }

    /* renamed from: k */
    public static int m71419k(C20665a c20665a, ErrorCorrectionLevel errorCorrectionLevel, C12620g c12620g, C22403b c22403b) {
        int i11 = Integer.MAX_VALUE;
        int i12 = -1;
        for (int i13 = 0; i13 < 8; i13++) {
            AbstractC22406e.m71439a(c20665a, errorCorrectionLevel, c12620g, i13, c22403b);
            int iM71418j = m71418j(c22403b);
            if (iM71418j < i11) {
                i12 = i13;
                i11 = iM71418j;
            }
        }
        return i12;
    }

    /* renamed from: l */
    public static Mode m71420l(String str, String str2) {
        if ("Shift_JIS".equals(str2) && m71427s(str)) {
            return Mode.KANJI;
        }
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z12 = true;
            } else {
                if (m71424p(cCharAt) == -1) {
                    return Mode.BYTE;
                }
                z11 = true;
            }
        }
        return z11 ? Mode.ALPHANUMERIC : z12 ? Mode.NUMERIC : Mode.BYTE;
    }

    /* renamed from: m */
    public static C12620g m71421m(int i11, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i12 = 1; i12 <= 40; i12++) {
            C12620g c12620gM45779i = C12620g.m45779i(i12);
            if (m71430v(i11, c12620gM45779i, errorCorrectionLevel)) {
                return c12620gM45779i;
            }
        }
        throw new WriterException("Data too big");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static v50.C22407f m71422n(java.lang.String r6, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r7, java.util.Map r8) throws com.google.zxing.WriterException, java.io.UnsupportedEncodingException {
        /*
            if (r8 == 0) goto Lc
            com.google.zxing.EncodeHintType r0 = com.google.zxing.EncodeHintType.CHARACTER_SET
            boolean r0 = r8.containsKey(r0)
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 == 0) goto L1a
            com.google.zxing.EncodeHintType r1 = com.google.zxing.EncodeHintType.CHARACTER_SET
            java.lang.Object r1 = r8.get(r1)
            java.lang.String r1 = r1.toString()
            goto L1c
        L1a:
            java.lang.String r1 = "ISO-8859-1"
        L1c:
            com.google.zxing.qrcode.decoder.Mode r2 = m71420l(r6, r1)
            r50.a r3 = new r50.a
            r3.<init>()
            com.google.zxing.qrcode.decoder.Mode r4 = com.google.zxing.qrcode.decoder.Mode.BYTE
            if (r2 != r4) goto L34
            if (r0 == 0) goto L34
            com.google.zxing.common.CharacterSetECI r0 = com.google.zxing.common.CharacterSetECI.getCharacterSetECIByName(r1)
            if (r0 == 0) goto L34
            m71412d(r0, r3)
        L34:
            if (r8 == 0) goto L55
            com.google.zxing.EncodeHintType r0 = com.google.zxing.EncodeHintType.GS1_FORMAT
            boolean r5 = r8.containsKey(r0)
            if (r5 == 0) goto L55
            java.lang.Object r0 = r8.get(r0)
            java.lang.String r0 = r0.toString()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L55
            com.google.zxing.qrcode.decoder.Mode r0 = com.google.zxing.qrcode.decoder.Mode.FNC1_FIRST_POSITION
            m71415g(r0, r3)
        L55:
            m71415g(r2, r3)
            r50.a r0 = new r50.a
            r0.<init>()
            m71411c(r6, r2, r0, r1)
            if (r8 == 0) goto L8d
            com.google.zxing.EncodeHintType r1 = com.google.zxing.EncodeHintType.QR_VERSION
            boolean r5 = r8.containsKey(r1)
            if (r5 == 0) goto L8d
            java.lang.Object r8 = r8.get(r1)
            java.lang.String r8 = r8.toString()
            int r8 = java.lang.Integer.parseInt(r8)
            com.google.zxing.qrcode.decoder.g r8 = com.google.zxing.qrcode.decoder.C12620g.m45779i(r8)
            int r1 = m71417i(r2, r3, r0, r8)
            boolean r1 = m71430v(r1, r8, r7)
            if (r1 == 0) goto L85
            goto L91
        L85:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Data too big for requested version"
            r6.<init>(r7)
            throw r6
        L8d:
            com.google.zxing.qrcode.decoder.g r8 = m71428t(r7, r2, r3, r0)
        L91:
            r50.a r1 = new r50.a
            r1.<init>()
            r1.m66116c(r3)
            if (r2 != r4) goto La0
            int r6 = r0.m66122l()
            goto La4
        La0:
            int r6 = r6.length()
        La4:
            m71414f(r6, r8, r2, r1)
            r1.m66116c(r0)
            com.google.zxing.qrcode.decoder.g$b r6 = r8.m45783f(r7)
            int r0 = r8.m45784h()
            int r3 = r6.m45791d()
            int r0 = r0 - r3
            m71429u(r0, r1)
            int r3 = r8.m45784h()
            int r6 = r6.m45790c()
            r50.a r6 = m71426r(r1, r3, r0, r6)
            v50.f r0 = new v50.f
            r0.<init>()
            r0.m71460c(r7)
            r0.m71463f(r2)
            r0.m71464g(r8)
            int r1 = r8.m45782e()
            v50.b r2 = new v50.b
            r2.<init>(r1, r1)
            int r1 = m71419k(r6, r7, r8, r2)
            r0.m71461d(r1)
            v50.AbstractC22406e.m71439a(r6, r7, r8, r1, r2)
            r0.m71462e(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v50.AbstractC22404c.m71422n(java.lang.String, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, java.util.Map):v50.f");
    }

    /* renamed from: o */
    public static byte[] m71423o(byte[] bArr, int i11) {
        int length = bArr.length;
        int[] iArr = new int[length + i11];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & UByte.MAX_VALUE;
        }
        new C21771d(C21768a.f64193l).m69625b(iArr, i11);
        byte[] bArr2 = new byte[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i13] = (byte) iArr[length + i13];
        }
        return bArr2;
    }

    /* renamed from: p */
    public static int m71424p(int i11) {
        int[] iArr = f66575a;
        if (i11 < iArr.length) {
            return iArr[i11];
        }
        return -1;
    }

    /* renamed from: q */
    public static void m71425q(int i11, int i12, int i13, int i14, int[] iArr, int[] iArr2) throws WriterException {
        if (i14 >= i13) {
            throw new WriterException("Block ID too large");
        }
        int i15 = i11 % i13;
        int i16 = i13 - i15;
        int i17 = i11 / i13;
        int i18 = i17 + 1;
        int i19 = i12 / i13;
        int i21 = i19 + 1;
        int i22 = i17 - i19;
        int i23 = i18 - i21;
        if (i22 != i23) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i13 != i16 + i15) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i11 != ((i19 + i22) * i16) + ((i21 + i23) * i15)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i14 < i16) {
            iArr[0] = i19;
            iArr2[0] = i22;
        } else {
            iArr[0] = i21;
            iArr2[0] = i23;
        }
    }

    /* renamed from: r */
    public static C20665a m71426r(C20665a c20665a, int i11, int i12, int i13) throws WriterException {
        if (c20665a.m66122l() != i12) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i13);
        int i14 = 0;
        int i15 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i14 < i13) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i16 = i11;
            int i17 = i12;
            int i18 = i13;
            m71425q(i16, i17, i18, i14, iArr, iArr2);
            int i19 = iArr[0];
            byte[] bArr = new byte[i19];
            c20665a.m66123n(i15 << 3, bArr, 0, i19);
            byte[] bArrM71423o = m71423o(bArr, iArr2[0]);
            arrayList.add(new C22402a(bArr, bArrM71423o));
            iMax = Math.max(iMax, i19);
            iMax2 = Math.max(iMax2, bArrM71423o.length);
            i15 += iArr[0];
            i14++;
            i11 = i16;
            i12 = i17;
            i13 = i18;
        }
        int i21 = i11;
        if (i12 != i15) {
            throw new WriterException("Data bytes does not match offset");
        }
        C20665a c20665a2 = new C20665a();
        for (int i22 = 0; i22 < iMax; i22++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrM71400a = ((C22402a) it.next()).m71400a();
                if (i22 < bArrM71400a.length) {
                    c20665a2.m66117d(bArrM71400a[i22], 8);
                }
            }
        }
        for (int i23 = 0; i23 < iMax2; i23++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrM71401b = ((C22402a) it2.next()).m71401b();
                if (i23 < bArrM71401b.length) {
                    c20665a2.m66117d(bArrM71401b[i23], 8);
                }
            }
        }
        if (i21 == c20665a2.m66122l()) {
            return c20665a2;
        }
        throw new WriterException("Interleaving error: " + i21 + " and " + c20665a2.m66122l() + " differ.");
    }

    /* renamed from: s */
    public static boolean m71427s(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i11 = 0; i11 < length; i11 += 2) {
                int i12 = bytes[i11] & UByte.MAX_VALUE;
                if ((i12 < 129 || i12 > 159) && (i12 < 224 || i12 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    /* renamed from: t */
    public static C12620g m71428t(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, C20665a c20665a, C20665a c20665a2) {
        return m71421m(m71417i(mode, c20665a, c20665a2, m71421m(m71417i(mode, c20665a, c20665a2, C12620g.m45779i(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    /* renamed from: u */
    public static void m71429u(int i11, C20665a c20665a) throws WriterException {
        int i12 = i11 << 3;
        if (c20665a.m66121j() > i12) {
            throw new WriterException("data bits cannot fit in the QR Code" + c20665a.m66121j() + " > " + i12);
        }
        for (int i13 = 0; i13 < 4 && c20665a.m66121j() < i12; i13++) {
            c20665a.m66115a(false);
        }
        int iM66121j = c20665a.m66121j() & 7;
        if (iM66121j > 0) {
            while (iM66121j < 8) {
                c20665a.m66115a(false);
                iM66121j++;
            }
        }
        int iM66122l = i11 - c20665a.m66122l();
        for (int i14 = 0; i14 < iM66122l; i14++) {
            c20665a.m66117d((i14 & 1) == 0 ? 236 : 17, 8);
        }
        if (c20665a.m66121j() != i12) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    /* renamed from: v */
    public static boolean m71430v(int i11, C12620g c12620g, ErrorCorrectionLevel errorCorrectionLevel) {
        return c12620g.m45784h() - c12620g.m45783f(errorCorrectionLevel).m45791d() >= (i11 + 7) / 8;
    }
}
