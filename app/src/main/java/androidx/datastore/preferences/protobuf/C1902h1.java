package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Writer;
import java.util.Arrays;

/* renamed from: androidx.datastore.preferences.protobuf.h1 */
/* loaded from: classes3.dex */
public final class C1902h1 {

    /* renamed from: f */
    public static final C1902h1 f6753f = new C1902h1(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f6754a;

    /* renamed from: b */
    public int[] f6755b;

    /* renamed from: c */
    public Object[] f6756c;

    /* renamed from: d */
    public int f6757d;

    /* renamed from: e */
    public boolean f6758e;

    public C1902h1() {
        this(0, new int[8], new Object[8], true);
    }

    /* renamed from: c */
    public static C1902h1 m8645c() {
        return f6753f;
    }

    /* renamed from: f */
    public static int m8646f(int[] iArr, int i11) {
        int i12 = 17;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        return i12;
    }

    /* renamed from: g */
    public static int m8647g(Object[] objArr, int i11) {
        int iHashCode = 17;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode = (iHashCode * 31) + objArr[i12].hashCode();
        }
        return iHashCode;
    }

    /* renamed from: j */
    public static C1902h1 m8648j(C1902h1 c1902h1, C1902h1 c1902h12) {
        int i11 = c1902h1.f6754a + c1902h12.f6754a;
        int[] iArrCopyOf = Arrays.copyOf(c1902h1.f6755b, i11);
        System.arraycopy(c1902h12.f6755b, 0, iArrCopyOf, c1902h1.f6754a, c1902h12.f6754a);
        Object[] objArrCopyOf = Arrays.copyOf(c1902h1.f6756c, i11);
        System.arraycopy(c1902h12.f6756c, 0, objArrCopyOf, c1902h1.f6754a, c1902h12.f6754a);
        return new C1902h1(i11, iArrCopyOf, objArrCopyOf, true);
    }

    /* renamed from: k */
    public static C1902h1 m8649k() {
        return new C1902h1();
    }

    /* renamed from: l */
    public static boolean m8650l(Object[] objArr, Object[] objArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (!objArr[i12].equals(objArr2[i12])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: o */
    public static boolean m8651o(int[] iArr, int[] iArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (iArr[i12] != iArr2[i12]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q */
    public static void m8652q(int i11, Object obj, Writer writer) {
        int iM8385a = WireFormat.m8385a(i11);
        int iM8386b = WireFormat.m8386b(i11);
        if (iM8386b == 0) {
            writer.mo8423u(iM8385a, ((Long) obj).longValue());
            return;
        }
        if (iM8386b == 1) {
            writer.mo8421s(iM8385a, ((Long) obj).longValue());
            return;
        }
        if (iM8386b == 2) {
            writer.mo8398K(iM8385a, (ByteString) obj);
            return;
        }
        if (iM8386b != 3) {
            if (iM8386b != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
            }
            writer.mo8405c(iM8385a, ((Integer) obj).intValue());
        } else if (writer.mo8422t() == Writer.FieldOrder.ASCENDING) {
            writer.mo8426x(iM8385a);
            ((C1902h1) obj).m8662r(writer);
            writer.mo8390C(iM8385a);
        } else {
            writer.mo8390C(iM8385a);
            ((C1902h1) obj).m8662r(writer);
            writer.mo8426x(iM8385a);
        }
    }

    /* renamed from: a */
    public void m8653a() {
        if (!this.f6758e) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: b */
    public final void m8654b(int i11) {
        int[] iArr = this.f6755b;
        if (i11 > iArr.length) {
            int i12 = this.f6754a;
            int i13 = i12 + (i12 / 2);
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f6755b = Arrays.copyOf(iArr, i11);
            this.f6756c = Arrays.copyOf(this.f6756c, i11);
        }
    }

    /* renamed from: d */
    public int m8655d() {
        int iM8168T;
        int i11 = this.f6757d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f6754a; i13++) {
            int i14 = this.f6755b[i13];
            int iM8385a = WireFormat.m8385a(i14);
            int iM8386b = WireFormat.m8386b(i14);
            if (iM8386b == 0) {
                iM8168T = CodedOutputStream.m8168T(iM8385a, ((Long) this.f6756c[i13]).longValue());
            } else if (iM8386b == 1) {
                iM8168T = CodedOutputStream.m8187p(iM8385a, ((Long) this.f6756c[i13]).longValue());
            } else if (iM8386b == 2) {
                iM8168T = CodedOutputStream.m8179h(iM8385a, (ByteString) this.f6756c[i13]);
            } else if (iM8386b == 3) {
                iM8168T = (CodedOutputStream.m8165Q(iM8385a) * 2) + ((C1902h1) this.f6756c[i13]).m8655d();
            } else {
                if (iM8386b != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
                }
                iM8168T = CodedOutputStream.m8185n(iM8385a, ((Integer) this.f6756c[i13]).intValue());
            }
            i12 += iM8168T;
        }
        this.f6757d = i12;
        return i12;
    }

    /* renamed from: e */
    public int m8656e() {
        int i11 = this.f6757d;
        if (i11 != -1) {
            return i11;
        }
        int iM8154F = 0;
        for (int i12 = 0; i12 < this.f6754a; i12++) {
            iM8154F += CodedOutputStream.m8154F(WireFormat.m8385a(this.f6755b[i12]), (ByteString) this.f6756c[i12]);
        }
        this.f6757d = iM8154F;
        return iM8154F;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1902h1)) {
            return false;
        }
        C1902h1 c1902h1 = (C1902h1) obj;
        int i11 = this.f6754a;
        return i11 == c1902h1.f6754a && m8651o(this.f6755b, c1902h1.f6755b, i11) && m8650l(this.f6756c, c1902h1.f6756c, this.f6754a);
    }

    /* renamed from: h */
    public void m8657h() {
        if (this.f6758e) {
            this.f6758e = false;
        }
    }

    public int hashCode() {
        int i11 = this.f6754a;
        return ((((527 + i11) * 31) + m8646f(this.f6755b, i11)) * 31) + m8647g(this.f6756c, this.f6754a);
    }

    /* renamed from: i */
    public C1902h1 m8658i(C1902h1 c1902h1) {
        if (c1902h1.equals(m8645c())) {
            return this;
        }
        m8653a();
        int i11 = this.f6754a + c1902h1.f6754a;
        m8654b(i11);
        System.arraycopy(c1902h1.f6755b, 0, this.f6755b, this.f6754a, c1902h1.f6754a);
        System.arraycopy(c1902h1.f6756c, 0, this.f6756c, this.f6754a, c1902h1.f6754a);
        this.f6754a = i11;
        return this;
    }

    /* renamed from: m */
    public final void m8659m(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.f6754a; i12++) {
            AbstractC1918o0.m8956d(sb2, i11, String.valueOf(WireFormat.m8385a(this.f6755b[i12])), this.f6756c[i12]);
        }
    }

    /* renamed from: n */
    public void m8660n(int i11, Object obj) {
        m8653a();
        m8654b(this.f6754a + 1);
        int[] iArr = this.f6755b;
        int i12 = this.f6754a;
        iArr[i12] = i11;
        this.f6756c[i12] = obj;
        this.f6754a = i12 + 1;
    }

    /* renamed from: p */
    public void m8661p(Writer writer) {
        if (writer.mo8422t() == Writer.FieldOrder.DESCENDING) {
            for (int i11 = this.f6754a - 1; i11 >= 0; i11--) {
                writer.mo8404b(WireFormat.m8385a(this.f6755b[i11]), this.f6756c[i11]);
            }
            return;
        }
        for (int i12 = 0; i12 < this.f6754a; i12++) {
            writer.mo8404b(WireFormat.m8385a(this.f6755b[i12]), this.f6756c[i12]);
        }
    }

    /* renamed from: r */
    public void m8662r(Writer writer) {
        if (this.f6754a == 0) {
            return;
        }
        if (writer.mo8422t() == Writer.FieldOrder.ASCENDING) {
            for (int i11 = 0; i11 < this.f6754a; i11++) {
                m8652q(this.f6755b[i11], this.f6756c[i11], writer);
            }
            return;
        }
        for (int i12 = this.f6754a - 1; i12 >= 0; i12--) {
            m8652q(this.f6755b[i12], this.f6756c[i12], writer);
        }
    }

    public C1902h1(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.f6757d = -1;
        this.f6754a = i11;
        this.f6755b = iArr;
        this.f6756c = objArr;
        this.f6758e = z11;
    }
}
