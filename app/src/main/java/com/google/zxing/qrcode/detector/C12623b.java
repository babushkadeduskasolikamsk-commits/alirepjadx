package com.google.zxing.qrcode.detector;

import com.google.zxing.InterfaceC12603g;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.List;
import r50.C20666b;

/* renamed from: com.google.zxing.qrcode.detector.b */
/* loaded from: classes5.dex */
public final class C12623b {

    /* renamed from: a */
    public final C20666b f37794a;

    /* renamed from: c */
    public final int f37796c;

    /* renamed from: d */
    public final int f37797d;

    /* renamed from: e */
    public final int f37798e;

    /* renamed from: f */
    public final int f37799f;

    /* renamed from: g */
    public final float f37800g;

    /* renamed from: b */
    public final List f37795b = new ArrayList(5);

    /* renamed from: h */
    public final int[] f37801h = new int[3];

    public C12623b(C20666b c20666b, int i11, int i12, int i13, int i14, float f11, InterfaceC12603g interfaceC12603g) {
        this.f37794a = c20666b;
        this.f37796c = i11;
        this.f37797d = i12;
        this.f37798e = i13;
        this.f37799f = i14;
        this.f37800g = f11;
    }

    /* renamed from: a */
    public static float m45808a(int[] iArr, int i11) {
        return (i11 - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* renamed from: b */
    public final float m45809b(int i11, int i12, int i13, int i14) {
        C20666b c20666b = this.f37794a;
        int iM66130h = c20666b.m66130h();
        int[] iArr = this.f37801h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i15 = i11;
        while (i15 >= 0 && c20666b.m66128e(i12, i15)) {
            int i16 = iArr[1];
            if (i16 > i13) {
                break;
            }
            iArr[1] = i16 + 1;
            i15--;
        }
        if (i15 >= 0 && iArr[1] <= i13) {
            while (i15 >= 0 && !c20666b.m66128e(i12, i15)) {
                int i17 = iArr[0];
                if (i17 > i13) {
                    break;
                }
                iArr[0] = i17 + 1;
                i15--;
            }
            if (iArr[0] > i13) {
                return Float.NaN;
            }
            int i18 = i11 + 1;
            while (i18 < iM66130h && c20666b.m66128e(i12, i18)) {
                int i19 = iArr[1];
                if (i19 > i13) {
                    break;
                }
                iArr[1] = i19 + 1;
                i18++;
            }
            if (i18 != iM66130h && iArr[1] <= i13) {
                while (i18 < iM66130h && !c20666b.m66128e(i12, i18)) {
                    int i21 = iArr[2];
                    if (i21 > i13) {
                        break;
                    }
                    iArr[2] = i21 + 1;
                    i18++;
                }
                int i22 = iArr[2];
                if (i22 <= i13 && Math.abs(((iArr[0] + iArr[1]) + i22) - i14) * 5 < i14 * 2 && m45811d(iArr)) {
                    return m45808a(iArr, i18);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: c */
    public C12622a m45810c() throws NotFoundException {
        C12622a c12622aM45812e;
        C12622a c12622aM45812e2;
        int i11 = this.f37796c;
        int i12 = this.f37799f;
        int i13 = this.f37798e + i11;
        int i14 = this.f37797d + (i12 / 2);
        int[] iArr = new int[3];
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = ((i15 & 1) == 0 ? (i15 + 1) / 2 : -((i15 + 1) / 2)) + i14;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i17 = i11;
            while (i17 < i13 && !this.f37794a.m66128e(i17, i16)) {
                i17++;
            }
            int i18 = 0;
            while (i17 < i13) {
                if (!this.f37794a.m66128e(i17, i16)) {
                    if (i18 == 1) {
                        i18++;
                    }
                    iArr[i18] = iArr[i18] + 1;
                } else if (i18 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i18 != 2) {
                    i18++;
                    iArr[i18] = iArr[i18] + 1;
                } else {
                    if (m45811d(iArr) && (c12622aM45812e2 = m45812e(iArr, i16, i17)) != null) {
                        return c12622aM45812e2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i18 = 1;
                }
                i17++;
            }
            if (m45811d(iArr) && (c12622aM45812e = m45812e(iArr, i16, i13)) != null) {
                return c12622aM45812e;
            }
        }
        if (this.f37795b.isEmpty()) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (C12622a) this.f37795b.get(0);
    }

    /* renamed from: d */
    public final boolean m45811d(int[] iArr) {
        float f11 = this.f37800g;
        float f12 = f11 / 2.0f;
        for (int i11 = 0; i11 < 3; i11++) {
            if (Math.abs(f11 - iArr[i11]) >= f12) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public final C12622a m45812e(int[] iArr, int i11, int i12) {
        int i13 = iArr[0] + iArr[1] + iArr[2];
        float fM45808a = m45808a(iArr, i12);
        float fM45809b = m45809b(i11, (int) fM45808a, iArr[1] * 2, i13);
        if (Float.isNaN(fM45809b)) {
            return null;
        }
        float f11 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (C12622a c12622a : this.f37795b) {
            if (c12622a.m45806f(f11, fM45809b, fM45808a)) {
                return c12622a.m45807g(fM45809b, fM45808a, f11);
            }
        }
        this.f37795b.add(new C12622a(fM45808a, fM45809b, f11));
        return null;
    }
}
