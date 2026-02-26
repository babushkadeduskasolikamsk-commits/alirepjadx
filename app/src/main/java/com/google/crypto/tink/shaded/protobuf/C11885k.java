package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC11868d0;
import com.google.crypto.tink.shaded.protobuf.WireFormat;
import com.google.crypto.tink.shaded.protobuf.Writer;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.crypto.tink.shaded.protobuf.k */
/* loaded from: classes.dex */
public final class C11885k implements Writer {

    /* renamed from: a */
    public final CodedOutputStream f35967a;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.k$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35968a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f35968a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35968a[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35968a[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35968a[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35968a[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f35968a[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f35968a[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f35968a[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f35968a[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f35968a[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f35968a[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f35968a[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public C11885k(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) AbstractC11909w.m42833b(codedOutputStream, "output");
        this.f35967a = codedOutputStream2;
        codedOutputStream2.f35821a = this;
    }

    /* renamed from: P */
    public static C11885k m42697P(CodedOutputStream codedOutputStream) {
        C11885k c11885k = codedOutputStream.f35821a;
        return c11885k != null ? c11885k : new C11885k(codedOutputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: A */
    public void mo42270A(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.mo42116Z(i11, ((Boolean) list.get(i12)).booleanValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42082f = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42082f += CodedOutputStream.m42082f(((Boolean) list.get(i13)).booleanValue());
        }
        this.f35967a.mo42109G0(iM42082f);
        while (i12 < list.size()) {
            this.f35967a.m42117a0(((Boolean) list.get(i12)).booleanValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: B */
    public void mo42271B(int i11, float f11) {
        this.f35967a.m42129k0(i11, f11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: C */
    public void mo42272C(int i11) {
        this.f35967a.mo42107E0(i11, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: D */
    public void mo42273D(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.m42144z0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42066H = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42066H += CodedOutputStream.m42066H(((Integer) list.get(i13)).intValue());
        }
        this.f35967a.mo42109G0(iM42066H);
        while (i12 < list.size()) {
            this.f35967a.m42103A0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: E */
    public void mo42274E(int i11, int i12) {
        this.f35967a.m42123e0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: F */
    public void mo42275F(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.m42135q0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42100x = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42100x += CodedOutputStream.m42100x(((Long) list.get(i13)).longValue());
        }
        this.f35967a.mo42109G0(iM42100x);
        while (i12 < list.size()) {
            this.f35967a.m42136r0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: G */
    public void mo42276G(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.m42120c0(i11, ((Double) list.get(i12)).doubleValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42086j = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42086j += CodedOutputStream.m42086j(((Double) list.get(i13)).doubleValue());
        }
        this.f35967a.mo42109G0(iM42086j);
        while (i12 < list.size()) {
            this.f35967a.m42122d0(((Double) list.get(i12)).doubleValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: H */
    public void mo42277H(int i11, int i12) {
        this.f35967a.m42144z0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: I */
    public void mo42278I(int i11, List list) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f35967a.mo42119b0(i11, (ByteString) list.get(i12));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: J */
    public void mo42279J(int i11, AbstractC11868d0.a aVar, Map map) {
        if (this.f35967a.m42113U()) {
            m42698Q(i11, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f35967a.mo42107E0(i11, 2);
            this.f35967a.mo42109G0(AbstractC11868d0.m42368a(aVar, entry.getKey(), entry.getValue()));
            AbstractC11868d0.m42369b(this.f35967a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: K */
    public void mo42280K(int i11, Object obj, InterfaceC11912x0 interfaceC11912x0) {
        this.f35967a.m42131m0(i11, (InterfaceC11884j0) obj, interfaceC11912x0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: L */
    public void mo42281L(int i11, List list, InterfaceC11912x0 interfaceC11912x0) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            mo42283N(i11, list.get(i12), interfaceC11912x0);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: M */
    public void mo42282M(int i11, ByteString byteString) {
        this.f35967a.mo42119b0(i11, byteString);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: N */
    public void mo42283N(int i11, Object obj, InterfaceC11912x0 interfaceC11912x0) {
        this.f35967a.mo42137s0(i11, (InterfaceC11884j0) obj, interfaceC11912x0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: O */
    public void mo42284O(int i11, List list, InterfaceC11912x0 interfaceC11912x0) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            mo42280K(i11, list.get(i12), interfaceC11912x0);
        }
    }

    /* renamed from: Q */
    public final void m42698Q(int i11, AbstractC11868d0.a aVar, Map map) {
        int[] iArr = a.f35968a;
        throw null;
    }

    /* renamed from: R */
    public final void m42699R(int i11, Object obj) {
        if (obj instanceof String) {
            this.f35967a.mo42106D0(i11, (String) obj);
        } else {
            this.f35967a.mo42119b0(i11, (ByteString) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: a */
    public void mo42285a(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.m42129k0(i11, ((Float) list.get(i12)).floatValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42094r = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42094r += CodedOutputStream.m42094r(((Float) list.get(i13)).floatValue());
        }
        this.f35967a.mo42109G0(iM42094r);
        while (i12 < list.size()) {
            this.f35967a.m42130l0(((Float) list.get(i12)).floatValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: b */
    public final void mo42286b(int i11, Object obj) {
        if (obj instanceof ByteString) {
            this.f35967a.mo42139u0(i11, (ByteString) obj);
        } else {
            this.f35967a.mo42138t0(i11, (InterfaceC11884j0) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: c */
    public void mo42287c(int i11, int i12) {
        this.f35967a.mo42125g0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: d */
    public void mo42288d(int i11, List list) {
        int i12 = 0;
        if (!(list instanceof InterfaceC11915z)) {
            while (i12 < list.size()) {
                this.f35967a.mo42106D0(i11, (String) list.get(i12));
                i12++;
            }
        } else {
            InterfaceC11915z interfaceC11915z = (InterfaceC11915z) list;
            while (i12 < list.size()) {
                m42699R(i11, interfaceC11915z.mo42455m(i12));
                i12++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: e */
    public void mo42289e(int i11, String str) {
        this.f35967a.mo42106D0(i11, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: f */
    public void mo42290f(int i11, long j11) {
        this.f35967a.mo42110H0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: g */
    public void mo42291g(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.mo42133o0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42098v = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42098v += CodedOutputStream.m42098v(((Integer) list.get(i13)).intValue());
        }
        this.f35967a.mo42109G0(iM42098v);
        while (i12 < list.size()) {
            this.f35967a.mo42134p0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: h */
    public void mo42292h(int i11, int i12) {
        this.f35967a.mo42133o0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: i */
    public void mo42293i(int i11, long j11) {
        this.f35967a.m42142x0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: j */
    public void mo42294j(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.mo42125g0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42090n = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42090n += CodedOutputStream.m42090n(((Integer) list.get(i13)).intValue());
        }
        this.f35967a.mo42109G0(iM42090n);
        while (i12 < list.size()) {
            this.f35967a.mo42126h0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: k */
    public void mo42295k(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.mo42108F0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42073O = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42073O += CodedOutputStream.m42073O(((Integer) list.get(i13)).intValue());
        }
        this.f35967a.mo42109G0(iM42073O);
        while (i12 < list.size()) {
            this.f35967a.mo42109G0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: l */
    public void mo42296l(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.m42104B0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42068J = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42068J += CodedOutputStream.m42068J(((Long) list.get(i13)).longValue());
        }
        this.f35967a.mo42109G0(iM42068J);
        while (i12 < list.size()) {
            this.f35967a.m42105C0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: m */
    public void mo42297m(int i11, long j11) {
        this.f35967a.m42104B0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: n */
    public void mo42298n(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.m42123e0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42088l = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42088l += CodedOutputStream.m42088l(((Integer) list.get(i13)).intValue());
        }
        this.f35967a.mo42109G0(iM42088l);
        while (i12 < list.size()) {
            this.f35967a.m42124f0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: o */
    public void mo42299o(int i11, int i12) {
        this.f35967a.mo42108F0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: p */
    public void mo42300p(int i11, double d11) {
        this.f35967a.m42120c0(i11, d11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: q */
    public void mo42301q(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.m42142x0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42064F = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42064F += CodedOutputStream.m42064F(((Long) list.get(i13)).longValue());
        }
        this.f35967a.mo42109G0(iM42064F);
        while (i12 < list.size()) {
            this.f35967a.m42143y0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: r */
    public void mo42302r(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.mo42110H0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42075Q = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42075Q += CodedOutputStream.m42075Q(((Long) list.get(i13)).longValue());
        }
        this.f35967a.mo42109G0(iM42075Q);
        while (i12 < list.size()) {
            this.f35967a.mo42111I0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: s */
    public void mo42303s(int i11, long j11) {
        this.f35967a.mo42127i0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: t */
    public Writer.FieldOrder mo42304t() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: u */
    public void mo42305u(int i11, long j11) {
        this.f35967a.m42135q0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: v */
    public void mo42306v(int i11, boolean z11) {
        this.f35967a.mo42116Z(i11, z11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: w */
    public void mo42307w(int i11, int i12) {
        this.f35967a.m42140v0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: x */
    public void mo42308x(int i11) {
        this.f35967a.mo42107E0(i11, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: y */
    public void mo42309y(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.mo42127i0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42092p = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42092p += CodedOutputStream.m42092p(((Long) list.get(i13)).longValue());
        }
        this.f35967a.mo42109G0(iM42092p);
        while (i12 < list.size()) {
            this.f35967a.mo42128j0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* renamed from: z */
    public void mo42310z(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f35967a.m42140v0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f35967a.mo42107E0(i11, 2);
        int iM42062D = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM42062D += CodedOutputStream.m42062D(((Integer) list.get(i13)).intValue());
        }
        this.f35967a.mo42109G0(iM42062D);
        while (i12 < list.size()) {
            this.f35967a.m42141w0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }
}
