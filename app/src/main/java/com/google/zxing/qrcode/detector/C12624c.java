package com.google.zxing.qrcode.detector;

import android.support.v4.media.AbstractC0272a;
import com.google.zxing.AbstractC12602f;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.decoder.C12620g;
import java.util.Map;
import r50.AbstractC20672h;
import r50.C20666b;
import r50.C20670f;
import r50.C20674j;
import s50.AbstractC21444a;

/* renamed from: com.google.zxing.qrcode.detector.c */
/* loaded from: classes5.dex */
public class C12624c {

    /* renamed from: a */
    public final C20666b f37802a;

    public C12624c(C20666b c20666b) {
        this.f37802a = c20666b;
    }

    /* renamed from: c */
    public static int m45813c(AbstractC12602f abstractC12602f, AbstractC12602f abstractC12602f2, AbstractC12602f abstractC12602f3, float f11) throws NotFoundException {
        int iM68870c = (AbstractC21444a.m68870c(AbstractC12602f.m45745b(abstractC12602f, abstractC12602f2) / f11) + AbstractC21444a.m68870c(AbstractC12602f.m45745b(abstractC12602f, abstractC12602f3) / f11)) / 2;
        int i11 = iM68870c + 7;
        int i12 = i11 & 3;
        if (i12 == 0) {
            return iM68870c + 8;
        }
        if (i12 == 2) {
            return iM68870c + 6;
        }
        if (i12 != 3) {
            return i11;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: d */
    public static C20674j m45814d(AbstractC12602f abstractC12602f, AbstractC12602f abstractC12602f2, AbstractC12602f abstractC12602f3, AbstractC12602f abstractC12602f4, int i11) {
        float fM45747c;
        float fM45748d;
        float f11;
        float f12 = i11 - 3.5f;
        if (abstractC12602f4 != null) {
            fM45747c = abstractC12602f4.m45747c();
            fM45748d = abstractC12602f4.m45748d();
            f11 = f12 - 3.0f;
        } else {
            fM45747c = (abstractC12602f2.m45747c() - abstractC12602f.m45747c()) + abstractC12602f3.m45747c();
            fM45748d = (abstractC12602f2.m45748d() - abstractC12602f.m45748d()) + abstractC12602f3.m45748d();
            f11 = f12;
        }
        return C20674j.m66158b(3.5f, 3.5f, f12, 3.5f, f11, f11, 3.5f, f12, abstractC12602f.m45747c(), abstractC12602f.m45748d(), abstractC12602f2.m45747c(), abstractC12602f2.m45748d(), fM45747c, fM45748d, abstractC12602f3.m45747c(), abstractC12602f3.m45748d());
    }

    /* renamed from: h */
    public static C20666b m45815h(C20666b c20666b, C20674j c20674j, int i11) {
        return AbstractC20672h.m66153b().mo66147c(c20666b, i11, i11, c20674j);
    }

    /* renamed from: a */
    public final float m45816a(AbstractC12602f abstractC12602f, AbstractC12602f abstractC12602f2, AbstractC12602f abstractC12602f3) {
        return (m45817b(abstractC12602f, abstractC12602f2) + m45817b(abstractC12602f, abstractC12602f3)) / 2.0f;
    }

    /* renamed from: b */
    public final float m45817b(AbstractC12602f abstractC12602f, AbstractC12602f abstractC12602f2) {
        float fM45822j = m45822j((int) abstractC12602f.m45747c(), (int) abstractC12602f.m45748d(), (int) abstractC12602f2.m45747c(), (int) abstractC12602f2.m45748d());
        float fM45822j2 = m45822j((int) abstractC12602f2.m45747c(), (int) abstractC12602f2.m45748d(), (int) abstractC12602f.m45747c(), (int) abstractC12602f.m45748d());
        return Float.isNaN(fM45822j) ? fM45822j2 / 7.0f : Float.isNaN(fM45822j2) ? fM45822j / 7.0f : (fM45822j + fM45822j2) / 14.0f;
    }

    /* renamed from: e */
    public final C20670f m45818e(Map map) {
        if (map != null) {
            AbstractC0272a.m854a(map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK));
        }
        return m45820g(new FinderPatternFinder(this.f37802a, null).m45799f(map));
    }

    /* renamed from: f */
    public final C12622a m45819f(float f11, int i11, int i12, float f12) throws NotFoundException {
        int i13 = (int) (f12 * f11);
        int iMax = Math.max(0, i11 - i13);
        int iMin = Math.min(this.f37802a.m66132l() - 1, i11 + i13) - iMax;
        float f13 = 3.0f * f11;
        if (iMin < f13) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i12 - i13);
        int iMin2 = Math.min(this.f37802a.m66130h() - 1, i12 + i13) - iMax2;
        if (iMin2 >= f13) {
            return new C12623b(this.f37802a, iMax, iMax2, iMin, iMin2, f11, null).m45810c();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: g */
    public final C20670f m45820g(C12626e c12626e) throws NotFoundException, FormatException {
        C12622a c12622aM45819f;
        C12625d c12625dM45828b = c12626e.m45828b();
        C12625d c12625dM45829c = c12626e.m45829c();
        C12625d c12625dM45827a = c12626e.m45827a();
        float fM45816a = m45816a(c12625dM45828b, c12625dM45829c, c12625dM45827a);
        if (fM45816a < 1.0f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iM45813c = m45813c(c12625dM45828b, c12625dM45829c, c12625dM45827a, fM45816a);
        C12620g c12620gM45778g = C12620g.m45778g(iM45813c);
        int iM45782e = c12620gM45778g.m45782e() - 7;
        if (c12620gM45778g.m45781d().length > 0) {
            float fM45747c = (c12625dM45829c.m45747c() - c12625dM45828b.m45747c()) + c12625dM45827a.m45747c();
            float fM45748d = (c12625dM45829c.m45748d() - c12625dM45828b.m45748d()) + c12625dM45827a.m45748d();
            float f11 = 1.0f - (3.0f / iM45782e);
            int iM45747c = (int) (c12625dM45828b.m45747c() + ((fM45747c - c12625dM45828b.m45747c()) * f11));
            int iM45748d = (int) (c12625dM45828b.m45748d() + (f11 * (fM45748d - c12625dM45828b.m45748d())));
            for (int i11 = 4; i11 <= 16; i11 <<= 1) {
                try {
                    c12622aM45819f = m45819f(fM45816a, iM45747c, iM45748d, i11);
                    break;
                } catch (NotFoundException unused) {
                }
            }
            c12622aM45819f = null;
        } else {
            c12622aM45819f = null;
        }
        return new C20670f(m45815h(this.f37802a, m45814d(c12625dM45828b, c12625dM45829c, c12625dM45827a, c12622aM45819f, iM45813c), iM45813c), c12622aM45819f == null ? new AbstractC12602f[]{c12625dM45827a, c12625dM45828b, c12625dM45829c} : new AbstractC12602f[]{c12625dM45827a, c12625dM45828b, c12625dM45829c, c12622aM45819f});
    }

    /* renamed from: i */
    public final float m45821i(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 1;
        boolean z11 = Math.abs(i14 - i12) > Math.abs(i13 - i11);
        if (z11) {
            i16 = i11;
            i15 = i12;
            i18 = i13;
            i17 = i14;
        } else {
            i15 = i11;
            i16 = i12;
            i17 = i13;
            i18 = i14;
        }
        int iAbs = Math.abs(i17 - i15);
        int iAbs2 = Math.abs(i18 - i16);
        int i21 = (-iAbs) / 2;
        int i22 = i15 < i17 ? 1 : -1;
        int i23 = i16 < i18 ? 1 : -1;
        int i24 = i17 + i22;
        int i25 = i15;
        int i26 = i16;
        int i27 = 0;
        while (i25 != i24) {
            boolean z12 = z11;
            int i28 = iAbs;
            if ((i27 == i19) == this.f37802a.m66128e(z11 ? i26 : i25, z11 ? i25 : i26)) {
                if (i27 == 2) {
                    return AbstractC21444a.m68869b(i25, i26, i15, i16);
                }
                i27++;
            }
            i21 += iAbs2;
            if (i21 > 0) {
                if (i26 == i18) {
                    break;
                }
                i26 += i23;
                i21 -= i28;
            }
            i25 += i22;
            iAbs = i28;
            z11 = z12;
            i19 = 1;
        }
        if (i27 == 2) {
            return AbstractC21444a.m68869b(i24, i18, i15, i16);
        }
        return Float.NaN;
    }

    /* renamed from: j */
    public final float m45822j(int i11, int i12, int i13, int i14) {
        float fM66132l;
        float fM66130h;
        float fM45821i = m45821i(i11, i12, i13, i14);
        int iM66132l = i11 - (i13 - i11);
        int iM66130h = 0;
        if (iM66132l < 0) {
            fM66132l = i11 / (i11 - iM66132l);
            iM66132l = 0;
        } else if (iM66132l >= this.f37802a.m66132l()) {
            fM66132l = ((this.f37802a.m66132l() - 1) - i11) / (iM66132l - i11);
            iM66132l = this.f37802a.m66132l() - 1;
        } else {
            fM66132l = 1.0f;
        }
        float f11 = i12;
        int i15 = (int) (f11 - ((i14 - i12) * fM66132l));
        if (i15 < 0) {
            fM66130h = f11 / (i12 - i15);
        } else if (i15 >= this.f37802a.m66130h()) {
            fM66130h = ((this.f37802a.m66130h() - 1) - i12) / (i15 - i12);
            iM66130h = this.f37802a.m66130h() - 1;
        } else {
            iM66130h = i15;
            fM66130h = 1.0f;
        }
        return (fM45821i + m45821i(i11, i12, (int) (i11 + ((iM66132l - i11) * fM66130h)), iM66130h)) - 1.0f;
    }
}
