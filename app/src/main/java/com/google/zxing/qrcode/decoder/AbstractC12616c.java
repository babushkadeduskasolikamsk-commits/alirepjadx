package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import r50.AbstractC20675k;
import r50.C20667c;
import r50.C20668d;

/* renamed from: com.google.zxing.qrcode.decoder.c */
/* loaded from: classes5.dex */
public abstract class AbstractC12616c {

    /* renamed from: a */
    public static final char[] f37772a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: com.google.zxing.qrcode.decoder.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37773a;

        static {
            int[] iArr = new int[Mode.values().length];
            f37773a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37773a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37773a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37773a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37773a[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37773a[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37773a[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37773a[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37773a[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f37773a[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: a */
    public static C20668d m45759a(byte[] bArr, C12620g c12620g, ErrorCorrectionLevel errorCorrectionLevel, Map map) throws FormatException {
        byte[] bArr2 = bArr;
        C20667c c20667c = new C20667c(bArr2);
        StringBuilder sb2 = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        CharacterSetECI characterSetECIByValue = null;
        int iM66137b = -1;
        int iM66137b2 = -1;
        boolean z11 = false;
        while (true) {
            try {
                Mode modeForBits = c20667c.m66136a() < 4 ? Mode.TERMINATOR : Mode.forBits(c20667c.m66137b(4));
                int[] iArr = a.f37773a;
                switch (iArr[modeForBits.ordinal()]) {
                    case 5:
                        break;
                    case 6:
                    case 7:
                        z11 = true;
                        break;
                    case 8:
                        if (c20667c.m66136a() < 16) {
                            throw FormatException.getFormatInstance();
                        }
                        iM66137b = c20667c.m66137b(8);
                        iM66137b2 = c20667c.m66137b(8);
                        break;
                    case 9:
                        characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(m45765g(c20667c));
                        if (characterSetECIByValue == null) {
                            throw FormatException.getFormatInstance();
                        }
                        break;
                    case 10:
                        int iM66137b3 = c20667c.m66137b(4);
                        int iM66137b4 = c20667c.m66137b(modeForBits.getCharacterCountBits(c12620g));
                        if (iM66137b3 == 1) {
                            m45762d(c20667c, sb2, iM66137b4);
                            break;
                        }
                        break;
                    default:
                        int iM66137b5 = c20667c.m66137b(modeForBits.getCharacterCountBits(c12620g));
                        int i11 = iArr[modeForBits.ordinal()];
                        if (i11 == 1) {
                            m45764f(c20667c, sb2, iM66137b5);
                            break;
                        } else if (i11 == 2) {
                            m45760b(c20667c, sb2, iM66137b5, z11);
                            break;
                        } else if (i11 == 3) {
                            m45761c(c20667c, sb2, iM66137b5, characterSetECIByValue, arrayList, map);
                            break;
                        } else {
                            if (i11 != 4) {
                                throw FormatException.getFormatInstance();
                            }
                            m45763e(c20667c, sb2, iM66137b5);
                            break;
                        }
                }
                if (modeForBits == Mode.TERMINATOR) {
                    String string = sb2.toString();
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    return new C20668d(bArr2, string, arrayList, errorCorrectionLevel != null ? errorCorrectionLevel.toString() : null, iM66137b, iM66137b2);
                }
                bArr2 = bArr;
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m45760b(r50.C20667c r3, java.lang.StringBuilder r4, int r5, boolean r6) throws com.google.zxing.FormatException {
        /*
            int r0 = r4.length()
        L4:
            r1 = 1
            if (r5 <= r1) goto L2d
            int r1 = r3.m66136a()
            r2 = 11
            if (r1 < r2) goto L28
            int r1 = r3.m66137b(r2)
            int r2 = r1 / 45
            char r2 = m45766h(r2)
            r4.append(r2)
            int r1 = r1 % 45
            char r1 = m45766h(r1)
            r4.append(r1)
            int r5 = r5 + (-2)
            goto L4
        L28:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L2d:
            if (r5 != r1) goto L47
            int r5 = r3.m66136a()
            r2 = 6
            if (r5 < r2) goto L42
            int r3 = r3.m66137b(r2)
            char r3 = m45766h(r3)
            r4.append(r3)
            goto L47
        L42:
            com.google.zxing.FormatException r3 = com.google.zxing.FormatException.getFormatInstance()
            throw r3
        L47:
            if (r6 == 0) goto L72
        L49:
            int r3 = r4.length()
            if (r0 >= r3) goto L72
            char r3 = r4.charAt(r0)
            r5 = 37
            if (r3 != r5) goto L6f
            int r3 = r4.length()
            int r3 = r3 - r1
            if (r0 >= r3) goto L6a
            int r3 = r0 + 1
            char r6 = r4.charAt(r3)
            if (r6 != r5) goto L6a
            r4.deleteCharAt(r3)
            goto L6f
        L6a:
            r3 = 29
            r4.setCharAt(r0, r3)
        L6f:
            int r0 = r0 + 1
            goto L49
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.decoder.AbstractC12616c.m45760b(r50.c, java.lang.StringBuilder, int, boolean):void");
    }

    /* renamed from: c */
    public static void m45761c(C20667c c20667c, StringBuilder sb2, int i11, CharacterSetECI characterSetECI, Collection collection, Map map) throws FormatException {
        if ((i11 << 3) > c20667c.m66136a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) c20667c.m66137b(8);
        }
        try {
            sb2.append(new String(bArr, characterSetECI == null ? AbstractC20675k.m66164a(bArr, map) : characterSetECI.name()));
            collection.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: d */
    public static void m45762d(C20667c c20667c, StringBuilder sb2, int i11) throws FormatException {
        if (i11 * 13 > c20667c.m66136a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i11 * 2];
        int i12 = 0;
        while (i11 > 0) {
            int iM66137b = c20667c.m66137b(13);
            int i13 = (iM66137b % 96) | ((iM66137b / 96) << 8);
            int i14 = i13 + (i13 < 959 ? 41377 : 42657);
            bArr[i12] = (byte) (i14 >> 8);
            bArr[i12 + 1] = (byte) i14;
            i12 += 2;
            i11--;
        }
        try {
            sb2.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: e */
    public static void m45763e(C20667c c20667c, StringBuilder sb2, int i11) throws FormatException {
        if (i11 * 13 > c20667c.m66136a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i11 * 2];
        int i12 = 0;
        while (i11 > 0) {
            int iM66137b = c20667c.m66137b(13);
            int i13 = (iM66137b % 192) | ((iM66137b / 192) << 8);
            int i14 = i13 + (i13 < 7936 ? 33088 : 49472);
            bArr[i12] = (byte) (i14 >> 8);
            bArr[i12 + 1] = (byte) i14;
            i12 += 2;
            i11--;
        }
        try {
            sb2.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: f */
    public static void m45764f(C20667c c20667c, StringBuilder sb2, int i11) throws FormatException {
        while (i11 >= 3) {
            if (c20667c.m66136a() < 10) {
                throw FormatException.getFormatInstance();
            }
            int iM66137b = c20667c.m66137b(10);
            if (iM66137b >= 1000) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(m45766h(iM66137b / 100));
            sb2.append(m45766h((iM66137b / 10) % 10));
            sb2.append(m45766h(iM66137b % 10));
            i11 -= 3;
        }
        if (i11 == 2) {
            if (c20667c.m66136a() < 7) {
                throw FormatException.getFormatInstance();
            }
            int iM66137b2 = c20667c.m66137b(7);
            if (iM66137b2 >= 100) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(m45766h(iM66137b2 / 10));
            sb2.append(m45766h(iM66137b2 % 10));
            return;
        }
        if (i11 == 1) {
            if (c20667c.m66136a() < 4) {
                throw FormatException.getFormatInstance();
            }
            int iM66137b3 = c20667c.m66137b(4);
            if (iM66137b3 >= 10) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(m45766h(iM66137b3));
        }
    }

    /* renamed from: g */
    public static int m45765g(C20667c c20667c) throws FormatException {
        int iM66137b = c20667c.m66137b(8);
        if ((iM66137b & 128) == 0) {
            return iM66137b & 127;
        }
        if ((iM66137b & 192) == 128) {
            return c20667c.m66137b(8) | ((iM66137b & 63) << 8);
        }
        if ((iM66137b & 224) == 192) {
            return c20667c.m66137b(16) | ((iM66137b & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: h */
    public static char m45766h(int i11) throws FormatException {
        char[] cArr = f37772a;
        if (i11 < cArr.length) {
            return cArr[i11];
        }
        throw FormatException.getFormatInstance();
    }
}
