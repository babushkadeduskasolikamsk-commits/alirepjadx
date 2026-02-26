package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: androidx.datastore.preferences.protobuf.e */
/* loaded from: classes3.dex */
public abstract class AbstractC1891e {

    /* renamed from: a */
    public static volatile int f6731a = 100;

    /* renamed from: androidx.datastore.preferences.protobuf.e$a */
    public static final class a {

        /* renamed from: a */
        public int f6732a;

        /* renamed from: b */
        public long f6733b;

        /* renamed from: c */
        public Object f6734c;

        /* renamed from: d */
        public final C1917o f6735d;

        /* renamed from: e */
        public int f6736e;

        public a(C1917o c1917o) {
            c1917o.getClass();
            this.f6735d = c1917o;
        }
    }

    /* renamed from: A */
    public static int m8547A(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) {
        AbstractC1931v abstractC1931v = (AbstractC1931v) dVar;
        int iM8555I = m8555I(bArr, i12, aVar);
        abstractC1931v.m9075Z0(AbstractC1903i.m8663c(aVar.f6732a));
        while (iM8555I < i13) {
            int iM8555I2 = m8555I(bArr, iM8555I, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8555I = m8555I(bArr, iM8555I2, aVar);
            abstractC1931v.m9075Z0(AbstractC1903i.m8663c(aVar.f6732a));
        }
        return iM8555I;
    }

    /* renamed from: B */
    public static int m8548B(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) {
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) dVar;
        int iM8558L = m8558L(bArr, i12, aVar);
        abstractC1892e0.m8589d(AbstractC1903i.m8664d(aVar.f6733b));
        while (iM8558L < i13) {
            int iM8555I = m8555I(bArr, iM8558L, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8558L = m8558L(bArr, iM8555I, aVar);
            abstractC1892e0.m8589d(AbstractC1903i.m8664d(aVar.f6733b));
        }
        return iM8558L;
    }

    /* renamed from: C */
    public static int m8549C(byte[] bArr, int i11, a aVar) throws InvalidProtocolBufferException {
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 == 0) {
            aVar.f6734c = "";
            return iM8555I;
        }
        aVar.f6734c = new String(bArr, iM8555I, i12, AbstractC1933w.f6883b);
        return iM8555I + i12;
    }

    /* renamed from: D */
    public static int m8550D(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iM8555I = m8555I(bArr, i12, aVar);
        int i14 = aVar.f6732a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i14 == 0) {
            dVar.add("");
        } else {
            dVar.add(new String(bArr, iM8555I, i14, AbstractC1933w.f6883b));
            iM8555I += i14;
        }
        while (iM8555I < i13) {
            int iM8555I2 = m8555I(bArr, iM8555I, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8555I = m8555I(bArr, iM8555I2, aVar);
            int i15 = aVar.f6732a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i15 == 0) {
                dVar.add("");
            } else {
                dVar.add(new String(bArr, iM8555I, i15, AbstractC1933w.f6883b));
                iM8555I += i15;
            }
        }
        return iM8555I;
    }

    /* renamed from: E */
    public static int m8551E(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iM8555I = m8555I(bArr, i12, aVar);
        int i14 = aVar.f6732a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i14 == 0) {
            dVar.add("");
        } else {
            int i15 = iM8555I + i14;
            if (!Utf8.m8343s(bArr, iM8555I, i15)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            dVar.add(new String(bArr, iM8555I, i14, AbstractC1933w.f6883b));
            iM8555I = i15;
        }
        while (iM8555I < i13) {
            int iM8555I2 = m8555I(bArr, iM8555I, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8555I = m8555I(bArr, iM8555I2, aVar);
            int i16 = aVar.f6732a;
            if (i16 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i16 == 0) {
                dVar.add("");
            } else {
                int i17 = iM8555I + i16;
                if (!Utf8.m8343s(bArr, iM8555I, i17)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                dVar.add(new String(bArr, iM8555I, i16, AbstractC1933w.f6883b));
                iM8555I = i17;
            }
        }
        return iM8555I;
    }

    /* renamed from: F */
    public static int m8552F(byte[] bArr, int i11, a aVar) throws InvalidProtocolBufferException {
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 == 0) {
            aVar.f6734c = "";
            return iM8555I;
        }
        aVar.f6734c = Utf8.m8332h(bArr, iM8555I, i12);
        return iM8555I + i12;
    }

    /* renamed from: G */
    public static int m8553G(int i11, byte[] bArr, int i12, int i13, C1902h1 c1902h1, a aVar) throws InvalidProtocolBufferException {
        if (WireFormat.m8385a(i11) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int iM8386b = WireFormat.m8386b(i11);
        if (iM8386b == 0) {
            int iM8558L = m8558L(bArr, i12, aVar);
            c1902h1.m8660n(i11, Long.valueOf(aVar.f6733b));
            return iM8558L;
        }
        if (iM8386b == 1) {
            c1902h1.m8660n(i11, Long.valueOf(m8572j(bArr, i12)));
            return i12 + 8;
        }
        if (iM8386b == 2) {
            int iM8555I = m8555I(bArr, i12, aVar);
            int i14 = aVar.f6732a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i14 > bArr.length - iM8555I) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i14 == 0) {
                c1902h1.m8660n(i11, ByteString.EMPTY);
            } else {
                c1902h1.m8660n(i11, ByteString.copyFrom(bArr, iM8555I, i14));
            }
            return iM8555I + i14;
        }
        if (iM8386b != 3) {
            if (iM8386b != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            c1902h1.m8660n(i11, Integer.valueOf(m8570h(bArr, i12)));
            return i12 + 4;
        }
        C1902h1 c1902h1M8649k = C1902h1.m8649k();
        int i15 = (i11 & (-8)) | 4;
        int i16 = aVar.f6736e + 1;
        aVar.f6736e = i16;
        m8563a(i16);
        int i17 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iM8555I2 = m8555I(bArr, i12, aVar);
            i17 = aVar.f6732a;
            if (i17 == i15) {
                i12 = iM8555I2;
                break;
            }
            i12 = m8553G(i17, bArr, iM8555I2, i13, c1902h1M8649k, aVar);
        }
        aVar.f6736e--;
        if (i12 > i13 || i17 != i15) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        c1902h1.m8660n(i11, c1902h1M8649k);
        return i12;
    }

    /* renamed from: H */
    public static int m8554H(int i11, byte[] bArr, int i12, a aVar) {
        int i13 = i11 & 127;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            aVar.f6732a = i13 | (b11 << 7);
            return i14;
        }
        int i15 = i13 | ((b11 & ByteCompanionObject.MAX_VALUE) << 7);
        int i16 = i12 + 2;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            aVar.f6732a = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & ByteCompanionObject.MAX_VALUE) << 14);
        int i18 = i12 + 3;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            aVar.f6732a = i17 | (b13 << 21);
            return i18;
        }
        int i19 = i17 | ((b13 & ByteCompanionObject.MAX_VALUE) << 21);
        int i21 = i12 + 4;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            aVar.f6732a = i19 | (b14 << 28);
            return i21;
        }
        int i22 = i19 | ((b14 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                aVar.f6732a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    /* renamed from: I */
    public static int m8555I(byte[] bArr, int i11, a aVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return m8554H(b11, bArr, i12, aVar);
        }
        aVar.f6732a = b11;
        return i12;
    }

    /* renamed from: J */
    public static int m8556J(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) {
        AbstractC1931v abstractC1931v = (AbstractC1931v) dVar;
        int iM8555I = m8555I(bArr, i12, aVar);
        abstractC1931v.m9075Z0(aVar.f6732a);
        while (iM8555I < i13) {
            int iM8555I2 = m8555I(bArr, iM8555I, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8555I = m8555I(bArr, iM8555I2, aVar);
            abstractC1931v.m9075Z0(aVar.f6732a);
        }
        return iM8555I;
    }

    /* renamed from: K */
    public static int m8557K(long j11, byte[] bArr, int i11, a aVar) {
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
        aVar.f6733b = j12;
        return i12;
    }

    /* renamed from: L */
    public static int m8558L(byte[] bArr, int i11, a aVar) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 < 0) {
            return m8557K(j11, bArr, i12, aVar);
        }
        aVar.f6733b = j11;
        return i12;
    }

    /* renamed from: M */
    public static int m8559M(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) {
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) dVar;
        int iM8558L = m8558L(bArr, i12, aVar);
        abstractC1892e0.m8589d(aVar.f6733b);
        while (iM8558L < i13) {
            int iM8555I = m8555I(bArr, iM8558L, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8558L = m8558L(bArr, iM8555I, aVar);
            abstractC1892e0.m8589d(aVar.f6733b);
        }
        return iM8558L;
    }

    /* renamed from: N */
    public static int m8560N(Object obj, InterfaceC1881a1 interfaceC1881a1, byte[] bArr, int i11, int i12, int i13, a aVar) throws InvalidProtocolBufferException {
        int i14 = aVar.f6736e + 1;
        aVar.f6736e = i14;
        m8563a(i14);
        int iM9008e0 = ((C1920p0) interfaceC1881a1).m9008e0(obj, bArr, i11, i12, i13, aVar);
        aVar.f6736e--;
        aVar.f6734c = obj;
        return iM9008e0;
    }

    /* renamed from: O */
    public static int m8561O(Object obj, InterfaceC1881a1 interfaceC1881a1, byte[] bArr, int i11, int i12, a aVar) throws InvalidProtocolBufferException {
        int iM8554H = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iM8554H = m8554H(i13, bArr, iM8554H, aVar);
            i13 = aVar.f6732a;
        }
        int i14 = iM8554H;
        if (i13 < 0 || i13 > i12 - i14) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i15 = aVar.f6736e + 1;
        aVar.f6736e = i15;
        m8563a(i15);
        int i16 = i14 + i13;
        interfaceC1881a1.mo8450j(obj, bArr, i14, i16, aVar);
        aVar.f6736e--;
        aVar.f6734c = obj;
        return i16;
    }

    /* renamed from: P */
    public static int m8562P(int i11, byte[] bArr, int i12, int i13, a aVar) throws InvalidProtocolBufferException {
        if (WireFormat.m8385a(i11) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int iM8386b = WireFormat.m8386b(i11);
        if (iM8386b == 0) {
            return m8558L(bArr, i12, aVar);
        }
        if (iM8386b == 1) {
            return i12 + 8;
        }
        if (iM8386b == 2) {
            return m8555I(bArr, i12, aVar) + aVar.f6732a;
        }
        if (iM8386b != 3) {
            if (iM8386b == 5) {
                return i12 + 4;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i14 = (i11 & (-8)) | 4;
        int i15 = 0;
        while (i12 < i13) {
            i12 = m8555I(bArr, i12, aVar);
            i15 = aVar.f6732a;
            if (i15 == i14) {
                break;
            }
            i12 = m8562P(i15, bArr, i12, i13, aVar);
        }
        if (i12 > i13 || i15 != i14) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i12;
    }

    /* renamed from: a */
    public static void m8563a(int i11) throws InvalidProtocolBufferException {
        if (i11 >= f6731a) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    /* renamed from: b */
    public static int m8564b(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) {
        AbstractC1894f abstractC1894f = (AbstractC1894f) dVar;
        int iM8558L = m8558L(bArr, i12, aVar);
        abstractC1894f.m8591d(aVar.f6733b != 0);
        while (iM8558L < i13) {
            int iM8555I = m8555I(bArr, iM8558L, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8558L = m8558L(bArr, iM8555I, aVar);
            abstractC1894f.m8591d(aVar.f6733b != 0);
        }
        return iM8558L;
    }

    /* renamed from: c */
    public static int m8565c(byte[] bArr, int i11, a aVar) throws InvalidProtocolBufferException {
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 > bArr.length - iM8555I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i12 == 0) {
            aVar.f6734c = ByteString.EMPTY;
            return iM8555I;
        }
        aVar.f6734c = ByteString.copyFrom(bArr, iM8555I, i12);
        return iM8555I + i12;
    }

    /* renamed from: d */
    public static int m8566d(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iM8555I = m8555I(bArr, i12, aVar);
        int i14 = aVar.f6732a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i14 > bArr.length - iM8555I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i14 == 0) {
            dVar.add(ByteString.EMPTY);
        } else {
            dVar.add(ByteString.copyFrom(bArr, iM8555I, i14));
            iM8555I += i14;
        }
        while (iM8555I < i13) {
            int iM8555I2 = m8555I(bArr, iM8555I, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8555I = m8555I(bArr, iM8555I2, aVar);
            int i15 = aVar.f6732a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i15 > bArr.length - iM8555I) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i15 == 0) {
                dVar.add(ByteString.EMPTY);
            } else {
                dVar.add(ByteString.copyFrom(bArr, iM8555I, i15));
                iM8555I += i15;
            }
        }
        return iM8555I;
    }

    /* renamed from: e */
    public static double m8567e(byte[] bArr, int i11) {
        return Double.longBitsToDouble(m8572j(bArr, i11));
    }

    /* renamed from: f */
    public static int m8568f(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) {
        AbstractC1911l abstractC1911l = (AbstractC1911l) dVar;
        abstractC1911l.m8946d(m8567e(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int iM8555I = m8555I(bArr, i14, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            abstractC1911l.m8946d(m8567e(bArr, iM8555I));
            i14 = iM8555I + 8;
        }
        return i14;
    }

    /* renamed from: g */
    public static int m8569g(int i11, byte[] bArr, int i12, int i13, Object obj, InterfaceC1914m0 interfaceC1914m0, AbstractC1899g1 abstractC1899g1, a aVar) {
        aVar.f6735d.m8952a(interfaceC1914m0, i11 >>> 3);
        return m8553G(i11, bArr, i12, i13, C1920p0.m8990x(obj), aVar);
    }

    /* renamed from: h */
    public static int m8570h(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 16);
    }

    /* renamed from: i */
    public static int m8571i(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) {
        AbstractC1931v abstractC1931v = (AbstractC1931v) dVar;
        abstractC1931v.m9075Z0(m8570h(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int iM8555I = m8555I(bArr, i14, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            abstractC1931v.m9075Z0(m8570h(bArr, iM8555I));
            i14 = iM8555I + 4;
        }
        return i14;
    }

    /* renamed from: j */
    public static long m8572j(byte[] bArr, int i11) {
        return ((bArr[i11 + 7] & 255) << 56) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48);
    }

    /* renamed from: k */
    public static int m8573k(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) {
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) dVar;
        abstractC1892e0.m8589d(m8572j(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int iM8555I = m8555I(bArr, i14, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            abstractC1892e0.m8589d(m8572j(bArr, iM8555I));
            i14 = iM8555I + 8;
        }
        return i14;
    }

    /* renamed from: l */
    public static float m8574l(byte[] bArr, int i11) {
        return Float.intBitsToFloat(m8570h(bArr, i11));
    }

    /* renamed from: m */
    public static int m8575m(int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) {
        AbstractC1927t abstractC1927t = (AbstractC1927t) dVar;
        abstractC1927t.m9069d(m8574l(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int iM8555I = m8555I(bArr, i14, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            abstractC1927t.m9069d(m8574l(bArr, iM8555I));
            i14 = iM8555I + 4;
        }
        return i14;
    }

    /* renamed from: n */
    public static int m8576n(InterfaceC1881a1 interfaceC1881a1, byte[] bArr, int i11, int i12, int i13, a aVar) throws InvalidProtocolBufferException {
        Object objMo8445e = interfaceC1881a1.mo8445e();
        int iM8560N = m8560N(objMo8445e, interfaceC1881a1, bArr, i11, i12, i13, aVar);
        interfaceC1881a1.mo8442b(objMo8445e);
        aVar.f6734c = objMo8445e;
        return iM8560N;
    }

    /* renamed from: o */
    public static int m8577o(InterfaceC1881a1 interfaceC1881a1, int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        int i14 = (i11 & (-8)) | 4;
        int iM8576n = m8576n(interfaceC1881a1, bArr, i12, i13, i14, aVar);
        dVar.add(aVar.f6734c);
        while (iM8576n < i13) {
            int iM8555I = m8555I(bArr, iM8576n, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8576n = m8576n(interfaceC1881a1, bArr, iM8555I, i13, i14, aVar);
            dVar.add(aVar.f6734c);
        }
        return iM8576n;
    }

    /* renamed from: p */
    public static int m8578p(InterfaceC1881a1 interfaceC1881a1, byte[] bArr, int i11, int i12, a aVar) throws InvalidProtocolBufferException {
        Object objMo8445e = interfaceC1881a1.mo8445e();
        int iM8561O = m8561O(objMo8445e, interfaceC1881a1, bArr, i11, i12, aVar);
        interfaceC1881a1.mo8442b(objMo8445e);
        aVar.f6734c = objMo8445e;
        return iM8561O;
    }

    /* renamed from: q */
    public static int m8579q(InterfaceC1881a1 interfaceC1881a1, int i11, byte[] bArr, int i12, int i13, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        int iM8578p = m8578p(interfaceC1881a1, bArr, i12, i13, aVar);
        dVar.add(aVar.f6734c);
        while (iM8578p < i13) {
            int iM8555I = m8555I(bArr, iM8578p, aVar);
            if (i11 != aVar.f6732a) {
                break;
            }
            iM8578p = m8578p(interfaceC1881a1, bArr, iM8555I, i13, aVar);
            dVar.add(aVar.f6734c);
        }
        return iM8578p;
    }

    /* renamed from: r */
    public static int m8580r(byte[] bArr, int i11, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC1894f abstractC1894f = (AbstractC1894f) dVar;
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a + iM8555I;
        while (iM8555I < i12) {
            iM8555I = m8558L(bArr, iM8555I, aVar);
            abstractC1894f.m8591d(aVar.f6733b != 0);
        }
        if (iM8555I == i12) {
            return iM8555I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: s */
    public static int m8581s(byte[] bArr, int i11, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC1911l abstractC1911l = (AbstractC1911l) dVar;
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a + iM8555I;
        while (iM8555I < i12) {
            abstractC1911l.m8946d(m8567e(bArr, iM8555I));
            iM8555I += 8;
        }
        if (iM8555I == i12) {
            return iM8555I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: t */
    public static int m8582t(byte[] bArr, int i11, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC1931v abstractC1931v = (AbstractC1931v) dVar;
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a + iM8555I;
        while (iM8555I < i12) {
            abstractC1931v.m9075Z0(m8570h(bArr, iM8555I));
            iM8555I += 4;
        }
        if (iM8555I == i12) {
            return iM8555I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: u */
    public static int m8583u(byte[] bArr, int i11, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) dVar;
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a + iM8555I;
        while (iM8555I < i12) {
            abstractC1892e0.m8589d(m8572j(bArr, iM8555I));
            iM8555I += 8;
        }
        if (iM8555I == i12) {
            return iM8555I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: v */
    public static int m8584v(byte[] bArr, int i11, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC1927t abstractC1927t = (AbstractC1927t) dVar;
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a + iM8555I;
        while (iM8555I < i12) {
            abstractC1927t.m9069d(m8574l(bArr, iM8555I));
            iM8555I += 4;
        }
        if (iM8555I == i12) {
            return iM8555I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: w */
    public static int m8585w(byte[] bArr, int i11, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC1931v abstractC1931v = (AbstractC1931v) dVar;
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a + iM8555I;
        while (iM8555I < i12) {
            iM8555I = m8555I(bArr, iM8555I, aVar);
            abstractC1931v.m9075Z0(AbstractC1903i.m8663c(aVar.f6732a));
        }
        if (iM8555I == i12) {
            return iM8555I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: x */
    public static int m8586x(byte[] bArr, int i11, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) dVar;
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a + iM8555I;
        while (iM8555I < i12) {
            iM8555I = m8558L(bArr, iM8555I, aVar);
            abstractC1892e0.m8589d(AbstractC1903i.m8664d(aVar.f6733b));
        }
        if (iM8555I == i12) {
            return iM8555I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: y */
    public static int m8587y(byte[] bArr, int i11, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC1931v abstractC1931v = (AbstractC1931v) dVar;
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a + iM8555I;
        while (iM8555I < i12) {
            iM8555I = m8555I(bArr, iM8555I, aVar);
            abstractC1931v.m9075Z0(aVar.f6732a);
        }
        if (iM8555I == i12) {
            return iM8555I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* renamed from: z */
    public static int m8588z(byte[] bArr, int i11, AbstractC1933w.d dVar, a aVar) throws InvalidProtocolBufferException {
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) dVar;
        int iM8555I = m8555I(bArr, i11, aVar);
        int i12 = aVar.f6732a + iM8555I;
        while (iM8555I < i12) {
            iM8555I = m8558L(bArr, iM8555I, aVar);
            abstractC1892e0.m8589d(aVar.f6733b);
        }
        if (iM8555I == i12) {
            return iM8555I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }
}
