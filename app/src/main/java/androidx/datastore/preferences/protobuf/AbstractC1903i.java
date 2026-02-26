package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: androidx.datastore.preferences.protobuf.i */
/* loaded from: classes3.dex */
public abstract class AbstractC1903i {

    /* renamed from: f */
    public static volatile int f6759f = 100;

    /* renamed from: a */
    public int f6760a;

    /* renamed from: b */
    public int f6761b;

    /* renamed from: c */
    public int f6762c;

    /* renamed from: d */
    public C1906j f6763d;

    /* renamed from: e */
    public boolean f6764e;

    /* renamed from: androidx.datastore.preferences.protobuf.i$b */
    public static final class b extends AbstractC1903i {

        /* renamed from: g */
        public final byte[] f6765g;

        /* renamed from: h */
        public final boolean f6766h;

        /* renamed from: i */
        public int f6767i;

        /* renamed from: j */
        public int f6768j;

        /* renamed from: k */
        public int f6769k;

        /* renamed from: l */
        public int f6770l;

        /* renamed from: m */
        public int f6771m;

        /* renamed from: n */
        public boolean f6772n;

        /* renamed from: o */
        public int f6773o;

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: A */
        public int mo8672A() {
            return AbstractC1903i.m8663c(m8702N());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: B */
        public long mo8673B() {
            return AbstractC1903i.m8664d(m8703O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: C */
        public String mo8674C() throws InvalidProtocolBufferException {
            int iM8702N = m8702N();
            if (iM8702N > 0) {
                int i11 = this.f6767i;
                int i12 = this.f6769k;
                if (iM8702N <= i11 - i12) {
                    String str = new String(this.f6765g, i12, iM8702N, AbstractC1933w.f6883b);
                    this.f6769k += iM8702N;
                    return str;
                }
            }
            if (iM8702N == 0) {
                return "";
            }
            if (iM8702N < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: D */
        public String mo8675D() throws InvalidProtocolBufferException {
            int iM8702N = m8702N();
            if (iM8702N > 0) {
                int i11 = this.f6767i;
                int i12 = this.f6769k;
                if (iM8702N <= i11 - i12) {
                    String strM8332h = Utf8.m8332h(this.f6765g, i12, iM8702N);
                    this.f6769k += iM8702N;
                    return strM8332h;
                }
            }
            if (iM8702N == 0) {
                return "";
            }
            if (iM8702N <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: E */
        public int mo8676E() throws InvalidProtocolBufferException {
            if (mo8684f()) {
                this.f6771m = 0;
                return 0;
            }
            int iM8702N = m8702N();
            this.f6771m = iM8702N;
            if (WireFormat.m8385a(iM8702N) != 0) {
                return this.f6771m;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: F */
        public int mo8677F() {
            return m8702N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: G */
        public long mo8678G() {
            return m8703O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: H */
        public boolean mo8679H(int i11) throws InvalidProtocolBufferException {
            int iM8386b = WireFormat.m8386b(i11);
            if (iM8386b == 0) {
                m8707S();
                return true;
            }
            if (iM8386b == 1) {
                m8706R(8);
                return true;
            }
            if (iM8386b == 2) {
                m8706R(m8702N());
                return true;
            }
            if (iM8386b == 3) {
                m8680I();
                mo8681a(WireFormat.m8387c(WireFormat.m8385a(i11), 4));
                return true;
            }
            if (iM8386b == 4) {
                return false;
            }
            if (iM8386b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            m8706R(4);
            return true;
        }

        /* renamed from: J */
        public byte m8698J() throws InvalidProtocolBufferException {
            int i11 = this.f6769k;
            if (i11 == this.f6767i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f6765g;
            this.f6769k = i11 + 1;
            return bArr[i11];
        }

        /* renamed from: K */
        public byte[] m8699K(int i11) throws InvalidProtocolBufferException {
            if (i11 > 0) {
                int i12 = this.f6767i;
                int i13 = this.f6769k;
                if (i11 <= i12 - i13) {
                    int i14 = i11 + i13;
                    this.f6769k = i14;
                    return Arrays.copyOfRange(this.f6765g, i13, i14);
                }
            }
            if (i11 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i11 == 0) {
                return AbstractC1933w.f6885d;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        /* renamed from: L */
        public int m8700L() throws InvalidProtocolBufferException {
            int i11 = this.f6769k;
            if (this.f6767i - i11 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f6765g;
            this.f6769k = i11 + 4;
            return ((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 16);
        }

        /* renamed from: M */
        public long m8701M() throws InvalidProtocolBufferException {
            int i11 = this.f6769k;
            if (this.f6767i - i11 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f6765g;
            this.f6769k = i11 + 8;
            return ((bArr[i11 + 7] & 255) << 56) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48);
        }

        /* renamed from: N */
        public int m8702N() {
            int i11;
            int i12 = this.f6769k;
            int i13 = this.f6767i;
            if (i13 != i12) {
                byte[] bArr = this.f6765g;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f6769k = i14;
                    return b11;
                }
                if (i13 - i14 >= 9) {
                    int i15 = i12 + 2;
                    int i16 = (bArr[i14] << 7) ^ b11;
                    if (i16 < 0) {
                        i11 = i16 ^ (-128);
                    } else {
                        int i17 = i12 + 3;
                        int i18 = (bArr[i15] << 14) ^ i16;
                        if (i18 >= 0) {
                            i11 = i18 ^ 16256;
                        } else {
                            int i19 = i12 + 4;
                            int i21 = i18 ^ (bArr[i17] << 21);
                            if (i21 < 0) {
                                i11 = (-2080896) ^ i21;
                            } else {
                                i17 = i12 + 5;
                                byte b12 = bArr[i19];
                                int i22 = (i21 ^ (b12 << 28)) ^ 266354560;
                                if (b12 < 0) {
                                    i19 = i12 + 6;
                                    if (bArr[i17] < 0) {
                                        i17 = i12 + 7;
                                        if (bArr[i19] < 0) {
                                            i19 = i12 + 8;
                                            if (bArr[i17] < 0) {
                                                i17 = i12 + 9;
                                                if (bArr[i19] < 0) {
                                                    int i23 = i12 + 10;
                                                    if (bArr[i17] >= 0) {
                                                        i15 = i23;
                                                        i11 = i22;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i11 = i22;
                                }
                                i11 = i22;
                            }
                            i15 = i19;
                        }
                        i15 = i17;
                    }
                    this.f6769k = i15;
                    return i11;
                }
            }
            return (int) m8704P();
        }

        /* renamed from: O */
        public long m8703O() {
            long j11;
            long j12;
            long j13;
            long j14;
            int i11 = this.f6769k;
            int i12 = this.f6767i;
            if (i12 != i11) {
                byte[] bArr = this.f6765g;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f6769k = i13;
                    return b11;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b11;
                    if (i15 < 0) {
                        j11 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            j11 = i17 ^ 16256;
                            i14 = i16;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                j14 = (-2080896) ^ i19;
                            } else {
                                long j15 = i19;
                                i14 = i11 + 5;
                                long j16 = j15 ^ (bArr[i18] << 28);
                                if (j16 >= 0) {
                                    j13 = 266354560;
                                } else {
                                    i18 = i11 + 6;
                                    long j17 = j16 ^ (bArr[i14] << 35);
                                    if (j17 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        i14 = i11 + 7;
                                        j16 = j17 ^ (bArr[i18] << 42);
                                        if (j16 >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            i18 = i11 + 8;
                                            j17 = j16 ^ (bArr[i14] << 49);
                                            if (j17 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                i14 = i11 + 9;
                                                long j18 = (j17 ^ (bArr[i18] << 56)) ^ 71499008037633920L;
                                                if (j18 < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i14] >= 0) {
                                                        i14 = i21;
                                                    }
                                                }
                                                j11 = j18;
                                            }
                                        }
                                    }
                                    j14 = j12 ^ j17;
                                }
                                j11 = j13 ^ j16;
                            }
                            i14 = i18;
                            j11 = j14;
                        }
                    }
                    this.f6769k = i14;
                    return j11;
                }
            }
            return m8704P();
        }

        /* renamed from: P */
        public long m8704P() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m8698J() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: Q */
        public final void m8705Q() {
            int i11 = this.f6767i + this.f6768j;
            this.f6767i = i11;
            int i12 = i11 - this.f6770l;
            int i13 = this.f6773o;
            if (i12 <= i13) {
                this.f6768j = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f6768j = i14;
            this.f6767i = i11 - i14;
        }

        /* renamed from: R */
        public void m8706R(int i11) throws InvalidProtocolBufferException {
            if (i11 >= 0) {
                int i12 = this.f6767i;
                int i13 = this.f6769k;
                if (i11 <= i12 - i13) {
                    this.f6769k = i13 + i11;
                    return;
                }
            }
            if (i11 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        /* renamed from: S */
        public final void m8707S() throws InvalidProtocolBufferException {
            if (this.f6767i - this.f6769k >= 10) {
                m8708T();
            } else {
                m8709U();
            }
        }

        /* renamed from: T */
        public final void m8708T() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f6765g;
                int i12 = this.f6769k;
                this.f6769k = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: U */
        public final void m8709U() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (m8698J() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: a */
        public void mo8681a(int i11) throws InvalidProtocolBufferException {
            if (this.f6771m != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: e */
        public int mo8683e() {
            return this.f6769k - this.f6770l;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: f */
        public boolean mo8684f() {
            return this.f6769k == this.f6767i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: n */
        public void mo8685n(int i11) {
            this.f6773o = i11;
            m8705Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: o */
        public int mo8686o(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iMo8683e = i11 + mo8683e();
            if (iMo8683e < 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            int i12 = this.f6773o;
            if (iMo8683e > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6773o = iMo8683e;
            m8705Q();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: p */
        public boolean mo8687p() {
            return m8703O() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: q */
        public ByteString mo8688q() {
            int iM8702N = m8702N();
            if (iM8702N > 0) {
                int i11 = this.f6767i;
                int i12 = this.f6769k;
                if (iM8702N <= i11 - i12) {
                    ByteString byteStringWrap = (this.f6766h && this.f6772n) ? ByteString.wrap(this.f6765g, i12, iM8702N) : ByteString.copyFrom(this.f6765g, i12, iM8702N);
                    this.f6769k += iM8702N;
                    return byteStringWrap;
                }
            }
            return iM8702N == 0 ? ByteString.EMPTY : ByteString.wrap(m8699K(iM8702N));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: r */
        public double mo8689r() {
            return Double.longBitsToDouble(m8701M());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: s */
        public int mo8690s() {
            return m8702N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: t */
        public int mo8691t() {
            return m8700L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: u */
        public long mo8692u() {
            return m8701M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: v */
        public float mo8693v() {
            return Float.intBitsToFloat(m8700L());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: w */
        public int mo8694w() {
            return m8702N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: x */
        public long mo8695x() {
            return m8703O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: y */
        public int mo8696y() {
            return m8700L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: z */
        public long mo8697z() {
            return m8701M();
        }

        public b(byte[] bArr, int i11, int i12, boolean z11) {
            super();
            this.f6773o = Integer.MAX_VALUE;
            this.f6765g = bArr;
            this.f6767i = i12 + i11;
            this.f6769k = i11;
            this.f6770l = i11;
            this.f6766h = z11;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.i$c */
    public static final class c extends AbstractC1903i {

        /* renamed from: g */
        public final Iterable f6774g;

        /* renamed from: h */
        public final Iterator f6775h;

        /* renamed from: i */
        public ByteBuffer f6776i;

        /* renamed from: j */
        public final boolean f6777j;

        /* renamed from: k */
        public boolean f6778k;

        /* renamed from: l */
        public int f6779l;

        /* renamed from: m */
        public int f6780m;

        /* renamed from: n */
        public int f6781n;

        /* renamed from: o */
        public int f6782o;

        /* renamed from: p */
        public int f6783p;

        /* renamed from: q */
        public int f6784q;

        /* renamed from: r */
        public long f6785r;

        /* renamed from: s */
        public long f6786s;

        /* renamed from: t */
        public long f6787t;

        /* renamed from: u */
        public long f6788u;

        /* renamed from: S */
        private void m8710S() {
            int i11 = this.f6779l + this.f6780m;
            this.f6779l = i11;
            int i12 = i11 - this.f6784q;
            int i13 = this.f6781n;
            if (i12 <= i13) {
                this.f6780m = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f6780m = i14;
            this.f6779l = i11 - i14;
        }

        /* renamed from: V */
        private void m8711V() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (m8714L() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: A */
        public int mo8672A() {
            return AbstractC1903i.m8663c(m8718P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: B */
        public long mo8673B() {
            return AbstractC1903i.m8664d(m8719Q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: C */
        public String mo8674C() throws InvalidProtocolBufferException {
            int iM8718P = m8718P();
            if (iM8718P > 0) {
                long j11 = iM8718P;
                long j12 = this.f6788u;
                long j13 = this.f6785r;
                if (j11 <= j12 - j13) {
                    byte[] bArr = new byte[iM8718P];
                    AbstractC1908j1.m8874p(j13, bArr, 0L, j11);
                    String str = new String(bArr, AbstractC1933w.f6883b);
                    this.f6785r += j11;
                    return str;
                }
            }
            if (iM8718P > 0 && iM8718P <= m8721T()) {
                byte[] bArr2 = new byte[iM8718P];
                m8715M(bArr2, 0, iM8718P);
                return new String(bArr2, AbstractC1933w.f6883b);
            }
            if (iM8718P == 0) {
                return "";
            }
            if (iM8718P < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: D */
        public String mo8675D() throws InvalidProtocolBufferException {
            int iM8718P = m8718P();
            if (iM8718P > 0) {
                long j11 = iM8718P;
                long j12 = this.f6788u;
                long j13 = this.f6785r;
                if (j11 <= j12 - j13) {
                    String strM8331g = Utf8.m8331g(this.f6776i, (int) (j13 - this.f6786s), iM8718P);
                    this.f6785r += j11;
                    return strM8331g;
                }
            }
            if (iM8718P >= 0 && iM8718P <= m8721T()) {
                byte[] bArr = new byte[iM8718P];
                m8715M(bArr, 0, iM8718P);
                return Utf8.m8332h(bArr, 0, iM8718P);
            }
            if (iM8718P == 0) {
                return "";
            }
            if (iM8718P <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: E */
        public int mo8676E() throws InvalidProtocolBufferException {
            if (mo8684f()) {
                this.f6782o = 0;
                return 0;
            }
            int iM8718P = m8718P();
            this.f6782o = iM8718P;
            if (WireFormat.m8385a(iM8718P) != 0) {
                return this.f6782o;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: F */
        public int mo8677F() {
            return m8718P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: G */
        public long mo8678G() {
            return m8719Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: H */
        public boolean mo8679H(int i11) throws InvalidProtocolBufferException {
            int iM8386b = WireFormat.m8386b(i11);
            if (iM8386b == 0) {
                m8711V();
                return true;
            }
            if (iM8386b == 1) {
                m8722U(8);
                return true;
            }
            if (iM8386b == 2) {
                m8722U(m8718P());
                return true;
            }
            if (iM8386b == 3) {
                m8680I();
                mo8681a(WireFormat.m8387c(WireFormat.m8385a(i11), 4));
                return true;
            }
            if (iM8386b == 4) {
                return false;
            }
            if (iM8386b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            m8722U(4);
            return true;
        }

        /* renamed from: J */
        public final long m8712J() {
            return this.f6788u - this.f6785r;
        }

        /* renamed from: K */
        public final void m8713K() throws InvalidProtocolBufferException {
            if (!this.f6775h.hasNext()) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            m8724X();
        }

        /* renamed from: L */
        public byte m8714L() throws InvalidProtocolBufferException {
            if (m8712J() == 0) {
                m8713K();
            }
            long j11 = this.f6785r;
            this.f6785r = 1 + j11;
            return AbstractC1908j1.m8881w(j11);
        }

        /* renamed from: M */
        public final void m8715M(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            if (i12 < 0 || i12 > m8721T()) {
                if (i12 > 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i12 != 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                return;
            }
            int i13 = i12;
            while (i13 > 0) {
                if (m8712J() == 0) {
                    m8713K();
                }
                int iMin = Math.min(i13, (int) m8712J());
                long j11 = iMin;
                AbstractC1908j1.m8874p(this.f6785r, bArr, (i12 - i13) + i11, j11);
                i13 -= iMin;
                this.f6785r += j11;
            }
        }

        /* renamed from: N */
        public int m8716N() {
            if (m8712J() < 4) {
                return (m8714L() & UByte.MAX_VALUE) | ((m8714L() & UByte.MAX_VALUE) << 8) | ((m8714L() & UByte.MAX_VALUE) << 16) | ((m8714L() & UByte.MAX_VALUE) << 24);
            }
            long j11 = this.f6785r;
            this.f6785r = 4 + j11;
            return ((AbstractC1908j1.m8881w(j11 + 3) & UByte.MAX_VALUE) << 24) | (AbstractC1908j1.m8881w(j11) & UByte.MAX_VALUE) | ((AbstractC1908j1.m8881w(1 + j11) & UByte.MAX_VALUE) << 8) | ((AbstractC1908j1.m8881w(2 + j11) & UByte.MAX_VALUE) << 16);
        }

        /* renamed from: O */
        public long m8717O() {
            if (m8712J() < 8) {
                return (m8714L() & 255) | ((m8714L() & 255) << 8) | ((m8714L() & 255) << 16) | ((m8714L() & 255) << 24) | ((m8714L() & 255) << 32) | ((m8714L() & 255) << 40) | ((m8714L() & 255) << 48) | ((m8714L() & 255) << 56);
            }
            this.f6785r = 8 + this.f6785r;
            return ((AbstractC1908j1.m8881w(r0 + 7) & 255) << 56) | ((AbstractC1908j1.m8881w(6 + r0) & 255) << 48) | ((AbstractC1908j1.m8881w(4 + r0) & 255) << 32) | ((AbstractC1908j1.m8881w(2 + r0) & 255) << 16) | (AbstractC1908j1.m8881w(r0) & 255) | ((AbstractC1908j1.m8881w(1 + r0) & 255) << 8) | ((AbstractC1908j1.m8881w(3 + r0) & 255) << 24) | ((AbstractC1908j1.m8881w(5 + r0) & 255) << 40);
        }

        /* renamed from: P */
        public int m8718P() {
            int i11;
            long j11 = this.f6785r;
            if (this.f6788u != j11) {
                long j12 = j11 + 1;
                byte bM8881w = AbstractC1908j1.m8881w(j11);
                if (bM8881w >= 0) {
                    this.f6785r++;
                    return bM8881w;
                }
                if (this.f6788u - this.f6785r >= 10) {
                    long j13 = 2 + j11;
                    int iM8881w = (AbstractC1908j1.m8881w(j12) << 7) ^ bM8881w;
                    if (iM8881w < 0) {
                        i11 = iM8881w ^ (-128);
                    } else {
                        long j14 = 3 + j11;
                        int iM8881w2 = (AbstractC1908j1.m8881w(j13) << 14) ^ iM8881w;
                        if (iM8881w2 >= 0) {
                            i11 = iM8881w2 ^ 16256;
                        } else {
                            long j15 = 4 + j11;
                            int iM8881w3 = iM8881w2 ^ (AbstractC1908j1.m8881w(j14) << 21);
                            if (iM8881w3 < 0) {
                                i11 = (-2080896) ^ iM8881w3;
                            } else {
                                j14 = 5 + j11;
                                byte bM8881w2 = AbstractC1908j1.m8881w(j15);
                                int i12 = (iM8881w3 ^ (bM8881w2 << 28)) ^ 266354560;
                                if (bM8881w2 < 0) {
                                    j15 = 6 + j11;
                                    if (AbstractC1908j1.m8881w(j14) < 0) {
                                        j14 = 7 + j11;
                                        if (AbstractC1908j1.m8881w(j15) < 0) {
                                            j15 = 8 + j11;
                                            if (AbstractC1908j1.m8881w(j14) < 0) {
                                                j14 = 9 + j11;
                                                if (AbstractC1908j1.m8881w(j15) < 0) {
                                                    long j16 = j11 + 10;
                                                    if (AbstractC1908j1.m8881w(j14) >= 0) {
                                                        i11 = i12;
                                                        j13 = j16;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i11 = i12;
                                }
                                i11 = i12;
                            }
                            j13 = j15;
                        }
                        j13 = j14;
                    }
                    this.f6785r = j13;
                    return i11;
                }
            }
            return (int) m8720R();
        }

        /* renamed from: Q */
        public long m8719Q() {
            long j11;
            long j12;
            long j13;
            long j14 = this.f6785r;
            if (this.f6788u != j14) {
                long j15 = j14 + 1;
                byte bM8881w = AbstractC1908j1.m8881w(j14);
                if (bM8881w >= 0) {
                    this.f6785r++;
                    return bM8881w;
                }
                if (this.f6788u - this.f6785r >= 10) {
                    long j16 = 2 + j14;
                    int iM8881w = (AbstractC1908j1.m8881w(j15) << 7) ^ bM8881w;
                    if (iM8881w < 0) {
                        j11 = iM8881w ^ (-128);
                    } else {
                        long j17 = 3 + j14;
                        int iM8881w2 = (AbstractC1908j1.m8881w(j16) << 14) ^ iM8881w;
                        if (iM8881w2 >= 0) {
                            j11 = iM8881w2 ^ 16256;
                            j16 = j17;
                        } else {
                            long j18 = 4 + j14;
                            int iM8881w3 = iM8881w2 ^ (AbstractC1908j1.m8881w(j17) << 21);
                            if (iM8881w3 < 0) {
                                j11 = (-2080896) ^ iM8881w3;
                                j16 = j18;
                            } else {
                                long j19 = 5 + j14;
                                long jM8881w = (AbstractC1908j1.m8881w(j18) << 28) ^ iM8881w3;
                                if (jM8881w >= 0) {
                                    j13 = 266354560;
                                } else {
                                    long j21 = 6 + j14;
                                    long jM8881w2 = jM8881w ^ (AbstractC1908j1.m8881w(j19) << 35);
                                    if (jM8881w2 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        j19 = 7 + j14;
                                        jM8881w = jM8881w2 ^ (AbstractC1908j1.m8881w(j21) << 42);
                                        if (jM8881w >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            j21 = 8 + j14;
                                            jM8881w2 = jM8881w ^ (AbstractC1908j1.m8881w(j19) << 49);
                                            if (jM8881w2 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                j19 = 9 + j14;
                                                long jM8881w3 = (jM8881w2 ^ (AbstractC1908j1.m8881w(j21) << 56)) ^ 71499008037633920L;
                                                if (jM8881w3 < 0) {
                                                    long j22 = j14 + 10;
                                                    if (AbstractC1908j1.m8881w(j19) >= 0) {
                                                        j16 = j22;
                                                        j11 = jM8881w3;
                                                    }
                                                } else {
                                                    j11 = jM8881w3;
                                                    j16 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j11 = j12 ^ jM8881w2;
                                    j16 = j21;
                                }
                                j11 = j13 ^ jM8881w;
                                j16 = j19;
                            }
                        }
                    }
                    this.f6785r = j16;
                    return j11;
                }
            }
            return m8720R();
        }

        /* renamed from: R */
        public long m8720R() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m8714L() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: T */
        public final int m8721T() {
            return (int) (((this.f6779l - this.f6783p) - this.f6785r) + this.f6786s);
        }

        /* renamed from: U */
        public void m8722U(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0 || i11 > ((this.f6779l - this.f6783p) - this.f6785r) + this.f6786s) {
                if (i11 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            while (i11 > 0) {
                if (m8712J() == 0) {
                    m8713K();
                }
                int iMin = Math.min(i11, (int) m8712J());
                i11 -= iMin;
                this.f6785r += iMin;
            }
        }

        /* renamed from: W */
        public final ByteBuffer m8723W(int i11, int i12) {
            int iPosition = this.f6776i.position();
            int iLimit = this.f6776i.limit();
            ByteBuffer byteBuffer = this.f6776i;
            try {
                try {
                    byteBuffer.position(i11);
                    byteBuffer.limit(i12);
                    return this.f6776i.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        /* renamed from: X */
        public final void m8724X() {
            ByteBuffer byteBuffer = (ByteBuffer) this.f6775h.next();
            this.f6776i = byteBuffer;
            this.f6783p += (int) (this.f6785r - this.f6786s);
            long jPosition = byteBuffer.position();
            this.f6785r = jPosition;
            this.f6786s = jPosition;
            this.f6788u = this.f6776i.limit();
            long jM8869k = AbstractC1908j1.m8869k(this.f6776i);
            this.f6787t = jM8869k;
            this.f6785r += jM8869k;
            this.f6786s += jM8869k;
            this.f6788u += jM8869k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: a */
        public void mo8681a(int i11) throws InvalidProtocolBufferException {
            if (this.f6782o != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: e */
        public int mo8683e() {
            return (int) (((this.f6783p - this.f6784q) + this.f6785r) - this.f6786s);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: f */
        public boolean mo8684f() {
            return (((long) this.f6783p) + this.f6785r) - this.f6786s == ((long) this.f6779l);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: n */
        public void mo8685n(int i11) {
            this.f6781n = i11;
            m8710S();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: o */
        public int mo8686o(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iMo8683e = i11 + mo8683e();
            int i12 = this.f6781n;
            if (iMo8683e > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6781n = iMo8683e;
            m8710S();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: p */
        public boolean mo8687p() {
            return m8719Q() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: q */
        public ByteString mo8688q() throws InvalidProtocolBufferException {
            int iM8718P = m8718P();
            if (iM8718P > 0) {
                long j11 = iM8718P;
                long j12 = this.f6788u;
                long j13 = this.f6785r;
                if (j11 <= j12 - j13) {
                    if (this.f6777j && this.f6778k) {
                        int i11 = (int) (j13 - this.f6787t);
                        ByteString byteStringWrap = ByteString.wrap(m8723W(i11, iM8718P + i11));
                        this.f6785r += j11;
                        return byteStringWrap;
                    }
                    byte[] bArr = new byte[iM8718P];
                    AbstractC1908j1.m8874p(j13, bArr, 0L, j11);
                    this.f6785r += j11;
                    return ByteString.wrap(bArr);
                }
            }
            if (iM8718P <= 0 || iM8718P > m8721T()) {
                if (iM8718P == 0) {
                    return ByteString.EMPTY;
                }
                if (iM8718P < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (!this.f6777j || !this.f6778k) {
                byte[] bArr2 = new byte[iM8718P];
                m8715M(bArr2, 0, iM8718P);
                return ByteString.wrap(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iM8718P > 0) {
                if (m8712J() == 0) {
                    m8713K();
                }
                int iMin = Math.min(iM8718P, (int) m8712J());
                int i12 = (int) (this.f6785r - this.f6787t);
                arrayList.add(ByteString.wrap(m8723W(i12, i12 + iMin)));
                iM8718P -= iMin;
                this.f6785r += iMin;
            }
            return ByteString.copyFrom(arrayList);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: r */
        public double mo8689r() {
            return Double.longBitsToDouble(m8717O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: s */
        public int mo8690s() {
            return m8718P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: t */
        public int mo8691t() {
            return m8716N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: u */
        public long mo8692u() {
            return m8717O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: v */
        public float mo8693v() {
            return Float.intBitsToFloat(m8716N());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: w */
        public int mo8694w() {
            return m8718P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: x */
        public long mo8695x() {
            return m8719Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: y */
        public int mo8696y() {
            return m8716N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: z */
        public long mo8697z() {
            return m8717O();
        }

        public c(Iterable iterable, int i11, boolean z11) {
            super();
            this.f6781n = Integer.MAX_VALUE;
            this.f6779l = i11;
            this.f6774g = iterable;
            this.f6775h = iterable.iterator();
            this.f6777j = z11;
            this.f6783p = 0;
            this.f6784q = 0;
            if (i11 != 0) {
                m8724X();
                return;
            }
            this.f6776i = AbstractC1933w.f6886e;
            this.f6785r = 0L;
            this.f6786s = 0L;
            this.f6788u = 0L;
            this.f6787t = 0L;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.i$d */
    public static final class d extends AbstractC1903i {

        /* renamed from: g */
        public final InputStream f6789g;

        /* renamed from: h */
        public final byte[] f6790h;

        /* renamed from: i */
        public int f6791i;

        /* renamed from: j */
        public int f6792j;

        /* renamed from: k */
        public int f6793k;

        /* renamed from: l */
        public int f6794l;

        /* renamed from: m */
        public int f6795m;

        /* renamed from: n */
        public int f6796n;

        /* renamed from: J */
        public static int m8725J(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e11) {
                e11.setThrownFromInputStream();
                throw e11;
            }
        }

        /* renamed from: K */
        public static int m8726K(InputStream inputStream, byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i11, i12);
            } catch (InvalidProtocolBufferException e11) {
                e11.setThrownFromInputStream();
                throw e11;
            }
        }

        /* renamed from: V */
        private void m8727V() {
            int i11 = this.f6791i + this.f6792j;
            this.f6791i = i11;
            int i12 = this.f6795m + i11;
            int i13 = this.f6796n;
            if (i12 <= i13) {
                this.f6792j = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f6792j = i14;
            this.f6791i = i11 - i14;
        }

        /* renamed from: X */
        public static long m8728X(InputStream inputStream, long j11) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j11);
            } catch (InvalidProtocolBufferException e11) {
                e11.setThrownFromInputStream();
                throw e11;
            }
        }

        /* renamed from: a0 */
        private void m8729a0() throws InvalidProtocolBufferException {
            if (this.f6791i - this.f6793k >= 10) {
                m8730b0();
            } else {
                m8731c0();
            }
        }

        /* renamed from: b0 */
        private void m8730b0() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f6790h;
                int i12 = this.f6793k;
                this.f6793k = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: c0 */
        private void m8731c0() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (m8733M() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: A */
        public int mo8672A() {
            return AbstractC1903i.m8663c(m8739S());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: B */
        public long mo8673B() {
            return AbstractC1903i.m8664d(m8740T());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: C */
        public String mo8674C() throws InvalidProtocolBufferException {
            int iM8739S = m8739S();
            if (iM8739S > 0) {
                int i11 = this.f6791i;
                int i12 = this.f6793k;
                if (iM8739S <= i11 - i12) {
                    String str = new String(this.f6790h, i12, iM8739S, AbstractC1933w.f6883b);
                    this.f6793k += iM8739S;
                    return str;
                }
            }
            if (iM8739S == 0) {
                return "";
            }
            if (iM8739S < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (iM8739S > this.f6791i) {
                return new String(m8734N(iM8739S, false), AbstractC1933w.f6883b);
            }
            m8742W(iM8739S);
            String str2 = new String(this.f6790h, this.f6793k, iM8739S, AbstractC1933w.f6883b);
            this.f6793k += iM8739S;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: D */
        public String mo8675D() throws IOException {
            byte[] bArrM8734N;
            int iM8739S = m8739S();
            int i11 = this.f6793k;
            int i12 = this.f6791i;
            if (iM8739S <= i12 - i11 && iM8739S > 0) {
                bArrM8734N = this.f6790h;
                this.f6793k = i11 + iM8739S;
            } else {
                if (iM8739S == 0) {
                    return "";
                }
                if (iM8739S < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                i11 = 0;
                if (iM8739S <= i12) {
                    m8742W(iM8739S);
                    bArrM8734N = this.f6790h;
                    this.f6793k = iM8739S;
                } else {
                    bArrM8734N = m8734N(iM8739S, false);
                }
            }
            return Utf8.m8332h(bArrM8734N, i11, iM8739S);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: E */
        public int mo8676E() throws InvalidProtocolBufferException {
            if (mo8684f()) {
                this.f6794l = 0;
                return 0;
            }
            int iM8739S = m8739S();
            this.f6794l = iM8739S;
            if (WireFormat.m8385a(iM8739S) != 0) {
                return this.f6794l;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: F */
        public int mo8677F() {
            return m8739S();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: G */
        public long mo8678G() {
            return m8740T();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: H */
        public boolean mo8679H(int i11) throws InvalidProtocolBufferException {
            int iM8386b = WireFormat.m8386b(i11);
            if (iM8386b == 0) {
                m8729a0();
                return true;
            }
            if (iM8386b == 1) {
                m8743Y(8);
                return true;
            }
            if (iM8386b == 2) {
                m8743Y(m8739S());
                return true;
            }
            if (iM8386b == 3) {
                m8680I();
                mo8681a(WireFormat.m8387c(WireFormat.m8385a(i11), 4));
                return true;
            }
            if (iM8386b == 4) {
                return false;
            }
            if (iM8386b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            m8743Y(4);
            return true;
        }

        /* renamed from: L */
        public final ByteString m8732L(int i11) throws IOException {
            byte[] bArrM8735O = m8735O(i11);
            if (bArrM8735O != null) {
                return ByteString.copyFrom(bArrM8735O);
            }
            int i12 = this.f6793k;
            int i13 = this.f6791i;
            int length = i13 - i12;
            this.f6795m += i13;
            this.f6793k = 0;
            this.f6791i = 0;
            List<byte[]> listM8736P = m8736P(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f6790h, i12, bArr, 0, length);
            for (byte[] bArr2 : listM8736P) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.wrap(bArr);
        }

        /* renamed from: M */
        public byte m8733M() throws InvalidProtocolBufferException {
            if (this.f6793k == this.f6791i) {
                m8742W(1);
            }
            byte[] bArr = this.f6790h;
            int i11 = this.f6793k;
            this.f6793k = i11 + 1;
            return bArr[i11];
        }

        /* renamed from: N */
        public final byte[] m8734N(int i11, boolean z11) throws IOException {
            byte[] bArrM8735O = m8735O(i11);
            if (bArrM8735O != null) {
                return z11 ? (byte[]) bArrM8735O.clone() : bArrM8735O;
            }
            int i12 = this.f6793k;
            int i13 = this.f6791i;
            int length = i13 - i12;
            this.f6795m += i13;
            this.f6793k = 0;
            this.f6791i = 0;
            List<byte[]> listM8736P = m8736P(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f6790h, i12, bArr, 0, length);
            for (byte[] bArr2 : listM8736P) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* renamed from: O */
        public final byte[] m8735O(int i11) throws InvalidProtocolBufferException {
            if (i11 == 0) {
                return AbstractC1933w.f6885d;
            }
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = this.f6795m;
            int i13 = this.f6793k;
            int i14 = i12 + i13 + i11;
            if (i14 - this.f6762c > 0) {
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i15 = this.f6796n;
            if (i14 > i15) {
                m8743Y((i15 - i12) - i13);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i16 = this.f6791i - i13;
            int i17 = i11 - i16;
            if (i17 >= 4096 && i17 > m8725J(this.f6789g)) {
                return null;
            }
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f6790h, this.f6793k, bArr, 0, i16);
            this.f6795m += this.f6791i;
            this.f6793k = 0;
            this.f6791i = 0;
            while (i16 < i11) {
                int iM8726K = m8726K(this.f6789g, bArr, i16, i11 - i16);
                if (iM8726K == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f6795m += iM8726K;
                i16 += iM8726K;
            }
            return bArr;
        }

        /* renamed from: P */
        public final List m8736P(int i11) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i11 > 0) {
                int iMin = Math.min(i11, 4096);
                byte[] bArr = new byte[iMin];
                int i12 = 0;
                while (i12 < iMin) {
                    int i13 = this.f6789g.read(bArr, i12, iMin - i12);
                    if (i13 == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.f6795m += i13;
                    i12 += i13;
                }
                i11 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* renamed from: Q */
        public int m8737Q() throws InvalidProtocolBufferException {
            int i11 = this.f6793k;
            if (this.f6791i - i11 < 4) {
                m8742W(4);
                i11 = this.f6793k;
            }
            byte[] bArr = this.f6790h;
            this.f6793k = i11 + 4;
            return ((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 16);
        }

        /* renamed from: R */
        public long m8738R() throws InvalidProtocolBufferException {
            int i11 = this.f6793k;
            if (this.f6791i - i11 < 8) {
                m8742W(8);
                i11 = this.f6793k;
            }
            byte[] bArr = this.f6790h;
            this.f6793k = i11 + 8;
            return ((bArr[i11 + 7] & 255) << 56) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48);
        }

        /* renamed from: S */
        public int m8739S() {
            int i11;
            int i12 = this.f6793k;
            int i13 = this.f6791i;
            if (i13 != i12) {
                byte[] bArr = this.f6790h;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f6793k = i14;
                    return b11;
                }
                if (i13 - i14 >= 9) {
                    int i15 = i12 + 2;
                    int i16 = (bArr[i14] << 7) ^ b11;
                    if (i16 < 0) {
                        i11 = i16 ^ (-128);
                    } else {
                        int i17 = i12 + 3;
                        int i18 = (bArr[i15] << 14) ^ i16;
                        if (i18 >= 0) {
                            i11 = i18 ^ 16256;
                        } else {
                            int i19 = i12 + 4;
                            int i21 = i18 ^ (bArr[i17] << 21);
                            if (i21 < 0) {
                                i11 = (-2080896) ^ i21;
                            } else {
                                i17 = i12 + 5;
                                byte b12 = bArr[i19];
                                int i22 = (i21 ^ (b12 << 28)) ^ 266354560;
                                if (b12 < 0) {
                                    i19 = i12 + 6;
                                    if (bArr[i17] < 0) {
                                        i17 = i12 + 7;
                                        if (bArr[i19] < 0) {
                                            i19 = i12 + 8;
                                            if (bArr[i17] < 0) {
                                                i17 = i12 + 9;
                                                if (bArr[i19] < 0) {
                                                    int i23 = i12 + 10;
                                                    if (bArr[i17] >= 0) {
                                                        i15 = i23;
                                                        i11 = i22;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i11 = i22;
                                }
                                i11 = i22;
                            }
                            i15 = i19;
                        }
                        i15 = i17;
                    }
                    this.f6793k = i15;
                    return i11;
                }
            }
            return (int) m8741U();
        }

        /* renamed from: T */
        public long m8740T() {
            long j11;
            long j12;
            long j13;
            long j14;
            int i11 = this.f6793k;
            int i12 = this.f6791i;
            if (i12 != i11) {
                byte[] bArr = this.f6790h;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f6793k = i13;
                    return b11;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b11;
                    if (i15 < 0) {
                        j11 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            j11 = i17 ^ 16256;
                            i14 = i16;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                j14 = (-2080896) ^ i19;
                            } else {
                                long j15 = i19;
                                i14 = i11 + 5;
                                long j16 = j15 ^ (bArr[i18] << 28);
                                if (j16 >= 0) {
                                    j13 = 266354560;
                                } else {
                                    i18 = i11 + 6;
                                    long j17 = j16 ^ (bArr[i14] << 35);
                                    if (j17 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        i14 = i11 + 7;
                                        j16 = j17 ^ (bArr[i18] << 42);
                                        if (j16 >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            i18 = i11 + 8;
                                            j17 = j16 ^ (bArr[i14] << 49);
                                            if (j17 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                i14 = i11 + 9;
                                                long j18 = (j17 ^ (bArr[i18] << 56)) ^ 71499008037633920L;
                                                if (j18 < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i14] >= 0) {
                                                        i14 = i21;
                                                    }
                                                }
                                                j11 = j18;
                                            }
                                        }
                                    }
                                    j14 = j12 ^ j17;
                                }
                                j11 = j13 ^ j16;
                            }
                            i14 = i18;
                            j11 = j14;
                        }
                    }
                    this.f6793k = i14;
                    return j11;
                }
            }
            return m8741U();
        }

        /* renamed from: U */
        public long m8741U() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m8733M() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: W */
        public final void m8742W(int i11) throws InvalidProtocolBufferException {
            if (m8745d0(i11)) {
                return;
            }
            if (i11 <= (this.f6762c - this.f6795m) - this.f6793k) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }

        /* renamed from: Y */
        public void m8743Y(int i11) throws InvalidProtocolBufferException {
            int i12 = this.f6791i;
            int i13 = this.f6793k;
            if (i11 > i12 - i13 || i11 < 0) {
                m8744Z(i11);
            } else {
                this.f6793k = i13 + i11;
            }
        }

        /* renamed from: Z */
        public final void m8744Z(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = this.f6795m;
            int i13 = this.f6793k;
            int i14 = i12 + i13 + i11;
            int i15 = this.f6796n;
            if (i14 > i15) {
                m8743Y((i15 - i12) - i13);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6795m = i12 + i13;
            int i16 = this.f6791i - i13;
            this.f6791i = 0;
            this.f6793k = 0;
            while (i16 < i11) {
                try {
                    long j11 = i11 - i16;
                    long jM8728X = m8728X(this.f6789g, j11);
                    if (jM8728X < 0 || jM8728X > j11) {
                        throw new IllegalStateException(this.f6789g.getClass() + "#skip returned invalid result: " + jM8728X + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM8728X == 0) {
                        break;
                    } else {
                        i16 += (int) jM8728X;
                    }
                } finally {
                    this.f6795m += i16;
                    m8727V();
                }
            }
            if (i16 >= i11) {
                return;
            }
            int i17 = this.f6791i;
            int i18 = i17 - this.f6793k;
            this.f6793k = i17;
            m8742W(1);
            while (true) {
                int i19 = i11 - i18;
                int i21 = this.f6791i;
                if (i19 <= i21) {
                    this.f6793k = i19;
                    return;
                } else {
                    i18 += i21;
                    this.f6793k = i21;
                    m8742W(1);
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: a */
        public void mo8681a(int i11) throws InvalidProtocolBufferException {
            if (this.f6794l != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        /* renamed from: d0 */
        public final boolean m8745d0(int i11) throws InvalidProtocolBufferException {
            int i12 = this.f6793k;
            int i13 = i12 + i11;
            int i14 = this.f6791i;
            if (i13 <= i14) {
                throw new IllegalStateException("refillBuffer() called when " + i11 + " bytes were already available in buffer");
            }
            int i15 = this.f6762c;
            int i16 = this.f6795m;
            if (i11 > (i15 - i16) - i12 || i16 + i12 + i11 > this.f6796n) {
                return false;
            }
            if (i12 > 0) {
                if (i14 > i12) {
                    byte[] bArr = this.f6790h;
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f6795m += i12;
                this.f6791i -= i12;
                this.f6793k = 0;
            }
            InputStream inputStream = this.f6789g;
            byte[] bArr2 = this.f6790h;
            int i17 = this.f6791i;
            int iM8726K = m8726K(inputStream, bArr2, i17, Math.min(bArr2.length - i17, (this.f6762c - this.f6795m) - i17));
            if (iM8726K == 0 || iM8726K < -1 || iM8726K > this.f6790h.length) {
                throw new IllegalStateException(this.f6789g.getClass() + "#read(byte[]) returned invalid result: " + iM8726K + "\nThe InputStream implementation is buggy.");
            }
            if (iM8726K <= 0) {
                return false;
            }
            this.f6791i += iM8726K;
            m8727V();
            if (this.f6791i >= i11) {
                return true;
            }
            return m8745d0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: e */
        public int mo8683e() {
            return this.f6795m + this.f6793k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: f */
        public boolean mo8684f() {
            return this.f6793k == this.f6791i && !m8745d0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: n */
        public void mo8685n(int i11) {
            this.f6796n = i11;
            m8727V();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: o */
        public int mo8686o(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = i11 + this.f6795m + this.f6793k;
            if (i12 < 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            int i13 = this.f6796n;
            if (i12 > i13) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6796n = i12;
            m8727V();
            return i13;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: p */
        public boolean mo8687p() {
            return m8740T() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: q */
        public ByteString mo8688q() throws InvalidProtocolBufferException {
            int iM8739S = m8739S();
            int i11 = this.f6791i;
            int i12 = this.f6793k;
            if (iM8739S <= i11 - i12 && iM8739S > 0) {
                ByteString byteStringCopyFrom = ByteString.copyFrom(this.f6790h, i12, iM8739S);
                this.f6793k += iM8739S;
                return byteStringCopyFrom;
            }
            if (iM8739S == 0) {
                return ByteString.EMPTY;
            }
            if (iM8739S >= 0) {
                return m8732L(iM8739S);
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: r */
        public double mo8689r() {
            return Double.longBitsToDouble(m8738R());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: s */
        public int mo8690s() {
            return m8739S();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: t */
        public int mo8691t() {
            return m8737Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: u */
        public long mo8692u() {
            return m8738R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: v */
        public float mo8693v() {
            return Float.intBitsToFloat(m8737Q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: w */
        public int mo8694w() {
            return m8739S();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: x */
        public long mo8695x() {
            return m8740T();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: y */
        public int mo8696y() {
            return m8737Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: z */
        public long mo8697z() {
            return m8738R();
        }

        public d(InputStream inputStream, int i11) {
            super();
            this.f6796n = Integer.MAX_VALUE;
            AbstractC1933w.m9077b(inputStream, "input");
            this.f6789g = inputStream;
            this.f6790h = new byte[i11];
            this.f6791i = 0;
            this.f6793k = 0;
            this.f6795m = 0;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.i$e */
    public static final class e extends AbstractC1903i {

        /* renamed from: g */
        public final ByteBuffer f6797g;

        /* renamed from: h */
        public final boolean f6798h;

        /* renamed from: i */
        public final long f6799i;

        /* renamed from: j */
        public long f6800j;

        /* renamed from: k */
        public long f6801k;

        /* renamed from: l */
        public long f6802l;

        /* renamed from: m */
        public int f6803m;

        /* renamed from: n */
        public int f6804n;

        /* renamed from: o */
        public boolean f6805o;

        /* renamed from: p */
        public int f6806p;

        /* renamed from: K */
        public static boolean m8746K() {
            return AbstractC1908j1.m8843J();
        }

        /* renamed from: R */
        private void m8747R() {
            long j11 = this.f6800j + this.f6803m;
            this.f6800j = j11;
            int i11 = (int) (j11 - this.f6802l);
            int i12 = this.f6806p;
            if (i11 <= i12) {
                this.f6803m = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f6803m = i13;
            this.f6800j = j11 - i13;
        }

        /* renamed from: S */
        private int m8748S() {
            return (int) (this.f6800j - this.f6801k);
        }

        /* renamed from: U */
        private void m8749U() throws InvalidProtocolBufferException {
            if (m8748S() >= 10) {
                m8750V();
            } else {
                m8751W();
            }
        }

        /* renamed from: V */
        private void m8750V() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                long j11 = this.f6801k;
                this.f6801k = 1 + j11;
                if (AbstractC1908j1.m8881w(j11) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: W */
        private void m8751W() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (m8753L() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: A */
        public int mo8672A() {
            return AbstractC1903i.m8663c(m8756O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: B */
        public long mo8673B() {
            return AbstractC1903i.m8664d(m8757P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: C */
        public String mo8674C() throws InvalidProtocolBufferException {
            int iM8756O = m8756O();
            if (iM8756O <= 0 || iM8756O > m8748S()) {
                if (iM8756O == 0) {
                    return "";
                }
                if (iM8756O < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[iM8756O];
            long j11 = iM8756O;
            AbstractC1908j1.m8874p(this.f6801k, bArr, 0L, j11);
            String str = new String(bArr, AbstractC1933w.f6883b);
            this.f6801k += j11;
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: D */
        public String mo8675D() throws InvalidProtocolBufferException {
            int iM8756O = m8756O();
            if (iM8756O > 0 && iM8756O <= m8748S()) {
                String strM8331g = Utf8.m8331g(this.f6797g, m8752J(this.f6801k), iM8756O);
                this.f6801k += iM8756O;
                return strM8331g;
            }
            if (iM8756O == 0) {
                return "";
            }
            if (iM8756O <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: E */
        public int mo8676E() throws InvalidProtocolBufferException {
            if (mo8684f()) {
                this.f6804n = 0;
                return 0;
            }
            int iM8756O = m8756O();
            this.f6804n = iM8756O;
            if (WireFormat.m8385a(iM8756O) != 0) {
                return this.f6804n;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: F */
        public int mo8677F() {
            return m8756O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: G */
        public long mo8678G() {
            return m8757P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: H */
        public boolean mo8679H(int i11) throws InvalidProtocolBufferException {
            int iM8386b = WireFormat.m8386b(i11);
            if (iM8386b == 0) {
                m8749U();
                return true;
            }
            if (iM8386b == 1) {
                m8759T(8);
                return true;
            }
            if (iM8386b == 2) {
                m8759T(m8756O());
                return true;
            }
            if (iM8386b == 3) {
                m8680I();
                mo8681a(WireFormat.m8387c(WireFormat.m8385a(i11), 4));
                return true;
            }
            if (iM8386b == 4) {
                return false;
            }
            if (iM8386b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            m8759T(4);
            return true;
        }

        /* renamed from: J */
        public final int m8752J(long j11) {
            return (int) (j11 - this.f6799i);
        }

        /* renamed from: L */
        public byte m8753L() throws InvalidProtocolBufferException {
            long j11 = this.f6801k;
            if (j11 == this.f6800j) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6801k = 1 + j11;
            return AbstractC1908j1.m8881w(j11);
        }

        /* renamed from: M */
        public int m8754M() throws InvalidProtocolBufferException {
            long j11 = this.f6801k;
            if (this.f6800j - j11 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6801k = 4 + j11;
            return ((AbstractC1908j1.m8881w(j11 + 3) & UByte.MAX_VALUE) << 24) | (AbstractC1908j1.m8881w(j11) & UByte.MAX_VALUE) | ((AbstractC1908j1.m8881w(1 + j11) & UByte.MAX_VALUE) << 8) | ((AbstractC1908j1.m8881w(2 + j11) & UByte.MAX_VALUE) << 16);
        }

        /* renamed from: N */
        public long m8755N() throws InvalidProtocolBufferException {
            long j11 = this.f6801k;
            if (this.f6800j - j11 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6801k = 8 + j11;
            return ((AbstractC1908j1.m8881w(j11 + 7) & 255) << 56) | (AbstractC1908j1.m8881w(j11) & 255) | ((AbstractC1908j1.m8881w(1 + j11) & 255) << 8) | ((AbstractC1908j1.m8881w(2 + j11) & 255) << 16) | ((AbstractC1908j1.m8881w(3 + j11) & 255) << 24) | ((AbstractC1908j1.m8881w(4 + j11) & 255) << 32) | ((AbstractC1908j1.m8881w(5 + j11) & 255) << 40) | ((AbstractC1908j1.m8881w(6 + j11) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r3) < 0) goto L34;
         */
        /* renamed from: O */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int m8756O() {
            /*
                r10 = this;
                long r0 = r10.f6801k
                long r2 = r10.f6800j
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r0)
                if (r4 < 0) goto L16
                r10.f6801k = r2
                return r4
            L16:
                long r5 = r10.f6800j
                long r5 = r5 - r2
                r7 = 9
                int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r9 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = androidx.datastore.preferences.protobuf.AbstractC1908j1.m8881w(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r10.m8758Q()
                int r1 = (int) r0
                return r1
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r10.f6801k = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.AbstractC1903i.e.m8756O():int");
        }

        /* renamed from: P */
        public long m8757P() {
            long j11;
            long j12;
            long j13;
            int i11;
            long j14 = this.f6801k;
            if (this.f6800j != j14) {
                long j15 = 1 + j14;
                byte bM8881w = AbstractC1908j1.m8881w(j14);
                if (bM8881w >= 0) {
                    this.f6801k = j15;
                    return bM8881w;
                }
                if (this.f6800j - j15 >= 9) {
                    long j16 = 2 + j14;
                    int iM8881w = (AbstractC1908j1.m8881w(j15) << 7) ^ bM8881w;
                    if (iM8881w >= 0) {
                        long j17 = 3 + j14;
                        int iM8881w2 = iM8881w ^ (AbstractC1908j1.m8881w(j16) << 14);
                        if (iM8881w2 >= 0) {
                            j11 = iM8881w2 ^ 16256;
                            j16 = j17;
                        } else {
                            j16 = 4 + j14;
                            int iM8881w3 = iM8881w2 ^ (AbstractC1908j1.m8881w(j17) << 21);
                            if (iM8881w3 < 0) {
                                i11 = (-2080896) ^ iM8881w3;
                            } else {
                                long j18 = 5 + j14;
                                long jM8881w = iM8881w3 ^ (AbstractC1908j1.m8881w(j16) << 28);
                                if (jM8881w >= 0) {
                                    j13 = 266354560;
                                } else {
                                    long j19 = 6 + j14;
                                    long jM8881w2 = jM8881w ^ (AbstractC1908j1.m8881w(j18) << 35);
                                    if (jM8881w2 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        j18 = 7 + j14;
                                        jM8881w = jM8881w2 ^ (AbstractC1908j1.m8881w(j19) << 42);
                                        if (jM8881w >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j14;
                                            jM8881w2 = jM8881w ^ (AbstractC1908j1.m8881w(j18) << 49);
                                            if (jM8881w2 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                long j21 = 9 + j14;
                                                long jM8881w3 = (jM8881w2 ^ (AbstractC1908j1.m8881w(j19) << 56)) ^ 71499008037633920L;
                                                if (jM8881w3 < 0) {
                                                    long j22 = j14 + 10;
                                                    if (AbstractC1908j1.m8881w(j21) >= 0) {
                                                        j16 = j22;
                                                        j11 = jM8881w3;
                                                    }
                                                } else {
                                                    j11 = jM8881w3;
                                                    j16 = j21;
                                                }
                                            }
                                        }
                                    }
                                    j11 = j12 ^ jM8881w2;
                                    j16 = j19;
                                }
                                j11 = j13 ^ jM8881w;
                                j16 = j18;
                            }
                        }
                        this.f6801k = j16;
                        return j11;
                    }
                    i11 = iM8881w ^ (-128);
                    j11 = i11;
                    this.f6801k = j16;
                    return j11;
                }
            }
            return m8758Q();
        }

        /* renamed from: Q */
        public long m8758Q() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m8753L() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: T */
        public void m8759T(int i11) throws InvalidProtocolBufferException {
            if (i11 >= 0 && i11 <= m8748S()) {
                this.f6801k += i11;
            } else {
                if (i11 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        /* renamed from: X */
        public final ByteBuffer m8760X(long j11, long j12) {
            int iPosition = this.f6797g.position();
            int iLimit = this.f6797g.limit();
            ByteBuffer byteBuffer = this.f6797g;
            try {
                try {
                    byteBuffer.position(m8752J(j11));
                    byteBuffer.limit(m8752J(j12));
                    return this.f6797g.slice();
                } catch (IllegalArgumentException e11) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionTruncatedMessage = InvalidProtocolBufferException.truncatedMessage();
                    invalidProtocolBufferExceptionTruncatedMessage.initCause(e11);
                    throw invalidProtocolBufferExceptionTruncatedMessage;
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: a */
        public void mo8681a(int i11) throws InvalidProtocolBufferException {
            if (this.f6804n != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: e */
        public int mo8683e() {
            return (int) (this.f6801k - this.f6802l);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: f */
        public boolean mo8684f() {
            return this.f6801k == this.f6800j;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: n */
        public void mo8685n(int i11) {
            this.f6806p = i11;
            m8747R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: o */
        public int mo8686o(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iMo8683e = i11 + mo8683e();
            int i12 = this.f6806p;
            if (iMo8683e > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6806p = iMo8683e;
            m8747R();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: p */
        public boolean mo8687p() {
            return m8757P() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: q */
        public ByteString mo8688q() throws InvalidProtocolBufferException {
            int iM8756O = m8756O();
            if (iM8756O <= 0 || iM8756O > m8748S()) {
                if (iM8756O == 0) {
                    return ByteString.EMPTY;
                }
                if (iM8756O < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f6798h && this.f6805o) {
                long j11 = this.f6801k;
                long j12 = iM8756O;
                ByteBuffer byteBufferM8760X = m8760X(j11, j11 + j12);
                this.f6801k += j12;
                return ByteString.wrap(byteBufferM8760X);
            }
            byte[] bArr = new byte[iM8756O];
            long j13 = iM8756O;
            AbstractC1908j1.m8874p(this.f6801k, bArr, 0L, j13);
            this.f6801k += j13;
            return ByteString.wrap(bArr);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: r */
        public double mo8689r() {
            return Double.longBitsToDouble(m8755N());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: s */
        public int mo8690s() {
            return m8756O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: t */
        public int mo8691t() {
            return m8754M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: u */
        public long mo8692u() {
            return m8755N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: v */
        public float mo8693v() {
            return Float.intBitsToFloat(m8754M());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: w */
        public int mo8694w() {
            return m8756O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: x */
        public long mo8695x() {
            return m8757P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: y */
        public int mo8696y() {
            return m8754M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1903i
        /* renamed from: z */
        public long mo8697z() {
            return m8755N();
        }

        public e(ByteBuffer byteBuffer, boolean z11) {
            super();
            this.f6806p = Integer.MAX_VALUE;
            this.f6797g = byteBuffer;
            long jM8869k = AbstractC1908j1.m8869k(byteBuffer);
            this.f6799i = jM8869k;
            this.f6800j = byteBuffer.limit() + jM8869k;
            long jPosition = jM8869k + byteBuffer.position();
            this.f6801k = jPosition;
            this.f6802l = jPosition;
            this.f6798h = z11;
        }
    }

    /* renamed from: c */
    public static int m8663c(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    /* renamed from: d */
    public static long m8664d(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    /* renamed from: g */
    public static AbstractC1903i m8665g(InputStream inputStream) {
        return m8666h(inputStream, 4096);
    }

    /* renamed from: h */
    public static AbstractC1903i m8666h(InputStream inputStream, int i11) {
        if (i11 > 0) {
            return inputStream == null ? m8669k(AbstractC1933w.f6885d) : new d(inputStream, i11);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* renamed from: i */
    public static AbstractC1903i m8667i(Iterable iterable, boolean z11) {
        Iterator it = iterable.iterator();
        int i11 = 0;
        int iRemaining = 0;
        while (it.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it.next();
            iRemaining += byteBuffer.remaining();
            i11 = byteBuffer.hasArray() ? i11 | 1 : byteBuffer.isDirect() ? i11 | 2 : i11 | 4;
        }
        return i11 == 2 ? new c(iterable, iRemaining, z11) : m8665g(new C1935x(iterable));
    }

    /* renamed from: j */
    public static AbstractC1903i m8668j(ByteBuffer byteBuffer, boolean z11) {
        if (byteBuffer.hasArray()) {
            return m8671m(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z11);
        }
        if (byteBuffer.isDirect() && e.m8746K()) {
            return new e(byteBuffer, z11);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return m8671m(bArr, 0, iRemaining, true);
    }

    /* renamed from: k */
    public static AbstractC1903i m8669k(byte[] bArr) {
        return m8670l(bArr, 0, bArr.length);
    }

    /* renamed from: l */
    public static AbstractC1903i m8670l(byte[] bArr, int i11, int i12) {
        return m8671m(bArr, i11, i12, false);
    }

    /* renamed from: m */
    public static AbstractC1903i m8671m(byte[] bArr, int i11, int i12, boolean z11) {
        b bVar = new b(bArr, i11, i12, z11);
        try {
            bVar.mo8686o(i12);
            return bVar;
        } catch (InvalidProtocolBufferException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: A */
    public abstract int mo8672A();

    /* renamed from: B */
    public abstract long mo8673B();

    /* renamed from: C */
    public abstract String mo8674C();

    /* renamed from: D */
    public abstract String mo8675D();

    /* renamed from: E */
    public abstract int mo8676E();

    /* renamed from: F */
    public abstract int mo8677F();

    /* renamed from: G */
    public abstract long mo8678G();

    /* renamed from: H */
    public abstract boolean mo8679H(int i11);

    /* renamed from: I */
    public void m8680I() throws InvalidProtocolBufferException {
        int iMo8676E;
        do {
            iMo8676E = mo8676E();
            if (iMo8676E == 0) {
                return;
            }
            m8682b();
            this.f6760a++;
            this.f6760a--;
        } while (mo8679H(iMo8676E));
    }

    /* renamed from: a */
    public abstract void mo8681a(int i11);

    /* renamed from: b */
    public void m8682b() throws InvalidProtocolBufferException {
        if (this.f6760a >= this.f6761b) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    /* renamed from: e */
    public abstract int mo8683e();

    /* renamed from: f */
    public abstract boolean mo8684f();

    /* renamed from: n */
    public abstract void mo8685n(int i11);

    /* renamed from: o */
    public abstract int mo8686o(int i11);

    /* renamed from: p */
    public abstract boolean mo8687p();

    /* renamed from: q */
    public abstract ByteString mo8688q();

    /* renamed from: r */
    public abstract double mo8689r();

    /* renamed from: s */
    public abstract int mo8690s();

    /* renamed from: t */
    public abstract int mo8691t();

    /* renamed from: u */
    public abstract long mo8692u();

    /* renamed from: v */
    public abstract float mo8693v();

    /* renamed from: w */
    public abstract int mo8694w();

    /* renamed from: x */
    public abstract long mo8695x();

    /* renamed from: y */
    public abstract int mo8696y();

    /* renamed from: z */
    public abstract long mo8697z();

    public AbstractC1903i() {
        this.f6761b = f6759f;
        this.f6762c = Integer.MAX_VALUE;
        this.f6764e = false;
    }
}
