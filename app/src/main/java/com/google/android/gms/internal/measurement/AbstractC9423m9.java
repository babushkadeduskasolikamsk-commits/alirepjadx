package com.google.android.gms.internal.measurement;

import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.google.android.gms.internal.measurement.m9 */
/* loaded from: classes5.dex */
public abstract class AbstractC9423m9 {

    /* renamed from: a */
    public static volatile int f29180a = 100;

    /* renamed from: a */
    public static int m35187a(byte[] bArr, int i11, C9406l9 c9406l9) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return m35188b(b11, bArr, i12, c9406l9);
        }
        c9406l9.f29158a = b11;
        return i12;
    }

    /* renamed from: b */
    public static int m35188b(int i11, byte[] bArr, int i12, C9406l9 c9406l9) {
        byte b11 = bArr[i12];
        int i13 = i12 + 1;
        int i14 = i11 & 127;
        if (b11 >= 0) {
            c9406l9.f29158a = i14 | (b11 << 7);
            return i13;
        }
        int i15 = i14 | ((b11 & ByteCompanionObject.MAX_VALUE) << 7);
        int i16 = i12 + 2;
        byte b12 = bArr[i13];
        if (b12 >= 0) {
            c9406l9.f29158a = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & ByteCompanionObject.MAX_VALUE) << 14);
        int i18 = i12 + 3;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            c9406l9.f29158a = i17 | (b13 << 21);
            return i18;
        }
        int i19 = i17 | ((b13 & ByteCompanionObject.MAX_VALUE) << 21);
        int i21 = i12 + 4;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            c9406l9.f29158a = i19 | (b14 << 28);
            return i21;
        }
        int i22 = i19 | ((b14 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                c9406l9.f29158a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    /* renamed from: c */
    public static int m35189c(byte[] bArr, int i11, C9406l9 c9406l9) {
        long j11 = bArr[i11];
        int i12 = i11 + 1;
        if (j11 >= 0) {
            c9406l9.f29159b = j11;
            return i12;
        }
        int i13 = i11 + 2;
        byte b11 = bArr[i12];
        long j12 = (j11 & 127) | ((b11 & ByteCompanionObject.MAX_VALUE) << 7);
        int i14 = 7;
        while (b11 < 0) {
            int i15 = i13 + 1;
            i14 += 7;
            j12 |= (r10 & ByteCompanionObject.MAX_VALUE) << i14;
            b11 = bArr[i13];
            i13 = i15;
        }
        c9406l9.f29159b = j12;
        return i13;
    }

    /* renamed from: d */
    public static int m35190d(byte[] bArr, int i11) {
        int i12 = bArr[i11] & UByte.MAX_VALUE;
        int i13 = bArr[i11 + 1] & UByte.MAX_VALUE;
        int i14 = bArr[i11 + 2] & UByte.MAX_VALUE;
        return ((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (i13 << 8) | i12 | (i14 << 16);
    }

    /* renamed from: e */
    public static long m35191e(byte[] bArr, int i11) {
        return (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48) | ((bArr[i11 + 7] & 255) << 56);
    }

    /* renamed from: f */
    public static int m35192f(byte[] bArr, int i11, C9406l9 c9406l9) throws zzmq {
        int i12;
        int iM35187a = m35187a(bArr, i11, c9406l9);
        int i13 = c9406l9.f29158a;
        if (i13 < 0) {
            throw new zzmq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i13 == 0) {
            c9406l9.f29160c = "";
            return iM35187a;
        }
        int i14 = AbstractC9477pc.f29260a;
        int length = bArr.length;
        if ((((length - iM35187a) - i13) | iM35187a | i13) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iM35187a), Integer.valueOf(i13)));
        }
        int i15 = iM35187a + i13;
        char[] cArr = new char[i13];
        int i16 = 0;
        while (iM35187a < i15) {
            byte b11 = bArr[iM35187a];
            if (!AbstractC9460oc.m35385a(b11)) {
                break;
            }
            iM35187a++;
            cArr[i16] = (char) b11;
            i16++;
        }
        int i17 = i16;
        while (iM35187a < i15) {
            int i18 = iM35187a + 1;
            byte b12 = bArr[iM35187a];
            if (AbstractC9460oc.m35385a(b12)) {
                cArr[i17] = (char) b12;
                i17++;
                iM35187a = i18;
                while (iM35187a < i15) {
                    byte b13 = bArr[iM35187a];
                    if (AbstractC9460oc.m35385a(b13)) {
                        iM35187a++;
                        cArr[i17] = (char) b13;
                        i17++;
                    }
                }
            } else {
                if (b12 < -32) {
                    if (i18 >= i15) {
                        throw new zzmq("Protocol message had invalid UTF-8.");
                    }
                    i12 = i17 + 1;
                    iM35187a += 2;
                    AbstractC9460oc.m35386b(b12, bArr[i18], cArr, i17);
                } else if (b12 < -16) {
                    if (i18 >= i15 - 1) {
                        throw new zzmq("Protocol message had invalid UTF-8.");
                    }
                    i12 = i17 + 1;
                    int i19 = iM35187a + 2;
                    iM35187a += 3;
                    AbstractC9460oc.m35387c(b12, bArr[i18], bArr[i19], cArr, i17);
                } else {
                    if (i18 >= i15 - 2) {
                        throw new zzmq("Protocol message had invalid UTF-8.");
                    }
                    byte b14 = bArr[i18];
                    int i21 = iM35187a + 3;
                    byte b15 = bArr[iM35187a + 2];
                    iM35187a += 4;
                    AbstractC9460oc.m35388d(b12, b14, b15, bArr[i21], cArr, i17);
                    i17 += 2;
                }
                i17 = i12;
            }
        }
        c9406l9.f29160c = new String(cArr, 0, i17);
        return i15;
    }

    /* renamed from: g */
    public static int m35193g(byte[] bArr, int i11, C9406l9 c9406l9) throws zzmq {
        int iM35187a = m35187a(bArr, i11, c9406l9);
        int i12 = c9406l9.f29158a;
        if (i12 < 0) {
            throw new zzmq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i12 > bArr.length - iM35187a) {
            throw new zzmq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i12 == 0) {
            c9406l9.f29160c = zzlg.zzb;
            return iM35187a;
        }
        c9406l9.f29160c = zzlg.zzh(bArr, iM35187a, i12);
        return iM35187a + i12;
    }

    /* renamed from: h */
    public static int m35194h(InterfaceC9593wb interfaceC9593wb, byte[] bArr, int i11, int i12, C9406l9 c9406l9) throws zzmq {
        Object objZza = interfaceC9593wb.zza();
        int iM35196j = m35196j(objZza, interfaceC9593wb, bArr, i11, i12, c9406l9);
        interfaceC9593wb.mo35373e(objZza);
        c9406l9.f29160c = objZza;
        return iM35196j;
    }

    /* renamed from: i */
    public static int m35195i(InterfaceC9593wb interfaceC9593wb, byte[] bArr, int i11, int i12, int i13, C9406l9 c9406l9) throws zzmq {
        Object objZza = interfaceC9593wb.zza();
        int iM35197k = m35197k(objZza, interfaceC9593wb, bArr, i11, i12, i13, c9406l9);
        interfaceC9593wb.mo35373e(objZza);
        c9406l9.f29160c = objZza;
        return iM35197k;
    }

    /* renamed from: j */
    public static int m35196j(Object obj, InterfaceC9593wb interfaceC9593wb, byte[] bArr, int i11, int i12, C9406l9 c9406l9) throws zzmq {
        int iM35188b = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iM35188b = m35188b(i13, bArr, iM35188b, c9406l9);
            i13 = c9406l9.f29158a;
        }
        int i14 = iM35188b;
        if (i13 < 0 || i13 > i12 - i14) {
            throw new zzmq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i15 = c9406l9.f29162e + 1;
        c9406l9.f29162e = i15;
        m35203q(i15);
        int i16 = i14 + i13;
        interfaceC9593wb.mo35375g(obj, bArr, i14, i16, c9406l9);
        c9406l9.f29162e--;
        c9406l9.f29160c = obj;
        return i16;
    }

    /* renamed from: k */
    public static int m35197k(Object obj, InterfaceC9593wb interfaceC9593wb, byte[] bArr, int i11, int i12, int i13, C9406l9 c9406l9) throws zzmq {
        int i14 = c9406l9.f29162e + 1;
        c9406l9.f29162e = i14;
        m35203q(i14);
        int iM35384z = ((C9459ob) interfaceC9593wb).m35384z(obj, bArr, i11, i12, i13, c9406l9);
        c9406l9.f29162e--;
        c9406l9.f29160c = obj;
        return iM35384z;
    }

    /* renamed from: l */
    public static int m35198l(int i11, byte[] bArr, int i12, int i13, InterfaceC9560ua interfaceC9560ua, C9406l9 c9406l9) {
        C9475pa c9475pa = (C9475pa) interfaceC9560ua;
        int iM35187a = m35187a(bArr, i12, c9406l9);
        c9475pa.m35403i(c9406l9.f29158a);
        while (iM35187a < i13) {
            int iM35187a2 = m35187a(bArr, iM35187a, c9406l9);
            if (i11 != c9406l9.f29158a) {
                break;
            }
            iM35187a = m35187a(bArr, iM35187a2, c9406l9);
            c9475pa.m35403i(c9406l9.f29158a);
        }
        return iM35187a;
    }

    /* renamed from: m */
    public static int m35199m(byte[] bArr, int i11, InterfaceC9560ua interfaceC9560ua, C9406l9 c9406l9) throws zzmq {
        C9475pa c9475pa = (C9475pa) interfaceC9560ua;
        int iM35187a = m35187a(bArr, i11, c9406l9);
        int i12 = c9406l9.f29158a + iM35187a;
        while (iM35187a < i12) {
            iM35187a = m35187a(bArr, iM35187a, c9406l9);
            c9475pa.m35403i(c9406l9.f29158a);
        }
        if (iM35187a == i12) {
            return iM35187a;
        }
        throw new zzmq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* renamed from: n */
    public static int m35200n(InterfaceC9593wb interfaceC9593wb, int i11, byte[] bArr, int i12, int i13, InterfaceC9560ua interfaceC9560ua, C9406l9 c9406l9) throws zzmq {
        int iM35194h = m35194h(interfaceC9593wb, bArr, i12, i13, c9406l9);
        interfaceC9560ua.add(c9406l9.f29160c);
        while (iM35194h < i13) {
            int iM35187a = m35187a(bArr, iM35194h, c9406l9);
            if (i11 != c9406l9.f29158a) {
                break;
            }
            iM35194h = m35194h(interfaceC9593wb, bArr, iM35187a, i13, c9406l9);
            interfaceC9560ua.add(c9406l9.f29160c);
        }
        return iM35194h;
    }

    /* renamed from: o */
    public static int m35201o(int i11, byte[] bArr, int i12, int i13, C9342hc c9342hc, C9406l9 c9406l9) throws zzmq {
        if ((i11 >>> 3) == 0) {
            throw new zzmq("Protocol message contained an invalid tag (zero).");
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            int iM35189c = m35189c(bArr, i12, c9406l9);
            c9342hc.m35010j(i11, Long.valueOf(c9406l9.f29159b));
            return iM35189c;
        }
        if (i14 == 1) {
            c9342hc.m35010j(i11, Long.valueOf(m35191e(bArr, i12)));
            return i12 + 8;
        }
        if (i14 == 2) {
            int iM35187a = m35187a(bArr, i12, c9406l9);
            int i15 = c9406l9.f29158a;
            if (i15 < 0) {
                throw new zzmq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i15 > bArr.length - iM35187a) {
                throw new zzmq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i15 == 0) {
                c9342hc.m35010j(i11, zzlg.zzb);
            } else {
                c9342hc.m35010j(i11, zzlg.zzh(bArr, iM35187a, i15));
            }
            return iM35187a + i15;
        }
        if (i14 != 3) {
            if (i14 != 5) {
                throw new zzmq("Protocol message contained an invalid tag (zero).");
            }
            c9342hc.m35010j(i11, Integer.valueOf(m35190d(bArr, i12)));
            return i12 + 4;
        }
        int i16 = (i11 & (-8)) | 4;
        C9342hc c9342hcM35002b = C9342hc.m35002b();
        int i17 = c9406l9.f29162e + 1;
        c9406l9.f29162e = i17;
        m35203q(i17);
        int i18 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iM35187a2 = m35187a(bArr, i12, c9406l9);
            int i19 = c9406l9.f29158a;
            if (i19 == i16) {
                i18 = i19;
                i12 = iM35187a2;
                break;
            }
            i12 = m35201o(i19, bArr, iM35187a2, i13, c9342hcM35002b, c9406l9);
            i18 = i19;
        }
        c9406l9.f29162e--;
        if (i12 > i13 || i18 != i16) {
            throw new zzmq("Failed to parse the message.");
        }
        c9342hc.m35010j(i11, c9342hcM35002b);
        return i12;
    }

    /* renamed from: p */
    public static int m35202p(int i11, byte[] bArr, int i12, int i13, C9406l9 c9406l9) throws zzmq {
        if ((i11 >>> 3) == 0) {
            throw new zzmq("Protocol message contained an invalid tag (zero).");
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            return m35189c(bArr, i12, c9406l9);
        }
        if (i14 == 1) {
            return i12 + 8;
        }
        if (i14 == 2) {
            return m35187a(bArr, i12, c9406l9) + c9406l9.f29158a;
        }
        if (i14 != 3) {
            if (i14 == 5) {
                return i12 + 4;
            }
            throw new zzmq("Protocol message contained an invalid tag (zero).");
        }
        int i15 = (i11 & (-8)) | 4;
        int i16 = 0;
        while (i12 < i13) {
            i12 = m35187a(bArr, i12, c9406l9);
            i16 = c9406l9.f29158a;
            if (i16 == i15) {
                break;
            }
            i12 = m35202p(i16, bArr, i12, i13, c9406l9);
        }
        if (i12 > i13 || i16 != i15) {
            throw new zzmq("Failed to parse the message.");
        }
        return i12;
    }

    /* renamed from: q */
    public static void m35203q(int i11) throws zzmq {
        if (i11 >= f29180a) {
            throw new zzmq("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
