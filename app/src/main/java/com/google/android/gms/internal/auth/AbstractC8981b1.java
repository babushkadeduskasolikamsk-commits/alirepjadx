package com.google.android.gms.internal.auth;

import android.support.v4.media.AbstractC0272a;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.google.android.gms.internal.auth.b1 */
/* loaded from: classes5.dex */
public abstract class AbstractC8981b1 {
    /* renamed from: a */
    public static int m34375a(byte[] bArr, int i11, C8975a1 c8975a1) {
        int iM34384j = m34384j(bArr, i11, c8975a1);
        int i12 = c8975a1.f28587a;
        if (i12 < 0) {
            throw zzfa.zzc();
        }
        if (i12 > bArr.length - iM34384j) {
            throw zzfa.zzf();
        }
        if (i12 == 0) {
            c8975a1.f28589c = zzee.zzb;
            return iM34384j;
        }
        c8975a1.f28589c = zzee.zzk(bArr, iM34384j, i12);
        return iM34384j + i12;
    }

    /* renamed from: b */
    public static int m34376b(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 16);
    }

    /* renamed from: c */
    public static int m34377c(InterfaceC8983b3 interfaceC8983b3, byte[] bArr, int i11, int i12, int i13, C8975a1 c8975a1) {
        C9077s2 c9077s2 = (C9077s2) interfaceC8983b3;
        Object objMo34392d = c9077s2.mo34392d();
        int iM34554r = c9077s2.m34554r(objMo34392d, bArr, i11, i12, i13, c8975a1);
        c9077s2.mo34389a(objMo34392d);
        c8975a1.f28589c = objMo34392d;
        return iM34554r;
    }

    /* renamed from: d */
    public static int m34378d(InterfaceC8983b3 interfaceC8983b3, byte[] bArr, int i11, int i12, C8975a1 c8975a1) {
        int iM34385k = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iM34385k = m34385k(i13, bArr, iM34385k, c8975a1);
            i13 = c8975a1.f28587a;
        }
        int i14 = iM34385k;
        if (i13 < 0 || i13 > i12 - i14) {
            throw zzfa.zzf();
        }
        Object objMo34392d = interfaceC8983b3.mo34392d();
        int i15 = i14 + i13;
        interfaceC8983b3.mo34393e(objMo34392d, bArr, i14, i15, c8975a1);
        interfaceC8983b3.mo34389a(objMo34392d);
        c8975a1.f28589c = objMo34392d;
        return i15;
    }

    /* renamed from: e */
    public static int m34379e(InterfaceC8983b3 interfaceC8983b3, int i11, byte[] bArr, int i12, int i13, InterfaceC9096w1 interfaceC9096w1, C8975a1 c8975a1) {
        int iM34378d = m34378d(interfaceC8983b3, bArr, i12, i13, c8975a1);
        interfaceC9096w1.add(c8975a1.f28589c);
        while (iM34378d < i13) {
            int iM34384j = m34384j(bArr, iM34378d, c8975a1);
            if (i11 != c8975a1.f28587a) {
                break;
            }
            iM34378d = m34378d(interfaceC8983b3, bArr, iM34384j, i13, c8975a1);
            interfaceC9096w1.add(c8975a1.f28589c);
        }
        return iM34378d;
    }

    /* renamed from: f */
    public static int m34380f(byte[] bArr, int i11, InterfaceC9096w1 interfaceC9096w1, C8975a1 c8975a1) {
        AbstractC0272a.m854a(interfaceC9096w1);
        int iM34384j = m34384j(bArr, i11, c8975a1);
        int i12 = c8975a1.f28587a + iM34384j;
        if (iM34384j < i12) {
            m34384j(bArr, iM34384j, c8975a1);
            throw null;
        }
        if (iM34384j == i12) {
            return iM34384j;
        }
        throw zzfa.zzf();
    }

    /* renamed from: g */
    public static int m34381g(byte[] bArr, int i11, C8975a1 c8975a1) throws zzfa {
        int iM34384j = m34384j(bArr, i11, c8975a1);
        int i12 = c8975a1.f28587a;
        if (i12 < 0) {
            throw zzfa.zzc();
        }
        if (i12 == 0) {
            c8975a1.f28589c = "";
            return iM34384j;
        }
        c8975a1.f28589c = new String(bArr, iM34384j, i12, AbstractC9101x1.f28755b);
        return iM34384j + i12;
    }

    /* renamed from: h */
    public static int m34382h(byte[] bArr, int i11, C8975a1 c8975a1) throws zzfa {
        int iM34384j = m34384j(bArr, i11, c8975a1);
        int i12 = c8975a1.f28587a;
        if (i12 < 0) {
            throw zzfa.zzc();
        }
        if (i12 == 0) {
            c8975a1.f28589c = "";
            return iM34384j;
        }
        c8975a1.f28589c = AbstractC9088u3.m34582b(bArr, iM34384j, i12);
        return iM34384j + i12;
    }

    /* renamed from: i */
    public static int m34383i(int i11, byte[] bArr, int i12, int i13, C9013g3 c9013g3, C8975a1 c8975a1) {
        if ((i11 >>> 3) == 0) {
            throw zzfa.zza();
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            int iM34387m = m34387m(bArr, i12, c8975a1);
            c9013g3.m34431f(i11, Long.valueOf(c8975a1.f28588b));
            return iM34387m;
        }
        if (i14 == 1) {
            c9013g3.m34431f(i11, Long.valueOf(m34388n(bArr, i12)));
            return i12 + 8;
        }
        if (i14 == 2) {
            int iM34384j = m34384j(bArr, i12, c8975a1);
            int i15 = c8975a1.f28587a;
            if (i15 < 0) {
                throw zzfa.zzc();
            }
            if (i15 > bArr.length - iM34384j) {
                throw zzfa.zzf();
            }
            if (i15 == 0) {
                c9013g3.m34431f(i11, zzee.zzb);
            } else {
                c9013g3.m34431f(i11, zzee.zzk(bArr, iM34384j, i15));
            }
            return iM34384j + i15;
        }
        if (i14 != 3) {
            if (i14 != 5) {
                throw zzfa.zza();
            }
            c9013g3.m34431f(i11, Integer.valueOf(m34376b(bArr, i12)));
            return i12 + 4;
        }
        int i16 = (i11 & (-8)) | 4;
        C9013g3 c9013g3M34428c = C9013g3.m34428c();
        int i17 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iM34384j2 = m34384j(bArr, i12, c8975a1);
            i17 = c8975a1.f28587a;
            if (i17 == i16) {
                i12 = iM34384j2;
                break;
            }
            i12 = m34383i(i17, bArr, iM34384j2, i13, c9013g3M34428c, c8975a1);
        }
        if (i12 > i13 || i17 != i16) {
            throw zzfa.zzd();
        }
        c9013g3.m34431f(i11, c9013g3M34428c);
        return i12;
    }

    /* renamed from: j */
    public static int m34384j(byte[] bArr, int i11, C8975a1 c8975a1) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return m34385k(b11, bArr, i12, c8975a1);
        }
        c8975a1.f28587a = b11;
        return i12;
    }

    /* renamed from: k */
    public static int m34385k(int i11, byte[] bArr, int i12, C8975a1 c8975a1) {
        int i13 = i11 & 127;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            c8975a1.f28587a = i13 | (b11 << 7);
            return i14;
        }
        int i15 = i13 | ((b11 & ByteCompanionObject.MAX_VALUE) << 7);
        int i16 = i12 + 2;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            c8975a1.f28587a = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & ByteCompanionObject.MAX_VALUE) << 14);
        int i18 = i12 + 3;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            c8975a1.f28587a = i17 | (b13 << 21);
            return i18;
        }
        int i19 = i17 | ((b13 & ByteCompanionObject.MAX_VALUE) << 21);
        int i21 = i12 + 4;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            c8975a1.f28587a = i19 | (b14 << 28);
            return i21;
        }
        int i22 = i19 | ((b14 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                c8975a1.f28587a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    /* renamed from: l */
    public static int m34386l(int i11, byte[] bArr, int i12, int i13, InterfaceC9096w1 interfaceC9096w1, C8975a1 c8975a1) {
        AbstractC0272a.m854a(interfaceC9096w1);
        m34384j(bArr, i12, c8975a1);
        int i14 = c8975a1.f28587a;
        throw null;
    }

    /* renamed from: m */
    public static int m34387m(byte[] bArr, int i11, C8975a1 c8975a1) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 >= 0) {
            c8975a1.f28588b = j11;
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
        c8975a1.f28588b = j12;
        return i13;
    }

    /* renamed from: n */
    public static long m34388n(byte[] bArr, int i11) {
        return ((bArr[i11 + 7] & 255) << 56) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48);
    }
}
