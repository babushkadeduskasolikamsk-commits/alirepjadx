package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Writer;
import java.util.Arrays;

/* renamed from: com.google.crypto.tink.shaded.protobuf.d1 */
/* loaded from: classes.dex */
public final class C11869d1 {

    /* renamed from: f */
    public static final C11869d1 f35870f = new C11869d1(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f35871a;

    /* renamed from: b */
    public int[] f35872b;

    /* renamed from: c */
    public Object[] f35873c;

    /* renamed from: d */
    public int f35874d;

    /* renamed from: e */
    public boolean f35875e;

    public C11869d1() {
        this(0, new int[8], new Object[8], true);
    }

    /* renamed from: c */
    public static C11869d1 m42370c() {
        return f35870f;
    }

    /* renamed from: f */
    public static int m42371f(int[] iArr, int i11) {
        int i12 = 17;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        return i12;
    }

    /* renamed from: g */
    public static int m42372g(Object[] objArr, int i11) {
        int iHashCode = 17;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode = (iHashCode * 31) + objArr[i12].hashCode();
        }
        return iHashCode;
    }

    /* renamed from: i */
    public static C11869d1 m42373i(C11869d1 c11869d1, C11869d1 c11869d12) {
        int i11 = c11869d1.f35871a + c11869d12.f35871a;
        int[] iArrCopyOf = Arrays.copyOf(c11869d1.f35872b, i11);
        System.arraycopy(c11869d12.f35872b, 0, iArrCopyOf, c11869d1.f35871a, c11869d12.f35871a);
        Object[] objArrCopyOf = Arrays.copyOf(c11869d1.f35873c, i11);
        System.arraycopy(c11869d12.f35873c, 0, objArrCopyOf, c11869d1.f35871a, c11869d12.f35871a);
        return new C11869d1(i11, iArrCopyOf, objArrCopyOf, true);
    }

    /* renamed from: j */
    public static C11869d1 m42374j() {
        return new C11869d1();
    }

    /* renamed from: k */
    public static boolean m42375k(Object[] objArr, Object[] objArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (!objArr[i12].equals(objArr2[i12])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: n */
    public static boolean m42376n(int[] iArr, int[] iArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (iArr[i12] != iArr2[i12]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p */
    public static void m42377p(int i11, Object obj, Writer writer) {
        int iM42267a = WireFormat.m42267a(i11);
        int iM42268b = WireFormat.m42268b(i11);
        if (iM42268b == 0) {
            writer.mo42305u(iM42267a, ((Long) obj).longValue());
            return;
        }
        if (iM42268b == 1) {
            writer.mo42303s(iM42267a, ((Long) obj).longValue());
            return;
        }
        if (iM42268b == 2) {
            writer.mo42282M(iM42267a, (ByteString) obj);
            return;
        }
        if (iM42268b != 3) {
            if (iM42268b != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
            }
            writer.mo42287c(iM42267a, ((Integer) obj).intValue());
        } else if (writer.mo42304t() == Writer.FieldOrder.ASCENDING) {
            writer.mo42308x(iM42267a);
            ((C11869d1) obj).m42386q(writer);
            writer.mo42272C(iM42267a);
        } else {
            writer.mo42272C(iM42267a);
            ((C11869d1) obj).m42386q(writer);
            writer.mo42308x(iM42267a);
        }
    }

    /* renamed from: a */
    public void m42378a() {
        if (!this.f35875e) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: b */
    public final void m42379b() {
        int i11 = this.f35871a;
        int[] iArr = this.f35872b;
        if (i11 == iArr.length) {
            int i12 = i11 + (i11 < 4 ? 8 : i11 >> 1);
            this.f35872b = Arrays.copyOf(iArr, i12);
            this.f35873c = Arrays.copyOf(this.f35873c, i12);
        }
    }

    /* renamed from: d */
    public int m42380d() {
        int iM42074P;
        int i11 = this.f35874d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f35871a; i13++) {
            int i14 = this.f35872b[i13];
            int iM42267a = WireFormat.m42267a(i14);
            int iM42268b = WireFormat.m42268b(i14);
            if (iM42268b == 0) {
                iM42074P = CodedOutputStream.m42074P(iM42267a, ((Long) this.f35873c[i13]).longValue());
            } else if (iM42268b == 1) {
                iM42074P = CodedOutputStream.m42091o(iM42267a, ((Long) this.f35873c[i13]).longValue());
            } else if (iM42268b == 2) {
                iM42074P = CodedOutputStream.m42083g(iM42267a, (ByteString) this.f35873c[i13]);
            } else if (iM42268b == 3) {
                iM42074P = (CodedOutputStream.m42071M(iM42267a) * 2) + ((C11869d1) this.f35873c[i13]).m42380d();
            } else {
                if (iM42268b != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
                }
                iM42074P = CodedOutputStream.m42089m(iM42267a, ((Integer) this.f35873c[i13]).intValue());
            }
            i12 += iM42074P;
        }
        this.f35874d = i12;
        return i12;
    }

    /* renamed from: e */
    public int m42381e() {
        int i11 = this.f35874d;
        if (i11 != -1) {
            return i11;
        }
        int iM42060B = 0;
        for (int i12 = 0; i12 < this.f35871a; i12++) {
            iM42060B += CodedOutputStream.m42060B(WireFormat.m42267a(this.f35872b[i12]), (ByteString) this.f35873c[i12]);
        }
        this.f35874d = iM42060B;
        return iM42060B;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C11869d1)) {
            return false;
        }
        C11869d1 c11869d1 = (C11869d1) obj;
        int i11 = this.f35871a;
        return i11 == c11869d1.f35871a && m42376n(this.f35872b, c11869d1.f35872b, i11) && m42375k(this.f35873c, c11869d1.f35873c, this.f35871a);
    }

    /* renamed from: h */
    public void m42382h() {
        this.f35875e = false;
    }

    public int hashCode() {
        int i11 = this.f35871a;
        return ((((527 + i11) * 31) + m42371f(this.f35872b, i11)) * 31) + m42372g(this.f35873c, this.f35871a);
    }

    /* renamed from: l */
    public final void m42383l(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.f35871a; i12++) {
            AbstractC11888l0.m42703c(sb2, i11, String.valueOf(WireFormat.m42267a(this.f35872b[i12])), this.f35873c[i12]);
        }
    }

    /* renamed from: m */
    public void m42384m(int i11, Object obj) {
        m42378a();
        m42379b();
        int[] iArr = this.f35872b;
        int i12 = this.f35871a;
        iArr[i12] = i11;
        this.f35873c[i12] = obj;
        this.f35871a = i12 + 1;
    }

    /* renamed from: o */
    public void m42385o(Writer writer) {
        if (writer.mo42304t() == Writer.FieldOrder.DESCENDING) {
            for (int i11 = this.f35871a - 1; i11 >= 0; i11--) {
                writer.mo42286b(WireFormat.m42267a(this.f35872b[i11]), this.f35873c[i11]);
            }
            return;
        }
        for (int i12 = 0; i12 < this.f35871a; i12++) {
            writer.mo42286b(WireFormat.m42267a(this.f35872b[i12]), this.f35873c[i12]);
        }
    }

    /* renamed from: q */
    public void m42386q(Writer writer) {
        if (this.f35871a == 0) {
            return;
        }
        if (writer.mo42304t() == Writer.FieldOrder.ASCENDING) {
            for (int i11 = 0; i11 < this.f35871a; i11++) {
                m42377p(this.f35872b[i11], this.f35873c[i11], writer);
            }
            return;
        }
        for (int i12 = this.f35871a - 1; i12 >= 0; i12--) {
            m42377p(this.f35872b[i12], this.f35873c[i12], writer);
        }
    }

    public C11869d1(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.f35874d = -1;
        this.f35871a = i11;
        this.f35872b = iArr;
        this.f35873c = objArr;
        this.f35875e = z11;
    }
}
