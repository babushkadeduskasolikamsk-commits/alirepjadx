package com.google.android.material.carousel;

import com.google.android.material.carousel.C10841b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l10.AbstractC18834a;
import p695w2.AbstractC22626a;
import r10.InterfaceC20605b;

/* renamed from: com.google.android.material.carousel.c */
/* loaded from: classes5.dex */
public class C10842c {

    /* renamed from: a */
    public final C10841b f33101a;

    /* renamed from: b */
    public final List f33102b;

    /* renamed from: c */
    public final List f33103c;

    /* renamed from: d */
    public final float[] f33104d;

    /* renamed from: e */
    public final float[] f33105e;

    /* renamed from: f */
    public final float f33106f;

    /* renamed from: g */
    public final float f33107g;

    public C10842c(C10841b c10841b, List list, List list2) {
        this.f33101a = c10841b;
        this.f33102b = Collections.unmodifiableList(list);
        this.f33103c = Collections.unmodifiableList(list2);
        float f11 = ((C10841b) list.get(list.size() - 1)).m38414c().f33095a - c10841b.m38414c().f33095a;
        this.f33106f = f11;
        float f12 = c10841b.m38421j().f33095a - ((C10841b) list2.get(list2.size() - 1)).m38421j().f33095a;
        this.f33107g = f12;
        this.f33104d = m38438m(f11, list, true);
        this.f33105e = m38438m(f12, list2, false);
    }

    /* renamed from: b */
    public static int m38433b(C10841b c10841b, float f11) {
        for (int iM38420i = c10841b.m38420i(); iM38420i < c10841b.m38418g().size(); iM38420i++) {
            if (f11 == ((C10841b.c) c10841b.m38418g().get(iM38420i)).f33097c) {
                return iM38420i;
            }
        }
        return c10841b.m38418g().size() - 1;
    }

    /* renamed from: c */
    public static int m38434c(C10841b c10841b) {
        for (int i11 = 0; i11 < c10841b.m38418g().size(); i11++) {
            if (!((C10841b.c) c10841b.m38418g().get(i11)).f33099e) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static int m38435d(C10841b c10841b, float f11) {
        for (int iM38413b = c10841b.m38413b() - 1; iM38413b >= 0; iM38413b--) {
            if (f11 == ((C10841b.c) c10841b.m38418g().get(iM38413b)).f33097c) {
                return iM38413b;
            }
        }
        return 0;
    }

    /* renamed from: e */
    public static int m38436e(C10841b c10841b) {
        for (int size = c10841b.m38418g().size() - 1; size >= 0; size--) {
            if (!((C10841b.c) c10841b.m38418g().get(size)).f33099e) {
                return size;
            }
        }
        return -1;
    }

    /* renamed from: f */
    public static C10842c m38437f(InterfaceC20605b interfaceC20605b, C10841b c10841b) {
        return new C10842c(c10841b, m38441p(interfaceC20605b, c10841b), m38439n(interfaceC20605b, c10841b));
    }

    /* renamed from: m */
    public static float[] m38438m(float f11, List list, boolean z11) {
        int size = list.size();
        float[] fArr = new float[size];
        int i11 = 1;
        while (i11 < size) {
            int i12 = i11 - 1;
            C10841b c10841b = (C10841b) list.get(i12);
            C10841b c10841b2 = (C10841b) list.get(i11);
            fArr[i11] = i11 == size + (-1) ? 1.0f : fArr[i12] + ((z11 ? c10841b2.m38414c().f33095a - c10841b.m38414c().f33095a : c10841b.m38421j().f33095a - c10841b2.m38421j().f33095a) / f11);
            i11++;
        }
        return fArr;
    }

    /* renamed from: n */
    public static List m38439n(InterfaceC20605b interfaceC20605b, C10841b c10841b) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c10841b);
        int iM38436e = m38436e(c10841b);
        if (!m38443r(interfaceC20605b, c10841b) && iM38436e != -1) {
            int iM38420i = iM38436e - c10841b.m38420i();
            float fMo38371a = interfaceC20605b.mo38380h() ? interfaceC20605b.mo38371a() : interfaceC20605b.mo38373b();
            float f11 = c10841b.m38414c().f33096b - (c10841b.m38414c().f33098d / 2.0f);
            float f12 = 0.0f;
            if (iM38420i <= 0 && c10841b.m38419h().f33100f > 0.0f) {
                arrayList.add(m38446u(c10841b, f11 - c10841b.m38419h().f33100f, fMo38371a));
                return arrayList;
            }
            int i11 = 0;
            while (i11 < iM38420i) {
                C10841b c10841b2 = (C10841b) arrayList.get(arrayList.size() - 1);
                int i12 = iM38436e - i11;
                float f13 = f12 + ((C10841b.c) c10841b.m38418g().get(i12)).f33100f;
                int i13 = i12 + 1;
                arrayList.add(m38445t(c10841b2, iM38436e, i13 < c10841b.m38418g().size() ? m38435d(c10841b2, ((C10841b.c) c10841b.m38418g().get(i13)).f33097c) + 1 : 0, f11 - f13, c10841b.m38413b() + i11 + 1, c10841b.m38420i() + i11 + 1, fMo38371a));
                i11++;
                f12 = f13;
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public static float[] m38440o(List list, float f11, float[] fArr) {
        int size = list.size();
        float f12 = fArr[0];
        int i11 = 1;
        while (i11 < size) {
            float f13 = fArr[i11];
            if (f11 <= f13) {
                return new float[]{AbstractC18834a.m60535b(0.0f, 1.0f, f12, f13, f11), i11 - 1, i11};
            }
            i11++;
            f12 = f13;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    /* renamed from: p */
    public static List m38441p(InterfaceC20605b interfaceC20605b, C10841b c10841b) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c10841b);
        int iM38434c = m38434c(c10841b);
        if (!m38442q(c10841b) && iM38434c != -1) {
            int iM38413b = c10841b.m38413b() - iM38434c;
            float fMo38371a = interfaceC20605b.mo38380h() ? interfaceC20605b.mo38371a() : interfaceC20605b.mo38373b();
            float f11 = c10841b.m38414c().f33096b - (c10841b.m38414c().f33098d / 2.0f);
            float f12 = 0.0f;
            if (iM38413b <= 0 && c10841b.m38412a().f33100f > 0.0f) {
                arrayList.add(m38446u(c10841b, f11 + c10841b.m38412a().f33100f, fMo38371a));
                return arrayList;
            }
            int i11 = 0;
            while (i11 < iM38413b) {
                C10841b c10841b2 = (C10841b) arrayList.get(arrayList.size() - 1);
                int i12 = iM38434c + i11;
                int size = c10841b.m38418g().size() - 1;
                float f13 = f12 + ((C10841b.c) c10841b.m38418g().get(i12)).f33100f;
                int i13 = i12 - 1;
                if (i13 >= 0) {
                    size = m38433b(c10841b2, ((C10841b.c) c10841b.m38418g().get(i13)).f33097c) - 1;
                }
                arrayList.add(m38445t(c10841b2, iM38434c, size, f11 + f13, (c10841b.m38413b() - i11) - 1, (c10841b.m38420i() - i11) - 1, fMo38371a));
                i11++;
                f12 = f13;
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    public static boolean m38442q(C10841b c10841b) {
        return c10841b.m38412a().f33096b - (c10841b.m38412a().f33098d / 2.0f) >= 0.0f && c10841b.m38412a() == c10841b.m38415d();
    }

    /* renamed from: r */
    public static boolean m38443r(InterfaceC20605b interfaceC20605b, C10841b c10841b) {
        int iMo38373b = interfaceC20605b.mo38373b();
        if (interfaceC20605b.mo38380h()) {
            iMo38373b = interfaceC20605b.mo38371a();
        }
        return c10841b.m38419h().f33096b + (c10841b.m38419h().f33098d / 2.0f) <= ((float) iMo38373b) && c10841b.m38419h() == c10841b.m38422k();
    }

    /* renamed from: s */
    public static C10841b m38444s(List list, float f11, float[] fArr) {
        float[] fArrM38440o = m38440o(list, f11, fArr);
        return C10841b.m38410l((C10841b) list.get((int) fArrM38440o[1]), (C10841b) list.get((int) fArrM38440o[2]), fArrM38440o[0]);
    }

    /* renamed from: t */
    public static C10841b m38445t(C10841b c10841b, int i11, int i12, float f11, int i13, int i14, float f12) {
        ArrayList arrayList = new ArrayList(c10841b.m38418g());
        arrayList.add(i12, (C10841b.c) arrayList.remove(i11));
        C10841b.b bVar = new C10841b.b(c10841b.m38417f(), f12);
        int i15 = 0;
        while (i15 < arrayList.size()) {
            C10841b.c cVar = (C10841b.c) arrayList.get(i15);
            float f13 = cVar.f33098d;
            bVar.m38428e(f11 + (f13 / 2.0f), cVar.f33097c, f13, i15 >= i13 && i15 <= i14, cVar.f33099e, cVar.f33100f);
            f11 += cVar.f33098d;
            i15++;
        }
        return bVar.m38431h();
    }

    /* renamed from: u */
    public static C10841b m38446u(C10841b c10841b, float f11, float f12) {
        return m38445t(c10841b, 0, 0, f11, c10841b.m38413b(), c10841b.m38420i(), f12);
    }

    /* renamed from: a */
    public final C10841b m38447a(List list, float f11, float[] fArr) {
        float[] fArrM38440o = m38440o(list, f11, fArr);
        return fArrM38440o[0] > 0.5f ? (C10841b) list.get((int) fArrM38440o[2]) : (C10841b) list.get((int) fArrM38440o[1]);
    }

    /* renamed from: g */
    public C10841b m38448g() {
        return this.f33101a;
    }

    /* renamed from: h */
    public C10841b m38449h() {
        return (C10841b) this.f33103c.get(r0.size() - 1);
    }

    /* renamed from: i */
    public Map m38450i(int i11, int i12, int i13, boolean z11) {
        float fM38417f = this.f33101a.m38417f();
        HashMap map = new HashMap();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i14 >= i11) {
                break;
            }
            int i16 = z11 ? (i11 - i14) - 1 : i14;
            if (i16 * fM38417f * (z11 ? -1 : 1) > i13 - this.f33107g || i14 >= i11 - this.f33103c.size()) {
                Integer numValueOf = Integer.valueOf(i16);
                List list = this.f33103c;
                map.put(numValueOf, (C10841b) list.get(AbstractC22626a.m72048c(i15, 0, list.size() - 1)));
                i15++;
            }
            i14++;
        }
        int i17 = 0;
        for (int i18 = i11 - 1; i18 >= 0; i18--) {
            int i19 = z11 ? (i11 - i18) - 1 : i18;
            if (i19 * fM38417f * (z11 ? -1 : 1) < i12 + this.f33106f || i18 < this.f33102b.size()) {
                Integer numValueOf2 = Integer.valueOf(i19);
                List list2 = this.f33102b;
                map.put(numValueOf2, (C10841b) list2.get(AbstractC22626a.m72048c(i17, 0, list2.size() - 1)));
                i17++;
            }
        }
        return map;
    }

    /* renamed from: j */
    public C10841b m38451j(float f11, float f12, float f13) {
        return m38452k(f11, f12, f13, false);
    }

    /* renamed from: k */
    public C10841b m38452k(float f11, float f12, float f13, boolean z11) {
        float fM60535b;
        List list;
        float[] fArr;
        float f14 = this.f33106f + f12;
        float f15 = f13 - this.f33107g;
        if (f11 < f14) {
            fM60535b = AbstractC18834a.m60535b(1.0f, 0.0f, f12, f14, f11);
            list = this.f33102b;
            fArr = this.f33104d;
        } else {
            if (f11 <= f15) {
                return this.f33101a;
            }
            fM60535b = AbstractC18834a.m60535b(0.0f, 1.0f, f15, f13, f11);
            list = this.f33103c;
            fArr = this.f33105e;
        }
        return z11 ? m38447a(list, fM60535b, fArr) : m38444s(list, fM60535b, fArr);
    }

    /* renamed from: l */
    public C10841b m38453l() {
        return (C10841b) this.f33102b.get(r0.size() - 1);
    }
}
