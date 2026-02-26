package com.google.protobuf;

import com.google.protobuf.AbstractC12579v;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.google.protobuf.e */
/* loaded from: classes5.dex */
public abstract class AbstractC12540e {

    /* renamed from: a */
    public static volatile int f37567a = 100;

    /* renamed from: com.google.protobuf.e$a */
    public static final class a {

        /* renamed from: a */
        public int f37568a;

        /* renamed from: b */
        public long f37569b;

        /* renamed from: c */
        public Object f37570c;

        /* renamed from: d */
        public final C12563n f37571d;

        /* renamed from: e */
        public int f37572e;

        public a(C12563n c12563n) {
            c12563n.getClass();
            this.f37571d = c12563n;
        }
    }

    /* renamed from: A */
    public static int m45314A(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) {
        C12577u c12577u = (C12577u) eVar;
        int iM45322I = m45322I(bArr, i12, aVar);
        c12577u.mo45699Z0(AbstractC12552i.m45435a(aVar.f37568a));
        while (iM45322I < i13) {
            int iM45322I2 = m45322I(bArr, iM45322I, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45322I = m45322I(bArr, iM45322I2, aVar);
            c12577u.mo45699Z0(AbstractC12552i.m45435a(aVar.f37568a));
        }
        return iM45322I;
    }

    /* renamed from: B */
    public static int m45315B(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) {
        AbstractC12538d0 abstractC12538d0 = (AbstractC12538d0) eVar;
        int iM45325L = m45325L(bArr, i12, aVar);
        abstractC12538d0.m45308d(AbstractC12552i.m45436b(aVar.f37569b));
        while (iM45325L < i13) {
            int iM45322I = m45322I(bArr, iM45325L, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45325L = m45325L(bArr, iM45322I, aVar);
            abstractC12538d0.m45308d(AbstractC12552i.m45436b(aVar.f37569b));
        }
        return iM45325L;
    }

    /* renamed from: C */
    public static int m45316C(byte[] bArr, int i11, a aVar) throws InvalidProtocolBufferException {
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 == 0) {
            aVar.f37570c = "";
            return iM45322I;
        }
        aVar.f37570c = new String(bArr, iM45322I, i12, AbstractC12579v.f37714b);
        return iM45322I + i12;
    }

    /* renamed from: D */
    public static int m45317D(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        int iM45322I = m45322I(bArr, i12, aVar);
        int i14 = aVar.f37568a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i14 == 0) {
            eVar.add("");
        } else {
            eVar.add(new String(bArr, iM45322I, i14, AbstractC12579v.f37714b));
            iM45322I += i14;
        }
        while (iM45322I < i13) {
            int iM45322I2 = m45322I(bArr, iM45322I, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45322I = m45322I(bArr, iM45322I2, aVar);
            int i15 = aVar.f37568a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i15 == 0) {
                eVar.add("");
            } else {
                eVar.add(new String(bArr, iM45322I, i15, AbstractC12579v.f37714b));
                iM45322I += i15;
            }
        }
        return iM45322I;
    }

    /* renamed from: E */
    public static int m45318E(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        int iM45322I = m45322I(bArr, i12, aVar);
        int i14 = aVar.f37568a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i14 == 0) {
            eVar.add("");
        } else {
            int i15 = iM45322I + i14;
            if (!Utf8.m45108t(bArr, iM45322I, i15)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            eVar.add(new String(bArr, iM45322I, i14, AbstractC12579v.f37714b));
            iM45322I = i15;
        }
        while (iM45322I < i13) {
            int iM45322I2 = m45322I(bArr, iM45322I, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45322I = m45322I(bArr, iM45322I2, aVar);
            int i16 = aVar.f37568a;
            if (i16 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i16 == 0) {
                eVar.add("");
            } else {
                int i17 = iM45322I + i16;
                if (!Utf8.m45108t(bArr, iM45322I, i17)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                eVar.add(new String(bArr, iM45322I, i16, AbstractC12579v.f37714b));
                iM45322I = i17;
            }
        }
        return iM45322I;
    }

    /* renamed from: F */
    public static int m45319F(byte[] bArr, int i11, a aVar) throws InvalidProtocolBufferException {
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 == 0) {
            aVar.f37570c = "";
            return iM45322I;
        }
        aVar.f37570c = Utf8.m45096h(bArr, iM45322I, i12);
        return iM45322I + i12;
    }

    /* renamed from: G */
    public static int m45320G(int i11, byte[] bArr, int i12, int i13, C12545f1 c12545f1, a aVar) throws InvalidProtocolBufferException {
        if (WireFormat.m45150a(i11) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int iM45151b = WireFormat.m45151b(i11);
        if (iM45151b == 0) {
            int iM45325L = m45325L(bArr, i12, aVar);
            c12545f1.m45396n(i11, Long.valueOf(aVar.f37569b));
            return iM45325L;
        }
        if (iM45151b == 1) {
            c12545f1.m45396n(i11, Long.valueOf(m45339j(bArr, i12)));
            return i12 + 8;
        }
        if (iM45151b == 2) {
            int iM45322I = m45322I(bArr, i12, aVar);
            int i14 = aVar.f37568a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i14 > bArr.length - iM45322I) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i14 == 0) {
                c12545f1.m45396n(i11, ByteString.EMPTY);
            } else {
                c12545f1.m45396n(i11, ByteString.copyFrom(bArr, iM45322I, i14));
            }
            return iM45322I + i14;
        }
        if (iM45151b != 3) {
            if (iM45151b != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            c12545f1.m45396n(i11, Integer.valueOf(m45337h(bArr, i12)));
            return i12 + 4;
        }
        C12545f1 c12545f1M45385k = C12545f1.m45385k();
        int i15 = (i11 & (-8)) | 4;
        int i16 = aVar.f37572e + 1;
        aVar.f37572e = i16;
        m45330a(i16);
        int i17 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iM45322I2 = m45322I(bArr, i12, aVar);
            i17 = aVar.f37568a;
            if (i17 == i15) {
                i12 = iM45322I2;
                break;
            }
            i12 = m45320G(i17, bArr, iM45322I2, i13, c12545f1M45385k, aVar);
        }
        aVar.f37572e--;
        if (i12 > i13 || i17 != i15) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        c12545f1.m45396n(i11, c12545f1M45385k);
        return i12;
    }

    /* renamed from: H */
    public static int m45321H(int i11, byte[] bArr, int i12, a aVar) {
        int i13 = i11 & 127;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            aVar.f37568a = i13 | (b11 << 7);
            return i14;
        }
        int i15 = i13 | ((b11 & ByteCompanionObject.MAX_VALUE) << 7);
        int i16 = i12 + 2;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            aVar.f37568a = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & ByteCompanionObject.MAX_VALUE) << 14);
        int i18 = i12 + 3;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            aVar.f37568a = i17 | (b13 << 21);
            return i18;
        }
        int i19 = i17 | ((b13 & ByteCompanionObject.MAX_VALUE) << 21);
        int i21 = i12 + 4;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            aVar.f37568a = i19 | (b14 << 28);
            return i21;
        }
        int i22 = i19 | ((b14 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                aVar.f37568a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    /* renamed from: I */
    public static int m45322I(byte[] bArr, int i11, a aVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return m45321H(b11, bArr, i12, aVar);
        }
        aVar.f37568a = b11;
        return i12;
    }

    /* renamed from: J */
    public static int m45323J(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) {
        C12577u c12577u = (C12577u) eVar;
        int iM45322I = m45322I(bArr, i12, aVar);
        c12577u.mo45699Z0(aVar.f37568a);
        while (iM45322I < i13) {
            int iM45322I2 = m45322I(bArr, iM45322I, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45322I = m45322I(bArr, iM45322I2, aVar);
            c12577u.mo45699Z0(aVar.f37568a);
        }
        return iM45322I;
    }

    /* renamed from: K */
    public static int m45324K(long j11, byte[] bArr, int i11, a aVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        long j12 = (j11 & 127) | ((b11 & ByteCompanionObject.MAX_VALUE) << 7);
        int i13 = 7;
        while (b11 < 0) {
            int i14 = i12 + 1;
            byte b12 = bArr[i12];
            i13 += 7;
            j12 |= (b12 & ByteCompanionObject.MAX_VALUE) << i13;
            i12 = i14;
            b11 = b12;
        }
        aVar.f37569b = j12;
        return i12;
    }

    /* renamed from: L */
    public static int m45325L(byte[] bArr, int i11, a aVar) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 < 0) {
            return m45324K(j11, bArr, i12, aVar);
        }
        aVar.f37569b = j11;
        return i12;
    }

    /* renamed from: M */
    public static int m45326M(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) {
        AbstractC12538d0 abstractC12538d0 = (AbstractC12538d0) eVar;
        int iM45325L = m45325L(bArr, i12, aVar);
        abstractC12538d0.m45308d(aVar.f37569b);
        while (iM45325L < i13) {
            int iM45322I = m45322I(bArr, iM45325L, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45325L = m45325L(bArr, iM45322I, aVar);
            abstractC12538d0.m45308d(aVar.f37569b);
        }
        return iM45325L;
    }

    /* renamed from: N */
    public static int m45327N(Object obj, InterfaceC12586y0 interfaceC12586y0, byte[] bArr, int i11, int i12, int i13, a aVar) throws InvalidProtocolBufferException {
        int i14 = aVar.f37572e + 1;
        aVar.f37572e = i14;
        m45330a(i14);
        int iM45628b0 = ((C12566o0) interfaceC12586y0).m45628b0(obj, bArr, i11, i12, i13, aVar);
        aVar.f37572e--;
        aVar.f37570c = obj;
        return iM45628b0;
    }

    /* renamed from: O */
    public static int m45328O(Object obj, InterfaceC12586y0 interfaceC12586y0, byte[] bArr, int i11, int i12, a aVar) throws InvalidProtocolBufferException {
        int iM45321H = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iM45321H = m45321H(i13, bArr, iM45321H, aVar);
            i13 = aVar.f37568a;
        }
        int i14 = iM45321H;
        if (i13 < 0 || i13 > i12 - i14) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i15 = aVar.f37572e + 1;
        aVar.f37572e = i15;
        m45330a(i15);
        int i16 = i14 + i13;
        interfaceC12586y0.mo45640i(obj, bArr, i14, i16, aVar);
        aVar.f37572e--;
        aVar.f37570c = obj;
        return i16;
    }

    /* renamed from: P */
    public static int m45329P(int i11, byte[] bArr, int i12, int i13, a aVar) throws InvalidProtocolBufferException {
        if (WireFormat.m45150a(i11) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int iM45151b = WireFormat.m45151b(i11);
        if (iM45151b == 0) {
            return m45325L(bArr, i12, aVar);
        }
        if (iM45151b == 1) {
            return i12 + 8;
        }
        if (iM45151b == 2) {
            return m45322I(bArr, i12, aVar) + aVar.f37568a;
        }
        if (iM45151b != 3) {
            if (iM45151b == 5) {
                return i12 + 4;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i14 = (i11 & (-8)) | 4;
        int i15 = 0;
        while (i12 < i13) {
            i12 = m45322I(bArr, i12, aVar);
            i15 = aVar.f37568a;
            if (i15 == i14) {
                break;
            }
            i12 = m45329P(i15, bArr, i12, i13, aVar);
        }
        if (i12 > i13 || i15 != i14) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i12;
    }

    /* renamed from: a */
    public static void m45330a(int i11) throws InvalidProtocolBufferException {
        if (i11 >= f37567a) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    /* renamed from: b */
    public static int m45331b(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) {
        AbstractC12543f abstractC12543f = (AbstractC12543f) eVar;
        int iM45325L = m45325L(bArr, i12, aVar);
        abstractC12543f.m45375d(aVar.f37569b != 0);
        while (iM45325L < i13) {
            int iM45322I = m45322I(bArr, iM45325L, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45325L = m45325L(bArr, iM45322I, aVar);
            abstractC12543f.m45375d(aVar.f37569b != 0);
        }
        return iM45325L;
    }

    /* renamed from: c */
    public static int m45332c(byte[] bArr, int i11, a aVar) throws InvalidProtocolBufferException {
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 > bArr.length - iM45322I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i12 == 0) {
            aVar.f37570c = ByteString.EMPTY;
            return iM45322I;
        }
        aVar.f37570c = ByteString.copyFrom(bArr, iM45322I, i12);
        return iM45322I + i12;
    }

    /* renamed from: d */
    public static int m45333d(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        int iM45322I = m45322I(bArr, i12, aVar);
        int i14 = aVar.f37568a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i14 > bArr.length - iM45322I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i14 == 0) {
            eVar.add(ByteString.EMPTY);
        } else {
            eVar.add(ByteString.copyFrom(bArr, iM45322I, i14));
            iM45322I += i14;
        }
        while (iM45322I < i13) {
            int iM45322I2 = m45322I(bArr, iM45322I, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45322I = m45322I(bArr, iM45322I2, aVar);
            int i15 = aVar.f37568a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i15 > bArr.length - iM45322I) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i15 == 0) {
                eVar.add(ByteString.EMPTY);
            } else {
                eVar.add(ByteString.copyFrom(bArr, iM45322I, i15));
                iM45322I += i15;
            }
        }
        return iM45322I;
    }

    /* renamed from: e */
    public static double m45334e(byte[] bArr, int i11) {
        return Double.longBitsToDouble(m45339j(bArr, i11));
    }

    /* renamed from: f */
    public static int m45335f(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) {
        AbstractC12557k abstractC12557k = (AbstractC12557k) eVar;
        abstractC12557k.m45572d(m45334e(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int iM45322I = m45322I(bArr, i14, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            abstractC12557k.m45572d(m45334e(bArr, iM45322I));
            i14 = iM45322I + 8;
        }
        return i14;
    }

    /* renamed from: g */
    public static int m45336g(int i11, byte[] bArr, int i12, int i13, Object obj, InterfaceC12560l0 interfaceC12560l0, AbstractC12542e1 abstractC12542e1, a aVar) {
        aVar.f37571d.m45577a(interfaceC12560l0, i11 >>> 3);
        return m45320G(i11, bArr, i12, i13, C12566o0.m45610w(obj), aVar);
    }

    /* renamed from: h */
    public static int m45337h(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 16);
    }

    /* renamed from: i */
    public static int m45338i(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) {
        C12577u c12577u = (C12577u) eVar;
        c12577u.mo45699Z0(m45337h(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int iM45322I = m45322I(bArr, i14, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            c12577u.mo45699Z0(m45337h(bArr, iM45322I));
            i14 = iM45322I + 4;
        }
        return i14;
    }

    /* renamed from: j */
    public static long m45339j(byte[] bArr, int i11) {
        return ((bArr[i11 + 7] & 255) << 56) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48);
    }

    /* renamed from: k */
    public static int m45340k(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) {
        AbstractC12538d0 abstractC12538d0 = (AbstractC12538d0) eVar;
        abstractC12538d0.m45308d(m45339j(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int iM45322I = m45322I(bArr, i14, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            abstractC12538d0.m45308d(m45339j(bArr, iM45322I));
            i14 = iM45322I + 8;
        }
        return i14;
    }

    /* renamed from: l */
    public static float m45341l(byte[] bArr, int i11) {
        return Float.intBitsToFloat(m45337h(bArr, i11));
    }

    /* renamed from: m */
    public static int m45342m(int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) {
        AbstractC12573s abstractC12573s = (AbstractC12573s) eVar;
        abstractC12573s.m45691d(m45341l(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int iM45322I = m45322I(bArr, i14, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            abstractC12573s.m45691d(m45341l(bArr, iM45322I));
            i14 = iM45322I + 4;
        }
        return i14;
    }

    /* renamed from: n */
    public static int m45343n(InterfaceC12586y0 interfaceC12586y0, byte[] bArr, int i11, int i12, int i13, a aVar) throws InvalidProtocolBufferException {
        Object objMo45633e = interfaceC12586y0.mo45633e();
        int iM45327N = m45327N(objMo45633e, interfaceC12586y0, bArr, i11, i12, i13, aVar);
        interfaceC12586y0.mo45627b(objMo45633e);
        aVar.f37570c = objMo45633e;
        return iM45327N;
    }

    /* renamed from: o */
    public static int m45344o(InterfaceC12586y0 interfaceC12586y0, int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        int i14 = (i11 & (-8)) | 4;
        int iM45343n = m45343n(interfaceC12586y0, bArr, i12, i13, i14, aVar);
        eVar.add(aVar.f37570c);
        while (iM45343n < i13) {
            int iM45322I = m45322I(bArr, iM45343n, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45343n = m45343n(interfaceC12586y0, bArr, iM45322I, i13, i14, aVar);
            eVar.add(aVar.f37570c);
        }
        return iM45343n;
    }

    /* renamed from: p */
    public static int m45345p(InterfaceC12586y0 interfaceC12586y0, byte[] bArr, int i11, int i12, a aVar) throws InvalidProtocolBufferException {
        Object objMo45633e = interfaceC12586y0.mo45633e();
        int iM45328O = m45328O(objMo45633e, interfaceC12586y0, bArr, i11, i12, aVar);
        interfaceC12586y0.mo45627b(objMo45633e);
        aVar.f37570c = objMo45633e;
        return iM45328O;
    }

    /* renamed from: q */
    public static int m45346q(InterfaceC12586y0 interfaceC12586y0, int i11, byte[] bArr, int i12, int i13, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        int iM45345p = m45345p(interfaceC12586y0, bArr, i12, i13, aVar);
        eVar.add(aVar.f37570c);
        while (iM45345p < i13) {
            int iM45322I = m45322I(bArr, iM45345p, aVar);
            if (i11 != aVar.f37568a) {
                break;
            }
            iM45345p = m45345p(interfaceC12586y0, bArr, iM45322I, i13, aVar);
            eVar.add(aVar.f37570c);
        }
        return iM45345p;
    }

    /* renamed from: r */
    public static int m45347r(byte[] bArr, int i11, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC12543f abstractC12543f = (AbstractC12543f) eVar;
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a + iM45322I;
        while (iM45322I < i12) {
            iM45322I = m45325L(bArr, iM45322I, aVar);
            abstractC12543f.m45375d(aVar.f37569b != 0);
        }
        if (iM45322I == i12) {
            return iM45322I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: s */
    public static int m45348s(byte[] bArr, int i11, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC12557k abstractC12557k = (AbstractC12557k) eVar;
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a + iM45322I;
        while (iM45322I < i12) {
            abstractC12557k.m45572d(m45334e(bArr, iM45322I));
            iM45322I += 8;
        }
        if (iM45322I == i12) {
            return iM45322I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: t */
    public static int m45349t(byte[] bArr, int i11, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        C12577u c12577u = (C12577u) eVar;
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a + iM45322I;
        while (iM45322I < i12) {
            c12577u.mo45699Z0(m45337h(bArr, iM45322I));
            iM45322I += 4;
        }
        if (iM45322I == i12) {
            return iM45322I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: u */
    public static int m45350u(byte[] bArr, int i11, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC12538d0 abstractC12538d0 = (AbstractC12538d0) eVar;
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a + iM45322I;
        while (iM45322I < i12) {
            abstractC12538d0.m45308d(m45339j(bArr, iM45322I));
            iM45322I += 8;
        }
        if (iM45322I == i12) {
            return iM45322I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: v */
    public static int m45351v(byte[] bArr, int i11, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC12573s abstractC12573s = (AbstractC12573s) eVar;
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a + iM45322I;
        while (iM45322I < i12) {
            abstractC12573s.m45691d(m45341l(bArr, iM45322I));
            iM45322I += 4;
        }
        if (iM45322I == i12) {
            return iM45322I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: w */
    public static int m45352w(byte[] bArr, int i11, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        C12577u c12577u = (C12577u) eVar;
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a + iM45322I;
        while (iM45322I < i12) {
            iM45322I = m45322I(bArr, iM45322I, aVar);
            c12577u.mo45699Z0(AbstractC12552i.m45435a(aVar.f37568a));
        }
        if (iM45322I == i12) {
            return iM45322I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: x */
    public static int m45353x(byte[] bArr, int i11, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC12538d0 abstractC12538d0 = (AbstractC12538d0) eVar;
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a + iM45322I;
        while (iM45322I < i12) {
            iM45322I = m45325L(bArr, iM45322I, aVar);
            abstractC12538d0.m45308d(AbstractC12552i.m45436b(aVar.f37569b));
        }
        if (iM45322I == i12) {
            return iM45322I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: y */
    public static int m45354y(byte[] bArr, int i11, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        C12577u c12577u = (C12577u) eVar;
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a + iM45322I;
        while (iM45322I < i12) {
            iM45322I = m45322I(bArr, iM45322I, aVar);
            c12577u.mo45699Z0(aVar.f37568a);
        }
        if (iM45322I == i12) {
            return iM45322I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: z */
    public static int m45355z(byte[] bArr, int i11, AbstractC12579v.e eVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC12538d0 abstractC12538d0 = (AbstractC12538d0) eVar;
        int iM45322I = m45322I(bArr, i11, aVar);
        int i12 = aVar.f37568a + iM45322I;
        while (iM45322I < i12) {
            iM45322I = m45325L(bArr, iM45322I, aVar);
            abstractC12538d0.m45308d(aVar.f37569b);
        }
        if (iM45322I == i12) {
            return iM45322I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }
}
