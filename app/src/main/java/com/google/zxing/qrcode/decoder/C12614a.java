package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import r50.C20666b;

/* renamed from: com.google.zxing.qrcode.decoder.a */
/* loaded from: classes5.dex */
public final class C12614a {

    /* renamed from: a */
    public final C20666b f37766a;

    /* renamed from: b */
    public C12620g f37767b;

    /* renamed from: c */
    public C12618e f37768c;

    /* renamed from: d */
    public boolean f37769d;

    public C12614a(C20666b c20666b) throws FormatException {
        int iM66130h = c20666b.m66130h();
        if (iM66130h < 21 || (iM66130h & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f37766a = c20666b;
    }

    /* renamed from: a */
    public final int m45749a(int i11, int i12, int i13) {
        return this.f37769d ? this.f37766a.m66128e(i12, i11) : this.f37766a.m66128e(i11, i12) ? (i13 << 1) | 1 : i13 << 1;
    }

    /* renamed from: b */
    public void m45750b() {
        int i11 = 0;
        while (i11 < this.f37766a.m66132l()) {
            int i12 = i11 + 1;
            for (int i13 = i12; i13 < this.f37766a.m66130h(); i13++) {
                if (this.f37766a.m66128e(i11, i13) != this.f37766a.m66128e(i13, i11)) {
                    this.f37766a.m66127d(i13, i11);
                    this.f37766a.m66127d(i11, i13);
                }
            }
            i11 = i12;
        }
    }

    /* renamed from: c */
    public byte[] m45751c() throws FormatException {
        C12618e c12618eM45752d = m45752d();
        C12620g c12620gM45753e = m45753e();
        DataMask dataMask = DataMask.values()[c12618eM45752d.m45773c()];
        int iM66130h = this.f37766a.m66130h();
        dataMask.unmaskBitMatrix(this.f37766a, iM66130h);
        C20666b c20666bM45780a = c12620gM45753e.m45780a();
        byte[] bArr = new byte[c12620gM45753e.m45784h()];
        int i11 = iM66130h - 1;
        boolean z11 = true;
        int i12 = i11;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i12 > 0) {
            if (i12 == 6) {
                i12--;
            }
            for (int i16 = 0; i16 < iM66130h; i16++) {
                int i17 = z11 ? i11 - i16 : i16;
                for (int i18 = 0; i18 < 2; i18++) {
                    int i19 = i12 - i18;
                    if (!c20666bM45780a.m66128e(i19, i17)) {
                        i14++;
                        i15 <<= 1;
                        if (this.f37766a.m66128e(i19, i17)) {
                            i15 |= 1;
                        }
                        if (i14 == 8) {
                            bArr[i13] = (byte) i15;
                            i13++;
                            i14 = 0;
                            i15 = 0;
                        }
                    }
                }
            }
            z11 = !z11;
            i12 -= 2;
        }
        if (i13 == c12620gM45753e.m45784h()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: d */
    public C12618e m45752d() throws FormatException {
        C12618e c12618e = this.f37768c;
        if (c12618e != null) {
            return c12618e;
        }
        int iM45749a = 0;
        int iM45749a2 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            iM45749a2 = m45749a(i11, 8, iM45749a2);
        }
        int iM45749a3 = m45749a(8, 7, m45749a(8, 8, m45749a(7, 8, iM45749a2)));
        for (int i12 = 5; i12 >= 0; i12--) {
            iM45749a3 = m45749a(8, i12, iM45749a3);
        }
        int iM66130h = this.f37766a.m66130h();
        int i13 = iM66130h - 7;
        for (int i14 = iM66130h - 1; i14 >= i13; i14--) {
            iM45749a = m45749a(8, i14, iM45749a);
        }
        for (int i15 = iM66130h - 8; i15 < iM66130h; i15++) {
            iM45749a = m45749a(i15, 8, iM45749a);
        }
        C12618e c12618eM45770a = C12618e.m45770a(iM45749a3, iM45749a);
        this.f37768c = c12618eM45770a;
        if (c12618eM45770a != null) {
            return c12618eM45770a;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: e */
    public C12620g m45753e() throws FormatException {
        C12620g c12620g = this.f37767b;
        if (c12620g != null) {
            return c12620g;
        }
        int iM66130h = this.f37766a.m66130h();
        int i11 = (iM66130h - 17) / 4;
        if (i11 <= 6) {
            return C12620g.m45779i(i11);
        }
        int i12 = iM66130h - 11;
        int iM45749a = 0;
        int iM45749a2 = 0;
        for (int i13 = 5; i13 >= 0; i13--) {
            for (int i14 = iM66130h - 9; i14 >= i12; i14--) {
                iM45749a2 = m45749a(i14, i13, iM45749a2);
            }
        }
        C12620g c12620gM45777c = C12620g.m45777c(iM45749a2);
        if (c12620gM45777c != null && c12620gM45777c.m45782e() == iM66130h) {
            this.f37767b = c12620gM45777c;
            return c12620gM45777c;
        }
        for (int i15 = 5; i15 >= 0; i15--) {
            for (int i16 = iM66130h - 9; i16 >= i12; i16--) {
                iM45749a = m45749a(i15, i16, iM45749a);
            }
        }
        C12620g c12620gM45777c2 = C12620g.m45777c(iM45749a);
        if (c12620gM45777c2 == null || c12620gM45777c2.m45782e() != iM66130h) {
            throw FormatException.getFormatInstance();
        }
        this.f37767b = c12620gM45777c2;
        return c12620gM45777c2;
    }

    /* renamed from: f */
    public void m45754f() {
        if (this.f37768c == null) {
            return;
        }
        DataMask.values()[this.f37768c.m45773c()].unmaskBitMatrix(this.f37766a, this.f37766a.m66130h());
    }

    /* renamed from: g */
    public void m45755g(boolean z11) {
        this.f37767b = null;
        this.f37768c = null;
        this.f37769d = z11;
    }
}
