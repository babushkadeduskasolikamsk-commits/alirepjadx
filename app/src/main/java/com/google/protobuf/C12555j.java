package com.google.protobuf;

import com.google.protobuf.C12544f0;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.protobuf.j */
/* loaded from: classes.dex */
public final class C12555j implements Writer {

    /* renamed from: a */
    public final CodedOutputStream f37665a;

    /* renamed from: com.google.protobuf.j$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37666a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f37666a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37666a[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37666a[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37666a[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37666a[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37666a[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37666a[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37666a[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37666a[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f37666a[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f37666a[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f37666a[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public C12555j(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) AbstractC12579v.m45708b(codedOutputStream, "output");
        this.f37665a = codedOutputStream2;
        codedOutputStream2.f37489a = this;
    }

    /* renamed from: P */
    public static C12555j m45562P(CodedOutputStream codedOutputStream) {
        C12555j c12555j = codedOutputStream.f37489a;
        return c12555j != null ? c12555j : new C12555j(codedOutputStream);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: A */
    public void mo45153A(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.mo45002c0(i11, ((Boolean) list.get(i12)).booleanValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44957f = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44957f += CodedOutputStream.m44957f(((Boolean) list.get(i13)).booleanValue());
        }
        this.f37665a.mo44994Q0(iM44957f);
        while (i12 < list.size()) {
            this.f37665a.m45004d0(((Boolean) list.get(i12)).booleanValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: B */
    public void mo45154B(int i11, float f11) {
        this.f37665a.m45017q0(i11, f11);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: C */
    public void mo45155C(int i11) {
        this.f37665a.mo44992O0(i11, 4);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: D */
    public void mo45156D(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.m44986I0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44941K = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44941K += CodedOutputStream.m44941K(((Integer) list.get(i13)).intValue());
        }
        this.f37665a.mo44994Q0(iM44941K);
        while (i12 < list.size()) {
            this.f37665a.m44987J0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: E */
    public void mo45157E(int i11, int i12) {
        this.f37665a.m45011k0(i11, i12);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: F */
    public void mo45158F(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.m45025y0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44977z = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44977z += CodedOutputStream.m44977z(((Long) list.get(i13)).longValue());
        }
        this.f37665a.mo44994Q0(iM44977z);
        while (i12 < list.size()) {
            this.f37665a.m45026z0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: G */
    public void mo45159G(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.m45009i0(i11, ((Double) list.get(i12)).doubleValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44962k = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44962k += CodedOutputStream.m44962k(((Double) list.get(i13)).doubleValue());
        }
        this.f37665a.mo44994Q0(iM44962k);
        while (i12 < list.size()) {
            this.f37665a.m45010j0(((Double) list.get(i12)).doubleValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: H */
    public void mo45160H(int i11, int i12) {
        this.f37665a.m44986I0(i11, i12);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: I */
    public void mo45161I(int i11, List list) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f37665a.mo45007g0(i11, (ByteString) list.get(i12));
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: J */
    public void mo45162J(int i11, List list, InterfaceC12586y0 interfaceC12586y0) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            mo45166N(i11, list.get(i12), interfaceC12586y0);
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: K */
    public void mo45163K(int i11, Object obj, InterfaceC12586y0 interfaceC12586y0) {
        this.f37665a.m45020t0(i11, (InterfaceC12560l0) obj, interfaceC12586y0);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: L */
    public void mo45164L(int i11, ByteString byteString) {
        this.f37665a.mo45007g0(i11, byteString);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: M */
    public void mo45165M(int i11, List list, InterfaceC12586y0 interfaceC12586y0) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            mo45163K(i11, list.get(i12), interfaceC12586y0);
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: N */
    public void mo45166N(int i11, Object obj, InterfaceC12586y0 interfaceC12586y0) {
        this.f37665a.mo44978A0(i11, (InterfaceC12560l0) obj, interfaceC12586y0);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: O */
    public void mo45167O(int i11, C12544f0.a aVar, Map map) {
        if (this.f37665a.m44998X()) {
            m45566T(i11, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f37665a.mo44992O0(i11, 2);
            this.f37665a.mo44994Q0(C12544f0.m45376b(aVar, entry.getKey(), entry.getValue()));
            C12544f0.m45378e(this.f37665a, aVar, entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: Q */
    public final void m45563Q(int i11, boolean z11, Object obj, C12544f0.a aVar) {
        this.f37665a.mo44992O0(i11, 2);
        this.f37665a.mo44994Q0(C12544f0.m45376b(aVar, Boolean.valueOf(z11), obj));
        C12544f0.m45378e(this.f37665a, aVar, Boolean.valueOf(z11), obj);
    }

    /* renamed from: R */
    public final void m45564R(int i11, C12544f0.a aVar, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            iArr[i12] = ((Integer) it.next()).intValue();
            i12++;
        }
        Arrays.sort(iArr);
        for (int i13 = 0; i13 < size; i13++) {
            int i14 = iArr[i13];
            Object obj = map.get(Integer.valueOf(i14));
            this.f37665a.mo44992O0(i11, 2);
            this.f37665a.mo44994Q0(C12544f0.m45376b(aVar, Integer.valueOf(i14), obj));
            C12544f0.m45378e(this.f37665a, aVar, Integer.valueOf(i14), obj);
        }
    }

    /* renamed from: S */
    public final void m45565S(int i11, C12544f0.a aVar, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            jArr[i12] = ((Long) it.next()).longValue();
            i12++;
        }
        Arrays.sort(jArr);
        for (int i13 = 0; i13 < size; i13++) {
            long j11 = jArr[i13];
            Object obj = map.get(Long.valueOf(j11));
            this.f37665a.mo44992O0(i11, 2);
            this.f37665a.mo44994Q0(C12544f0.m45376b(aVar, Long.valueOf(j11), obj));
            C12544f0.m45378e(this.f37665a, aVar, Long.valueOf(j11), obj);
        }
    }

    /* renamed from: T */
    public final void m45566T(int i11, C12544f0.a aVar, Map map) {
        switch (a.f37666a[aVar.f37580a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    m45563Q(i11, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    m45563Q(i11, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m45564R(i11, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                m45565S(i11, aVar, map);
                return;
            case 12:
                m45567U(i11, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f37580a);
        }
    }

    /* renamed from: U */
    public final void m45567U(int i11, C12544f0.a aVar, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            strArr[i12] = (String) it.next();
            i12++;
        }
        Arrays.sort(strArr);
        for (int i13 = 0; i13 < size; i13++) {
            String str = strArr[i13];
            Object obj = map.get(str);
            this.f37665a.mo44992O0(i11, 2);
            this.f37665a.mo44994Q0(C12544f0.m45376b(aVar, str, obj));
            C12544f0.m45378e(this.f37665a, aVar, str, obj);
        }
    }

    /* renamed from: V */
    public final void m45568V(int i11, Object obj) {
        if (obj instanceof String) {
            this.f37665a.mo44990M0(i11, (String) obj);
        } else {
            this.f37665a.mo45007g0(i11, (ByteString) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: a */
    public void mo45168a(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.m45017q0(i11, ((Float) list.get(i12)).floatValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44970s = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44970s += CodedOutputStream.m44970s(((Float) list.get(i13)).floatValue());
        }
        this.f37665a.mo44994Q0(iM44970s);
        while (i12 < list.size()) {
            this.f37665a.m45018r0(((Float) list.get(i12)).floatValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: b */
    public final void mo45169b(int i11, Object obj) {
        if (obj instanceof ByteString) {
            this.f37665a.mo44981D0(i11, (ByteString) obj);
        } else {
            this.f37665a.mo44980C0(i11, (InterfaceC12560l0) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: c */
    public void mo45170c(int i11, int i12) {
        this.f37665a.mo45013m0(i11, i12);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: d */
    public void mo45171d(int i11, List list) {
        int i12 = 0;
        if (!(list instanceof InterfaceC12532b0)) {
            while (i12 < list.size()) {
                this.f37665a.mo44990M0(i11, (String) list.get(i12));
                i12++;
            }
        } else {
            InterfaceC12532b0 interfaceC12532b0 = (InterfaceC12532b0) list;
            while (i12 < list.size()) {
                m45568V(i11, interfaceC12532b0.mo45210m(i12));
                i12++;
            }
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: e */
    public void mo45172e(int i11, String str) {
        this.f37665a.mo44990M0(i11, str);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: f */
    public void mo45173f(int i11, long j11) {
        this.f37665a.mo44995R0(i11, j11);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: g */
    public void mo45174g(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.mo45023w0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44975x = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44975x += CodedOutputStream.m44975x(((Integer) list.get(i13)).intValue());
        }
        this.f37665a.mo44994Q0(iM44975x);
        while (i12 < list.size()) {
            this.f37665a.mo45024x0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: h */
    public void mo45175h(int i11, int i12) {
        this.f37665a.mo45023w0(i11, i12);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: i */
    public void mo45176i(int i11, long j11) {
        this.f37665a.m44984G0(i11, j11);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: j */
    public void mo45177j(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.mo45013m0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44966o = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44966o += CodedOutputStream.m44966o(((Integer) list.get(i13)).intValue());
        }
        this.f37665a.mo44994Q0(iM44966o);
        while (i12 < list.size()) {
            this.f37665a.mo45014n0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: k */
    public void mo45178k(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.mo44993P0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44948R = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44948R += CodedOutputStream.m44948R(((Integer) list.get(i13)).intValue());
        }
        this.f37665a.mo44994Q0(iM44948R);
        while (i12 < list.size()) {
            this.f37665a.mo44994Q0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: l */
    public void mo45179l(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.m44988K0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44943M = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44943M += CodedOutputStream.m44943M(((Long) list.get(i13)).longValue());
        }
        this.f37665a.mo44994Q0(iM44943M);
        while (i12 < list.size()) {
            this.f37665a.m44989L0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: m */
    public void mo45180m(int i11, long j11) {
        this.f37665a.m44988K0(i11, j11);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: n */
    public void mo45181n(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.m45011k0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44964m = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44964m += CodedOutputStream.m44964m(((Integer) list.get(i13)).intValue());
        }
        this.f37665a.mo44994Q0(iM44964m);
        while (i12 < list.size()) {
            this.f37665a.m45012l0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: o */
    public void mo45182o(int i11, int i12) {
        this.f37665a.mo44993P0(i11, i12);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: p */
    public void mo45183p(int i11, double d11) {
        this.f37665a.m45009i0(i11, d11);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: q */
    public void mo45184q(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.m44984G0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44939I = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44939I += CodedOutputStream.m44939I(((Long) list.get(i13)).longValue());
        }
        this.f37665a.mo44994Q0(iM44939I);
        while (i12 < list.size()) {
            this.f37665a.m44985H0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: r */
    public void mo45185r(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.mo44995R0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44950T = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44950T += CodedOutputStream.m44950T(((Long) list.get(i13)).longValue());
        }
        this.f37665a.mo44994Q0(iM44950T);
        while (i12 < list.size()) {
            this.f37665a.mo44996S0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: s */
    public void mo45186s(int i11, long j11) {
        this.f37665a.mo45015o0(i11, j11);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: t */
    public Writer.FieldOrder mo45187t() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: u */
    public void mo45188u(int i11, long j11) {
        this.f37665a.m45025y0(i11, j11);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: v */
    public void mo45189v(int i11, boolean z11) {
        this.f37665a.mo45002c0(i11, z11);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: w */
    public void mo45190w(int i11, int i12) {
        this.f37665a.m44982E0(i11, i12);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: x */
    public void mo45191x(int i11) {
        this.f37665a.mo44992O0(i11, 3);
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: y */
    public void mo45192y(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.mo45015o0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44968q = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44968q += CodedOutputStream.m44968q(((Long) list.get(i13)).longValue());
        }
        this.f37665a.mo44994Q0(iM44968q);
        while (i12 < list.size()) {
            this.f37665a.mo45016p0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.Writer
    /* renamed from: z */
    public void mo45193z(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f37665a.m44982E0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f37665a.mo44992O0(i11, 2);
        int iM44937G = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM44937G += CodedOutputStream.m44937G(((Integer) list.get(i13)).intValue());
        }
        this.f37665a.mo44994Q0(iM44937G);
        while (i12 < list.size()) {
            this.f37665a.m44983F0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }
}
