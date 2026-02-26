package com.google.crypto.tink.shaded.protobuf;

import com.taobao.accs.data.Message;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class Utf8 {

    /* renamed from: a */
    public static final AbstractC11847b f35853a;

    public static class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i11, int i12) {
            super("Unpaired surrogate at index " + i11 + " of " + i12);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.Utf8$a */
    public static class C11846a {
        /* renamed from: h */
        public static void m42235h(byte b11, byte b12, byte b13, byte b14, char[] cArr, int i11) throws InvalidProtocolBufferException {
            if (m42240m(b12) || (((b11 << 28) + (b12 + 112)) >> 30) != 0 || m42240m(b13) || m42240m(b14)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            int iM42245r = ((b11 & 7) << 18) | (m42245r(b12) << 12) | (m42245r(b13) << 6) | m42245r(b14);
            cArr[i11] = m42239l(iM42245r);
            cArr[i11 + 1] = m42244q(iM42245r);
        }

        /* renamed from: i */
        public static void m42236i(byte b11, char[] cArr, int i11) {
            cArr[i11] = (char) b11;
        }

        /* renamed from: j */
        public static void m42237j(byte b11, byte b12, byte b13, char[] cArr, int i11) throws InvalidProtocolBufferException {
            if (m42240m(b12) || ((b11 == -32 && b12 < -96) || ((b11 == -19 && b12 >= -96) || m42240m(b13)))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i11] = (char) (((b11 & 15) << 12) | (m42245r(b12) << 6) | m42245r(b13));
        }

        /* renamed from: k */
        public static void m42238k(byte b11, byte b12, char[] cArr, int i11) throws InvalidProtocolBufferException {
            if (b11 < -62 || m42240m(b12)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i11] = (char) (((b11 & 31) << 6) | m42245r(b12));
        }

        /* renamed from: l */
        public static char m42239l(int i11) {
            return (char) ((i11 >>> 10) + 55232);
        }

        /* renamed from: m */
        public static boolean m42240m(byte b11) {
            return b11 > -65;
        }

        /* renamed from: n */
        public static boolean m42241n(byte b11) {
            return b11 >= 0;
        }

        /* renamed from: o */
        public static boolean m42242o(byte b11) {
            return b11 < -16;
        }

        /* renamed from: p */
        public static boolean m42243p(byte b11) {
            return b11 < -32;
        }

        /* renamed from: q */
        public static char m42244q(int i11) {
            return (char) ((i11 & Message.EXT_HEADER_VALUE_MAX_LEN) + 56320);
        }

        /* renamed from: r */
        public static int m42245r(byte b11) {
            return b11 & 63;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.Utf8$b */
    public static abstract class AbstractC11847b {
        /* renamed from: j */
        public static int m42246j(ByteBuffer byteBuffer, int i11, int i12) {
            int iM42217l = i11 + Utf8.m42217l(byteBuffer, i11, i12);
            while (iM42217l < i12) {
                int i13 = iM42217l + 1;
                byte b11 = byteBuffer.get(iM42217l);
                if (b11 >= 0) {
                    iM42217l = i13;
                } else if (b11 < -32) {
                    if (i13 >= i12) {
                        return b11;
                    }
                    if (b11 < -62 || byteBuffer.get(i13) > -65) {
                        return -1;
                    }
                    iM42217l += 2;
                } else {
                    if (b11 >= -16) {
                        if (i13 >= i12 - 2) {
                            return Utf8.m42221p(byteBuffer, b11, i13, i12 - i13);
                        }
                        int i14 = iM42217l + 2;
                        byte b12 = byteBuffer.get(i13);
                        if (b12 <= -65 && (((b11 << 28) + (b12 + 112)) >> 30) == 0) {
                            int i15 = iM42217l + 3;
                            if (byteBuffer.get(i14) <= -65) {
                                iM42217l += 4;
                                if (byteBuffer.get(i15) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i13 >= i12 - 1) {
                        return Utf8.m42221p(byteBuffer, b11, i13, i12 - i13);
                    }
                    int i16 = iM42217l + 2;
                    byte b13 = byteBuffer.get(i13);
                    if (b13 > -65 || ((b11 == -32 && b13 < -96) || ((b11 == -19 && b13 >= -96) || byteBuffer.get(i16) > -65))) {
                        return -1;
                    }
                    iM42217l += 3;
                }
            }
            return 0;
        }

        /* renamed from: a */
        public final String m42247a(ByteBuffer byteBuffer, int i11, int i12) {
            if (byteBuffer.hasArray()) {
                return mo42248b(byteBuffer.array(), byteBuffer.arrayOffset() + i11, i12);
            }
            return byteBuffer.isDirect() ? mo42250d(byteBuffer, i11, i12) : m42249c(byteBuffer, i11, i12);
        }

        /* renamed from: b */
        public abstract String mo42248b(byte[] bArr, int i11, int i12);

        /* renamed from: c */
        public final String m42249c(ByteBuffer byteBuffer, int i11, int i12) throws InvalidProtocolBufferException {
            if ((i11 | i12 | ((byteBuffer.limit() - i11) - i12)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            int i13 = i11 + i12;
            char[] cArr = new char[i12];
            int i14 = 0;
            while (i11 < i13) {
                byte b11 = byteBuffer.get(i11);
                if (!C11846a.m42241n(b11)) {
                    break;
                }
                i11++;
                C11846a.m42236i(b11, cArr, i14);
                i14++;
            }
            int i15 = i14;
            while (i11 < i13) {
                int i16 = i11 + 1;
                byte b12 = byteBuffer.get(i11);
                if (C11846a.m42241n(b12)) {
                    int i17 = i15 + 1;
                    C11846a.m42236i(b12, cArr, i15);
                    while (i16 < i13) {
                        byte b13 = byteBuffer.get(i16);
                        if (!C11846a.m42241n(b13)) {
                            break;
                        }
                        i16++;
                        C11846a.m42236i(b13, cArr, i17);
                        i17++;
                    }
                    i15 = i17;
                    i11 = i16;
                } else if (C11846a.m42243p(b12)) {
                    if (i16 >= i13) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i11 += 2;
                    C11846a.m42238k(b12, byteBuffer.get(i16), cArr, i15);
                    i15++;
                } else if (C11846a.m42242o(b12)) {
                    if (i16 >= i13 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i18 = i11 + 2;
                    i11 += 3;
                    C11846a.m42237j(b12, byteBuffer.get(i16), byteBuffer.get(i18), cArr, i15);
                    i15++;
                } else {
                    if (i16 >= i13 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b14 = byteBuffer.get(i16);
                    int i19 = i11 + 3;
                    byte b15 = byteBuffer.get(i11 + 2);
                    i11 += 4;
                    C11846a.m42235h(b12, b14, b15, byteBuffer.get(i19), cArr, i15);
                    i15 += 2;
                }
            }
            return new String(cArr, 0, i15);
        }

        /* renamed from: d */
        public abstract String mo42250d(ByteBuffer byteBuffer, int i11, int i12);

        /* renamed from: e */
        public abstract int mo42251e(CharSequence charSequence, byte[] bArr, int i11, int i12);

        /* renamed from: f */
        public final boolean m42252f(ByteBuffer byteBuffer, int i11, int i12) {
            return m42254h(0, byteBuffer, i11, i12) == 0;
        }

        /* renamed from: g */
        public final boolean m42253g(byte[] bArr, int i11, int i12) {
            return mo42255i(0, bArr, i11, i12) == 0;
        }

        /* renamed from: h */
        public final int m42254h(int i11, ByteBuffer byteBuffer, int i12, int i13) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? mo42257l(i11, byteBuffer, i12, i13) : m42256k(i11, byteBuffer, i12, i13);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return mo42255i(i11, byteBuffer.array(), i12 + iArrayOffset, iArrayOffset + i13);
        }

        /* renamed from: i */
        public abstract int mo42255i(int i11, byte[] bArr, int i12, int i13);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int m42256k(int r7, java.nio.ByteBuffer r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L92
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1e
                r7 = -62
                if (r0 < r7) goto L1d
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
                goto L1d
            L1a:
                r9 = r7
                goto L92
            L1d:
                return r2
            L1e:
                r4 = -16
                if (r0 >= r4) goto L4f
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L38
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r7 < r10) goto L35
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf8.m42206a(r0, r9)
                return r7
            L35:
                r5 = r9
                r9 = r7
                r7 = r5
            L38:
                if (r7 > r3) goto L4e
                r4 = -96
                if (r0 != r1) goto L40
                if (r7 < r4) goto L4e
            L40:
                r1 = -19
                if (r0 != r1) goto L46
                if (r7 >= r4) goto L4e
            L46:
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
            L4e:
                return r2
            L4f:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L64
                int r7 = r9 + 1
                byte r1 = r8.get(r9)
                if (r7 < r10) goto L62
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf8.m42206a(r0, r1)
                return r7
            L62:
                r9 = 0
                goto L6a
            L64:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L6a:
                if (r9 != 0) goto L7c
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r9 < r10) goto L79
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf8.m42207b(r0, r1, r7)
                return r7
            L79:
                r5 = r9
                r9 = r7
                r7 = r5
            L7c:
                if (r1 > r3) goto L91
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L91
                if (r9 > r3) goto L91
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r7 <= r3) goto L92
            L91:
                return r2
            L92:
                int r7 = m42246j(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b.m42256k(int, java.nio.ByteBuffer, int, int):int");
        }

        /* renamed from: l */
        public abstract int mo42257l(int i11, ByteBuffer byteBuffer, int i12, int i13);
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.Utf8$c */
    public static final class C11848c extends AbstractC11847b {
        /* renamed from: m */
        public static int m42258m(byte[] bArr, int i11, int i12) {
            while (i11 < i12 && bArr[i11] >= 0) {
                i11++;
            }
            if (i11 >= i12) {
                return 0;
            }
            return m42259n(bArr, i11, i12);
        }

        /* renamed from: n */
        public static int m42259n(byte[] bArr, int i11, int i12) {
            while (i11 < i12) {
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 < 0) {
                    if (b11 < -32) {
                        if (i13 >= i12) {
                            return b11;
                        }
                        if (b11 >= -62) {
                            i11 += 2;
                            if (bArr[i13] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b11 >= -16) {
                        if (i13 >= i12 - 2) {
                            return Utf8.m42222q(bArr, i13, i12);
                        }
                        int i14 = i11 + 2;
                        byte b12 = bArr[i13];
                        if (b12 <= -65 && (((b11 << 28) + (b12 + 112)) >> 30) == 0) {
                            int i15 = i11 + 3;
                            if (bArr[i14] <= -65) {
                                i11 += 4;
                                if (bArr[i15] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i13 >= i12 - 1) {
                        return Utf8.m42222q(bArr, i13, i12);
                    }
                    int i16 = i11 + 2;
                    byte b13 = bArr[i13];
                    if (b13 <= -65 && ((b11 != -32 || b13 >= -96) && (b11 != -19 || b13 < -96))) {
                        i11 += 3;
                        if (bArr[i16] > -65) {
                        }
                    }
                    return -1;
                }
                i11 = i13;
            }
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: b */
        public String mo42248b(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            if ((i11 | i12 | ((bArr.length - i11) - i12)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            int i13 = i11 + i12;
            char[] cArr = new char[i12];
            int i14 = 0;
            while (i11 < i13) {
                byte b11 = bArr[i11];
                if (!C11846a.m42241n(b11)) {
                    break;
                }
                i11++;
                C11846a.m42236i(b11, cArr, i14);
                i14++;
            }
            int i15 = i14;
            while (i11 < i13) {
                int i16 = i11 + 1;
                byte b12 = bArr[i11];
                if (C11846a.m42241n(b12)) {
                    int i17 = i15 + 1;
                    C11846a.m42236i(b12, cArr, i15);
                    while (i16 < i13) {
                        byte b13 = bArr[i16];
                        if (!C11846a.m42241n(b13)) {
                            break;
                        }
                        i16++;
                        C11846a.m42236i(b13, cArr, i17);
                        i17++;
                    }
                    i15 = i17;
                    i11 = i16;
                } else if (C11846a.m42243p(b12)) {
                    if (i16 >= i13) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i11 += 2;
                    C11846a.m42238k(b12, bArr[i16], cArr, i15);
                    i15++;
                } else if (C11846a.m42242o(b12)) {
                    if (i16 >= i13 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i18 = i11 + 2;
                    i11 += 3;
                    C11846a.m42237j(b12, bArr[i16], bArr[i18], cArr, i15);
                    i15++;
                } else {
                    if (i16 >= i13 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b14 = bArr[i16];
                    int i19 = i11 + 3;
                    byte b15 = bArr[i11 + 2];
                    i11 += 4;
                    C11846a.m42235h(b12, b14, b15, bArr[i19], cArr, i15);
                    i15 += 2;
                }
            }
            return new String(cArr, 0, i15);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: d */
        public String mo42250d(ByteBuffer byteBuffer, int i11, int i12) {
            return m42249c(byteBuffer, i11, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: e */
        public int mo42251e(CharSequence charSequence, byte[] bArr, int i11, int i12) {
            int i13;
            int i14;
            char cCharAt;
            int length = charSequence.length();
            int i15 = i12 + i11;
            int i16 = 0;
            while (i16 < length && (i14 = i16 + i11) < i15 && (cCharAt = charSequence.charAt(i16)) < 128) {
                bArr[i14] = (byte) cCharAt;
                i16++;
            }
            if (i16 == length) {
                return i11 + length;
            }
            int i17 = i11 + i16;
            while (i16 < length) {
                char cCharAt2 = charSequence.charAt(i16);
                if (cCharAt2 < 128 && i17 < i15) {
                    bArr[i17] = (byte) cCharAt2;
                    i17++;
                } else if (cCharAt2 < 2048 && i17 <= i15 - 2) {
                    int i18 = i17 + 1;
                    bArr[i17] = (byte) ((cCharAt2 >>> 6) | 960);
                    i17 += 2;
                    bArr[i18] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i17 > i15 - 3) {
                        if (i17 > i15 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i13 = i16 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i13)))) {
                                throw new UnpairedSurrogateException(i16, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i17);
                        }
                        int i19 = i16 + 1;
                        if (i19 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i19);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i17] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i17 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i21 = i17 + 3;
                                bArr[i17 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i17 += 4;
                                bArr[i21] = (byte) ((codePoint & 63) | 128);
                                i16 = i19;
                            } else {
                                i16 = i19;
                            }
                        }
                        throw new UnpairedSurrogateException(i16 - 1, length);
                    }
                    bArr[i17] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i22 = i17 + 2;
                    bArr[i17 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i17 += 3;
                    bArr[i22] = (byte) ((cCharAt2 & '?') | 128);
                }
                i16++;
            }
            return i17;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int mo42255i(int r7, byte[] r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L86
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1c
                r7 = -62
                if (r0 < r7) goto L1b
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
                goto L1b
            L18:
                r9 = r7
                goto L86
            L1b:
                return r2
            L1c:
                r4 = -16
                if (r0 >= r4) goto L49
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L34
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r7 < r10) goto L31
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf8.m42206a(r0, r9)
                return r7
            L31:
                r5 = r9
                r9 = r7
                r7 = r5
            L34:
                if (r7 > r3) goto L48
                r4 = -96
                if (r0 != r1) goto L3c
                if (r7 < r4) goto L48
            L3c:
                r1 = -19
                if (r0 != r1) goto L42
                if (r7 >= r4) goto L48
            L42:
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
            L48:
                return r2
            L49:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L5c
                int r7 = r9 + 1
                r1 = r8[r9]
                if (r7 < r10) goto L5a
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf8.m42206a(r0, r1)
                return r7
            L5a:
                r9 = 0
                goto L62
            L5c:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L62:
                if (r9 != 0) goto L72
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r9 < r10) goto L6f
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf8.m42207b(r0, r1, r7)
                return r7
            L6f:
                r5 = r9
                r9 = r7
                r7 = r5
            L72:
                if (r1 > r3) goto L85
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L85
                if (r9 > r3) goto L85
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r7 <= r3) goto L86
            L85:
                return r2
            L86:
                int r7 = m42258m(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf8.C11848c.mo42255i(int, byte[], int, int):int");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: l */
        public int mo42257l(int i11, ByteBuffer byteBuffer, int i12, int i13) {
            return m42256k(i11, byteBuffer, i12, i13);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.Utf8$d */
    public static final class C11849d extends AbstractC11847b {
        /* renamed from: m */
        public static boolean m42260m() {
            return AbstractC11878g1.m42480I() && AbstractC11878g1.m42481J();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /* renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int m42261n(long r10, int r12) {
            /*
                int r0 = m42263p(r10, r12)
                long r1 = (long) r0
                long r10 = r10 + r1
                int r12 = r12 - r0
            L7:
                r0 = 0
                r1 = 0
            L9:
                r2 = 1
                if (r12 <= 0) goto L1a
                long r4 = r10 + r2
                byte r1 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r10)
                if (r1 < 0) goto L19
                int r12 = r12 + (-1)
                r10 = r4
                goto L9
            L19:
                r10 = r4
            L1a:
                if (r12 != 0) goto L1d
                return r0
            L1d:
                int r0 = r12 + (-1)
                r4 = -32
                r5 = -1
                r6 = -65
                if (r1 >= r4) goto L3a
                if (r0 != 0) goto L29
                return r1
            L29:
                int r12 = r12 + (-2)
                r0 = -62
                if (r1 < r0) goto L39
                long r2 = r2 + r10
                byte r10 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r10)
                if (r10 <= r6) goto L37
                goto L39
            L37:
                r10 = r2
                goto L7
            L39:
                return r5
            L3a:
                r7 = -16
                r8 = 2
                if (r1 >= r7) goto L65
                r7 = 2
                if (r0 >= r7) goto L48
                int r10 = m42265r(r10, r1, r0)
                return r10
            L48:
                int r12 = r12 + (-3)
                long r2 = r2 + r10
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r10)
                if (r0 > r6) goto L64
                r7 = -96
                if (r1 != r4) goto L57
                if (r0 < r7) goto L64
            L57:
                r4 = -19
                if (r1 != r4) goto L5d
                if (r0 >= r7) goto L64
            L5d:
                long r10 = r10 + r8
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = m42265r(r10, r1, r0)
                return r10
            L6d:
                int r12 = r12 + (-4)
                long r2 = r2 + r10
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r10)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r10
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r10 = r10 + r0
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf8.C11849d.m42261n(long, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /* renamed from: o */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int m42262o(byte[] r10, long r11, int r13) {
            /*
                int r0 = m42264q(r10, r11, r13)
                int r13 = r13 - r0
                long r0 = (long) r0
                long r11 = r11 + r0
            L7:
                r0 = 0
                r1 = 0
            L9:
                r2 = 1
                if (r13 <= 0) goto L1a
                long r4 = r11 + r2
                byte r1 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42520x(r10, r11)
                if (r1 < 0) goto L19
                int r13 = r13 + (-1)
                r11 = r4
                goto L9
            L19:
                r11 = r4
            L1a:
                if (r13 != 0) goto L1d
                return r0
            L1d:
                int r0 = r13 + (-1)
                r4 = -32
                r5 = -1
                r6 = -65
                if (r1 >= r4) goto L3a
                if (r0 != 0) goto L29
                return r1
            L29:
                int r13 = r13 + (-2)
                r0 = -62
                if (r1 < r0) goto L39
                long r2 = r2 + r11
                byte r11 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42520x(r10, r11)
                if (r11 <= r6) goto L37
                goto L39
            L37:
                r11 = r2
                goto L7
            L39:
                return r5
            L3a:
                r7 = -16
                r8 = 2
                if (r1 >= r7) goto L65
                r7 = 2
                if (r0 >= r7) goto L48
                int r10 = m42266s(r10, r1, r11, r0)
                return r10
            L48:
                int r13 = r13 + (-3)
                long r2 = r2 + r11
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42520x(r10, r11)
                if (r0 > r6) goto L64
                r7 = -96
                if (r1 != r4) goto L57
                if (r0 < r7) goto L64
            L57:
                r4 = -19
                if (r1 != r4) goto L5d
                if (r0 >= r7) goto L64
            L5d:
                long r11 = r11 + r8
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42520x(r10, r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = m42266s(r10, r1, r11, r0)
                return r10
            L6d:
                int r13 = r13 + (-4)
                long r2 = r2 + r11
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42520x(r10, r11)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r11
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42520x(r10, r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r11 = r11 + r0
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42520x(r10, r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf8.C11849d.m42262o(byte[], long, int):int");
        }

        /* renamed from: p */
        public static int m42263p(long j11, int i11) {
            if (i11 < 16) {
                return 0;
            }
            int i12 = (int) ((-j11) & 7);
            int i13 = i12;
            while (i13 > 0) {
                long j12 = 1 + j11;
                if (AbstractC11878g1.m42519w(j11) < 0) {
                    return i12 - i13;
                }
                i13--;
                j11 = j12;
            }
            int i14 = i11 - i12;
            while (i14 >= 8 && (AbstractC11878g1.m42475D(j11) & (-9187201950435737472L)) == 0) {
                j11 += 8;
                i14 -= 8;
            }
            return i11 - i14;
        }

        /* renamed from: q */
        public static int m42264q(byte[] bArr, long j11, int i11) {
            int i12 = 0;
            if (i11 < 16) {
                return 0;
            }
            while (true) {
                int i13 = i12 + 8;
                if (i13 > i11 || (AbstractC11878g1.m42476E(bArr, AbstractC11878g1.f35898h + j11) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j11 += 8;
                i12 = i13;
            }
            while (i12 < i11) {
                long j12 = 1 + j11;
                if (AbstractC11878g1.m42520x(bArr, j11) < 0) {
                    return i12;
                }
                i12++;
                j11 = j12;
            }
            return i11;
        }

        /* renamed from: r */
        public static int m42265r(long j11, int i11, int i12) {
            if (i12 == 0) {
                return Utf8.m42218m(i11);
            }
            if (i12 == 1) {
                return Utf8.m42219n(i11, AbstractC11878g1.m42519w(j11));
            }
            if (i12 == 2) {
                return Utf8.m42220o(i11, AbstractC11878g1.m42519w(j11), AbstractC11878g1.m42519w(j11 + 1));
            }
            throw new AssertionError();
        }

        /* renamed from: s */
        public static int m42266s(byte[] bArr, int i11, long j11, int i12) {
            if (i12 == 0) {
                return Utf8.m42218m(i11);
            }
            if (i12 == 1) {
                return Utf8.m42219n(i11, AbstractC11878g1.m42520x(bArr, j11));
            }
            if (i12 == 2) {
                return Utf8.m42220o(i11, AbstractC11878g1.m42520x(bArr, j11), AbstractC11878g1.m42520x(bArr, j11 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: b */
        public String mo42248b(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            if ((i11 | i12 | ((bArr.length - i11) - i12)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            int iM42264q = m42264q(bArr, i11, i12) + i11;
            int i13 = i11 + i12;
            while (iM42264q < i13 && AbstractC11878g1.m42520x(bArr, iM42264q) >= 0) {
                iM42264q++;
            }
            if (iM42264q == i13) {
                return new String(bArr, i11, i12, AbstractC11909w.f36014a);
            }
            char[] cArr = new char[i12];
            int i14 = 0;
            while (i11 < iM42264q) {
                C11846a.m42236i(AbstractC11878g1.m42520x(bArr, i11), cArr, i14);
                i11++;
                i14++;
            }
            while (true) {
                int i15 = i14;
                while (iM42264q < i13) {
                    int i16 = iM42264q + 1;
                    byte bM42520x = AbstractC11878g1.m42520x(bArr, iM42264q);
                    if (C11846a.m42241n(bM42520x)) {
                        i14 = i15 + 1;
                        C11846a.m42236i(bM42520x, cArr, i15);
                        while (i16 < i13) {
                            byte bM42520x2 = AbstractC11878g1.m42520x(bArr, i16);
                            if (!C11846a.m42241n(bM42520x2)) {
                                break;
                            }
                            i16++;
                            C11846a.m42236i(bM42520x2, cArr, i14);
                            i14++;
                        }
                        iM42264q = i16;
                    } else if (C11846a.m42243p(bM42520x)) {
                        if (i16 >= i13) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        iM42264q += 2;
                        i14 = i15 + 1;
                        C11846a.m42238k(bM42520x, AbstractC11878g1.m42520x(bArr, i16), cArr, i15);
                    } else if (C11846a.m42242o(bM42520x)) {
                        if (i16 >= i13 - 1) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        int i17 = iM42264q + 2;
                        iM42264q += 3;
                        C11846a.m42237j(bM42520x, AbstractC11878g1.m42520x(bArr, i16), AbstractC11878g1.m42520x(bArr, i17), cArr, i15);
                        i15++;
                    } else {
                        if (i16 >= i13 - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        byte bM42520x3 = AbstractC11878g1.m42520x(bArr, i16);
                        int i18 = iM42264q + 3;
                        byte bM42520x4 = AbstractC11878g1.m42520x(bArr, iM42264q + 2);
                        iM42264q += 4;
                        C11846a.m42235h(bM42520x, bM42520x3, bM42520x4, AbstractC11878g1.m42520x(bArr, i18), cArr, i15);
                        i15 += 2;
                    }
                }
                return new String(cArr, 0, i15);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: d */
        public String mo42250d(ByteBuffer byteBuffer, int i11, int i12) throws InvalidProtocolBufferException {
            if ((i11 | i12 | ((byteBuffer.limit() - i11) - i12)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            long jM42507k = AbstractC11878g1.m42507k(byteBuffer) + i11;
            long j11 = i12 + jM42507k;
            char[] cArr = new char[i12];
            int i13 = 0;
            while (jM42507k < j11) {
                byte bM42519w = AbstractC11878g1.m42519w(jM42507k);
                if (!C11846a.m42241n(bM42519w)) {
                    break;
                }
                jM42507k++;
                C11846a.m42236i(bM42519w, cArr, i13);
                i13++;
            }
            int i14 = i13;
            while (jM42507k < j11) {
                long j12 = jM42507k + 1;
                byte bM42519w2 = AbstractC11878g1.m42519w(jM42507k);
                if (C11846a.m42241n(bM42519w2)) {
                    int i15 = i14 + 1;
                    C11846a.m42236i(bM42519w2, cArr, i14);
                    long j13 = j12;
                    while (j13 < j11) {
                        byte bM42519w3 = AbstractC11878g1.m42519w(j13);
                        if (!C11846a.m42241n(bM42519w3)) {
                            break;
                        }
                        j13++;
                        C11846a.m42236i(bM42519w3, cArr, i15);
                        i15++;
                    }
                    i14 = i15;
                    jM42507k = j13;
                } else if (C11846a.m42243p(bM42519w2)) {
                    if (j12 >= j11) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    jM42507k += 2;
                    C11846a.m42238k(bM42519w2, AbstractC11878g1.m42519w(j12), cArr, i14);
                    i14++;
                } else if (C11846a.m42242o(bM42519w2)) {
                    if (j12 >= j11 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    long j14 = 2 + jM42507k;
                    jM42507k += 3;
                    C11846a.m42237j(bM42519w2, AbstractC11878g1.m42519w(j12), AbstractC11878g1.m42519w(j14), cArr, i14);
                    i14++;
                } else {
                    if (j12 >= j11 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte bM42519w4 = AbstractC11878g1.m42519w(j12);
                    long j15 = jM42507k + 3;
                    byte bM42519w5 = AbstractC11878g1.m42519w(2 + jM42507k);
                    jM42507k += 4;
                    C11846a.m42235h(bM42519w2, bM42519w4, bM42519w5, AbstractC11878g1.m42519w(j15), cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: e */
        public int mo42251e(CharSequence charSequence, byte[] bArr, int i11, int i12) {
            long j11;
            long j12;
            long j13;
            int i13;
            char cCharAt;
            long j14 = i11;
            long j15 = i12 + j14;
            int length = charSequence.length();
            if (length > i12 || bArr.length - i12 < i11) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i11 + i12));
            }
            int i14 = 0;
            while (true) {
                j11 = 1;
                if (i14 >= length || (cCharAt = charSequence.charAt(i14)) >= 128) {
                    break;
                }
                AbstractC11878g1.m42487P(bArr, j14, (byte) cCharAt);
                i14++;
                j14 = 1 + j14;
            }
            if (i14 == length) {
                return (int) j14;
            }
            while (i14 < length) {
                char cCharAt2 = charSequence.charAt(i14);
                if (cCharAt2 < 128 && j14 < j15) {
                    AbstractC11878g1.m42487P(bArr, j14, (byte) cCharAt2);
                    j13 = j15;
                    j12 = j11;
                    j14 += j11;
                } else if (cCharAt2 >= 2048 || j14 > j15 - 2) {
                    j12 = j11;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j14 > j15 - 3) {
                        j13 = j15;
                        if (j14 > j13 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i13 = i14 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i13)))) {
                                throw new UnpairedSurrogateException(i14, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j14);
                        }
                        int i15 = i14 + 1;
                        if (i15 != length) {
                            char cCharAt3 = charSequence.charAt(i15);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                AbstractC11878g1.m42487P(bArr, j14, (byte) ((codePoint >>> 18) | 240));
                                AbstractC11878g1.m42487P(bArr, j14 + j12, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j16 = j14 + 3;
                                AbstractC11878g1.m42487P(bArr, j14 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j14 += 4;
                                AbstractC11878g1.m42487P(bArr, j16, (byte) ((codePoint & 63) | 128));
                                i14 = i15;
                            } else {
                                i14 = i15;
                            }
                        }
                        throw new UnpairedSurrogateException(i14 - 1, length);
                    }
                    AbstractC11878g1.m42487P(bArr, j14, (byte) ((cCharAt2 >>> '\f') | 480));
                    j13 = j15;
                    long j17 = j14 + 2;
                    AbstractC11878g1.m42487P(bArr, j14 + j12, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j14 += 3;
                    AbstractC11878g1.m42487P(bArr, j17, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j12 = j11;
                    long j18 = j14 + j12;
                    AbstractC11878g1.m42487P(bArr, j14, (byte) ((cCharAt2 >>> 6) | 960));
                    j14 += 2;
                    AbstractC11878g1.m42487P(bArr, j18, (byte) ((cCharAt2 & '?') | 128));
                    j13 = j15;
                }
                i14++;
                j11 = j12;
                j15 = j13;
            }
            return (int) j14;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42520x(r13, r2) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42520x(r13, r2) > (-65)) goto L59;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int mo42255i(int r12, byte[] r13, int r14, int r15) {
            /*
                Method dump skipped, instructions count: 204
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf8.C11849d.mo42255i(int, byte[], int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r2) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00a8, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r2) > (-65)) goto L59;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.AbstractC11847b
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int mo42257l(int r11, java.nio.ByteBuffer r12, int r13, int r14) {
            /*
                Method dump skipped, instructions count: 217
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf8.C11849d.mo42257l(int, java.nio.ByteBuffer, int, int):int");
        }
    }

    static {
        f35853a = (!C11849d.m42260m() || AbstractC11867d.m42367c()) ? new C11848c() : new C11849d();
    }

    /* renamed from: g */
    public static String m42212g(ByteBuffer byteBuffer, int i11, int i12) {
        return f35853a.m42247a(byteBuffer, i11, i12);
    }

    /* renamed from: h */
    public static String m42213h(byte[] bArr, int i11, int i12) {
        return f35853a.mo42248b(bArr, i11, i12);
    }

    /* renamed from: i */
    public static int m42214i(CharSequence charSequence, byte[] bArr, int i11, int i12) {
        return f35853a.mo42251e(charSequence, bArr, i11, i12);
    }

    /* renamed from: j */
    public static int m42215j(CharSequence charSequence) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length && charSequence.charAt(i11) < 128) {
            i11++;
        }
        int iM42216k = length;
        while (true) {
            if (i11 < length) {
                char cCharAt = charSequence.charAt(i11);
                if (cCharAt >= 2048) {
                    iM42216k += m42216k(charSequence, i11);
                    break;
                }
                iM42216k += (127 - cCharAt) >>> 31;
                i11++;
            } else {
                break;
            }
        }
        if (iM42216k >= length) {
            return iM42216k;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (iM42216k + 4294967296L));
    }

    /* renamed from: k */
    public static int m42216k(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        int i12 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt < 2048) {
                i12 += (127 - cCharAt) >>> 31;
            } else {
                i12 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i11) < 65536) {
                        throw new UnpairedSurrogateException(i11, length);
                    }
                    i11++;
                }
            }
            i11++;
        }
        return i12;
    }

    /* renamed from: l */
    public static int m42217l(ByteBuffer byteBuffer, int i11, int i12) {
        int i13 = i12 - 7;
        int i14 = i11;
        while (i14 < i13 && (byteBuffer.getLong(i14) & (-9187201950435737472L)) == 0) {
            i14 += 8;
        }
        return i14 - i11;
    }

    /* renamed from: m */
    public static int m42218m(int i11) {
        if (i11 > -12) {
            return -1;
        }
        return i11;
    }

    /* renamed from: n */
    public static int m42219n(int i11, int i12) {
        if (i11 > -12 || i12 > -65) {
            return -1;
        }
        return i11 ^ (i12 << 8);
    }

    /* renamed from: o */
    public static int m42220o(int i11, int i12, int i13) {
        if (i11 > -12 || i12 > -65 || i13 > -65) {
            return -1;
        }
        return (i11 ^ (i12 << 8)) ^ (i13 << 16);
    }

    /* renamed from: p */
    public static int m42221p(ByteBuffer byteBuffer, int i11, int i12, int i13) {
        if (i13 == 0) {
            return m42218m(i11);
        }
        if (i13 == 1) {
            return m42219n(i11, byteBuffer.get(i12));
        }
        if (i13 == 2) {
            return m42220o(i11, byteBuffer.get(i12), byteBuffer.get(i12 + 1));
        }
        throw new AssertionError();
    }

    /* renamed from: q */
    public static int m42222q(byte[] bArr, int i11, int i12) {
        byte b11 = bArr[i11 - 1];
        int i13 = i12 - i11;
        if (i13 == 0) {
            return m42218m(b11);
        }
        if (i13 == 1) {
            return m42219n(b11, bArr[i11]);
        }
        if (i13 == 2) {
            return m42220o(b11, bArr[i11], bArr[i11 + 1]);
        }
        throw new AssertionError();
    }

    /* renamed from: r */
    public static boolean m42223r(ByteBuffer byteBuffer) {
        return f35853a.m42252f(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    /* renamed from: s */
    public static boolean m42224s(byte[] bArr) {
        return f35853a.m42253g(bArr, 0, bArr.length);
    }

    /* renamed from: t */
    public static boolean m42225t(byte[] bArr, int i11, int i12) {
        return f35853a.m42253g(bArr, i11, i12);
    }

    /* renamed from: u */
    public static int m42226u(int i11, ByteBuffer byteBuffer, int i12, int i13) {
        return f35853a.m42254h(i11, byteBuffer, i12, i13);
    }

    /* renamed from: v */
    public static int m42227v(int i11, byte[] bArr, int i12, int i13) {
        return f35853a.mo42255i(i11, bArr, i12, i13);
    }
}
