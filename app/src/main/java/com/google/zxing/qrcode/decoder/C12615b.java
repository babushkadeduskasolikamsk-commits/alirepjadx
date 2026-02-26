package com.google.zxing.qrcode.decoder;

import com.google.zxing.qrcode.decoder.C12620g;

/* renamed from: com.google.zxing.qrcode.decoder.b */
/* loaded from: classes5.dex */
public final class C12615b {

    /* renamed from: a */
    public final int f37770a;

    /* renamed from: b */
    public final byte[] f37771b;

    public C12615b(int i11, byte[] bArr) {
        this.f37770a = i11;
        this.f37771b = bArr;
    }

    /* renamed from: b */
    public static C12615b[] m45756b(byte[] bArr, C12620g c12620g, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length != c12620g.m45784h()) {
            throw new IllegalArgumentException();
        }
        C12620g.b bVarM45783f = c12620g.m45783f(errorCorrectionLevel);
        C12620g.a[] aVarArrM45788a = bVarM45783f.m45788a();
        int iM45786a = 0;
        for (C12620g.a aVar : aVarArrM45788a) {
            iM45786a += aVar.m45786a();
        }
        C12615b[] c12615bArr = new C12615b[iM45786a];
        int i11 = 0;
        for (C12620g.a aVar2 : aVarArrM45788a) {
            int i12 = 0;
            while (i12 < aVar2.m45786a()) {
                int iM45787b = aVar2.m45787b();
                c12615bArr[i11] = new C12615b(iM45787b, new byte[bVarM45783f.m45789b() + iM45787b]);
                i12++;
                i11++;
            }
        }
        int length = c12615bArr[0].f37771b.length;
        int i13 = iM45786a - 1;
        while (i13 >= 0 && c12615bArr[i13].f37771b.length != length) {
            i13--;
        }
        int i14 = i13 + 1;
        int iM45789b = length - bVarM45783f.m45789b();
        int i15 = 0;
        for (int i16 = 0; i16 < iM45789b; i16++) {
            int i17 = 0;
            while (i17 < i11) {
                c12615bArr[i17].f37771b[i16] = bArr[i15];
                i17++;
                i15++;
            }
        }
        int i18 = i14;
        while (i18 < i11) {
            c12615bArr[i18].f37771b[iM45789b] = bArr[i15];
            i18++;
            i15++;
        }
        int length2 = c12615bArr[0].f37771b.length;
        while (iM45789b < length2) {
            int i19 = 0;
            while (i19 < i11) {
                c12615bArr[i19].f37771b[i19 < i14 ? iM45789b : iM45789b + 1] = bArr[i15];
                i19++;
                i15++;
            }
            iM45789b++;
        }
        return c12615bArr;
    }

    /* renamed from: a */
    public byte[] m45757a() {
        return this.f37771b;
    }

    /* renamed from: c */
    public int m45758c() {
        return this.f37770a;
    }
}
