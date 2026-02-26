package com.google.protobuf;

import com.google.protobuf.Utf8;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;

/* loaded from: classes.dex */
public abstract class CodedOutputStream extends AbstractC12549h {

    /* renamed from: c */
    public static final Logger f37487c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d */
    public static final boolean f37488d = AbstractC12554i1.m45496I();

    /* renamed from: a */
    public C12555j f37489a;

    /* renamed from: b */
    public boolean f37490b;

    /* loaded from: classes5.dex */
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

    /* renamed from: com.google.protobuf.CodedOutputStream$b */
    public static class C12486b extends CodedOutputStream {

        /* renamed from: e */
        public final byte[] f37491e;

        /* renamed from: f */
        public final int f37492f;

        /* renamed from: g */
        public final int f37493g;

        /* renamed from: h */
        public int f37494h;

        public C12486b(byte[] bArr, int i11, int i12) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i13 = i11 + i12;
            if ((i11 | i12 | (bArr.length - i13)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            this.f37491e = bArr;
            this.f37492f = i11;
            this.f37494h = i11;
            this.f37493g = i13;
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: A0 */
        public final void mo44978A0(int i11, InterfaceC12560l0 interfaceC12560l0, InterfaceC12586y0 interfaceC12586y0) throws OutOfSpaceException {
            mo44992O0(i11, 2);
            mo44994Q0(((AbstractC12528a) interfaceC12560l0).mo45053g(interfaceC12586y0));
            interfaceC12586y0.mo45639h(interfaceC12560l0, this.f37489a);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: B0 */
        public final void mo44979B0(InterfaceC12560l0 interfaceC12560l0) throws OutOfSpaceException {
            mo44994Q0(interfaceC12560l0.getSerializedSize());
            interfaceC12560l0.mo45052f(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: C0 */
        public final void mo44980C0(int i11, InterfaceC12560l0 interfaceC12560l0) throws OutOfSpaceException {
            mo44992O0(1, 3);
            mo44993P0(2, i11);
            m45029V0(3, interfaceC12560l0);
            mo44992O0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: D0 */
        public final void mo44981D0(int i11, ByteString byteString) throws IOException {
            mo44992O0(1, 3);
            mo44993P0(2, i11);
            mo45007g0(3, byteString);
            mo44992O0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: M0 */
        public final void mo44990M0(int i11, String str) throws OutOfSpaceException {
            mo44992O0(i11, 2);
            mo44991N0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: N0 */
        public final void mo44991N0(String str) throws OutOfSpaceException {
            int i11 = this.f37494h;
            try {
                int iM44948R = CodedOutputStream.m44948R(str.length() * 3);
                int iM44948R2 = CodedOutputStream.m44948R(str.length());
                if (iM44948R2 != iM44948R) {
                    mo44994Q0(Utf8.m45098j(str));
                    this.f37494h = Utf8.m45097i(str, this.f37491e, this.f37494h, mo44999a0());
                    return;
                }
                int i12 = i11 + iM44948R2;
                this.f37494h = i12;
                int iM45097i = Utf8.m45097i(str, this.f37491e, i12, mo44999a0());
                this.f37494h = i11;
                mo44994Q0((iM45097i - i11) - iM44948R2);
                this.f37494h = iM45097i;
            } catch (Utf8.UnpairedSurrogateException e11) {
                this.f37494h = i11;
                m44997W(str, e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: O0 */
        public final void mo44992O0(int i11, int i12) throws OutOfSpaceException {
            mo44994Q0(WireFormat.m45152c(i11, i12));
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: P0 */
        public final void mo44993P0(int i11, int i12) throws OutOfSpaceException {
            mo44992O0(i11, 0);
            mo44994Q0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: Q0 */
        public final void mo44994Q0(int i11) throws OutOfSpaceException {
            while ((i11 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f37491e;
                    int i12 = this.f37494h;
                    this.f37494h = i12 + 1;
                    bArr[i12] = (byte) ((i11 & 127) | 128);
                    i11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f37494h), Integer.valueOf(this.f37493g), 1), e11);
                }
            }
            byte[] bArr2 = this.f37491e;
            int i13 = this.f37494h;
            this.f37494h = i13 + 1;
            bArr2[i13] = (byte) i11;
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: R0 */
        public final void mo44995R0(int i11, long j11) throws OutOfSpaceException {
            mo44992O0(i11, 0);
            mo44996S0(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: S0 */
        public final void mo44996S0(long j11) throws OutOfSpaceException {
            if (CodedOutputStream.f37488d && mo44999a0() >= 10) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f37491e;
                    int i11 = this.f37494h;
                    this.f37494h = i11 + 1;
                    AbstractC12554i1.m45503P(bArr, i11, (byte) ((((int) j11) & 127) | 128));
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f37491e;
                int i12 = this.f37494h;
                this.f37494h = i12 + 1;
                AbstractC12554i1.m45503P(bArr2, i12, (byte) j11);
                return;
            }
            while ((j11 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f37491e;
                    int i13 = this.f37494h;
                    this.f37494h = i13 + 1;
                    bArr3[i13] = (byte) ((((int) j11) & 127) | 128);
                    j11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f37494h), Integer.valueOf(this.f37493g), 1), e11);
                }
            }
            byte[] bArr4 = this.f37491e;
            int i14 = this.f37494h;
            this.f37494h = i14 + 1;
            bArr4[i14] = (byte) j11;
        }

        /* renamed from: T0 */
        public final void m45027T0(ByteBuffer byteBuffer) throws OutOfSpaceException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f37491e, this.f37494h, iRemaining);
                this.f37494h += iRemaining;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f37494h), Integer.valueOf(this.f37493g), Integer.valueOf(iRemaining)), e11);
            }
        }

        /* renamed from: U0 */
        public final void m45028U0(byte[] bArr, int i11, int i12) throws OutOfSpaceException {
            try {
                System.arraycopy(bArr, i11, this.f37491e, this.f37494h, i12);
                this.f37494h += i12;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f37494h), Integer.valueOf(this.f37493g), Integer.valueOf(i12)), e11);
            }
        }

        /* renamed from: V0 */
        public final void m45029V0(int i11, InterfaceC12560l0 interfaceC12560l0) throws OutOfSpaceException {
            mo44992O0(i11, 2);
            mo44979B0(interfaceC12560l0);
        }

        @Override // com.google.protobuf.AbstractC12549h
        /* renamed from: a */
        public final void mo45030a(ByteBuffer byteBuffer) throws OutOfSpaceException {
            m45027T0(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: a0 */
        public final int mo44999a0() {
            return this.f37493g - this.f37494h;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.AbstractC12549h
        /* renamed from: b */
        public final void mo45000b(byte[] bArr, int i11, int i12) throws OutOfSpaceException {
            m45028U0(bArr, i11, i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: b0 */
        public final void mo45001b0(byte b11) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f37491e;
                int i11 = this.f37494h;
                this.f37494h = i11 + 1;
                bArr[i11] = b11;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f37494h), Integer.valueOf(this.f37493g), 1), e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: c0 */
        public final void mo45002c0(int i11, boolean z11) throws OutOfSpaceException {
            mo44992O0(i11, 0);
            mo45001b0(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: f0 */
        public final void mo45006f0(byte[] bArr, int i11, int i12) throws OutOfSpaceException {
            mo44994Q0(i12);
            m45028U0(bArr, i11, i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: g0 */
        public final void mo45007g0(int i11, ByteString byteString) throws IOException {
            mo44992O0(i11, 2);
            mo45008h0(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: h0 */
        public final void mo45008h0(ByteString byteString) throws IOException {
            mo44994Q0(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: m0 */
        public final void mo45013m0(int i11, int i12) throws OutOfSpaceException {
            mo44992O0(i11, 5);
            mo45014n0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: n0 */
        public final void mo45014n0(int i11) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f37491e;
                int i12 = this.f37494h;
                int i13 = i12 + 1;
                this.f37494h = i13;
                bArr[i12] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
                int i14 = i12 + 2;
                this.f37494h = i14;
                bArr[i13] = (byte) ((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i15 = i12 + 3;
                this.f37494h = i15;
                bArr[i14] = (byte) ((i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f37494h = i12 + 4;
                bArr[i15] = (byte) ((i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f37494h), Integer.valueOf(this.f37493g), 1), e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: o0 */
        public final void mo45015o0(int i11, long j11) throws OutOfSpaceException {
            mo44992O0(i11, 1);
            mo45016p0(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: p0 */
        public final void mo45016p0(long j11) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f37491e;
                int i11 = this.f37494h;
                int i12 = i11 + 1;
                this.f37494h = i12;
                bArr[i11] = (byte) (((int) j11) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i13 = i11 + 2;
                this.f37494h = i13;
                bArr[i12] = (byte) (((int) (j11 >> 8)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i14 = i11 + 3;
                this.f37494h = i14;
                bArr[i13] = (byte) (((int) (j11 >> 16)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i15 = i11 + 4;
                this.f37494h = i15;
                bArr[i14] = (byte) (((int) (j11 >> 24)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i16 = i11 + 5;
                this.f37494h = i16;
                bArr[i15] = (byte) (((int) (j11 >> 32)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i17 = i11 + 6;
                this.f37494h = i17;
                bArr[i16] = (byte) (((int) (j11 >> 40)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i18 = i11 + 7;
                this.f37494h = i18;
                bArr[i17] = (byte) (((int) (j11 >> 48)) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f37494h = i11 + 8;
                bArr[i18] = (byte) (((int) (j11 >> 56)) & KotlinVersion.MAX_COMPONENT_VALUE);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f37494h), Integer.valueOf(this.f37493g), 1), e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: w0 */
        public final void mo45023w0(int i11, int i12) throws OutOfSpaceException {
            mo44992O0(i11, 0);
            mo45024x0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: x0 */
        public final void mo45024x0(int i11) throws OutOfSpaceException {
            if (i11 >= 0) {
                mo44994Q0(i11);
            } else {
                mo44996S0(i11);
            }
        }
    }

    /* renamed from: A */
    public static int m44931A(int i11) {
        return m44948R(i11) + i11;
    }

    /* renamed from: B */
    public static int m44932B(int i11, InterfaceC12560l0 interfaceC12560l0, InterfaceC12586y0 interfaceC12586y0) {
        return m44946P(i11) + m44934D(interfaceC12560l0, interfaceC12586y0);
    }

    /* renamed from: C */
    public static int m44933C(InterfaceC12560l0 interfaceC12560l0) {
        return m44931A(interfaceC12560l0.getSerializedSize());
    }

    /* renamed from: D */
    public static int m44934D(InterfaceC12560l0 interfaceC12560l0, InterfaceC12586y0 interfaceC12586y0) {
        return m44931A(((AbstractC12528a) interfaceC12560l0).mo45053g(interfaceC12586y0));
    }

    /* renamed from: E */
    public static int m44935E(int i11, ByteString byteString) {
        return (m44946P(1) * 2) + m44947Q(2, i11) + m44959h(3, byteString);
    }

    /* renamed from: F */
    public static int m44936F(int i11, int i12) {
        return m44946P(i11) + m44937G(i12);
    }

    /* renamed from: G */
    public static int m44937G(int i11) {
        return 4;
    }

    /* renamed from: H */
    public static int m44938H(int i11, long j11) {
        return m44946P(i11) + m44939I(j11);
    }

    /* renamed from: I */
    public static int m44939I(long j11) {
        return 8;
    }

    /* renamed from: J */
    public static int m44940J(int i11, int i12) {
        return m44946P(i11) + m44941K(i12);
    }

    /* renamed from: K */
    public static int m44941K(int i11) {
        return m44948R(m44951U(i11));
    }

    /* renamed from: L */
    public static int m44942L(int i11, long j11) {
        return m44946P(i11) + m44943M(j11);
    }

    /* renamed from: M */
    public static int m44943M(long j11) {
        return m44950T(m44952V(j11));
    }

    /* renamed from: N */
    public static int m44944N(int i11, String str) {
        return m44946P(i11) + m44945O(str);
    }

    /* renamed from: O */
    public static int m44945O(String str) {
        int length;
        try {
            length = Utf8.m45098j(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(AbstractC12579v.f37714b).length;
        }
        return m44931A(length);
    }

    /* renamed from: P */
    public static int m44946P(int i11) {
        return m44948R(WireFormat.m45152c(i11, 0));
    }

    /* renamed from: Q */
    public static int m44947Q(int i11, int i12) {
        return m44946P(i11) + m44948R(i12);
    }

    /* renamed from: R */
    public static int m44948R(int i11) {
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

    /* renamed from: S */
    public static int m44949S(int i11, long j11) {
        return m44946P(i11) + m44950T(j11);
    }

    /* renamed from: T */
    public static int m44950T(long j11) {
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

    /* renamed from: U */
    public static int m44951U(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    /* renamed from: V */
    public static long m44952V(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    /* renamed from: Y */
    public static CodedOutputStream m44953Y(byte[] bArr) {
        return m44954Z(bArr, 0, bArr.length);
    }

    /* renamed from: Z */
    public static CodedOutputStream m44954Z(byte[] bArr, int i11, int i12) {
        return new C12486b(bArr, i11, i12);
    }

    /* renamed from: e */
    public static int m44956e(int i11, boolean z11) {
        return m44946P(i11) + m44957f(z11);
    }

    /* renamed from: f */
    public static int m44957f(boolean z11) {
        return 1;
    }

    /* renamed from: g */
    public static int m44958g(byte[] bArr) {
        return m44931A(bArr.length);
    }

    /* renamed from: h */
    public static int m44959h(int i11, ByteString byteString) {
        return m44946P(i11) + m44960i(byteString);
    }

    /* renamed from: i */
    public static int m44960i(ByteString byteString) {
        return m44931A(byteString.size());
    }

    /* renamed from: j */
    public static int m44961j(int i11, double d11) {
        return m44946P(i11) + m44962k(d11);
    }

    /* renamed from: k */
    public static int m44962k(double d11) {
        return 8;
    }

    /* renamed from: l */
    public static int m44963l(int i11, int i12) {
        return m44946P(i11) + m44964m(i12);
    }

    /* renamed from: m */
    public static int m44964m(int i11) {
        return m44975x(i11);
    }

    /* renamed from: n */
    public static int m44965n(int i11, int i12) {
        return m44946P(i11) + m44966o(i12);
    }

    /* renamed from: o */
    public static int m44966o(int i11) {
        return 4;
    }

    /* renamed from: p */
    public static int m44967p(int i11, long j11) {
        return m44946P(i11) + m44968q(j11);
    }

    /* renamed from: q */
    public static int m44968q(long j11) {
        return 8;
    }

    /* renamed from: r */
    public static int m44969r(int i11, float f11) {
        return m44946P(i11) + m44970s(f11);
    }

    /* renamed from: s */
    public static int m44970s(float f11) {
        return 4;
    }

    /* renamed from: t */
    public static int m44971t(int i11, InterfaceC12560l0 interfaceC12560l0, InterfaceC12586y0 interfaceC12586y0) {
        return (m44946P(i11) * 2) + m44973v(interfaceC12560l0, interfaceC12586y0);
    }

    /* renamed from: u */
    public static int m44972u(InterfaceC12560l0 interfaceC12560l0) {
        return interfaceC12560l0.getSerializedSize();
    }

    /* renamed from: v */
    public static int m44973v(InterfaceC12560l0 interfaceC12560l0, InterfaceC12586y0 interfaceC12586y0) {
        return ((AbstractC12528a) interfaceC12560l0).mo45053g(interfaceC12586y0);
    }

    /* renamed from: w */
    public static int m44974w(int i11, int i12) {
        return m44946P(i11) + m44975x(i12);
    }

    /* renamed from: x */
    public static int m44975x(int i11) {
        if (i11 >= 0) {
            return m44948R(i11);
        }
        return 10;
    }

    /* renamed from: y */
    public static int m44976y(int i11, long j11) {
        return m44946P(i11) + m44977z(j11);
    }

    /* renamed from: z */
    public static int m44977z(long j11) {
        return m44950T(j11);
    }

    /* renamed from: A0 */
    public abstract void mo44978A0(int i11, InterfaceC12560l0 interfaceC12560l0, InterfaceC12586y0 interfaceC12586y0);

    /* renamed from: B0 */
    public abstract void mo44979B0(InterfaceC12560l0 interfaceC12560l0);

    /* renamed from: C0 */
    public abstract void mo44980C0(int i11, InterfaceC12560l0 interfaceC12560l0);

    /* renamed from: D0 */
    public abstract void mo44981D0(int i11, ByteString byteString);

    /* renamed from: E0 */
    public final void m44982E0(int i11, int i12) {
        mo45013m0(i11, i12);
    }

    /* renamed from: F0 */
    public final void m44983F0(int i11) {
        mo45014n0(i11);
    }

    /* renamed from: G0 */
    public final void m44984G0(int i11, long j11) {
        mo45015o0(i11, j11);
    }

    /* renamed from: H0 */
    public final void m44985H0(long j11) {
        mo45016p0(j11);
    }

    /* renamed from: I0 */
    public final void m44986I0(int i11, int i12) {
        mo44993P0(i11, m44951U(i12));
    }

    /* renamed from: J0 */
    public final void m44987J0(int i11) {
        mo44994Q0(m44951U(i11));
    }

    /* renamed from: K0 */
    public final void m44988K0(int i11, long j11) {
        mo44995R0(i11, m44952V(j11));
    }

    /* renamed from: L0 */
    public final void m44989L0(long j11) {
        mo44996S0(m44952V(j11));
    }

    /* renamed from: M0 */
    public abstract void mo44990M0(int i11, String str);

    /* renamed from: N0 */
    public abstract void mo44991N0(String str);

    /* renamed from: O0 */
    public abstract void mo44992O0(int i11, int i12);

    /* renamed from: P0 */
    public abstract void mo44993P0(int i11, int i12);

    /* renamed from: Q0 */
    public abstract void mo44994Q0(int i11);

    /* renamed from: R0 */
    public abstract void mo44995R0(int i11, long j11);

    /* renamed from: S0 */
    public abstract void mo44996S0(long j11);

    /* renamed from: W */
    public final void m44997W(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws OutOfSpaceException {
        f37487c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(AbstractC12579v.f37714b);
        try {
            mo44994Q0(bytes.length);
            mo45000b(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e11) {
            throw new OutOfSpaceException(e11);
        }
    }

    /* renamed from: X */
    public boolean m44998X() {
        return this.f37490b;
    }

    /* renamed from: a0 */
    public abstract int mo44999a0();

    @Override // com.google.protobuf.AbstractC12549h
    /* renamed from: b */
    public abstract void mo45000b(byte[] bArr, int i11, int i12);

    /* renamed from: b0 */
    public abstract void mo45001b0(byte b11);

    /* renamed from: c0 */
    public abstract void mo45002c0(int i11, boolean z11);

    /* renamed from: d */
    public final void m45003d() {
        if (mo44999a0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: d0 */
    public final void m45004d0(boolean z11) {
        mo45001b0(z11 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: e0 */
    public final void m45005e0(byte[] bArr) {
        mo45006f0(bArr, 0, bArr.length);
    }

    /* renamed from: f0 */
    public abstract void mo45006f0(byte[] bArr, int i11, int i12);

    /* renamed from: g0 */
    public abstract void mo45007g0(int i11, ByteString byteString);

    /* renamed from: h0 */
    public abstract void mo45008h0(ByteString byteString);

    /* renamed from: i0 */
    public final void m45009i0(int i11, double d11) {
        mo45015o0(i11, Double.doubleToRawLongBits(d11));
    }

    /* renamed from: j0 */
    public final void m45010j0(double d11) {
        mo45016p0(Double.doubleToRawLongBits(d11));
    }

    /* renamed from: k0 */
    public final void m45011k0(int i11, int i12) {
        mo45023w0(i11, i12);
    }

    /* renamed from: l0 */
    public final void m45012l0(int i11) {
        mo45024x0(i11);
    }

    /* renamed from: m0 */
    public abstract void mo45013m0(int i11, int i12);

    /* renamed from: n0 */
    public abstract void mo45014n0(int i11);

    /* renamed from: o0 */
    public abstract void mo45015o0(int i11, long j11);

    /* renamed from: p0 */
    public abstract void mo45016p0(long j11);

    /* renamed from: q0 */
    public final void m45017q0(int i11, float f11) {
        mo45013m0(i11, Float.floatToRawIntBits(f11));
    }

    /* renamed from: r0 */
    public final void m45018r0(float f11) {
        mo45014n0(Float.floatToRawIntBits(f11));
    }

    /* renamed from: s0 */
    public final void m45019s0(int i11, InterfaceC12560l0 interfaceC12560l0) {
        mo44992O0(i11, 3);
        m45021u0(interfaceC12560l0);
        mo44992O0(i11, 4);
    }

    /* renamed from: t0 */
    public final void m45020t0(int i11, InterfaceC12560l0 interfaceC12560l0, InterfaceC12586y0 interfaceC12586y0) {
        mo44992O0(i11, 3);
        m45022v0(interfaceC12560l0, interfaceC12586y0);
        mo44992O0(i11, 4);
    }

    /* renamed from: u0 */
    public final void m45021u0(InterfaceC12560l0 interfaceC12560l0) {
        interfaceC12560l0.mo45052f(this);
    }

    /* renamed from: v0 */
    public final void m45022v0(InterfaceC12560l0 interfaceC12560l0, InterfaceC12586y0 interfaceC12586y0) {
        interfaceC12586y0.mo45639h(interfaceC12560l0, this.f37489a);
    }

    /* renamed from: w0 */
    public abstract void mo45023w0(int i11, int i12);

    /* renamed from: x0 */
    public abstract void mo45024x0(int i11);

    /* renamed from: y0 */
    public final void m45025y0(int i11, long j11) {
        mo44995R0(i11, j11);
    }

    /* renamed from: z0 */
    public final void m45026z0(long j11) {
        mo44996S0(j11);
    }

    public CodedOutputStream() {
    }
}
