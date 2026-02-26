package ig0;

import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: ig0.b */
/* loaded from: classes6.dex */
public final class C15392b {

    /* renamed from: n */
    public static final int[] f45462n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* renamed from: c */
    public long f45465c;

    /* renamed from: d */
    public int f45466d;

    /* renamed from: e */
    public int f45467e;

    /* renamed from: f */
    public int f45468f;

    /* renamed from: g */
    public int f45469g;

    /* renamed from: h */
    public int f45470h;

    /* renamed from: i */
    public int f45471i;

    /* renamed from: j */
    public int f45472j;

    /* renamed from: k */
    public int f45473k;

    /* renamed from: m */
    public int f45475m;

    /* renamed from: a */
    public final byte[] f45463a = new byte[4];

    /* renamed from: b */
    public int f45464b = 0;

    /* renamed from: l */
    public int[] f45474l = new int[64];

    public C15392b() {
        m53457j();
    }

    /* renamed from: a */
    public static int m53448a(int i11) {
        return ((i11 << 10) | (i11 >>> 22)) ^ (((i11 >>> 2) | (i11 << 30)) ^ ((i11 >>> 13) | (i11 << 19)));
    }

    /* renamed from: b */
    public static int m53449b(int i11, int i12, int i13) {
        return ((i11 & i13) ^ (i11 & i12)) ^ (i12 & i13);
    }

    /* renamed from: e */
    public static byte[] m53450e(byte[] bArr) {
        C15392b c15392b = new C15392b();
        c15392b.m53456i(bArr, bArr.length);
        byte[] bArr2 = new byte[32];
        c15392b.m53454g();
        AbstractC15391a.m53447a(bArr2, c15392b.f45466d, 0);
        AbstractC15391a.m53447a(bArr2, c15392b.f45467e, 4);
        AbstractC15391a.m53447a(bArr2, c15392b.f45468f, 8);
        AbstractC15391a.m53447a(bArr2, c15392b.f45469g, 12);
        AbstractC15391a.m53447a(bArr2, c15392b.f45470h, 16);
        AbstractC15391a.m53447a(bArr2, c15392b.f45471i, 20);
        AbstractC15391a.m53447a(bArr2, c15392b.f45472j, 24);
        AbstractC15391a.m53447a(bArr2, c15392b.f45473k, 28);
        c15392b.m53457j();
        return bArr2;
    }

    /* renamed from: f */
    public static int m53451f(int i11) {
        return ((i11 << 7) | (i11 >>> 25)) ^ (((i11 >>> 6) | (i11 << 26)) ^ ((i11 >>> 11) | (i11 << 21)));
    }

    /* renamed from: c */
    public void m53452c(byte b11) {
        byte[] bArr = this.f45463a;
        int i11 = this.f45464b;
        int i12 = i11 + 1;
        this.f45464b = i12;
        bArr[i11] = b11;
        if (i12 == bArr.length) {
            m53453d(bArr, 0);
            this.f45464b = 0;
        }
        this.f45465c++;
    }

    /* renamed from: d */
    public final void m53453d(byte[] bArr, int i11) {
        int i12 = (bArr[i11 + 3] & UByte.MAX_VALUE) | (bArr[i11] << 24) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 8);
        int[] iArr = this.f45474l;
        int i13 = this.f45475m;
        iArr[i13] = i12;
        int i14 = i13 + 1;
        this.f45475m = i14;
        if (i14 == 16) {
            m53455h();
        }
    }

    /* renamed from: g */
    public final void m53454g() {
        long j11 = this.f45465c << 3;
        m53452c(ByteCompanionObject.MIN_VALUE);
        while (this.f45464b != 0) {
            m53452c((byte) 0);
        }
        if (this.f45475m > 14) {
            m53455h();
        }
        int[] iArr = this.f45474l;
        iArr[14] = (int) (j11 >>> 32);
        iArr[15] = (int) j11;
        m53455h();
    }

    /* renamed from: h */
    public final void m53455h() {
        for (int i11 = 16; i11 <= 63; i11++) {
            int[] iArr = this.f45474l;
            int i12 = iArr[i11 - 2];
            int i13 = ((i12 >>> 10) ^ (((i12 >>> 17) | (i12 << 15)) ^ ((i12 >>> 19) | (i12 << 13)))) + iArr[i11 - 7];
            int i14 = iArr[i11 - 15];
            iArr[i11] = i13 + ((i14 >>> 3) ^ (((i14 >>> 7) | (i14 << 25)) ^ ((i14 >>> 18) | (i14 << 14)))) + iArr[i11 - 16];
        }
        int iM53448a = this.f45466d;
        int iM53448a2 = this.f45467e;
        int iM53448a3 = this.f45468f;
        int iM53448a4 = this.f45469g;
        int i15 = this.f45470h;
        int i16 = this.f45471i;
        int i17 = this.f45472j;
        int i18 = this.f45473k;
        int i19 = 0;
        for (int i21 = 0; i21 < 8; i21++) {
            int iM53451f = m53451f(i15) + (((~i15) & i17) ^ (i15 & i16));
            int[] iArr2 = f45462n;
            int i22 = iM53451f + iArr2[i19] + this.f45474l[i19] + i18;
            int i23 = iM53448a4 + i22;
            int iM53448a5 = m53448a(iM53448a) + m53449b(iM53448a, iM53448a2, iM53448a3) + i22;
            int i24 = i19 + 1;
            int iM53451f2 = m53451f(i23) + ((i23 & i15) ^ ((~i23) & i16)) + iArr2[i24] + this.f45474l[i24] + i17;
            int i25 = iM53448a3 + iM53451f2;
            int iM53448a6 = m53448a(iM53448a5) + m53449b(iM53448a5, iM53448a, iM53448a2) + iM53451f2;
            int i26 = i19 + 2;
            int iM53451f3 = m53451f(i25) + (((~i25) & i15) ^ (i25 & i23)) + iArr2[i26] + this.f45474l[i26] + i16;
            int i27 = iM53448a2 + iM53451f3;
            int iM53448a7 = m53448a(iM53448a6) + m53449b(iM53448a6, iM53448a5, iM53448a) + iM53451f3;
            int i28 = i19 + 3;
            int iM53451f4 = m53451f(i27) + ((i27 & i25) ^ ((~i27) & i23)) + iArr2[i28] + this.f45474l[i28] + i15;
            int i29 = iM53448a + iM53451f4;
            int iM53448a8 = m53448a(iM53448a7) + m53449b(iM53448a7, iM53448a6, iM53448a5) + iM53451f4;
            int i31 = i19 + 4;
            int iM53451f5 = m53451f(i29) + ((i29 & i27) ^ ((~i29) & i25)) + iArr2[i31] + this.f45474l[i31] + i23;
            i18 = iM53448a5 + iM53451f5;
            iM53448a4 = m53448a(iM53448a8) + m53449b(iM53448a8, iM53448a7, iM53448a6) + iM53451f5;
            int i32 = i19 + 5;
            int iM53451f6 = m53451f(i18) + ((i18 & i29) ^ ((~i18) & i27)) + iArr2[i32] + this.f45474l[i32] + i25;
            i17 = iM53448a6 + iM53451f6;
            iM53448a3 = m53448a(iM53448a4) + m53449b(iM53448a4, iM53448a8, iM53448a7) + iM53451f6;
            int i33 = i19 + 6;
            int iM53451f7 = m53451f(i17) + ((i17 & i18) ^ ((~i17) & i29)) + iArr2[i33] + this.f45474l[i33] + i27;
            i16 = iM53448a7 + iM53451f7;
            iM53448a2 = m53448a(iM53448a3) + m53449b(iM53448a3, iM53448a4, iM53448a8) + iM53451f7;
            int i34 = i19 + 7;
            int iM53451f8 = m53451f(i16) + ((i16 & i17) ^ ((~i16) & i18)) + iArr2[i34] + this.f45474l[i34] + i29;
            i15 = iM53448a8 + iM53451f8;
            iM53448a = m53448a(iM53448a2) + m53449b(iM53448a2, iM53448a3, iM53448a4) + iM53451f8;
            i19 += 8;
        }
        this.f45466d += iM53448a;
        this.f45467e += iM53448a2;
        this.f45468f += iM53448a3;
        this.f45469g += iM53448a4;
        this.f45470h += i15;
        this.f45471i += i16;
        this.f45472j += i17;
        this.f45473k += i18;
        this.f45475m = 0;
        for (int i35 = 0; i35 < 16; i35++) {
            this.f45474l[i35] = 0;
        }
    }

    /* renamed from: i */
    public final void m53456i(byte[] bArr, int i11) {
        int i12 = 0;
        int iMax = Math.max(0, i11);
        if (this.f45464b != 0) {
            int i13 = 0;
            while (true) {
                if (i13 >= iMax) {
                    i12 = i13;
                    break;
                }
                byte[] bArr2 = this.f45463a;
                int i14 = this.f45464b;
                int i15 = i14 + 1;
                this.f45464b = i15;
                int i16 = i13 + 1;
                bArr2[i14] = bArr[i13];
                if (i15 == 4) {
                    m53453d(bArr2, 0);
                    this.f45464b = 0;
                    i12 = i16;
                    break;
                }
                i13 = i16;
            }
        }
        int i17 = ((iMax - i12) & (-4)) + i12;
        while (i12 < i17) {
            m53453d(bArr, i12);
            i12 += 4;
        }
        while (i12 < iMax) {
            byte[] bArr3 = this.f45463a;
            int i18 = this.f45464b;
            this.f45464b = i18 + 1;
            bArr3[i18] = bArr[i12];
            i12++;
        }
        this.f45465c += iMax;
    }

    /* renamed from: j */
    public final void m53457j() {
        this.f45465c = 0L;
        this.f45464b = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f45463a;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f45466d = 1779033703;
        this.f45467e = -1150833019;
        this.f45468f = 1013904242;
        this.f45469g = -1521486534;
        this.f45470h = 1359893119;
        this.f45471i = -1694144372;
        this.f45472j = 528734635;
        this.f45473k = 1541459225;
        this.f45475m = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.f45474l;
            if (i12 == iArr.length) {
                return;
            }
            iArr[i12] = 0;
            i12++;
        }
    }
}
