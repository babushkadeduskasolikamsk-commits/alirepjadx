package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1898g0;
import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.Writer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.k */
/* loaded from: classes3.dex */
public final class C1909k implements Writer {

    /* renamed from: a */
    public final CodedOutputStream f6838a;

    /* renamed from: androidx.datastore.preferences.protobuf.k$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6839a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f6839a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6839a[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6839a[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6839a[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6839a[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6839a[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6839a[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6839a[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6839a[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6839a[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6839a[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6839a[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public C1909k(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) AbstractC1933w.m9077b(codedOutputStream, "output");
        this.f6838a = codedOutputStream2;
        codedOutputStream2.f6646a = this;
    }

    /* renamed from: P */
    public static C1909k m8908P(CodedOutputStream codedOutputStream) {
        C1909k c1909k = codedOutputStream.f6646a;
        return c1909k != null ? c1909k : new C1909k(codedOutputStream);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: A */
    public void mo8388A(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1894f) {
            m8909Q(i11, (AbstractC1894f) list, z11);
        } else {
            m8910R(i11, list, z11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: B */
    public void mo8389B(int i11, float f11) {
        this.f6838a.m8241t0(i11, f11);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: C */
    public void mo8390C(int i11) {
        this.f6838a.mo8215R0(i11, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: D */
    public void mo8391D(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1931v) {
            m8935q0(i11, (AbstractC1931v) list, z11);
        } else {
            m8936r0(i11, list, z11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: E */
    public void mo8392E(int i11, int i12) {
        this.f6838a.m8235n0(i11, i12);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: F */
    public void mo8393F(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1892e0) {
            m8928j0(i11, (AbstractC1892e0) list, z11);
        } else {
            m8929k0(i11, list, z11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: G */
    public void mo8394G(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1911l) {
            m8916X(i11, (AbstractC1911l) list, z11);
        } else {
            m8917Y(i11, list, z11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: H */
    public void mo8395H(int i11, int i12) {
        this.f6838a.m8209L0(i11, i12);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: I */
    public void mo8396I(int i11, List list) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f6838a.mo8231j0(i11, (ByteString) list.get(i12));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: J */
    public void mo8397J(int i11, List list, InterfaceC1881a1 interfaceC1881a1) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            mo8401N(i11, list.get(i12), interfaceC1881a1);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: K */
    public void mo8398K(int i11, ByteString byteString) {
        this.f6838a.mo8231j0(i11, byteString);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: L */
    public void mo8399L(int i11, Object obj, InterfaceC1881a1 interfaceC1881a1) {
        this.f6838a.mo8201D0(i11, (InterfaceC1914m0) obj, interfaceC1881a1);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: M */
    public void mo8400M(int i11, C1898g0.a aVar, Map map) {
        if (this.f6838a.m8222Z()) {
            m8914V(i11, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f6838a.mo8215R0(i11, 2);
            this.f6838a.mo8217T0(C1898g0.m8612b(aVar, entry.getKey(), entry.getValue()));
            C1898g0.m8614e(this.f6838a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: N */
    public void mo8401N(int i11, Object obj, InterfaceC1881a1 interfaceC1881a1) {
        this.f6838a.m8244w0(i11, (InterfaceC1914m0) obj, interfaceC1881a1);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: O */
    public void mo8402O(int i11, List list, InterfaceC1881a1 interfaceC1881a1) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            mo8399L(i11, list.get(i12), interfaceC1881a1);
        }
    }

    /* renamed from: Q */
    public final void m8909Q(int i11, AbstractC1894f abstractC1894f, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1894f.size()) {
                this.f6838a.mo8227f0(i11, abstractC1894f.m8592f(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8177f = 0;
        for (int i13 = 0; i13 < abstractC1894f.size(); i13++) {
            iM8177f += CodedOutputStream.m8177f(abstractC1894f.m8592f(i13));
        }
        this.f6838a.mo8217T0(iM8177f);
        while (i12 < abstractC1894f.size()) {
            this.f6838a.m8228g0(abstractC1894f.m8592f(i12));
            i12++;
        }
    }

    /* renamed from: R */
    public final void m8910R(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.mo8227f0(i11, ((Boolean) list.get(i12)).booleanValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8177f = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8177f += CodedOutputStream.m8177f(((Boolean) list.get(i13)).booleanValue());
        }
        this.f6838a.mo8217T0(iM8177f);
        while (i12 < list.size()) {
            this.f6838a.m8228g0(((Boolean) list.get(i12)).booleanValue());
            i12++;
        }
    }

    /* renamed from: S */
    public final void m8911S(int i11, boolean z11, Object obj, C1898g0.a aVar) {
        this.f6838a.mo8215R0(i11, 2);
        this.f6838a.mo8217T0(C1898g0.m8612b(aVar, Boolean.valueOf(z11), obj));
        C1898g0.m8614e(this.f6838a, aVar, Boolean.valueOf(z11), obj);
    }

    /* renamed from: T */
    public final void m8912T(int i11, C1898g0.a aVar, Map map) {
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
            this.f6838a.mo8215R0(i11, 2);
            this.f6838a.mo8217T0(C1898g0.m8612b(aVar, Integer.valueOf(i14), obj));
            C1898g0.m8614e(this.f6838a, aVar, Integer.valueOf(i14), obj);
        }
    }

    /* renamed from: U */
    public final void m8913U(int i11, C1898g0.a aVar, Map map) {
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
            this.f6838a.mo8215R0(i11, 2);
            this.f6838a.mo8217T0(C1898g0.m8612b(aVar, Long.valueOf(j11), obj));
            C1898g0.m8614e(this.f6838a, aVar, Long.valueOf(j11), obj);
        }
    }

    /* renamed from: V */
    public final void m8914V(int i11, C1898g0.a aVar, Map map) {
        switch (a.f6839a[aVar.f6748a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    m8911S(i11, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    m8911S(i11, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m8912T(i11, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                m8913U(i11, aVar, map);
                return;
            case 12:
                m8915W(i11, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f6748a);
        }
    }

    /* renamed from: W */
    public final void m8915W(int i11, C1898g0.a aVar, Map map) {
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
            this.f6838a.mo8215R0(i11, 2);
            this.f6838a.mo8217T0(C1898g0.m8612b(aVar, str, obj));
            C1898g0.m8614e(this.f6838a, aVar, str, obj);
        }
    }

    /* renamed from: X */
    public final void m8916X(int i11, AbstractC1911l abstractC1911l, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1911l.size()) {
                this.f6838a.m8233l0(i11, abstractC1911l.m8947f(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8182k = 0;
        for (int i13 = 0; i13 < abstractC1911l.size(); i13++) {
            iM8182k += CodedOutputStream.m8182k(abstractC1911l.m8947f(i13));
        }
        this.f6838a.mo8217T0(iM8182k);
        while (i12 < abstractC1911l.size()) {
            this.f6838a.m8234m0(abstractC1911l.m8947f(i12));
            i12++;
        }
    }

    /* renamed from: Y */
    public final void m8917Y(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.m8233l0(i11, ((Double) list.get(i12)).doubleValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8182k = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8182k += CodedOutputStream.m8182k(((Double) list.get(i13)).doubleValue());
        }
        this.f6838a.mo8217T0(iM8182k);
        while (i12 < list.size()) {
            this.f6838a.m8234m0(((Double) list.get(i12)).doubleValue());
            i12++;
        }
    }

    /* renamed from: Z */
    public final void m8918Z(int i11, AbstractC1931v abstractC1931v, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1931v.size()) {
                this.f6838a.m8235n0(i11, abstractC1931v.getInt(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8184m = 0;
        for (int i13 = 0; i13 < abstractC1931v.size(); i13++) {
            iM8184m += CodedOutputStream.m8184m(abstractC1931v.getInt(i13));
        }
        this.f6838a.mo8217T0(iM8184m);
        while (i12 < abstractC1931v.size()) {
            this.f6838a.m8236o0(abstractC1931v.getInt(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: a */
    public void mo8403a(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1927t) {
            m8924f0(i11, (AbstractC1927t) list, z11);
        } else {
            m8925g0(i11, list, z11);
        }
    }

    /* renamed from: a0 */
    public final void m8919a0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.m8235n0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8184m = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8184m += CodedOutputStream.m8184m(((Integer) list.get(i13)).intValue());
        }
        this.f6838a.mo8217T0(iM8184m);
        while (i12 < list.size()) {
            this.f6838a.m8236o0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: b */
    public final void mo8404b(int i11, Object obj) {
        if (obj instanceof ByteString) {
            this.f6838a.mo8204G0(i11, (ByteString) obj);
        } else {
            this.f6838a.mo8203F0(i11, (InterfaceC1914m0) obj);
        }
    }

    /* renamed from: b0 */
    public final void m8920b0(int i11, AbstractC1931v abstractC1931v, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1931v.size()) {
                this.f6838a.mo8237p0(i11, abstractC1931v.getInt(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8186o = 0;
        for (int i13 = 0; i13 < abstractC1931v.size(); i13++) {
            iM8186o += CodedOutputStream.m8186o(abstractC1931v.getInt(i13));
        }
        this.f6838a.mo8217T0(iM8186o);
        while (i12 < abstractC1931v.size()) {
            this.f6838a.mo8238q0(abstractC1931v.getInt(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: c */
    public void mo8405c(int i11, int i12) {
        this.f6838a.mo8237p0(i11, i12);
    }

    /* renamed from: c0 */
    public final void m8921c0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.mo8237p0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8186o = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8186o += CodedOutputStream.m8186o(((Integer) list.get(i13)).intValue());
        }
        this.f6838a.mo8217T0(iM8186o);
        while (i12 < list.size()) {
            this.f6838a.mo8238q0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: d */
    public void mo8406d(int i11, List list) {
        int i12 = 0;
        if (!(list instanceof InterfaceC1880a0)) {
            while (i12 < list.size()) {
                this.f6838a.mo8213P0(i11, (String) list.get(i12));
                i12++;
            }
        } else {
            InterfaceC1880a0 interfaceC1880a0 = (InterfaceC1880a0) list;
            while (i12 < list.size()) {
                m8930l0(i11, interfaceC1880a0.m8440m(i12));
                i12++;
            }
        }
    }

    /* renamed from: d0 */
    public final void m8922d0(int i11, AbstractC1892e0 abstractC1892e0, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1892e0.size()) {
                this.f6838a.mo8239r0(i11, abstractC1892e0.m8590f(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8188q = 0;
        for (int i13 = 0; i13 < abstractC1892e0.size(); i13++) {
            iM8188q += CodedOutputStream.m8188q(abstractC1892e0.m8590f(i13));
        }
        this.f6838a.mo8217T0(iM8188q);
        while (i12 < abstractC1892e0.size()) {
            this.f6838a.mo8240s0(abstractC1892e0.m8590f(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: e */
    public void mo8407e(int i11, String str) {
        this.f6838a.mo8213P0(i11, str);
    }

    /* renamed from: e0 */
    public final void m8923e0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.mo8239r0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8188q = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8188q += CodedOutputStream.m8188q(((Long) list.get(i13)).longValue());
        }
        this.f6838a.mo8217T0(iM8188q);
        while (i12 < list.size()) {
            this.f6838a.mo8240s0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: f */
    public void mo8408f(int i11, long j11) {
        this.f6838a.mo8218U0(i11, j11);
    }

    /* renamed from: f0 */
    public final void m8924f0(int i11, AbstractC1927t abstractC1927t, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1927t.size()) {
                this.f6838a.m8241t0(i11, abstractC1927t.m9070f(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8190s = 0;
        for (int i13 = 0; i13 < abstractC1927t.size(); i13++) {
            iM8190s += CodedOutputStream.m8190s(abstractC1927t.m9070f(i13));
        }
        this.f6838a.mo8217T0(iM8190s);
        while (i12 < abstractC1927t.size()) {
            this.f6838a.m8242u0(abstractC1927t.m9070f(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: g */
    public void mo8409g(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1931v) {
            m8926h0(i11, (AbstractC1931v) list, z11);
        } else {
            m8927i0(i11, list, z11);
        }
    }

    /* renamed from: g0 */
    public final void m8925g0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.m8241t0(i11, ((Float) list.get(i12)).floatValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8190s = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8190s += CodedOutputStream.m8190s(((Float) list.get(i13)).floatValue());
        }
        this.f6838a.mo8217T0(iM8190s);
        while (i12 < list.size()) {
            this.f6838a.m8242u0(((Float) list.get(i12)).floatValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: h */
    public void mo8410h(int i11, int i12) {
        this.f6838a.mo8247z0(i11, i12);
    }

    /* renamed from: h0 */
    public final void m8926h0(int i11, AbstractC1931v abstractC1931v, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1931v.size()) {
                this.f6838a.mo8247z0(i11, abstractC1931v.getInt(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8195x = 0;
        for (int i13 = 0; i13 < abstractC1931v.size(); i13++) {
            iM8195x += CodedOutputStream.m8195x(abstractC1931v.getInt(i13));
        }
        this.f6838a.mo8217T0(iM8195x);
        while (i12 < abstractC1931v.size()) {
            this.f6838a.mo8198A0(abstractC1931v.getInt(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: i */
    public void mo8411i(int i11, long j11) {
        this.f6838a.m8207J0(i11, j11);
    }

    /* renamed from: i0 */
    public final void m8927i0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.mo8247z0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8195x = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8195x += CodedOutputStream.m8195x(((Integer) list.get(i13)).intValue());
        }
        this.f6838a.mo8217T0(iM8195x);
        while (i12 < list.size()) {
            this.f6838a.mo8198A0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: j */
    public void mo8412j(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1931v) {
            m8920b0(i11, (AbstractC1931v) list, z11);
        } else {
            m8921c0(i11, list, z11);
        }
    }

    /* renamed from: j0 */
    public final void m8928j0(int i11, AbstractC1892e0 abstractC1892e0, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1892e0.size()) {
                this.f6838a.m8199B0(i11, abstractC1892e0.m8590f(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8197z = 0;
        for (int i13 = 0; i13 < abstractC1892e0.size(); i13++) {
            iM8197z += CodedOutputStream.m8197z(abstractC1892e0.m8590f(i13));
        }
        this.f6838a.mo8217T0(iM8197z);
        while (i12 < abstractC1892e0.size()) {
            this.f6838a.m8200C0(abstractC1892e0.m8590f(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: k */
    public void mo8413k(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1931v) {
            m8939u0(i11, (AbstractC1931v) list, z11);
        } else {
            m8940v0(i11, list, z11);
        }
    }

    /* renamed from: k0 */
    public final void m8929k0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.m8199B0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8197z = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8197z += CodedOutputStream.m8197z(((Long) list.get(i13)).longValue());
        }
        this.f6838a.mo8217T0(iM8197z);
        while (i12 < list.size()) {
            this.f6838a.m8200C0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: l */
    public void mo8414l(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1892e0) {
            m8937s0(i11, (AbstractC1892e0) list, z11);
        } else {
            m8938t0(i11, list, z11);
        }
    }

    /* renamed from: l0 */
    public final void m8930l0(int i11, Object obj) {
        if (obj instanceof String) {
            this.f6838a.mo8213P0(i11, (String) obj);
        } else {
            this.f6838a.mo8231j0(i11, (ByteString) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: m */
    public void mo8415m(int i11, long j11) {
        this.f6838a.m8211N0(i11, j11);
    }

    /* renamed from: m0 */
    public final void m8931m0(int i11, AbstractC1931v abstractC1931v, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1931v.size()) {
                this.f6838a.m8205H0(i11, abstractC1931v.getInt(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8156H = 0;
        for (int i13 = 0; i13 < abstractC1931v.size(); i13++) {
            iM8156H += CodedOutputStream.m8156H(abstractC1931v.getInt(i13));
        }
        this.f6838a.mo8217T0(iM8156H);
        while (i12 < abstractC1931v.size()) {
            this.f6838a.m8206I0(abstractC1931v.getInt(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: n */
    public void mo8416n(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1931v) {
            m8918Z(i11, (AbstractC1931v) list, z11);
        } else {
            m8919a0(i11, list, z11);
        }
    }

    /* renamed from: n0 */
    public final void m8932n0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.m8205H0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8156H = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8156H += CodedOutputStream.m8156H(((Integer) list.get(i13)).intValue());
        }
        this.f6838a.mo8217T0(iM8156H);
        while (i12 < list.size()) {
            this.f6838a.m8206I0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: o */
    public void mo8417o(int i11, int i12) {
        this.f6838a.mo8216S0(i11, i12);
    }

    /* renamed from: o0 */
    public final void m8933o0(int i11, AbstractC1892e0 abstractC1892e0, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1892e0.size()) {
                this.f6838a.m8207J0(i11, abstractC1892e0.m8590f(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8158J = 0;
        for (int i13 = 0; i13 < abstractC1892e0.size(); i13++) {
            iM8158J += CodedOutputStream.m8158J(abstractC1892e0.m8590f(i13));
        }
        this.f6838a.mo8217T0(iM8158J);
        while (i12 < abstractC1892e0.size()) {
            this.f6838a.m8208K0(abstractC1892e0.m8590f(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: p */
    public void mo8418p(int i11, double d11) {
        this.f6838a.m8233l0(i11, d11);
    }

    /* renamed from: p0 */
    public final void m8934p0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.m8207J0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8158J = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8158J += CodedOutputStream.m8158J(((Long) list.get(i13)).longValue());
        }
        this.f6838a.mo8217T0(iM8158J);
        while (i12 < list.size()) {
            this.f6838a.m8208K0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: q */
    public void mo8419q(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1892e0) {
            m8933o0(i11, (AbstractC1892e0) list, z11);
        } else {
            m8934p0(i11, list, z11);
        }
    }

    /* renamed from: q0 */
    public final void m8935q0(int i11, AbstractC1931v abstractC1931v, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1931v.size()) {
                this.f6838a.m8209L0(i11, abstractC1931v.getInt(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8160L = 0;
        for (int i13 = 0; i13 < abstractC1931v.size(); i13++) {
            iM8160L += CodedOutputStream.m8160L(abstractC1931v.getInt(i13));
        }
        this.f6838a.mo8217T0(iM8160L);
        while (i12 < abstractC1931v.size()) {
            this.f6838a.m8210M0(abstractC1931v.getInt(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: r */
    public void mo8420r(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1892e0) {
            m8941w0(i11, (AbstractC1892e0) list, z11);
        } else {
            m8942x0(i11, list, z11);
        }
    }

    /* renamed from: r0 */
    public void m8936r0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.m8209L0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8160L = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8160L += CodedOutputStream.m8160L(((Integer) list.get(i13)).intValue());
        }
        this.f6838a.mo8217T0(iM8160L);
        while (i12 < list.size()) {
            this.f6838a.m8210M0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: s */
    public void mo8421s(int i11, long j11) {
        this.f6838a.mo8239r0(i11, j11);
    }

    /* renamed from: s0 */
    public final void m8937s0(int i11, AbstractC1892e0 abstractC1892e0, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1892e0.size()) {
                this.f6838a.m8211N0(i11, abstractC1892e0.m8590f(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8162N = 0;
        for (int i13 = 0; i13 < abstractC1892e0.size(); i13++) {
            iM8162N += CodedOutputStream.m8162N(abstractC1892e0.m8590f(i13));
        }
        this.f6838a.mo8217T0(iM8162N);
        while (i12 < abstractC1892e0.size()) {
            this.f6838a.m8212O0(abstractC1892e0.m8590f(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: t */
    public Writer.FieldOrder mo8422t() {
        return Writer.FieldOrder.ASCENDING;
    }

    /* renamed from: t0 */
    public final void m8938t0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.m8211N0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8162N = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8162N += CodedOutputStream.m8162N(((Long) list.get(i13)).longValue());
        }
        this.f6838a.mo8217T0(iM8162N);
        while (i12 < list.size()) {
            this.f6838a.m8212O0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: u */
    public void mo8423u(int i11, long j11) {
        this.f6838a.m8199B0(i11, j11);
    }

    /* renamed from: u0 */
    public final void m8939u0(int i11, AbstractC1931v abstractC1931v, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1931v.size()) {
                this.f6838a.mo8216S0(i11, abstractC1931v.getInt(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8167S = 0;
        for (int i13 = 0; i13 < abstractC1931v.size(); i13++) {
            iM8167S += CodedOutputStream.m8167S(abstractC1931v.getInt(i13));
        }
        this.f6838a.mo8217T0(iM8167S);
        while (i12 < abstractC1931v.size()) {
            this.f6838a.mo8217T0(abstractC1931v.getInt(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: v */
    public void mo8424v(int i11, boolean z11) {
        this.f6838a.mo8227f0(i11, z11);
    }

    /* renamed from: v0 */
    public void m8940v0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.mo8216S0(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8167S = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8167S += CodedOutputStream.m8167S(((Integer) list.get(i13)).intValue());
        }
        this.f6838a.mo8217T0(iM8167S);
        while (i12 < list.size()) {
            this.f6838a.mo8217T0(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: w */
    public void mo8425w(int i11, int i12) {
        this.f6838a.m8205H0(i11, i12);
    }

    /* renamed from: w0 */
    public final void m8941w0(int i11, AbstractC1892e0 abstractC1892e0, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < abstractC1892e0.size()) {
                this.f6838a.mo8218U0(i11, abstractC1892e0.m8590f(i12));
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8169U = 0;
        for (int i13 = 0; i13 < abstractC1892e0.size(); i13++) {
            iM8169U += CodedOutputStream.m8169U(abstractC1892e0.m8590f(i13));
        }
        this.f6838a.mo8217T0(iM8169U);
        while (i12 < abstractC1892e0.size()) {
            this.f6838a.mo8219V0(abstractC1892e0.m8590f(i12));
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: x */
    public void mo8426x(int i11) {
        this.f6838a.mo8215R0(i11, 3);
    }

    /* renamed from: x0 */
    public final void m8942x0(int i11, List list, boolean z11) {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f6838a.mo8218U0(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        this.f6838a.mo8215R0(i11, 2);
        int iM8169U = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM8169U += CodedOutputStream.m8169U(((Long) list.get(i13)).longValue());
        }
        this.f6838a.mo8217T0(iM8169U);
        while (i12 < list.size()) {
            this.f6838a.mo8219V0(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: y */
    public void mo8427y(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1892e0) {
            m8922d0(i11, (AbstractC1892e0) list, z11);
        } else {
            m8923e0(i11, list, z11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    /* renamed from: z */
    public void mo8428z(int i11, List list, boolean z11) {
        if (list instanceof AbstractC1931v) {
            m8931m0(i11, (AbstractC1931v) list, z11);
        } else {
            m8932n0(i11, list, z11);
        }
    }
}
