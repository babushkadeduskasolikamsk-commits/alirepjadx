package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.google.crypto.tink.shaded.protobuf.e */
/* loaded from: classes.dex */
public abstract class AbstractC11870e {

    /* renamed from: com.google.crypto.tink.shaded.protobuf.e$a */
    public static final class a {

        /* renamed from: a */
        public int f35876a;

        /* renamed from: b */
        public long f35877b;

        /* renamed from: c */
        public Object f35878c;

        /* renamed from: d */
        public final C11893o f35879d;

        public a(C11893o c11893o) {
            c11893o.getClass();
            this.f35879d = c11893o;
        }
    }

    /* renamed from: A */
    public static int m42387A(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) dVar;
        int iM42397K = m42397K(bArr, i12, aVar);
        abstractC11862b0.m42329d(AbstractC11881i.m42550c(aVar.f35877b));
        while (iM42397K < i13) {
            int iM42394H = m42394H(bArr, iM42397K, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42397K = m42397K(bArr, iM42394H, aVar);
            abstractC11862b0.m42329d(AbstractC11881i.m42550c(aVar.f35877b));
        }
        return iM42397K;
    }

    /* renamed from: B */
    public static int m42388B(byte[] bArr, int i11, a aVar) throws InvalidProtocolBufferException {
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 == 0) {
            aVar.f35878c = "";
            return iM42394H;
        }
        aVar.f35878c = new String(bArr, iM42394H, i12, AbstractC11909w.f36015b);
        return iM42394H + i12;
    }

    /* renamed from: C */
    public static int m42389C(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iM42394H = m42394H(bArr, i12, aVar);
        int i14 = aVar.f35876a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i14 == 0) {
            dVar.add("");
        } else {
            dVar.add(new String(bArr, iM42394H, i14, AbstractC11909w.f36015b));
            iM42394H += i14;
        }
        while (iM42394H < i13) {
            int iM42394H2 = m42394H(bArr, iM42394H, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42394H = m42394H(bArr, iM42394H2, aVar);
            int i15 = aVar.f35876a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i15 == 0) {
                dVar.add("");
            } else {
                dVar.add(new String(bArr, iM42394H, i15, AbstractC11909w.f36015b));
                iM42394H += i15;
            }
        }
        return iM42394H;
    }

    /* renamed from: D */
    public static int m42390D(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iM42394H = m42394H(bArr, i12, aVar);
        int i14 = aVar.f35876a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i14 == 0) {
            dVar.add("");
        } else {
            int i15 = iM42394H + i14;
            if (!Utf8.m42225t(bArr, iM42394H, i15)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            dVar.add(new String(bArr, iM42394H, i14, AbstractC11909w.f36015b));
            iM42394H = i15;
        }
        while (iM42394H < i13) {
            int iM42394H2 = m42394H(bArr, iM42394H, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42394H = m42394H(bArr, iM42394H2, aVar);
            int i16 = aVar.f35876a;
            if (i16 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i16 == 0) {
                dVar.add("");
            } else {
                int i17 = iM42394H + i16;
                if (!Utf8.m42225t(bArr, iM42394H, i17)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                dVar.add(new String(bArr, iM42394H, i16, AbstractC11909w.f36015b));
                iM42394H = i17;
            }
        }
        return iM42394H;
    }

    /* renamed from: E */
    public static int m42391E(byte[] bArr, int i11, a aVar) throws InvalidProtocolBufferException {
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 == 0) {
            aVar.f35878c = "";
            return iM42394H;
        }
        aVar.f35878c = Utf8.m42213h(bArr, iM42394H, i12);
        return iM42394H + i12;
    }

    /* renamed from: F */
    public static int m42392F(int i11, byte[] bArr, int i12, int i13, C11869d1 c11869d1, a aVar) throws InvalidProtocolBufferException {
        if (WireFormat.m42267a(i11) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int iM42268b = WireFormat.m42268b(i11);
        if (iM42268b == 0) {
            int iM42397K = m42397K(bArr, i12, aVar);
            c11869d1.m42384m(i11, Long.valueOf(aVar.f35877b));
            return iM42397K;
        }
        if (iM42268b == 1) {
            c11869d1.m42384m(i11, Long.valueOf(m42407i(bArr, i12)));
            return i12 + 8;
        }
        if (iM42268b == 2) {
            int iM42394H = m42394H(bArr, i12, aVar);
            int i14 = aVar.f35876a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i14 > bArr.length - iM42394H) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i14 == 0) {
                c11869d1.m42384m(i11, ByteString.EMPTY);
            } else {
                c11869d1.m42384m(i11, ByteString.copyFrom(bArr, iM42394H, i14));
            }
            return iM42394H + i14;
        }
        if (iM42268b != 3) {
            if (iM42268b != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            c11869d1.m42384m(i11, Integer.valueOf(m42405g(bArr, i12)));
            return i12 + 4;
        }
        C11869d1 c11869d1M42374j = C11869d1.m42374j();
        int i15 = (i11 & (-8)) | 4;
        int i16 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iM42394H2 = m42394H(bArr, i12, aVar);
            i16 = aVar.f35876a;
            if (i16 == i15) {
                i12 = iM42394H2;
                break;
            }
            i12 = m42392F(i16, bArr, iM42394H2, i13, c11869d1M42374j, aVar);
        }
        if (i12 > i13 || i16 != i15) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        c11869d1.m42384m(i11, c11869d1M42374j);
        return i12;
    }

    /* renamed from: G */
    public static int m42393G(int i11, byte[] bArr, int i12, a aVar) {
        int i13 = i11 & 127;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            aVar.f35876a = i13 | (b11 << 7);
            return i14;
        }
        int i15 = i13 | ((b11 & ByteCompanionObject.MAX_VALUE) << 7);
        int i16 = i12 + 2;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            aVar.f35876a = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & ByteCompanionObject.MAX_VALUE) << 14);
        int i18 = i12 + 3;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            aVar.f35876a = i17 | (b13 << 21);
            return i18;
        }
        int i19 = i17 | ((b13 & ByteCompanionObject.MAX_VALUE) << 21);
        int i21 = i12 + 4;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            aVar.f35876a = i19 | (b14 << 28);
            return i21;
        }
        int i22 = i19 | ((b14 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                aVar.f35876a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    /* renamed from: H */
    public static int m42394H(byte[] bArr, int i11, a aVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return m42393G(b11, bArr, i12, aVar);
        }
        aVar.f35876a = b11;
        return i12;
    }

    /* renamed from: I */
    public static int m42395I(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        AbstractC11907v abstractC11907v = (AbstractC11907v) dVar;
        int iM42394H = m42394H(bArr, i12, aVar);
        abstractC11907v.m42829Z0(aVar.f35876a);
        while (iM42394H < i13) {
            int iM42394H2 = m42394H(bArr, iM42394H, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42394H = m42394H(bArr, iM42394H2, aVar);
            abstractC11907v.m42829Z0(aVar.f35876a);
        }
        return iM42394H;
    }

    /* renamed from: J */
    public static int m42396J(long j11, byte[] bArr, int i11, a aVar) {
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
        aVar.f35877b = j12;
        return i12;
    }

    /* renamed from: K */
    public static int m42397K(byte[] bArr, int i11, a aVar) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 < 0) {
            return m42396J(j11, bArr, i12, aVar);
        }
        aVar.f35877b = j11;
        return i12;
    }

    /* renamed from: L */
    public static int m42398L(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) dVar;
        int iM42397K = m42397K(bArr, i12, aVar);
        abstractC11862b0.m42329d(aVar.f35877b);
        while (iM42397K < i13) {
            int iM42394H = m42394H(bArr, iM42397K, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42397K = m42397K(bArr, iM42394H, aVar);
            abstractC11862b0.m42329d(aVar.f35877b);
        }
        return iM42397K;
    }

    /* renamed from: a */
    public static int m42399a(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        AbstractC11873f abstractC11873f = (AbstractC11873f) dVar;
        int iM42397K = m42397K(bArr, i12, aVar);
        abstractC11873f.m42449d(aVar.f35877b != 0);
        while (iM42397K < i13) {
            int iM42394H = m42394H(bArr, iM42397K, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42397K = m42397K(bArr, iM42394H, aVar);
            abstractC11873f.m42449d(aVar.f35877b != 0);
        }
        return iM42397K;
    }

    /* renamed from: b */
    public static int m42400b(byte[] bArr, int i11, a aVar) throws InvalidProtocolBufferException {
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 > bArr.length - iM42394H) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i12 == 0) {
            aVar.f35878c = ByteString.EMPTY;
            return iM42394H;
        }
        aVar.f35878c = ByteString.copyFrom(bArr, iM42394H, i12);
        return iM42394H + i12;
    }

    /* renamed from: c */
    public static int m42401c(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iM42394H = m42394H(bArr, i12, aVar);
        int i14 = aVar.f35876a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i14 > bArr.length - iM42394H) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i14 == 0) {
            dVar.add(ByteString.EMPTY);
        } else {
            dVar.add(ByteString.copyFrom(bArr, iM42394H, i14));
            iM42394H += i14;
        }
        while (iM42394H < i13) {
            int iM42394H2 = m42394H(bArr, iM42394H, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42394H = m42394H(bArr, iM42394H2, aVar);
            int i15 = aVar.f35876a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i15 > bArr.length - iM42394H) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i15 == 0) {
                dVar.add(ByteString.EMPTY);
            } else {
                dVar.add(ByteString.copyFrom(bArr, iM42394H, i15));
                iM42394H += i15;
            }
        }
        return iM42394H;
    }

    /* renamed from: d */
    public static double m42402d(byte[] bArr, int i11) {
        return Double.longBitsToDouble(m42407i(bArr, i11));
    }

    /* renamed from: e */
    public static int m42403e(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        AbstractC11887l abstractC11887l = (AbstractC11887l) dVar;
        abstractC11887l.m42700d(m42402d(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int iM42394H = m42394H(bArr, i14, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            abstractC11887l.m42700d(m42402d(bArr, iM42394H));
            i14 = iM42394H + 8;
        }
        return i14;
    }

    /* renamed from: f */
    public static int m42404f(int i11, byte[] bArr, int i12, int i13, Object obj, InterfaceC11884j0 interfaceC11884j0, AbstractC11866c1 abstractC11866c1, a aVar) {
        aVar.f35879d.m42791a(interfaceC11884j0, i11 >>> 3);
        return m42392F(i11, bArr, i12, i13, C11890m0.m42725v(obj), aVar);
    }

    /* renamed from: g */
    public static int m42405g(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 16);
    }

    /* renamed from: h */
    public static int m42406h(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        AbstractC11907v abstractC11907v = (AbstractC11907v) dVar;
        abstractC11907v.m42829Z0(m42405g(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int iM42394H = m42394H(bArr, i14, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            abstractC11907v.m42829Z0(m42405g(bArr, iM42394H));
            i14 = iM42394H + 4;
        }
        return i14;
    }

    /* renamed from: i */
    public static long m42407i(byte[] bArr, int i11) {
        return ((bArr[i11 + 7] & 255) << 56) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48);
    }

    /* renamed from: j */
    public static int m42408j(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) dVar;
        abstractC11862b0.m42329d(m42407i(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int iM42394H = m42394H(bArr, i14, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            abstractC11862b0.m42329d(m42407i(bArr, iM42394H));
            i14 = iM42394H + 8;
        }
        return i14;
    }

    /* renamed from: k */
    public static float m42409k(byte[] bArr, int i11) {
        return Float.intBitsToFloat(m42405g(bArr, i11));
    }

    /* renamed from: l */
    public static int m42410l(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        AbstractC11903t abstractC11903t = (AbstractC11903t) dVar;
        abstractC11903t.m42817d(m42409k(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int iM42394H = m42394H(bArr, i14, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            abstractC11903t.m42817d(m42409k(bArr, iM42394H));
            i14 = iM42394H + 4;
        }
        return i14;
    }

    /* renamed from: m */
    public static int m42411m(InterfaceC11912x0 interfaceC11912x0, byte[] bArr, int i11, int i12, int i13, a aVar) {
        C11890m0 c11890m0 = (C11890m0) interfaceC11912x0;
        Object objMo42747e = c11890m0.mo42747e();
        int iM42744c0 = c11890m0.m42744c0(objMo42747e, bArr, i11, i12, i13, aVar);
        c11890m0.mo42741b(objMo42747e);
        aVar.f35878c = objMo42747e;
        return iM42744c0;
    }

    /* renamed from: n */
    public static int m42412n(InterfaceC11912x0 interfaceC11912x0, int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        int i14 = (i11 & (-8)) | 4;
        int iM42411m = m42411m(interfaceC11912x0, bArr, i12, i13, i14, aVar);
        dVar.add(aVar.f35878c);
        while (iM42411m < i13) {
            int iM42394H = m42394H(bArr, iM42411m, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42411m = m42411m(interfaceC11912x0, bArr, iM42394H, i13, i14, aVar);
            dVar.add(aVar.f35878c);
        }
        return iM42411m;
    }

    /* renamed from: o */
    public static int m42413o(InterfaceC11912x0 interfaceC11912x0, byte[] bArr, int i11, int i12, a aVar) throws InvalidProtocolBufferException {
        int iM42393G = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iM42393G = m42393G(i13, bArr, iM42393G, aVar);
            i13 = aVar.f35876a;
        }
        int i14 = iM42393G;
        if (i13 < 0 || i13 > i12 - i14) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        Object objMo42747e = interfaceC11912x0.mo42747e();
        int i15 = i14 + i13;
        interfaceC11912x0.mo42753h(objMo42747e, bArr, i14, i15, aVar);
        interfaceC11912x0.mo42741b(objMo42747e);
        aVar.f35878c = objMo42747e;
        return i15;
    }

    /* renamed from: p */
    public static int m42414p(InterfaceC11912x0 interfaceC11912x0, int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iM42413o = m42413o(interfaceC11912x0, bArr, i12, i13, aVar);
        dVar.add(aVar.f35878c);
        while (iM42413o < i13) {
            int iM42394H = m42394H(bArr, iM42413o, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42413o = m42413o(interfaceC11912x0, bArr, iM42394H, i13, aVar);
            dVar.add(aVar.f35878c);
        }
        return iM42413o;
    }

    /* renamed from: q */
    public static int m42415q(byte[] bArr, int i11, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC11873f abstractC11873f = (AbstractC11873f) dVar;
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a + iM42394H;
        while (iM42394H < i12) {
            iM42394H = m42397K(bArr, iM42394H, aVar);
            abstractC11873f.m42449d(aVar.f35877b != 0);
        }
        if (iM42394H == i12) {
            return iM42394H;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: r */
    public static int m42416r(byte[] bArr, int i11, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC11887l abstractC11887l = (AbstractC11887l) dVar;
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a + iM42394H;
        while (iM42394H < i12) {
            abstractC11887l.m42700d(m42402d(bArr, iM42394H));
            iM42394H += 8;
        }
        if (iM42394H == i12) {
            return iM42394H;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: s */
    public static int m42417s(byte[] bArr, int i11, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC11907v abstractC11907v = (AbstractC11907v) dVar;
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a + iM42394H;
        while (iM42394H < i12) {
            abstractC11907v.m42829Z0(m42405g(bArr, iM42394H));
            iM42394H += 4;
        }
        if (iM42394H == i12) {
            return iM42394H;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: t */
    public static int m42418t(byte[] bArr, int i11, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) dVar;
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a + iM42394H;
        while (iM42394H < i12) {
            abstractC11862b0.m42329d(m42407i(bArr, iM42394H));
            iM42394H += 8;
        }
        if (iM42394H == i12) {
            return iM42394H;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: u */
    public static int m42419u(byte[] bArr, int i11, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC11903t abstractC11903t = (AbstractC11903t) dVar;
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a + iM42394H;
        while (iM42394H < i12) {
            abstractC11903t.m42817d(m42409k(bArr, iM42394H));
            iM42394H += 4;
        }
        if (iM42394H == i12) {
            return iM42394H;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: v */
    public static int m42420v(byte[] bArr, int i11, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC11907v abstractC11907v = (AbstractC11907v) dVar;
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a + iM42394H;
        while (iM42394H < i12) {
            iM42394H = m42394H(bArr, iM42394H, aVar);
            abstractC11907v.m42829Z0(AbstractC11881i.m42549b(aVar.f35876a));
        }
        if (iM42394H == i12) {
            return iM42394H;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: w */
    public static int m42421w(byte[] bArr, int i11, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) dVar;
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a + iM42394H;
        while (iM42394H < i12) {
            iM42394H = m42397K(bArr, iM42394H, aVar);
            abstractC11862b0.m42329d(AbstractC11881i.m42550c(aVar.f35877b));
        }
        if (iM42394H == i12) {
            return iM42394H;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: x */
    public static int m42422x(byte[] bArr, int i11, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC11907v abstractC11907v = (AbstractC11907v) dVar;
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a + iM42394H;
        while (iM42394H < i12) {
            iM42394H = m42394H(bArr, iM42394H, aVar);
            abstractC11907v.m42829Z0(aVar.f35876a);
        }
        if (iM42394H == i12) {
            return iM42394H;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: y */
    public static int m42423y(byte[] bArr, int i11, AbstractC11909w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) dVar;
        int iM42394H = m42394H(bArr, i11, aVar);
        int i12 = aVar.f35876a + iM42394H;
        while (iM42394H < i12) {
            iM42394H = m42397K(bArr, iM42394H, aVar);
            abstractC11862b0.m42329d(aVar.f35877b);
        }
        if (iM42394H == i12) {
            return iM42394H;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: z */
    public static int m42424z(int i11, byte[] bArr, int i12, int i13, AbstractC11909w.d dVar, a aVar) {
        AbstractC11907v abstractC11907v = (AbstractC11907v) dVar;
        int iM42394H = m42394H(bArr, i12, aVar);
        abstractC11907v.m42829Z0(AbstractC11881i.m42549b(aVar.f35876a));
        while (iM42394H < i13) {
            int iM42394H2 = m42394H(bArr, iM42394H, aVar);
            if (i11 != aVar.f35876a) {
                break;
            }
            iM42394H = m42394H(bArr, iM42394H2, aVar);
            abstractC11907v.m42829Z0(AbstractC11881i.m42549b(aVar.f35876a));
        }
        return iM42394H;
    }
}
