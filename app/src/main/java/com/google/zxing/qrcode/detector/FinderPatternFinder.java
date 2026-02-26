package com.google.zxing.qrcode.detector;

import com.google.zxing.AbstractC12602f;
import com.google.zxing.DecodeHintType;
import com.google.zxing.InterfaceC12603g;
import com.google.zxing.NotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r50.C20666b;

/* loaded from: classes5.dex */
public class FinderPatternFinder {

    /* renamed from: a */
    public final C20666b f37789a;

    /* renamed from: c */
    public boolean f37791c;

    /* renamed from: b */
    public final List f37790b = new ArrayList();

    /* renamed from: d */
    public final int[] f37792d = new int[5];

    public static final class CenterComparator implements Serializable, Comparator<C12625d> {
        private final float average;

        private CenterComparator(float f11) {
            this.average = f11;
        }

        @Override // java.util.Comparator
        public int compare(C12625d c12625d, C12625d c12625d2) {
            int iCompare = Integer.compare(c12625d2.m45825h(), c12625d.m45825h());
            return iCompare == 0 ? Float.compare(Math.abs(c12625d.m45826i() - this.average), Math.abs(c12625d2.m45826i() - this.average)) : iCompare;
        }
    }

    public static final class FurthestFromAverageComparator implements Serializable, Comparator<C12625d> {
        private final float average;

        private FurthestFromAverageComparator(float f11) {
            this.average = f11;
        }

        @Override // java.util.Comparator
        public int compare(C12625d c12625d, C12625d c12625d2) {
            return Float.compare(Math.abs(c12625d2.m45826i() - this.average), Math.abs(c12625d.m45826i() - this.average));
        }
    }

    public FinderPatternFinder(C20666b c20666b, InterfaceC12603g interfaceC12603g) {
        this.f37789a = c20666b;
    }

    /* renamed from: a */
    public static float m45792a(int[] iArr, int i11) {
        return ((i11 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* renamed from: h */
    public static boolean m45793h(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            int i13 = iArr[i12];
            if (i13 == 0) {
                return false;
            }
            i11 += i13;
        }
        if (i11 < 7) {
            return false;
        }
        float f11 = i11 / 7.0f;
        float f12 = f11 / 2.0f;
        return Math.abs(f11 - ((float) iArr[0])) < f12 && Math.abs(f11 - ((float) iArr[1])) < f12 && Math.abs((f11 * 3.0f) - ((float) iArr[2])) < 3.0f * f12 && Math.abs(f11 - ((float) iArr[3])) < f12 && Math.abs(f11 - ((float) iArr[4])) < f12;
    }

    /* renamed from: i */
    public static boolean m45794i(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            int i13 = iArr[i12];
            if (i13 == 0) {
                return false;
            }
            i11 += i13;
        }
        if (i11 < 7) {
            return false;
        }
        float f11 = i11 / 7.0f;
        float f12 = f11 / 1.333f;
        return Math.abs(f11 - ((float) iArr[0])) < f12 && Math.abs(f11 - ((float) iArr[1])) < f12 && Math.abs((f11 * 3.0f) - ((float) iArr[2])) < 3.0f * f12 && Math.abs(f11 - ((float) iArr[3])) < f12 && Math.abs(f11 - ((float) iArr[4])) < f12;
    }

    /* renamed from: b */
    public final void m45795b(int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr[i11] = 0;
        }
    }

    /* renamed from: c */
    public final boolean m45796c(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int[] iArrM45801j = m45801j();
        int i16 = 0;
        while (i11 >= i16 && i12 >= i16 && this.f37789a.m66128e(i12 - i16, i11 - i16)) {
            iArrM45801j[2] = iArrM45801j[2] + 1;
            i16++;
        }
        if (iArrM45801j[2] == 0) {
            return false;
        }
        while (i11 >= i16 && i12 >= i16 && !this.f37789a.m66128e(i12 - i16, i11 - i16)) {
            iArrM45801j[1] = iArrM45801j[1] + 1;
            i16++;
        }
        if (iArrM45801j[1] == 0) {
            return false;
        }
        while (i11 >= i16 && i12 >= i16 && this.f37789a.m66128e(i12 - i16, i11 - i16)) {
            iArrM45801j[0] = iArrM45801j[0] + 1;
            i16++;
        }
        if (iArrM45801j[0] == 0) {
            return false;
        }
        int iM66130h = this.f37789a.m66130h();
        int iM66132l = this.f37789a.m66132l();
        int i17 = 1;
        while (true) {
            int i18 = i11 + i17;
            if (i18 >= iM66130h || (i15 = i12 + i17) >= iM66132l || !this.f37789a.m66128e(i15, i18)) {
                break;
            }
            iArrM45801j[2] = iArrM45801j[2] + 1;
            i17++;
        }
        while (true) {
            int i19 = i11 + i17;
            if (i19 >= iM66130h || (i14 = i12 + i17) >= iM66132l || this.f37789a.m66128e(i14, i19)) {
                break;
            }
            iArrM45801j[3] = iArrM45801j[3] + 1;
            i17++;
        }
        if (iArrM45801j[3] == 0) {
            return false;
        }
        while (true) {
            int i21 = i11 + i17;
            if (i21 >= iM66130h || (i13 = i12 + i17) >= iM66132l || !this.f37789a.m66128e(i13, i21)) {
                break;
            }
            iArrM45801j[4] = iArrM45801j[4] + 1;
            i17++;
        }
        if (iArrM45801j[4] == 0) {
            return false;
        }
        return m45794i(iArrM45801j);
    }

    /* renamed from: d */
    public final float m45797d(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        C20666b c20666b = this.f37789a;
        int iM66132l = c20666b.m66132l();
        int[] iArrM45801j = m45801j();
        int i18 = i11;
        while (i18 >= 0 && c20666b.m66128e(i18, i12)) {
            iArrM45801j[2] = iArrM45801j[2] + 1;
            i18--;
        }
        if (i18 < 0) {
            return Float.NaN;
        }
        while (i18 >= 0 && !c20666b.m66128e(i18, i12)) {
            int i19 = iArrM45801j[1];
            if (i19 > i13) {
                break;
            }
            iArrM45801j[1] = i19 + 1;
            i18--;
        }
        if (i18 >= 0 && iArrM45801j[1] <= i13) {
            while (i18 >= 0 && c20666b.m66128e(i18, i12) && (i17 = iArrM45801j[0]) <= i13) {
                iArrM45801j[0] = i17 + 1;
                i18--;
            }
            if (iArrM45801j[0] > i13) {
                return Float.NaN;
            }
            int i21 = i11 + 1;
            while (i21 < iM66132l && c20666b.m66128e(i21, i12)) {
                iArrM45801j[2] = iArrM45801j[2] + 1;
                i21++;
            }
            if (i21 == iM66132l) {
                return Float.NaN;
            }
            while (i21 < iM66132l && !c20666b.m66128e(i21, i12) && (i16 = iArrM45801j[3]) < i13) {
                iArrM45801j[3] = i16 + 1;
                i21++;
            }
            if (i21 != iM66132l && iArrM45801j[3] < i13) {
                while (i21 < iM66132l && c20666b.m66128e(i21, i12) && (i15 = iArrM45801j[4]) < i13) {
                    iArrM45801j[4] = i15 + 1;
                    i21++;
                }
                int i22 = iArrM45801j[4];
                if (i22 < i13 && Math.abs(((((iArrM45801j[0] + iArrM45801j[1]) + iArrM45801j[2]) + iArrM45801j[3]) + i22) - i14) * 5 < i14 && m45793h(iArrM45801j)) {
                    return m45792a(iArrM45801j, i21);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: e */
    public final float m45798e(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        C20666b c20666b = this.f37789a;
        int iM66130h = c20666b.m66130h();
        int[] iArrM45801j = m45801j();
        int i18 = i11;
        while (i18 >= 0 && c20666b.m66128e(i12, i18)) {
            iArrM45801j[2] = iArrM45801j[2] + 1;
            i18--;
        }
        if (i18 < 0) {
            return Float.NaN;
        }
        while (i18 >= 0 && !c20666b.m66128e(i12, i18)) {
            int i19 = iArrM45801j[1];
            if (i19 > i13) {
                break;
            }
            iArrM45801j[1] = i19 + 1;
            i18--;
        }
        if (i18 >= 0 && iArrM45801j[1] <= i13) {
            while (i18 >= 0 && c20666b.m66128e(i12, i18) && (i17 = iArrM45801j[0]) <= i13) {
                iArrM45801j[0] = i17 + 1;
                i18--;
            }
            if (iArrM45801j[0] > i13) {
                return Float.NaN;
            }
            int i21 = i11 + 1;
            while (i21 < iM66130h && c20666b.m66128e(i12, i21)) {
                iArrM45801j[2] = iArrM45801j[2] + 1;
                i21++;
            }
            if (i21 == iM66130h) {
                return Float.NaN;
            }
            while (i21 < iM66130h && !c20666b.m66128e(i12, i21) && (i16 = iArrM45801j[3]) < i13) {
                iArrM45801j[3] = i16 + 1;
                i21++;
            }
            if (i21 != iM66130h && iArrM45801j[3] < i13) {
                while (i21 < iM66130h && c20666b.m66128e(i12, i21) && (i15 = iArrM45801j[4]) < i13) {
                    iArrM45801j[4] = i15 + 1;
                    i21++;
                }
                int i22 = iArrM45801j[4];
                if (i22 < i13 && Math.abs(((((iArrM45801j[0] + iArrM45801j[1]) + iArrM45801j[2]) + iArrM45801j[3]) + i22) - i14) * 5 < i14 * 2 && m45793h(iArrM45801j)) {
                    return m45792a(iArrM45801j, i21);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: f */
    public final C12626e m45799f(Map map) throws NotFoundException {
        boolean z11 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int iM66130h = this.f37789a.m66130h();
        int iM66132l = this.f37789a.m66132l();
        int i11 = (iM66130h * 3) / 388;
        if (i11 < 3 || z11) {
            i11 = 3;
        }
        int[] iArr = new int[5];
        int i12 = i11 - 1;
        boolean zM45803l = false;
        while (i12 < iM66130h && !zM45803l) {
            m45795b(iArr);
            int i13 = 0;
            int i14 = 0;
            while (i13 < iM66132l) {
                if (this.f37789a.m66128e(i13, i12)) {
                    if ((i14 & 1) == 1) {
                        i14++;
                    }
                    iArr[i14] = iArr[i14] + 1;
                } else if ((i14 & 1) != 0) {
                    iArr[i14] = iArr[i14] + 1;
                } else if (i14 != 4) {
                    i14++;
                    iArr[i14] = iArr[i14] + 1;
                } else if (m45793h(iArr) && m45802k(iArr, i12, i13)) {
                    if (this.f37791c) {
                        zM45803l = m45803l();
                    } else {
                        int iM45800g = m45800g();
                        int i15 = iArr[2];
                        if (iM45800g > i15) {
                            i12 += (iM45800g - i15) - 2;
                            i13 = iM66132l - 1;
                        }
                    }
                    m45795b(iArr);
                    i11 = 2;
                    i14 = 0;
                } else {
                    m45805n(iArr);
                    i14 = 3;
                }
                i13++;
            }
            if (m45793h(iArr) && m45802k(iArr, i12, iM66132l)) {
                i11 = iArr[0];
                if (this.f37791c) {
                    zM45803l = m45803l();
                }
            }
            i12 += i11;
        }
        C12625d[] c12625dArrM45804m = m45804m();
        AbstractC12602f.m45746e(c12625dArrM45804m);
        return new C12626e(c12625dArrM45804m);
    }

    /* renamed from: g */
    public final int m45800g() {
        if (this.f37790b.size() <= 1) {
            return 0;
        }
        C12625d c12625d = null;
        for (C12625d c12625d2 : this.f37790b) {
            if (c12625d2.m45825h() >= 2) {
                if (c12625d != null) {
                    this.f37791c = true;
                    return ((int) (Math.abs(c12625d.m45747c() - c12625d2.m45747c()) - Math.abs(c12625d.m45748d() - c12625d2.m45748d()))) / 2;
                }
                c12625d = c12625d2;
            }
        }
        return 0;
    }

    /* renamed from: j */
    public final int[] m45801j() {
        m45795b(this.f37792d);
        return this.f37792d;
    }

    /* renamed from: k */
    public final boolean m45802k(int[] iArr, int i11, int i12) {
        int i13 = 0;
        int i14 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iM45792a = (int) m45792a(iArr, i12);
        float fM45798e = m45798e(i11, iM45792a, iArr[2], i14);
        if (!Float.isNaN(fM45798e)) {
            int i15 = (int) fM45798e;
            float fM45797d = m45797d(iM45792a, i15, iArr[2], i14);
            if (!Float.isNaN(fM45797d) && m45796c(i15, (int) fM45797d)) {
                float f11 = i14 / 7.0f;
                while (true) {
                    if (i13 >= this.f37790b.size()) {
                        this.f37790b.add(new C12625d(fM45797d, fM45798e, f11));
                        break;
                    }
                    C12625d c12625d = (C12625d) this.f37790b.get(i13);
                    if (c12625d.m45823f(f11, fM45798e, fM45797d)) {
                        this.f37790b.set(i13, c12625d.m45824g(fM45798e, fM45797d, f11));
                        break;
                    }
                    i13++;
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public final boolean m45803l() {
        int size = this.f37790b.size();
        float fAbs = 0.0f;
        int i11 = 0;
        float fM45826i = 0.0f;
        for (C12625d c12625d : this.f37790b) {
            if (c12625d.m45825h() >= 2) {
                i11++;
                fM45826i += c12625d.m45826i();
            }
        }
        if (i11 < 3) {
            return false;
        }
        float f11 = fM45826i / size;
        Iterator it = this.f37790b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(((C12625d) it.next()).m45826i() - f11);
        }
        return fAbs <= fM45826i * 0.05f;
    }

    /* renamed from: m */
    public final C12625d[] m45804m() throws NotFoundException {
        int size = this.f37790b.size();
        if (size < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        float fM45826i = 0.0f;
        if (size > 3) {
            Iterator it = this.f37790b.iterator();
            float f11 = 0.0f;
            float f12 = 0.0f;
            while (it.hasNext()) {
                float fM45826i2 = ((C12625d) it.next()).m45826i();
                f11 += fM45826i2;
                f12 += fM45826i2 * fM45826i2;
            }
            float f13 = f11 / size;
            float fSqrt = (float) Math.sqrt((f12 / r0) - (f13 * f13));
            Collections.sort(this.f37790b, new FurthestFromAverageComparator(f13));
            float fMax = Math.max(0.2f * f13, fSqrt);
            int i11 = 0;
            while (i11 < this.f37790b.size() && this.f37790b.size() > 3) {
                if (Math.abs(((C12625d) this.f37790b.get(i11)).m45826i() - f13) > fMax) {
                    this.f37790b.remove(i11);
                    i11--;
                }
                i11++;
            }
        }
        if (this.f37790b.size() > 3) {
            Iterator it2 = this.f37790b.iterator();
            while (it2.hasNext()) {
                fM45826i += ((C12625d) it2.next()).m45826i();
            }
            Collections.sort(this.f37790b, new CenterComparator(fM45826i / this.f37790b.size()));
            List list = this.f37790b;
            list.subList(3, list.size()).clear();
        }
        return new C12625d[]{(C12625d) this.f37790b.get(0), (C12625d) this.f37790b.get(1), (C12625d) this.f37790b.get(2)};
    }

    /* renamed from: n */
    public final void m45805n(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }
}
