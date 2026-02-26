package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Utf8;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;

/* loaded from: classes.dex */
public abstract class CodedOutputStream extends AbstractC11879h {

    /* renamed from: c */
    public static final Logger f35819c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d */
    public static final boolean f35820d = AbstractC11878g1.m42480I();

    /* renamed from: a */
    public C11885k f35821a;

    /* renamed from: b */
    public boolean f35822b;

    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException() {
            super(MESSAGE);
        }

        public OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        public OutOfSpaceException(Throwable th2) {
            super(MESSAGE, th2);
        }

        public OutOfSpaceException(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b */
    public static class C11828b extends CodedOutputStream {

        /* renamed from: e */
        public final byte[] f35823e;

        /* renamed from: f */
        public final int f35824f;

        /* renamed from: g */
        public final int f35825g;

        /* renamed from: h */
        public int f35826h;

        public C11828b(byte[] bArr, int i11, int i12) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i13 = i11 + i12;
            if ((i11 | i12 | (bArr.length - i13)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            this.f35823e = bArr;
            this.f35824f = i11;
            this.f35826h = i11;
            this.f35825g = i13;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: D0 */
        public final void mo42106D0(int i11, String str) throws OutOfSpaceException {
            mo42107E0(i11, 2);
            m42150O0(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: E0 */
        public final void mo42107E0(int i11, int i12) throws OutOfSpaceException {
            mo42109G0(WireFormat.m42269c(i11, i12));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: F0 */
        public final void mo42108F0(int i11, int i12) throws OutOfSpaceException {
            mo42107E0(i11, 0);
            mo42109G0(i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: G0 */
        public final void mo42109G0(int i11) throws OutOfSpaceException {
            if (!CodedOutputStream.f35820d || AbstractC11867d.m42367c() || mo42114X() < 5) {
                while ((i11 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f35823e;
                        int i12 = this.f35826h;
                        this.f35826h = i12 + 1;
                        bArr[i12] = (byte) ((i11 & 127) | 128);
                        i11 >>>= 7;
                    } catch (IndexOutOfBoundsException e11) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f35826h), Integer.valueOf(this.f35825g), 1), e11);
                    }
                }
                byte[] bArr2 = this.f35823e;
                int i13 = this.f35826h;
                this.f35826h = i13 + 1;
                bArr2[i13] = (byte) i11;
                return;
            }
            if ((i11 & (-128)) == 0) {
                byte[] bArr3 = this.f35823e;
                int i14 = this.f35826h;
                this.f35826h = i14 + 1;
                AbstractC11878g1.m42487P(bArr3, i14, (byte) i11);
                return;
            }
            byte[] bArr4 = this.f35823e;
            int i15 = this.f35826h;
            this.f35826h = i15 + 1;
            AbstractC11878g1.m42487P(bArr4, i15, (byte) (i11 | 128));
            int i16 = i11 >>> 7;
            if ((i16 & (-128)) == 0) {
                byte[] bArr5 = this.f35823e;
                int i17 = this.f35826h;
                this.f35826h = i17 + 1;
                AbstractC11878g1.m42487P(bArr5, i17, (byte) i16);
                return;
            }
            byte[] bArr6 = this.f35823e;
            int i18 = this.f35826h;
            this.f35826h = i18 + 1;
            AbstractC11878g1.m42487P(bArr6, i18, (byte) (i16 | 128));
            int i19 = i11 >>> 14;
            if ((i19 & (-128)) == 0) {
                byte[] bArr7 = this.f35823e;
                int i21 = this.f35826h;
                this.f35826h = i21 + 1;
                AbstractC11878g1.m42487P(bArr7, i21, (byte) i19);
                return;
            }
            byte[] bArr8 = this.f35823e;
            int i22 = this.f35826h;
            this.f35826h = i22 + 1;
            AbstractC11878g1.m42487P(bArr8, i22, (byte) (i19 | 128));
            int i23 = i11 >>> 21;
            if ((i23 & (-128)) == 0) {
                byte[] bArr9 = this.f35823e;
                int i24 = this.f35826h;
                this.f35826h = i24 + 1;
                AbstractC11878g1.m42487P(bArr9, i24, (byte) i23);
                return;
            }
            byte[] bArr10 = this.f35823e;
            int i25 = this.f35826h;
            this.f35826h = i25 + 1;
            AbstractC11878g1.m42487P(bArr10, i25, (byte) (i23 | 128));
            byte[] bArr11 = this.f35823e;
            int i26 = this.f35826h;
            this.f35826h = i26 + 1;
            AbstractC11878g1.m42487P(bArr11, i26, (byte) (i11 >>> 28));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: H0 */
        public final void mo42110H0(int i11, long j11) throws OutOfSpaceException {
            mo42107E0(i11, 0);
            mo42111I0(j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: I0 */
        public final void mo42111I0(long j11) throws OutOfSpaceException {
            if (CodedOutputStream.f35820d && mo42114X() >= 10) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f35823e;
                    int i11 = this.f35826h;
                    this.f35826h = i11 + 1;
                    AbstractC11878g1.m42487P(bArr, i11, (byte) ((((int) j11) & 127) | 128));
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f35823e;
                int i12 = this.f35826h;
                this.f35826h = i12 + 1;
                AbstractC11878g1.m42487P(bArr2, i12, (byte) j11);
                return;
            }
            while ((j11 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f35823e;
                    int i13 = this.f35826h;
                    this.f35826h = i13 + 1;
                    bArr3[i13] = (byte) ((((int) j11) & 127) | 128);
                    j11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f35826h), Integer.valueOf(this.f35825g), 1), e11);
                }
            }
            byte[] bArr4 = this.f35823e;
            int i14 = this.f35826h;
            this.f35826h = i14 + 1;
            bArr4[i14] = (byte) j11;
        }

        /* renamed from: J0 */
        public final void m42145J0(ByteBuffer byteBuffer) throws OutOfSpaceException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f35823e, this.f35826h, iRemaining);
                this.f35826h += iRemaining;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f35826h), Integer.valueOf(this.f35825g), Integer.valueOf(iRemaining)), e11);
            }
        }

        /* renamed from: K0 */
        public final void m42146K0(byte[] bArr, int i11, int i12) throws OutOfSpaceException {
            try {
                System.arraycopy(bArr, i11, this.f35823e, this.f35826h, i12);
                this.f35826h += i12;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f35826h), Integer.valueOf(this.f35825g), Integer.valueOf(i12)), e11);
            }
        }

        /* renamed from: L0 */
        public final void m42147L0(ByteString byteString) throws IOException {
            mo42109G0(byteString.size());
            byteString.writeTo(this);
        }

        /* renamed from: M0 */
        public final void m42148M0(int i11, InterfaceC11884j0 interfaceC11884j0) throws OutOfSpaceException {
            mo42107E0(i11, 2);
            m42149N0(interfaceC11884j0);
        }

        /* renamed from: N0 */
        public final void m42149N0(InterfaceC11884j0 interfaceC11884j0) throws OutOfSpaceException {
            mo42109G0(interfaceC11884j0.getSerializedSize());
            interfaceC11884j0.mo42168d(this);
        }

        /* renamed from: O0 */
        public final void m42150O0(String str) throws OutOfSpaceException {
            int i11 = this.f35826h;
            try {
                int iM42073O = CodedOutputStream.m42073O(str.length() * 3);
                int iM42073O2 = CodedOutputStream.m42073O(str.length());
                if (iM42073O2 != iM42073O) {
                    mo42109G0(Utf8.m42215j(str));
                    this.f35826h = Utf8.m42214i(str, this.f35823e, this.f35826h, mo42114X());
                    return;
                }
                int i12 = i11 + iM42073O2;
                this.f35826h = i12;
                int iM42214i = Utf8.m42214i(str, this.f35823e, i12, mo42114X());
                this.f35826h = i11;
                mo42109G0((iM42214i - i11) - iM42073O2);
                this.f35826h = iM42214i;
            } catch (Utf8.UnpairedSurrogateException e11) {
                this.f35826h = i11;
                m42112T(str, e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: X */
        public final int mo42114X() {
            return this.f35825g - this.f35826h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: Y */
        public final void mo42115Y(byte b11) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f35823e;
                int i11 = this.f35826h;
                this.f35826h = i11 + 1;
                bArr[i11] = b11;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f35826h), Integer.valueOf(this.f35825g), 1), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: Z */
        public final void mo42116Z(int i11, boolean z11) throws OutOfSpaceException {
            mo42107E0(i11, 0);
            mo42115Y(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11879h
        /* renamed from: a */
        public final void mo42151a(ByteBuffer byteBuffer) throws OutOfSpaceException {
            m42145J0(byteBuffer);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.AbstractC11879h
        /* renamed from: b */
        public final void mo42118b(byte[] bArr, int i11, int i12) throws OutOfSpaceException {
            m42146K0(bArr, i11, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: b0 */
        public final void mo42119b0(int i11, ByteString byteString) throws IOException {
            mo42107E0(i11, 2);
            m42147L0(byteString);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: g0 */
        public final void mo42125g0(int i11, int i12) throws OutOfSpaceException {
            mo42107E0(i11, 5);
            mo42126h0(i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: h0 */
        public final void mo42126h0(int i11) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f35823e;
                int i12 = this.f35826h;
                int i13 = i12 + 1;
                this.f35826h = i13;
                bArr[i12] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
                int i14 = i12 + 2;
                this.f35826h = i14;
                bArr[i13] = (byte) ((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i15 = i12 + 3;
                this.f35826h = i15;
                bArr[i14] = (byte) ((i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f35826h = i12 + 4;
                bArr[i15] = (byte) ((i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f35826h), Integer.valueOf(this.f35825g), 1), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: i0 */
        public final void mo42127i0(int i11, long j11) throws OutOfSpaceException {
            mo42107E0(i11, 1);
            mo42128j0(j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: j0 */
        public final void mo42128j0(long j11) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f35823e;
                int i11 = this.f35826h;
                int i12 = i11 + 1;
                this.f35826h = i12;
                bArr[i11] = (byte) (((int) j11) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i13 = i11 + 2;
                this.f35826h = i13;
                bArr[i12] = (byte) (((int) (j11 >> 8)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i14 = i11 + 3;
                this.f35826h = i14;
                bArr[i13] = (byte) (((int) (j11 >> 16)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i15 = i11 + 4;
                this.f35826h = i15;
                bArr[i14] = (byte) (((int) (j11 >> 24)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i16 = i11 + 5;
                this.f35826h = i16;
                bArr[i15] = (byte) (((int) (j11 >> 32)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i17 = i11 + 6;
                this.f35826h = i17;
                bArr[i16] = (byte) (((int) (j11 >> 40)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i18 = i11 + 7;
                this.f35826h = i18;
                bArr[i17] = (byte) (((int) (j11 >> 48)) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f35826h = i11 + 8;
                bArr[i18] = (byte) (((int) (j11 >> 56)) & KotlinVersion.MAX_COMPONENT_VALUE);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f35826h), Integer.valueOf(this.f35825g), 1), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: o0 */
        public final void mo42133o0(int i11, int i12) throws OutOfSpaceException {
            mo42107E0(i11, 0);
            mo42134p0(i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: p0 */
        public final void mo42134p0(int i11) throws OutOfSpaceException {
            if (i11 >= 0) {
                mo42109G0(i11);
            } else {
                mo42111I0(i11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: s0 */
        public final void mo42137s0(int i11, InterfaceC11884j0 interfaceC11884j0, InterfaceC11912x0 interfaceC11912x0) throws OutOfSpaceException {
            mo42107E0(i11, 2);
            mo42109G0(((AbstractC11858a) interfaceC11884j0).m42313e(interfaceC11912x0));
            interfaceC11912x0.mo42757j(interfaceC11884j0, this.f35821a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: t0 */
        public final void mo42138t0(int i11, InterfaceC11884j0 interfaceC11884j0) throws OutOfSpaceException {
            mo42107E0(1, 3);
            mo42108F0(2, i11);
            m42148M0(3, interfaceC11884j0);
            mo42107E0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: u0 */
        public final void mo42139u0(int i11, ByteString byteString) throws IOException {
            mo42107E0(1, 3);
            mo42108F0(2, i11);
            mo42119b0(3, byteString);
            mo42107E0(1, 4);
        }
    }

    /* renamed from: A */
    public static int m42059A(InterfaceC11884j0 interfaceC11884j0, InterfaceC11912x0 interfaceC11912x0) {
        return m42101y(((AbstractC11858a) interfaceC11884j0).m42313e(interfaceC11912x0));
    }

    /* renamed from: B */
    public static int m42060B(int i11, ByteString byteString) {
        return (m42071M(1) * 2) + m42072N(2, i11) + m42083g(3, byteString);
    }

    /* renamed from: C */
    public static int m42061C(int i11, int i12) {
        return m42071M(i11) + m42062D(i12);
    }

    /* renamed from: D */
    public static int m42062D(int i11) {
        return 4;
    }

    /* renamed from: E */
    public static int m42063E(int i11, long j11) {
        return m42071M(i11) + m42064F(j11);
    }

    /* renamed from: F */
    public static int m42064F(long j11) {
        return 8;
    }

    /* renamed from: G */
    public static int m42065G(int i11, int i12) {
        return m42071M(i11) + m42066H(i12);
    }

    /* renamed from: H */
    public static int m42066H(int i11) {
        return m42073O(m42076R(i11));
    }

    /* renamed from: I */
    public static int m42067I(int i11, long j11) {
        return m42071M(i11) + m42068J(j11);
    }

    /* renamed from: J */
    public static int m42068J(long j11) {
        return m42075Q(m42077S(j11));
    }

    /* renamed from: K */
    public static int m42069K(int i11, String str) {
        return m42071M(i11) + m42070L(str);
    }

    /* renamed from: L */
    public static int m42070L(String str) {
        int length;
        try {
            length = Utf8.m42215j(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(AbstractC11909w.f36015b).length;
        }
        return m42101y(length);
    }

    /* renamed from: M */
    public static int m42071M(int i11) {
        return m42073O(WireFormat.m42269c(i11, 0));
    }

    /* renamed from: N */
    public static int m42072N(int i11, int i12) {
        return m42071M(i11) + m42073O(i12);
    }

    /* renamed from: O */
    public static int m42073O(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & (-268435456)) == 0 ? 4 : 5;
    }

    /* renamed from: P */
    public static int m42074P(int i11, long j11) {
        return m42071M(i11) + m42075Q(j11);
    }

    /* renamed from: Q */
    public static int m42075Q(long j11) {
        int i11;
        if (((-128) & j11) == 0) {
            return 1;
        }
        if (j11 < 0) {
            return 10;
        }
        if (((-34359738368L) & j11) != 0) {
            j11 >>>= 28;
            i11 = 6;
        } else {
            i11 = 2;
        }
        if (((-2097152) & j11) != 0) {
            i11 += 2;
            j11 >>>= 14;
        }
        return (j11 & (-16384)) != 0 ? i11 + 1 : i11;
    }

    /* renamed from: R */
    public static int m42076R(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    /* renamed from: S */
    public static long m42077S(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    /* renamed from: V */
    public static CodedOutputStream m42078V(byte[] bArr) {
        return m42079W(bArr, 0, bArr.length);
    }

    /* renamed from: W */
    public static CodedOutputStream m42079W(byte[] bArr, int i11, int i12) {
        return new C11828b(bArr, i11, i12);
    }

    /* renamed from: e */
    public static int m42081e(int i11, boolean z11) {
        return m42071M(i11) + m42082f(z11);
    }

    /* renamed from: f */
    public static int m42082f(boolean z11) {
        return 1;
    }

    /* renamed from: g */
    public static int m42083g(int i11, ByteString byteString) {
        return m42071M(i11) + m42084h(byteString);
    }

    /* renamed from: h */
    public static int m42084h(ByteString byteString) {
        return m42101y(byteString.size());
    }

    /* renamed from: i */
    public static int m42085i(int i11, double d11) {
        return m42071M(i11) + m42086j(d11);
    }

    /* renamed from: j */
    public static int m42086j(double d11) {
        return 8;
    }

    /* renamed from: k */
    public static int m42087k(int i11, int i12) {
        return m42071M(i11) + m42088l(i12);
    }

    /* renamed from: l */
    public static int m42088l(int i11) {
        return m42098v(i11);
    }

    /* renamed from: m */
    public static int m42089m(int i11, int i12) {
        return m42071M(i11) + m42090n(i12);
    }

    /* renamed from: n */
    public static int m42090n(int i11) {
        return 4;
    }

    /* renamed from: o */
    public static int m42091o(int i11, long j11) {
        return m42071M(i11) + m42092p(j11);
    }

    /* renamed from: p */
    public static int m42092p(long j11) {
        return 8;
    }

    /* renamed from: q */
    public static int m42093q(int i11, float f11) {
        return m42071M(i11) + m42094r(f11);
    }

    /* renamed from: r */
    public static int m42094r(float f11) {
        return 4;
    }

    /* renamed from: s */
    public static int m42095s(int i11, InterfaceC11884j0 interfaceC11884j0, InterfaceC11912x0 interfaceC11912x0) {
        return (m42071M(i11) * 2) + m42096t(interfaceC11884j0, interfaceC11912x0);
    }

    /* renamed from: t */
    public static int m42096t(InterfaceC11884j0 interfaceC11884j0, InterfaceC11912x0 interfaceC11912x0) {
        return ((AbstractC11858a) interfaceC11884j0).m42313e(interfaceC11912x0);
    }

    /* renamed from: u */
    public static int m42097u(int i11, int i12) {
        return m42071M(i11) + m42098v(i12);
    }

    /* renamed from: v */
    public static int m42098v(int i11) {
        if (i11 >= 0) {
            return m42073O(i11);
        }
        return 10;
    }

    /* renamed from: w */
    public static int m42099w(int i11, long j11) {
        return m42071M(i11) + m42100x(j11);
    }

    /* renamed from: x */
    public static int m42100x(long j11) {
        return m42075Q(j11);
    }

    /* renamed from: y */
    public static int m42101y(int i11) {
        return m42073O(i11) + i11;
    }

    /* renamed from: z */
    public static int m42102z(int i11, InterfaceC11884j0 interfaceC11884j0, InterfaceC11912x0 interfaceC11912x0) {
        return m42071M(i11) + m42059A(interfaceC11884j0, interfaceC11912x0);
    }

    /* renamed from: A0 */
    public final void m42103A0(int i11) {
        mo42109G0(m42076R(i11));
    }

    /* renamed from: B0 */
    public final void m42104B0(int i11, long j11) {
        mo42110H0(i11, m42077S(j11));
    }

    /* renamed from: C0 */
    public final void m42105C0(long j11) {
        mo42111I0(m42077S(j11));
    }

    /* renamed from: D0 */
    public abstract void mo42106D0(int i11, String str);

    /* renamed from: E0 */
    public abstract void mo42107E0(int i11, int i12);

    /* renamed from: F0 */
    public abstract void mo42108F0(int i11, int i12);

    /* renamed from: G0 */
    public abstract void mo42109G0(int i11);

    /* renamed from: H0 */
    public abstract void mo42110H0(int i11, long j11);

    /* renamed from: I0 */
    public abstract void mo42111I0(long j11);

    /* renamed from: T */
    public final void m42112T(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws OutOfSpaceException {
        f35819c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(AbstractC11909w.f36015b);
        try {
            mo42109G0(bytes.length);
            mo42118b(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e11) {
            throw e11;
        } catch (IndexOutOfBoundsException e12) {
            throw new OutOfSpaceException(e12);
        }
    }

    /* renamed from: U */
    public boolean m42113U() {
        return this.f35822b;
    }

    /* renamed from: X */
    public abstract int mo42114X();

    /* renamed from: Y */
    public abstract void mo42115Y(byte b11);

    /* renamed from: Z */
    public abstract void mo42116Z(int i11, boolean z11);

    /* renamed from: a0 */
    public final void m42117a0(boolean z11) {
        mo42115Y(z11 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11879h
    /* renamed from: b */
    public abstract void mo42118b(byte[] bArr, int i11, int i12);

    /* renamed from: b0 */
    public abstract void mo42119b0(int i11, ByteString byteString);

    /* renamed from: c0 */
    public final void m42120c0(int i11, double d11) {
        mo42127i0(i11, Double.doubleToRawLongBits(d11));
    }

    /* renamed from: d */
    public final void m42121d() {
        if (mo42114X() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: d0 */
    public final void m42122d0(double d11) {
        mo42128j0(Double.doubleToRawLongBits(d11));
    }

    /* renamed from: e0 */
    public final void m42123e0(int i11, int i12) {
        mo42133o0(i11, i12);
    }

    /* renamed from: f0 */
    public final void m42124f0(int i11) {
        mo42134p0(i11);
    }

    /* renamed from: g0 */
    public abstract void mo42125g0(int i11, int i12);

    /* renamed from: h0 */
    public abstract void mo42126h0(int i11);

    /* renamed from: i0 */
    public abstract void mo42127i0(int i11, long j11);

    /* renamed from: j0 */
    public abstract void mo42128j0(long j11);

    /* renamed from: k0 */
    public final void m42129k0(int i11, float f11) {
        mo42125g0(i11, Float.floatToRawIntBits(f11));
    }

    /* renamed from: l0 */
    public final void m42130l0(float f11) {
        mo42126h0(Float.floatToRawIntBits(f11));
    }

    /* renamed from: m0 */
    public final void m42131m0(int i11, InterfaceC11884j0 interfaceC11884j0, InterfaceC11912x0 interfaceC11912x0) {
        mo42107E0(i11, 3);
        m42132n0(interfaceC11884j0, interfaceC11912x0);
        mo42107E0(i11, 4);
    }

    /* renamed from: n0 */
    public final void m42132n0(InterfaceC11884j0 interfaceC11884j0, InterfaceC11912x0 interfaceC11912x0) {
        interfaceC11912x0.mo42757j(interfaceC11884j0, this.f35821a);
    }

    /* renamed from: o0 */
    public abstract void mo42133o0(int i11, int i12);

    /* renamed from: p0 */
    public abstract void mo42134p0(int i11);

    /* renamed from: q0 */
    public final void m42135q0(int i11, long j11) {
        mo42110H0(i11, j11);
    }

    /* renamed from: r0 */
    public final void m42136r0(long j11) {
        mo42111I0(j11);
    }

    /* renamed from: s0 */
    public abstract void mo42137s0(int i11, InterfaceC11884j0 interfaceC11884j0, InterfaceC11912x0 interfaceC11912x0);

    /* renamed from: t0 */
    public abstract void mo42138t0(int i11, InterfaceC11884j0 interfaceC11884j0);

    /* renamed from: u0 */
    public abstract void mo42139u0(int i11, ByteString byteString);

    /* renamed from: v0 */
    public final void m42140v0(int i11, int i12) {
        mo42125g0(i11, i12);
    }

    /* renamed from: w0 */
    public final void m42141w0(int i11) {
        mo42126h0(i11);
    }

    /* renamed from: x0 */
    public final void m42142x0(int i11, long j11) {
        mo42127i0(i11, j11);
    }

    /* renamed from: y0 */
    public final void m42143y0(long j11) {
        mo42128j0(j11);
    }

    /* renamed from: z0 */
    public final void m42144z0(int i11, int i12) {
        mo42108F0(i11, m42076R(i12));
    }

    public CodedOutputStream() {
    }
}
