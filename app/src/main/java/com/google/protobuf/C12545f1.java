package com.google.protobuf;

import com.google.protobuf.Writer;
import java.util.Arrays;

/* renamed from: com.google.protobuf.f1 */
/* loaded from: classes.dex */
public final class C12545f1 {

    /* renamed from: f */
    public static final C12545f1 f37584f = new C12545f1(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f37585a;

    /* renamed from: b */
    public int[] f37586b;

    /* renamed from: c */
    public Object[] f37587c;

    /* renamed from: d */
    public int f37588d;

    /* renamed from: e */
    public boolean f37589e;

    public C12545f1() {
        this(0, new int[8], new Object[8], true);
    }

    /* renamed from: c */
    public static C12545f1 m45381c() {
        return f37584f;
    }

    /* renamed from: f */
    public static int m45382f(int[] iArr, int i11) {
        int i12 = 17;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        return i12;
    }

    /* renamed from: g */
    public static int m45383g(Object[] objArr, int i11) {
        int iHashCode = 17;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode = (iHashCode * 31) + objArr[i12].hashCode();
        }
        return iHashCode;
    }

    /* renamed from: j */
    public static C12545f1 m45384j(C12545f1 c12545f1, C12545f1 c12545f12) {
        int i11 = c12545f1.f37585a + c12545f12.f37585a;
        int[] iArrCopyOf = Arrays.copyOf(c12545f1.f37586b, i11);
        System.arraycopy(c12545f12.f37586b, 0, iArrCopyOf, c12545f1.f37585a, c12545f12.f37585a);
        Object[] objArrCopyOf = Arrays.copyOf(c12545f1.f37587c, i11);
        System.arraycopy(c12545f12.f37587c, 0, objArrCopyOf, c12545f1.f37585a, c12545f12.f37585a);
        return new C12545f1(i11, iArrCopyOf, objArrCopyOf, true);
    }

    /* renamed from: k */
    public static C12545f1 m45385k() {
        return new C12545f1();
    }

    /* renamed from: l */
    public static boolean m45386l(Object[] objArr, Object[] objArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (!objArr[i12].equals(objArr2[i12])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: o */
    public static boolean m45387o(int[] iArr, int[] iArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (iArr[i12] != iArr2[i12]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q */
    public static void m45388q(int i11, Object obj, Writer writer) {
        int iM45150a = WireFormat.m45150a(i11);
        int iM45151b = WireFormat.m45151b(i11);
        if (iM45151b == 0) {
            writer.mo45188u(iM45150a, ((Long) obj).longValue());
            return;
        }
        if (iM45151b == 1) {
            writer.mo45186s(iM45150a, ((Long) obj).longValue());
            return;
        }
        if (iM45151b == 2) {
            writer.mo45164L(iM45150a, (ByteString) obj);
            return;
        }
        if (iM45151b != 3) {
            if (iM45151b != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
            }
            writer.mo45170c(iM45150a, ((Integer) obj).intValue());
        } else if (writer.mo45187t() == Writer.FieldOrder.ASCENDING) {
            writer.mo45191x(iM45150a);
            ((C12545f1) obj).m45398r(writer);
            writer.mo45155C(iM45150a);
        } else {
            writer.mo45155C(iM45150a);
            ((C12545f1) obj).m45398r(writer);
            writer.mo45191x(iM45150a);
        }
    }

    /* renamed from: a */
    public void m45389a() {
        if (!this.f37589e) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: b */
    public final void m45390b(int i11) {
        int[] iArr = this.f37586b;
        if (i11 > iArr.length) {
            int i12 = this.f37585a;
            int i13 = i12 + (i12 / 2);
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f37586b = Arrays.copyOf(iArr, i11);
            this.f37587c = Arrays.copyOf(this.f37587c, i11);
        }
    }

    /* renamed from: d */
    public int m45391d() {
        int iM44949S;
        int i11 = this.f37588d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f37585a; i13++) {
            int i14 = this.f37586b[i13];
            int iM45150a = WireFormat.m45150a(i14);
            int iM45151b = WireFormat.m45151b(i14);
            if (iM45151b == 0) {
                iM44949S = CodedOutputStream.m44949S(iM45150a, ((Long) this.f37587c[i13]).longValue());
            } else if (iM45151b == 1) {
                iM44949S = CodedOutputStream.m44967p(iM45150a, ((Long) this.f37587c[i13]).longValue());
            } else if (iM45151b == 2) {
                iM44949S = CodedOutputStream.m44959h(iM45150a, (ByteString) this.f37587c[i13]);
            } else if (iM45151b == 3) {
                iM44949S = (CodedOutputStream.m44946P(iM45150a) * 2) + ((C12545f1) this.f37587c[i13]).m45391d();
            } else {
                if (iM45151b != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
                }
                iM44949S = CodedOutputStream.m44965n(iM45150a, ((Integer) this.f37587c[i13]).intValue());
            }
            i12 += iM44949S;
        }
        this.f37588d = i12;
        return i12;
    }

    /* renamed from: e */
    public int m45392e() {
        int i11 = this.f37588d;
        if (i11 != -1) {
            return i11;
        }
        int iM44935E = 0;
        for (int i12 = 0; i12 < this.f37585a; i12++) {
            iM44935E += CodedOutputStream.m44935E(WireFormat.m45150a(this.f37586b[i12]), (ByteString) this.f37587c[i12]);
        }
        this.f37588d = iM44935E;
        return iM44935E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C12545f1)) {
            return false;
        }
        C12545f1 c12545f1 = (C12545f1) obj;
        int i11 = this.f37585a;
        return i11 == c12545f1.f37585a && m45387o(this.f37586b, c12545f1.f37586b, i11) && m45386l(this.f37587c, c12545f1.f37587c, this.f37585a);
    }

    /* renamed from: h */
    public void m45393h() {
        if (this.f37589e) {
            this.f37589e = false;
        }
    }

    public int hashCode() {
        int i11 = this.f37585a;
        return ((((527 + i11) * 31) + m45382f(this.f37586b, i11)) * 31) + m45383g(this.f37587c, this.f37585a);
    }

    /* renamed from: i */
    public C12545f1 m45394i(C12545f1 c12545f1) {
        if (c12545f1.equals(m45381c())) {
            return this;
        }
        m45389a();
        int i11 = this.f37585a + c12545f1.f37585a;
        m45390b(i11);
        System.arraycopy(c12545f1.f37586b, 0, this.f37586b, this.f37585a, c12545f1.f37585a);
        System.arraycopy(c12545f1.f37587c, 0, this.f37587c, this.f37585a, c12545f1.f37585a);
        this.f37585a = i11;
        return this;
    }

    /* renamed from: m */
    public final void m45395m(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.f37585a; i12++) {
            AbstractC12564n0.m45581d(sb2, i11, String.valueOf(WireFormat.m45150a(this.f37586b[i12])), this.f37587c[i12]);
        }
    }

    /* renamed from: n */
    public void m45396n(int i11, Object obj) {
        m45389a();
        m45390b(this.f37585a + 1);
        int[] iArr = this.f37586b;
        int i12 = this.f37585a;
        iArr[i12] = i11;
        this.f37587c[i12] = obj;
        this.f37585a = i12 + 1;
    }

    /* renamed from: p */
    public void m45397p(Writer writer) {
        if (writer.mo45187t() == Writer.FieldOrder.DESCENDING) {
            for (int i11 = this.f37585a - 1; i11 >= 0; i11--) {
                writer.mo45169b(WireFormat.m45150a(this.f37586b[i11]), this.f37587c[i11]);
            }
            return;
        }
        for (int i12 = 0; i12 < this.f37585a; i12++) {
            writer.mo45169b(WireFormat.m45150a(this.f37586b[i12]), this.f37587c[i12]);
        }
    }

    /* renamed from: r */
    public void m45398r(Writer writer) {
        if (this.f37585a == 0) {
            return;
        }
        if (writer.mo45187t() == Writer.FieldOrder.ASCENDING) {
            for (int i11 = 0; i11 < this.f37585a; i11++) {
                m45388q(this.f37586b[i11], this.f37587c[i11], writer);
            }
            return;
        }
        for (int i12 = this.f37585a - 1; i12 >= 0; i12--) {
            m45388q(this.f37586b[i12], this.f37587c[i12], writer);
        }
    }

    public C12545f1(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.f37588d = -1;
        this.f37585a = i11;
        this.f37586b = iArr;
        this.f37587c = objArr;
        this.f37589e = z11;
    }
}
