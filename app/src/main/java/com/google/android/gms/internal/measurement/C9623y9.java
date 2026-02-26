package com.google.android.gms.internal.measurement;

import android.support.v4.media.AbstractC0272a;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.y9 */
/* loaded from: classes5.dex */
public final class C9623y9 implements InterfaceC9494qc {

    /* renamed from: a */
    public final AbstractC9607x9 f29472a;

    public C9623y9(AbstractC9607x9 abstractC9607x9) {
        Charset charset = AbstractC9576va.f29355a;
        this.f29472a = abstractC9607x9;
        abstractC9607x9.f29381a = this;
    }

    /* renamed from: L */
    public static C9623y9 m36193L(AbstractC9607x9 abstractC9607x9) {
        C9623y9 c9623y9 = abstractC9607x9.f29381a;
        return c9623y9 != null ? c9623y9 : new C9623y9(abstractC9607x9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: A */
    public final void mo35433A(int i11, List list, boolean z11) {
        if (list instanceof AbstractC9639z9) {
            AbstractC0272a.m854a(list);
            if (!z11) {
                throw null;
            }
            this.f29472a.mo36113i(i11, 2);
            throw null;
        }
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f29472a.mo36118n(i11, Double.doubleToRawLongBits(((Double) list.get(i12)).doubleValue()));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x9 = this.f29472a;
        abstractC9607x9.mo36113i(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Double) list.get(i14)).getClass();
            i13 += 8;
        }
        abstractC9607x9.mo36128x(i13);
        while (i12 < list.size()) {
            abstractC9607x9.mo36108A(Double.doubleToRawLongBits(((Double) list.get(i12)).doubleValue()));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: B */
    public final void mo35434B(int i11, List list) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f29472a.mo36121q(i11, (zzlg) list.get(i12));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: C */
    public final void mo35435C(int i11, List list, boolean z11) {
        if (list instanceof AbstractC9357ia) {
            AbstractC0272a.m854a(list);
            if (!z11) {
                throw null;
            }
            this.f29472a.mo36113i(i11, 2);
            throw null;
        }
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f29472a.mo36116l(i11, Float.floatToRawIntBits(((Float) list.get(i12)).floatValue()));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x9 = this.f29472a;
        abstractC9607x9.mo36113i(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Float) list.get(i14)).getClass();
            i13 += 4;
        }
        abstractC9607x9.mo36128x(i13);
        while (i12 < list.size()) {
            abstractC9607x9.mo36129y(Float.floatToRawIntBits(((Float) list.get(i12)).floatValue()));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: D */
    public final void mo35436D(int i11, int i12) {
        this.f29472a.mo36115k(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: E */
    public final void mo35437E(int i11, List list) {
        int i12 = 0;
        if (!(list instanceof InterfaceC9592wa)) {
            while (i12 < list.size()) {
                this.f29472a.mo36120p(i11, (String) list.get(i12));
                i12++;
            }
            return;
        }
        InterfaceC9592wa interfaceC9592wa = (InterfaceC9592wa) list;
        while (i12 < list.size()) {
            Object objM36131c = interfaceC9592wa.m36131c();
            if (objM36131c instanceof String) {
                this.f29472a.mo36120p(i11, (String) objM36131c);
            } else {
                this.f29472a.mo36121q(i11, (zzlg) objM36131c);
            }
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: F */
    public final void mo35438F(int i11, int i12) {
        this.f29472a.mo36115k(i11, (i12 >> 31) ^ (i12 + i12));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: G */
    public final void mo35439G(int i11, List list, boolean z11) {
        if (list instanceof AbstractC9440n9) {
            AbstractC0272a.m854a(list);
            if (!z11) {
                throw null;
            }
            this.f29472a.mo36113i(i11, 2);
            throw null;
        }
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f29472a.mo36119o(i11, ((Boolean) list.get(i12)).booleanValue());
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x9 = this.f29472a;
        abstractC9607x9.mo36113i(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Boolean) list.get(i14)).getClass();
            i13++;
        }
        abstractC9607x9.mo36128x(i13);
        while (i12 < list.size()) {
            abstractC9607x9.mo36126v(((Boolean) list.get(i12)).booleanValue() ? (byte) 1 : (byte) 0);
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: H */
    public final void mo35440H(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9475pa)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f29472a.mo36116l(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Integer) list.get(i14)).getClass();
                i13 += 4;
            }
            abstractC9607x9.mo36128x(i13);
            while (i12 < list.size()) {
                abstractC9607x9.mo36129y(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C9475pa c9475pa = (C9475pa) list;
        if (!z11) {
            while (i12 < c9475pa.size()) {
                this.f29472a.mo36116l(i11, c9475pa.m35402f(i12));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x92 = this.f29472a;
        abstractC9607x92.mo36113i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < c9475pa.size(); i16++) {
            c9475pa.m35402f(i16);
            i15 += 4;
        }
        abstractC9607x92.mo36128x(i15);
        while (i12 < c9475pa.size()) {
            abstractC9607x92.mo36129y(c9475pa.m35402f(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: I */
    public final void mo35441I(int i11, boolean z11) {
        this.f29472a.mo36119o(i11, z11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: J */
    public final void mo35442J(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9475pa)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f29472a.mo36114j(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            int iM36161a = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM36161a += AbstractC9607x9.m36161a(((Integer) list.get(i13)).intValue());
            }
            abstractC9607x9.mo36128x(iM36161a);
            while (i12 < list.size()) {
                abstractC9607x9.mo36127w(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C9475pa c9475pa = (C9475pa) list;
        if (!z11) {
            while (i12 < c9475pa.size()) {
                this.f29472a.mo36114j(i11, c9475pa.m35402f(i12));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x92 = this.f29472a;
        abstractC9607x92.mo36113i(i11, 2);
        int iM36161a2 = 0;
        for (int i14 = 0; i14 < c9475pa.size(); i14++) {
            iM36161a2 += AbstractC9607x9.m36161a(c9475pa.m35402f(i14));
        }
        abstractC9607x92.mo36128x(iM36161a2);
        while (i12 < c9475pa.size()) {
            abstractC9607x92.mo36127w(c9475pa.m35402f(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: K */
    public final void mo35443K(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9475pa)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f29472a.mo36114j(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            int iM36161a = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM36161a += AbstractC9607x9.m36161a(((Integer) list.get(i13)).intValue());
            }
            abstractC9607x9.mo36128x(iM36161a);
            while (i12 < list.size()) {
                abstractC9607x9.mo36127w(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C9475pa c9475pa = (C9475pa) list;
        if (!z11) {
            while (i12 < c9475pa.size()) {
                this.f29472a.mo36114j(i11, c9475pa.m35402f(i12));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x92 = this.f29472a;
        abstractC9607x92.mo36113i(i11, 2);
        int iM36161a2 = 0;
        for (int i14 = 0; i14 < c9475pa.size(); i14++) {
            iM36161a2 += AbstractC9607x9.m36161a(c9475pa.m35402f(i14));
        }
        abstractC9607x92.mo36128x(iM36161a2);
        while (i12 < c9475pa.size()) {
            abstractC9607x92.mo36127w(c9475pa.m35402f(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: a */
    public final void mo35444a(int i11, Object obj, InterfaceC9593wb interfaceC9593wb) {
        this.f29472a.mo36124t(i11, (InterfaceC9408lb) obj, interfaceC9593wb);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: b */
    public final void mo35445b(int i11, int i12) {
        this.f29472a.mo36116l(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: c */
    public final void mo35446c(int i11, Object obj, InterfaceC9593wb interfaceC9593wb) {
        AbstractC9607x9 abstractC9607x9 = this.f29472a;
        abstractC9607x9.mo36113i(i11, 3);
        interfaceC9593wb.mo35374f((InterfaceC9408lb) obj, abstractC9607x9.f29381a);
        abstractC9607x9.mo36113i(i11, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: d */
    public final void mo35447d(int i11, long j11) {
        this.f29472a.mo36117m(i11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: e */
    public final void mo35448e(int i11, long j11) {
        this.f29472a.mo36117m(i11, (j11 >> 63) ^ (j11 + j11));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: f */
    public final void mo35449f(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9640za)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f29472a.mo36118n(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Long) list.get(i14)).getClass();
                i13 += 8;
            }
            abstractC9607x9.mo36128x(i13);
            while (i12 < list.size()) {
                abstractC9607x9.mo36108A(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        C9640za c9640za = (C9640za) list;
        if (!z11) {
            while (i12 < c9640za.size()) {
                this.f29472a.mo36118n(i11, c9640za.mo35605c0(i12));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x92 = this.f29472a;
        abstractC9607x92.mo36113i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < c9640za.size(); i16++) {
            c9640za.mo35605c0(i16);
            i15 += 8;
        }
        abstractC9607x92.mo36128x(i15);
        while (i12 < c9640za.size()) {
            abstractC9607x92.mo36108A(c9640za.mo35605c0(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: g */
    public final void mo35450g(int i11) {
        this.f29472a.mo36113i(i11, 3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: h */
    public final void mo35451h(int i11) {
        this.f29472a.mo36113i(i11, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: i */
    public final void mo35452i(int i11, String str) {
        this.f29472a.mo36120p(i11, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: j */
    public final void mo35453j(int i11, double d11) {
        this.f29472a.mo36118n(i11, Double.doubleToRawLongBits(d11));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: k */
    public final void mo35454k(int i11, C9290eb c9290eb, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            abstractC9607x9.mo36128x(C9307fb.m34939c(c9290eb, entry.getKey(), entry.getValue()));
            C9307fb.m34938b(abstractC9607x9, c9290eb, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: l */
    public final void mo35455l(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9640za)) {
            if (!z11) {
                while (i12 < list.size()) {
                    AbstractC9607x9 abstractC9607x9 = this.f29472a;
                    long jLongValue = ((Long) list.get(i12)).longValue();
                    abstractC9607x9.mo36117m(i11, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x92 = this.f29472a;
            abstractC9607x92.mo36113i(i11, 2);
            int iM36161a = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                long jLongValue2 = ((Long) list.get(i13)).longValue();
                iM36161a += AbstractC9607x9.m36161a((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            abstractC9607x92.mo36128x(iM36161a);
            while (i12 < list.size()) {
                long jLongValue3 = ((Long) list.get(i12)).longValue();
                abstractC9607x92.mo36130z((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i12++;
            }
            return;
        }
        C9640za c9640za = (C9640za) list;
        if (!z11) {
            while (i12 < c9640za.size()) {
                AbstractC9607x9 abstractC9607x93 = this.f29472a;
                long jMo35605c0 = c9640za.mo35605c0(i12);
                abstractC9607x93.mo36117m(i11, (jMo35605c0 >> 63) ^ (jMo35605c0 + jMo35605c0));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x94 = this.f29472a;
        abstractC9607x94.mo36113i(i11, 2);
        int iM36161a2 = 0;
        for (int i14 = 0; i14 < c9640za.size(); i14++) {
            long jMo35605c02 = c9640za.mo35605c0(i14);
            iM36161a2 += AbstractC9607x9.m36161a((jMo35605c02 >> 63) ^ (jMo35605c02 + jMo35605c02));
        }
        abstractC9607x94.mo36128x(iM36161a2);
        while (i12 < c9640za.size()) {
            long jMo35605c03 = c9640za.mo35605c0(i12);
            abstractC9607x94.mo36130z((jMo35605c03 >> 63) ^ (jMo35605c03 + jMo35605c03));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: m */
    public final void mo35456m(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9475pa)) {
            if (!z11) {
                while (i12 < list.size()) {
                    AbstractC9607x9 abstractC9607x9 = this.f29472a;
                    int iIntValue = ((Integer) list.get(i12)).intValue();
                    abstractC9607x9.mo36115k(i11, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x92 = this.f29472a;
            abstractC9607x92.mo36113i(i11, 2);
            int iM36160E = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                int iIntValue2 = ((Integer) list.get(i13)).intValue();
                iM36160E += AbstractC9607x9.m36160E((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            abstractC9607x92.mo36128x(iM36160E);
            while (i12 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i12)).intValue();
                abstractC9607x92.mo36128x((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i12++;
            }
            return;
        }
        C9475pa c9475pa = (C9475pa) list;
        if (!z11) {
            while (i12 < c9475pa.size()) {
                AbstractC9607x9 abstractC9607x93 = this.f29472a;
                int iM35402f = c9475pa.m35402f(i12);
                abstractC9607x93.mo36115k(i11, (iM35402f >> 31) ^ (iM35402f + iM35402f));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x94 = this.f29472a;
        abstractC9607x94.mo36113i(i11, 2);
        int iM36160E2 = 0;
        for (int i14 = 0; i14 < c9475pa.size(); i14++) {
            int iM35402f2 = c9475pa.m35402f(i14);
            iM36160E2 += AbstractC9607x9.m36160E((iM35402f2 >> 31) ^ (iM35402f2 + iM35402f2));
        }
        abstractC9607x94.mo36128x(iM36160E2);
        while (i12 < c9475pa.size()) {
            int iM35402f3 = c9475pa.m35402f(i12);
            abstractC9607x94.mo36128x((iM35402f3 >> 31) ^ (iM35402f3 + iM35402f3));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: n */
    public final void mo35457n(int i11, int i12) {
        this.f29472a.mo36114j(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: o */
    public final void mo35458o(int i11, long j11) {
        this.f29472a.mo36118n(i11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: p */
    public final void mo35459p(int i11, float f11) {
        this.f29472a.mo36116l(i11, Float.floatToRawIntBits(f11));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: q */
    public final void mo35460q(int i11, long j11) {
        this.f29472a.mo36118n(i11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: r */
    public final void mo35461r(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9640za)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f29472a.mo36117m(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            int iM36161a = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM36161a += AbstractC9607x9.m36161a(((Long) list.get(i13)).longValue());
            }
            abstractC9607x9.mo36128x(iM36161a);
            while (i12 < list.size()) {
                abstractC9607x9.mo36130z(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        C9640za c9640za = (C9640za) list;
        if (!z11) {
            while (i12 < c9640za.size()) {
                this.f29472a.mo36117m(i11, c9640za.mo35605c0(i12));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x92 = this.f29472a;
        abstractC9607x92.mo36113i(i11, 2);
        int iM36161a2 = 0;
        for (int i14 = 0; i14 < c9640za.size(); i14++) {
            iM36161a2 += AbstractC9607x9.m36161a(c9640za.mo35605c0(i14));
        }
        abstractC9607x92.mo36128x(iM36161a2);
        while (i12 < c9640za.size()) {
            abstractC9607x92.mo36130z(c9640za.mo35605c0(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: s */
    public final void mo35462s(int i11, zzlg zzlgVar) {
        this.f29472a.mo36121q(i11, zzlgVar);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: t */
    public final void mo35463t(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9640za)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f29472a.mo36117m(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            int iM36161a = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM36161a += AbstractC9607x9.m36161a(((Long) list.get(i13)).longValue());
            }
            abstractC9607x9.mo36128x(iM36161a);
            while (i12 < list.size()) {
                abstractC9607x9.mo36130z(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        C9640za c9640za = (C9640za) list;
        if (!z11) {
            while (i12 < c9640za.size()) {
                this.f29472a.mo36117m(i11, c9640za.mo35605c0(i12));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x92 = this.f29472a;
        abstractC9607x92.mo36113i(i11, 2);
        int iM36161a2 = 0;
        for (int i14 = 0; i14 < c9640za.size(); i14++) {
            iM36161a2 += AbstractC9607x9.m36161a(c9640za.mo35605c0(i14));
        }
        abstractC9607x92.mo36128x(iM36161a2);
        while (i12 < c9640za.size()) {
            abstractC9607x92.mo36130z(c9640za.mo35605c0(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: u */
    public final void mo35464u(int i11, int i12) {
        this.f29472a.mo36116l(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: v */
    public final void mo35465v(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9475pa)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f29472a.mo36116l(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Integer) list.get(i14)).getClass();
                i13 += 4;
            }
            abstractC9607x9.mo36128x(i13);
            while (i12 < list.size()) {
                abstractC9607x9.mo36129y(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C9475pa c9475pa = (C9475pa) list;
        if (!z11) {
            while (i12 < c9475pa.size()) {
                this.f29472a.mo36116l(i11, c9475pa.m35402f(i12));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x92 = this.f29472a;
        abstractC9607x92.mo36113i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < c9475pa.size(); i16++) {
            c9475pa.m35402f(i16);
            i15 += 4;
        }
        abstractC9607x92.mo36128x(i15);
        while (i12 < c9475pa.size()) {
            abstractC9607x92.mo36129y(c9475pa.m35402f(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: w */
    public final void mo35466w(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9640za)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f29472a.mo36118n(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Long) list.get(i14)).getClass();
                i13 += 8;
            }
            abstractC9607x9.mo36128x(i13);
            while (i12 < list.size()) {
                abstractC9607x9.mo36108A(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        C9640za c9640za = (C9640za) list;
        if (!z11) {
            while (i12 < c9640za.size()) {
                this.f29472a.mo36118n(i11, c9640za.mo35605c0(i12));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x92 = this.f29472a;
        abstractC9607x92.mo36113i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < c9640za.size(); i16++) {
            c9640za.mo35605c0(i16);
            i15 += 8;
        }
        abstractC9607x92.mo36128x(i15);
        while (i12 < c9640za.size()) {
            abstractC9607x92.mo36108A(c9640za.mo35605c0(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: x */
    public final void mo35467x(int i11, long j11) {
        this.f29472a.mo36117m(i11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: y */
    public final void mo35468y(int i11, int i12) {
        this.f29472a.mo36114j(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9494qc
    /* renamed from: z */
    public final void mo35469z(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!(list instanceof C9475pa)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f29472a.mo36115k(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            AbstractC9607x9 abstractC9607x9 = this.f29472a;
            abstractC9607x9.mo36113i(i11, 2);
            int iM36160E = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM36160E += AbstractC9607x9.m36160E(((Integer) list.get(i13)).intValue());
            }
            abstractC9607x9.mo36128x(iM36160E);
            while (i12 < list.size()) {
                abstractC9607x9.mo36128x(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C9475pa c9475pa = (C9475pa) list;
        if (!z11) {
            while (i12 < c9475pa.size()) {
                this.f29472a.mo36115k(i11, c9475pa.m35402f(i12));
                i12++;
            }
            return;
        }
        AbstractC9607x9 abstractC9607x92 = this.f29472a;
        abstractC9607x92.mo36113i(i11, 2);
        int iM36160E2 = 0;
        for (int i14 = 0; i14 < c9475pa.size(); i14++) {
            iM36160E2 += AbstractC9607x9.m36160E(c9475pa.m35402f(i14));
        }
        abstractC9607x92.mo36128x(iM36160E2);
        while (i12 < c9475pa.size()) {
            abstractC9607x92.mo36128x(c9475pa.m35402f(i12));
            i12++;
        }
    }
}
