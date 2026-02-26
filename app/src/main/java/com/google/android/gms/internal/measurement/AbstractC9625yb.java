package com.google.android.gms.internal.measurement;

import android.support.v4.media.AbstractC0272a;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.yb */
/* loaded from: classes5.dex */
public abstract class AbstractC9625yb {

    /* renamed from: a */
    public static final AbstractC9325gc f29474a;

    static {
        C9544tb c9544tb = C9544tb.f29327c;
        f29474a = new C9359ic();
    }

    /* renamed from: A */
    public static int m36195A(List list) {
        return list.size() * 4;
    }

    /* renamed from: B */
    public static int m36196B(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC9607x9.m36160E(i11 << 3) + 4);
    }

    /* renamed from: C */
    public static int m36197C(List list) {
        return list.size() * 8;
    }

    /* renamed from: D */
    public static int m36198D(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC9607x9.m36160E(i11 << 3) + 8);
    }

    /* renamed from: E */
    public static int m36199E(int i11, Object obj, InterfaceC9593wb interfaceC9593wb) {
        return AbstractC9607x9.m36160E(i11 << 3) + AbstractC9607x9.m36164d((InterfaceC9408lb) obj, interfaceC9593wb);
    }

    /* renamed from: a */
    public static AbstractC9325gc m36200a() {
        return f29474a;
    }

    /* renamed from: b */
    public static boolean m36201b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: c */
    public static void m36202c(AbstractC9272da abstractC9272da, Object obj, Object obj2) {
        AbstractC0272a.m854a(obj2);
        throw null;
    }

    /* renamed from: d */
    public static void m36203d(AbstractC9325gc abstractC9325gc, Object obj, Object obj2) {
        AbstractC9458oa abstractC9458oa = (AbstractC9458oa) obj;
        C9342hc c9342hcM35003c = abstractC9458oa.zzc;
        C9342hc c9342hc = ((AbstractC9458oa) obj2).zzc;
        if (!C9342hc.m35001a().equals(c9342hc)) {
            if (C9342hc.m35001a().equals(c9342hcM35003c)) {
                c9342hcM35003c = C9342hc.m35003c(c9342hcM35003c, c9342hc);
            } else {
                c9342hcM35003c.m35011k(c9342hc);
            }
        }
        abstractC9458oa.zzc = c9342hcM35003c;
    }

    /* renamed from: e */
    public static Object m36204e(Object obj, int i11, int i12, Object obj2, AbstractC9325gc abstractC9325gc) {
        if (obj2 == null) {
            obj2 = abstractC9325gc.mo34961a(obj);
        }
        ((C9342hc) obj2).m35010j(i11 << 3, Long.valueOf(i12));
        return obj2;
    }

    /* renamed from: f */
    public static void m36205f(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35433A(i11, list, z11);
    }

    /* renamed from: g */
    public static void m36206g(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35435C(i11, list, z11);
    }

    /* renamed from: h */
    public static void m36207h(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35463t(i11, list, z11);
    }

    /* renamed from: i */
    public static void m36208i(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35461r(i11, list, z11);
    }

    /* renamed from: j */
    public static void m36209j(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35455l(i11, list, z11);
    }

    /* renamed from: k */
    public static void m36210k(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35449f(i11, list, z11);
    }

    /* renamed from: l */
    public static void m36211l(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35466w(i11, list, z11);
    }

    /* renamed from: m */
    public static void m36212m(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35443K(i11, list, z11);
    }

    /* renamed from: n */
    public static void m36213n(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35469z(i11, list, z11);
    }

    /* renamed from: o */
    public static void m36214o(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35456m(i11, list, z11);
    }

    /* renamed from: p */
    public static void m36215p(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35440H(i11, list, z11);
    }

    /* renamed from: q */
    public static void m36216q(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35465v(i11, list, z11);
    }

    /* renamed from: r */
    public static void m36217r(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35442J(i11, list, z11);
    }

    /* renamed from: s */
    public static void m36218s(int i11, List list, InterfaceC9494qc interfaceC9494qc, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC9494qc.mo35439G(i11, list, z11);
    }

    /* renamed from: t */
    public static int m36219t(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9640za)) {
            int iM36161a = 0;
            while (i11 < size) {
                iM36161a += AbstractC9607x9.m36161a(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM36161a;
        }
        C9640za c9640za = (C9640za) list;
        int iM36161a2 = 0;
        while (i11 < size) {
            iM36161a2 += AbstractC9607x9.m36161a(c9640za.mo35605c0(i11));
            i11++;
        }
        return iM36161a2;
    }

    /* renamed from: u */
    public static int m36220u(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9640za)) {
            int iM36161a = 0;
            while (i11 < size) {
                iM36161a += AbstractC9607x9.m36161a(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM36161a;
        }
        C9640za c9640za = (C9640za) list;
        int iM36161a2 = 0;
        while (i11 < size) {
            iM36161a2 += AbstractC9607x9.m36161a(c9640za.mo35605c0(i11));
            i11++;
        }
        return iM36161a2;
    }

    /* renamed from: v */
    public static int m36221v(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9640za)) {
            int iM36161a = 0;
            while (i11 < size) {
                long jLongValue = ((Long) list.get(i11)).longValue();
                iM36161a += AbstractC9607x9.m36161a((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i11++;
            }
            return iM36161a;
        }
        C9640za c9640za = (C9640za) list;
        int iM36161a2 = 0;
        while (i11 < size) {
            long jMo35605c0 = c9640za.mo35605c0(i11);
            iM36161a2 += AbstractC9607x9.m36161a((jMo35605c0 >> 63) ^ (jMo35605c0 + jMo35605c0));
            i11++;
        }
        return iM36161a2;
    }

    /* renamed from: w */
    public static int m36222w(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9475pa)) {
            int iM36161a = 0;
            while (i11 < size) {
                iM36161a += AbstractC9607x9.m36161a(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM36161a;
        }
        C9475pa c9475pa = (C9475pa) list;
        int iM36161a2 = 0;
        while (i11 < size) {
            iM36161a2 += AbstractC9607x9.m36161a(c9475pa.m35402f(i11));
            i11++;
        }
        return iM36161a2;
    }

    /* renamed from: x */
    public static int m36223x(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9475pa)) {
            int iM36161a = 0;
            while (i11 < size) {
                iM36161a += AbstractC9607x9.m36161a(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM36161a;
        }
        C9475pa c9475pa = (C9475pa) list;
        int iM36161a2 = 0;
        while (i11 < size) {
            iM36161a2 += AbstractC9607x9.m36161a(c9475pa.m35402f(i11));
            i11++;
        }
        return iM36161a2;
    }

    /* renamed from: y */
    public static int m36224y(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9475pa)) {
            int iM36160E = 0;
            while (i11 < size) {
                iM36160E += AbstractC9607x9.m36160E(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM36160E;
        }
        C9475pa c9475pa = (C9475pa) list;
        int iM36160E2 = 0;
        while (i11 < size) {
            iM36160E2 += AbstractC9607x9.m36160E(c9475pa.m35402f(i11));
            i11++;
        }
        return iM36160E2;
    }

    /* renamed from: z */
    public static int m36225z(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9475pa)) {
            int iM36160E = 0;
            while (i11 < size) {
                int iIntValue = ((Integer) list.get(i11)).intValue();
                iM36160E += AbstractC9607x9.m36160E((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i11++;
            }
            return iM36160E;
        }
        C9475pa c9475pa = (C9475pa) list;
        int iM36160E2 = 0;
        while (i11 < size) {
            int iM35402f = c9475pa.m35402f(i11);
            iM36160E2 += AbstractC9607x9.m36160E((iM35402f >> 31) ^ (iM35402f + iM35402f));
            i11++;
        }
        return iM36160E2;
    }
}
