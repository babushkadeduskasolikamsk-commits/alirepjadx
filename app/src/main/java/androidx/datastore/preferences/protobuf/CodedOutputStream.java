package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Utf8;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;

/* loaded from: classes3.dex */
public abstract class CodedOutputStream extends AbstractC1900h {

    /* renamed from: c */
    public static final Logger f6644c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d */
    public static final boolean f6645d = AbstractC1908j1.m8842I();

    /* renamed from: a */
    public C1909k f6646a;

    /* renamed from: b */
    public boolean f6647b;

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

    /* renamed from: androidx.datastore.preferences.protobuf.CodedOutputStream$b */
    public static abstract class AbstractC1812b extends CodedOutputStream {

        /* renamed from: e */
        public final byte[] f6648e;

        /* renamed from: f */
        public final int f6649f;

        /* renamed from: g */
        public int f6650g;

        /* renamed from: h */
        public int f6651h;

        public AbstractC1812b(int i11) {
            super();
            if (i11 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i11, 20)];
            this.f6648e = bArr;
            this.f6649f = bArr.length;
        }

        /* renamed from: W0 */
        public final void m8248W0(byte b11) {
            byte[] bArr = this.f6648e;
            int i11 = this.f6650g;
            this.f6650g = i11 + 1;
            bArr[i11] = b11;
            this.f6651h++;
        }

        /* renamed from: X0 */
        public final void m8249X0(int i11) {
            byte[] bArr = this.f6648e;
            int i12 = this.f6650g;
            int i13 = i12 + 1;
            this.f6650g = i13;
            bArr[i12] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
            int i14 = i12 + 2;
            this.f6650g = i14;
            bArr[i13] = (byte) ((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
            int i15 = i12 + 3;
            this.f6650g = i15;
            bArr[i14] = (byte) ((i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f6650g = i12 + 4;
            bArr[i15] = (byte) ((i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f6651h += 4;
        }

        /* renamed from: Y0 */
        public final void m8250Y0(long j11) {
            byte[] bArr = this.f6648e;
            int i11 = this.f6650g;
            int i12 = i11 + 1;
            this.f6650g = i12;
            bArr[i11] = (byte) (j11 & 255);
            int i13 = i11 + 2;
            this.f6650g = i13;
            bArr[i12] = (byte) ((j11 >> 8) & 255);
            int i14 = i11 + 3;
            this.f6650g = i14;
            bArr[i13] = (byte) ((j11 >> 16) & 255);
            int i15 = i11 + 4;
            this.f6650g = i15;
            bArr[i14] = (byte) (255 & (j11 >> 24));
            int i16 = i11 + 5;
            this.f6650g = i16;
            bArr[i15] = (byte) (((int) (j11 >> 32)) & KotlinVersion.MAX_COMPONENT_VALUE);
            int i17 = i11 + 6;
            this.f6650g = i17;
            bArr[i16] = (byte) (((int) (j11 >> 40)) & KotlinVersion.MAX_COMPONENT_VALUE);
            int i18 = i11 + 7;
            this.f6650g = i18;
            bArr[i17] = (byte) (((int) (j11 >> 48)) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f6650g = i11 + 8;
            bArr[i18] = (byte) (((int) (j11 >> 56)) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f6651h += 8;
        }

        /* renamed from: Z0 */
        public final void m8251Z0(int i11) {
            if (i11 >= 0) {
                m8253b1(i11);
            } else {
                m8254c1(i11);
            }
        }

        /* renamed from: a1 */
        public final void m8252a1(int i11, int i12) {
            m8253b1(WireFormat.m8387c(i11, i12));
        }

        /* renamed from: b1 */
        public final void m8253b1(int i11) {
            if (!CodedOutputStream.f6645d) {
                while ((i11 & (-128)) != 0) {
                    byte[] bArr = this.f6648e;
                    int i12 = this.f6650g;
                    this.f6650g = i12 + 1;
                    bArr[i12] = (byte) ((i11 | 128) & KotlinVersion.MAX_COMPONENT_VALUE);
                    this.f6651h++;
                    i11 >>>= 7;
                }
                byte[] bArr2 = this.f6648e;
                int i13 = this.f6650g;
                this.f6650g = i13 + 1;
                bArr2[i13] = (byte) i11;
                this.f6651h++;
                return;
            }
            long j11 = this.f6650g;
            while ((i11 & (-128)) != 0) {
                byte[] bArr3 = this.f6648e;
                int i14 = this.f6650g;
                this.f6650g = i14 + 1;
                AbstractC1908j1.m8849P(bArr3, i14, (byte) ((i11 | 128) & KotlinVersion.MAX_COMPONENT_VALUE));
                i11 >>>= 7;
            }
            byte[] bArr4 = this.f6648e;
            int i15 = this.f6650g;
            this.f6650g = i15 + 1;
            AbstractC1908j1.m8849P(bArr4, i15, (byte) i11);
            this.f6651h += (int) (this.f6650g - j11);
        }

        /* renamed from: c1 */
        public final void m8254c1(long j11) {
            if (!CodedOutputStream.f6645d) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f6648e;
                    int i11 = this.f6650g;
                    this.f6650g = i11 + 1;
                    bArr[i11] = (byte) ((((int) j11) | 128) & KotlinVersion.MAX_COMPONENT_VALUE);
                    this.f6651h++;
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f6648e;
                int i12 = this.f6650g;
                this.f6650g = i12 + 1;
                bArr2[i12] = (byte) j11;
                this.f6651h++;
                return;
            }
            long j12 = this.f6650g;
            while ((j11 & (-128)) != 0) {
                byte[] bArr3 = this.f6648e;
                int i13 = this.f6650g;
                this.f6650g = i13 + 1;
                AbstractC1908j1.m8849P(bArr3, i13, (byte) ((((int) j11) | 128) & KotlinVersion.MAX_COMPONENT_VALUE));
                j11 >>>= 7;
            }
            byte[] bArr4 = this.f6648e;
            int i14 = this.f6650g;
            this.f6650g = i14 + 1;
            AbstractC1908j1.m8849P(bArr4, i14, (byte) j11);
            this.f6651h += (int) (this.f6650g - j12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: d0 */
        public final int mo8225d0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.CodedOutputStream$c */
    public static class C1813c extends CodedOutputStream {

        /* renamed from: e */
        public final byte[] f6652e;

        /* renamed from: f */
        public final int f6653f;

        /* renamed from: g */
        public final int f6654g;

        /* renamed from: h */
        public int f6655h;

        public C1813c(byte[] bArr, int i11, int i12) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i13 = i11 + i12;
            if ((i11 | i12 | (bArr.length - i13)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            this.f6652e = bArr;
            this.f6653f = i11;
            this.f6655h = i11;
            this.f6654g = i13;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: A0 */
        public final void mo8198A0(int i11) throws OutOfSpaceException {
            if (i11 >= 0) {
                mo8217T0(i11);
            } else {
                mo8219V0(i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: D0 */
        public final void mo8201D0(int i11, InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1) throws OutOfSpaceException {
            mo8215R0(i11, 2);
            mo8217T0(((AbstractC1879a) interfaceC1914m0).mo8286d(interfaceC1881a1));
            interfaceC1881a1.mo8449i(interfaceC1914m0, this.f6646a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: E0 */
        public final void mo8202E0(InterfaceC1914m0 interfaceC1914m0) throws OutOfSpaceException {
            mo8217T0(interfaceC1914m0.getSerializedSize());
            interfaceC1914m0.mo8285c(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: F0 */
        public final void mo8203F0(int i11, InterfaceC1914m0 interfaceC1914m0) throws OutOfSpaceException {
            mo8215R0(1, 3);
            mo8216S0(2, i11);
            m8257Y0(3, interfaceC1914m0);
            mo8215R0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: G0 */
        public final void mo8204G0(int i11, ByteString byteString) throws IOException {
            mo8215R0(1, 3);
            mo8216S0(2, i11);
            mo8231j0(3, byteString);
            mo8215R0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: P0 */
        public final void mo8213P0(int i11, String str) throws OutOfSpaceException {
            mo8215R0(i11, 2);
            mo8214Q0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: Q0 */
        public final void mo8214Q0(String str) throws OutOfSpaceException {
            int i11 = this.f6655h;
            try {
                int iM8167S = CodedOutputStream.m8167S(str.length() * 3);
                int iM8167S2 = CodedOutputStream.m8167S(str.length());
                if (iM8167S2 != iM8167S) {
                    mo8217T0(Utf8.m8334j(str));
                    this.f6655h = Utf8.m8333i(str, this.f6652e, this.f6655h, mo8225d0());
                    return;
                }
                int i12 = i11 + iM8167S2;
                this.f6655h = i12;
                int iM8333i = Utf8.m8333i(str, this.f6652e, i12, mo8225d0());
                this.f6655h = i11;
                mo8217T0((iM8333i - i11) - iM8167S2);
                this.f6655h = iM8333i;
            } catch (Utf8.UnpairedSurrogateException e11) {
                this.f6655h = i11;
                m8221Y(str, e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: R0 */
        public final void mo8215R0(int i11, int i12) throws OutOfSpaceException {
            mo8217T0(WireFormat.m8387c(i11, i12));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: S0 */
        public final void mo8216S0(int i11, int i12) throws OutOfSpaceException {
            mo8215R0(i11, 0);
            mo8217T0(i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: T0 */
        public final void mo8217T0(int i11) throws OutOfSpaceException {
            while ((i11 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f6652e;
                    int i12 = this.f6655h;
                    this.f6655h = i12 + 1;
                    bArr[i12] = (byte) ((i11 | 128) & KotlinVersion.MAX_COMPONENT_VALUE);
                    i11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6655h), Integer.valueOf(this.f6654g), 1), e11);
                }
            }
            byte[] bArr2 = this.f6652e;
            int i13 = this.f6655h;
            this.f6655h = i13 + 1;
            bArr2[i13] = (byte) i11;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: U0 */
        public final void mo8218U0(int i11, long j11) throws OutOfSpaceException {
            mo8215R0(i11, 0);
            mo8219V0(j11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: V0 */
        public final void mo8219V0(long j11) throws OutOfSpaceException {
            if (CodedOutputStream.f6645d && mo8225d0() >= 10) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f6652e;
                    int i11 = this.f6655h;
                    this.f6655h = i11 + 1;
                    AbstractC1908j1.m8849P(bArr, i11, (byte) ((((int) j11) | 128) & KotlinVersion.MAX_COMPONENT_VALUE));
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f6652e;
                int i12 = this.f6655h;
                this.f6655h = i12 + 1;
                AbstractC1908j1.m8849P(bArr2, i12, (byte) j11);
                return;
            }
            while ((j11 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f6652e;
                    int i13 = this.f6655h;
                    this.f6655h = i13 + 1;
                    bArr3[i13] = (byte) ((((int) j11) | 128) & KotlinVersion.MAX_COMPONENT_VALUE);
                    j11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6655h), Integer.valueOf(this.f6654g), 1), e11);
                }
            }
            byte[] bArr4 = this.f6652e;
            int i14 = this.f6655h;
            this.f6655h = i14 + 1;
            bArr4[i14] = (byte) j11;
        }

        /* renamed from: W0 */
        public final void m8255W0(ByteBuffer byteBuffer) throws OutOfSpaceException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f6652e, this.f6655h, iRemaining);
                this.f6655h += iRemaining;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6655h), Integer.valueOf(this.f6654g), Integer.valueOf(iRemaining)), e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: X */
        public void mo8220X() {
        }

        /* renamed from: X0 */
        public final void m8256X0(byte[] bArr, int i11, int i12) throws OutOfSpaceException {
            try {
                System.arraycopy(bArr, i11, this.f6652e, this.f6655h, i12);
                this.f6655h += i12;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6655h), Integer.valueOf(this.f6654g), Integer.valueOf(i12)), e11);
            }
        }

        /* renamed from: Y0 */
        public final void m8257Y0(int i11, InterfaceC1914m0 interfaceC1914m0) throws OutOfSpaceException {
            mo8215R0(i11, 2);
            mo8202E0(interfaceC1914m0);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1900h
        /* renamed from: a */
        public final void mo8258a(ByteBuffer byteBuffer) throws OutOfSpaceException {
            m8255W0(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.AbstractC1900h
        /* renamed from: b */
        public final void mo8223b(byte[] bArr, int i11, int i12) throws OutOfSpaceException {
            m8256X0(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: d0 */
        public final int mo8225d0() {
            return this.f6654g - this.f6655h;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: e0 */
        public final void mo8226e0(byte b11) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f6652e;
                int i11 = this.f6655h;
                this.f6655h = i11 + 1;
                bArr[i11] = b11;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6655h), Integer.valueOf(this.f6654g), 1), e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: f0 */
        public final void mo8227f0(int i11, boolean z11) throws OutOfSpaceException {
            mo8215R0(i11, 0);
            mo8226e0(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: i0 */
        public final void mo8230i0(byte[] bArr, int i11, int i12) throws OutOfSpaceException {
            mo8217T0(i12);
            m8256X0(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: j0 */
        public final void mo8231j0(int i11, ByteString byteString) throws IOException {
            mo8215R0(i11, 2);
            mo8232k0(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: k0 */
        public final void mo8232k0(ByteString byteString) throws IOException {
            mo8217T0(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: p0 */
        public final void mo8237p0(int i11, int i12) throws OutOfSpaceException {
            mo8215R0(i11, 5);
            mo8238q0(i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: q0 */
        public final void mo8238q0(int i11) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f6652e;
                int i12 = this.f6655h;
                int i13 = i12 + 1;
                this.f6655h = i13;
                bArr[i12] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
                int i14 = i12 + 2;
                this.f6655h = i14;
                bArr[i13] = (byte) ((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i15 = i12 + 3;
                this.f6655h = i15;
                bArr[i14] = (byte) ((i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f6655h = i12 + 4;
                bArr[i15] = (byte) ((i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6655h), Integer.valueOf(this.f6654g), 1), e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: r0 */
        public final void mo8239r0(int i11, long j11) throws OutOfSpaceException {
            mo8215R0(i11, 1);
            mo8240s0(j11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: s0 */
        public final void mo8240s0(long j11) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f6652e;
                int i11 = this.f6655h;
                int i12 = i11 + 1;
                this.f6655h = i12;
                bArr[i11] = (byte) (((int) j11) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i13 = i11 + 2;
                this.f6655h = i13;
                bArr[i12] = (byte) (((int) (j11 >> 8)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i14 = i11 + 3;
                this.f6655h = i14;
                bArr[i13] = (byte) (((int) (j11 >> 16)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i15 = i11 + 4;
                this.f6655h = i15;
                bArr[i14] = (byte) (((int) (j11 >> 24)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i16 = i11 + 5;
                this.f6655h = i16;
                bArr[i15] = (byte) (((int) (j11 >> 32)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i17 = i11 + 6;
                this.f6655h = i17;
                bArr[i16] = (byte) (((int) (j11 >> 40)) & KotlinVersion.MAX_COMPONENT_VALUE);
                int i18 = i11 + 7;
                this.f6655h = i18;
                bArr[i17] = (byte) (((int) (j11 >> 48)) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f6655h = i11 + 8;
                bArr[i18] = (byte) (((int) (j11 >> 56)) & KotlinVersion.MAX_COMPONENT_VALUE);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6655h), Integer.valueOf(this.f6654g), 1), e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: z0 */
        public final void mo8247z0(int i11, int i12) throws OutOfSpaceException {
            mo8215R0(i11, 0);
            mo8198A0(i12);
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.CodedOutputStream$d */
    public static final class C1814d extends AbstractC1812b {

        /* renamed from: i */
        public final OutputStream f6656i;

        public C1814d(OutputStream outputStream, int i11) {
            super(i11);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f6656i = outputStream;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: A0 */
        public void mo8198A0(int i11) throws IOException {
            if (i11 >= 0) {
                mo8217T0(i11);
            } else {
                mo8219V0(i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: D0 */
        public void mo8201D0(int i11, InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1) throws IOException {
            mo8215R0(i11, 2);
            m8264i1(interfaceC1914m0, interfaceC1881a1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: E0 */
        public void mo8202E0(InterfaceC1914m0 interfaceC1914m0) throws IOException {
            mo8217T0(interfaceC1914m0.getSerializedSize());
            interfaceC1914m0.mo8285c(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: F0 */
        public void mo8203F0(int i11, InterfaceC1914m0 interfaceC1914m0) throws IOException {
            mo8215R0(1, 3);
            mo8216S0(2, i11);
            m8263h1(3, interfaceC1914m0);
            mo8215R0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: G0 */
        public void mo8204G0(int i11, ByteString byteString) throws IOException {
            mo8215R0(1, 3);
            mo8216S0(2, i11);
            mo8231j0(3, byteString);
            mo8215R0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: P0 */
        public void mo8213P0(int i11, String str) throws IOException {
            mo8215R0(i11, 2);
            mo8214Q0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: Q0 */
        public void mo8214Q0(String str) throws IOException {
            int iM8334j;
            try {
                int length = str.length() * 3;
                int iM8167S = CodedOutputStream.m8167S(length);
                int i11 = iM8167S + length;
                int i12 = this.f6649f;
                if (i11 > i12) {
                    byte[] bArr = new byte[length];
                    int iM8333i = Utf8.m8333i(str, bArr, 0, length);
                    mo8217T0(iM8333i);
                    mo8223b(bArr, 0, iM8333i);
                    return;
                }
                if (i11 > i12 - this.f6650g) {
                    m8259d1();
                }
                int iM8167S2 = CodedOutputStream.m8167S(str.length());
                int i13 = this.f6650g;
                try {
                    if (iM8167S2 == iM8167S) {
                        int i14 = i13 + iM8167S2;
                        this.f6650g = i14;
                        int iM8333i2 = Utf8.m8333i(str, this.f6648e, i14, this.f6649f - i14);
                        this.f6650g = i13;
                        iM8334j = (iM8333i2 - i13) - iM8167S2;
                        m8253b1(iM8334j);
                        this.f6650g = iM8333i2;
                    } else {
                        iM8334j = Utf8.m8334j(str);
                        m8253b1(iM8334j);
                        this.f6650g = Utf8.m8333i(str, this.f6648e, this.f6650g, iM8334j);
                    }
                    this.f6651h += iM8334j;
                } catch (Utf8.UnpairedSurrogateException e11) {
                    this.f6651h -= this.f6650g - i13;
                    this.f6650g = i13;
                    throw e11;
                } catch (ArrayIndexOutOfBoundsException e12) {
                    throw new OutOfSpaceException(e12);
                }
            } catch (Utf8.UnpairedSurrogateException e13) {
                m8221Y(str, e13);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: R0 */
        public void mo8215R0(int i11, int i12) throws IOException {
            mo8217T0(WireFormat.m8387c(i11, i12));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: S0 */
        public void mo8216S0(int i11, int i12) throws IOException {
            m8260e1(20);
            m8252a1(i11, 0);
            m8253b1(i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: T0 */
        public void mo8217T0(int i11) throws IOException {
            m8260e1(5);
            m8253b1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: U0 */
        public void mo8218U0(int i11, long j11) throws IOException {
            m8260e1(20);
            m8252a1(i11, 0);
            m8254c1(j11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: V0 */
        public void mo8219V0(long j11) throws IOException {
            m8260e1(10);
            m8254c1(j11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: X */
        public void mo8220X() throws IOException {
            if (this.f6650g > 0) {
                m8259d1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1900h
        /* renamed from: a */
        public void mo8258a(ByteBuffer byteBuffer) throws IOException {
            m8261f1(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.AbstractC1900h
        /* renamed from: b */
        public void mo8223b(byte[] bArr, int i11, int i12) throws IOException {
            m8262g1(bArr, i11, i12);
        }

        /* renamed from: d1 */
        public final void m8259d1() throws IOException {
            this.f6656i.write(this.f6648e, 0, this.f6650g);
            this.f6650g = 0;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: e0 */
        public void mo8226e0(byte b11) throws IOException {
            if (this.f6650g == this.f6649f) {
                m8259d1();
            }
            m8248W0(b11);
        }

        /* renamed from: e1 */
        public final void m8260e1(int i11) throws IOException {
            if (this.f6649f - this.f6650g < i11) {
                m8259d1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: f0 */
        public void mo8227f0(int i11, boolean z11) throws IOException {
            m8260e1(11);
            m8252a1(i11, 0);
            m8248W0(z11 ? (byte) 1 : (byte) 0);
        }

        /* renamed from: f1 */
        public void m8261f1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i11 = this.f6649f;
            int i12 = this.f6650g;
            if (i11 - i12 >= iRemaining) {
                byteBuffer.get(this.f6648e, i12, iRemaining);
                this.f6650g += iRemaining;
                this.f6651h += iRemaining;
                return;
            }
            int i13 = i11 - i12;
            byteBuffer.get(this.f6648e, i12, i13);
            int i14 = iRemaining - i13;
            this.f6650g = this.f6649f;
            this.f6651h += i13;
            m8259d1();
            while (true) {
                int i15 = this.f6649f;
                if (i14 <= i15) {
                    byteBuffer.get(this.f6648e, 0, i14);
                    this.f6650g = i14;
                    this.f6651h += i14;
                    return;
                } else {
                    byteBuffer.get(this.f6648e, 0, i15);
                    this.f6656i.write(this.f6648e, 0, this.f6649f);
                    int i16 = this.f6649f;
                    i14 -= i16;
                    this.f6651h += i16;
                }
            }
        }

        /* renamed from: g1 */
        public void m8262g1(byte[] bArr, int i11, int i12) throws IOException {
            int i13 = this.f6649f;
            int i14 = this.f6650g;
            if (i13 - i14 >= i12) {
                System.arraycopy(bArr, i11, this.f6648e, i14, i12);
                this.f6650g += i12;
                this.f6651h += i12;
                return;
            }
            int i15 = i13 - i14;
            System.arraycopy(bArr, i11, this.f6648e, i14, i15);
            int i16 = i11 + i15;
            int i17 = i12 - i15;
            this.f6650g = this.f6649f;
            this.f6651h += i15;
            m8259d1();
            if (i17 <= this.f6649f) {
                System.arraycopy(bArr, i16, this.f6648e, 0, i17);
                this.f6650g = i17;
            } else {
                this.f6656i.write(bArr, i16, i17);
            }
            this.f6651h += i17;
        }

        /* renamed from: h1 */
        public void m8263h1(int i11, InterfaceC1914m0 interfaceC1914m0) throws IOException {
            mo8215R0(i11, 2);
            mo8202E0(interfaceC1914m0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: i0 */
        public void mo8230i0(byte[] bArr, int i11, int i12) throws IOException {
            mo8217T0(i12);
            m8262g1(bArr, i11, i12);
        }

        /* renamed from: i1 */
        public void m8264i1(InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1) throws IOException {
            mo8217T0(((AbstractC1879a) interfaceC1914m0).mo8286d(interfaceC1881a1));
            interfaceC1881a1.mo8449i(interfaceC1914m0, this.f6646a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: j0 */
        public void mo8231j0(int i11, ByteString byteString) throws IOException {
            mo8215R0(i11, 2);
            mo8232k0(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: k0 */
        public void mo8232k0(ByteString byteString) throws IOException {
            mo8217T0(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: p0 */
        public void mo8237p0(int i11, int i12) throws IOException {
            m8260e1(14);
            m8252a1(i11, 5);
            m8249X0(i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: q0 */
        public void mo8238q0(int i11) throws IOException {
            m8260e1(4);
            m8249X0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: r0 */
        public void mo8239r0(int i11, long j11) throws IOException {
            m8260e1(18);
            m8252a1(i11, 1);
            m8250Y0(j11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: s0 */
        public void mo8240s0(long j11) throws IOException {
            m8260e1(8);
            m8250Y0(j11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: z0 */
        public void mo8247z0(int i11, int i12) throws IOException {
            m8260e1(20);
            m8252a1(i11, 0);
            m8251Z0(i12);
        }
    }

    /* renamed from: A */
    public static int m8149A(int i11) {
        return m8167S(i11) + i11;
    }

    /* renamed from: B */
    public static int m8150B(int i11, InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1) {
        return m8165Q(i11) + m8152D(interfaceC1914m0, interfaceC1881a1);
    }

    /* renamed from: C */
    public static int m8151C(InterfaceC1914m0 interfaceC1914m0) {
        return m8149A(interfaceC1914m0.getSerializedSize());
    }

    /* renamed from: D */
    public static int m8152D(InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1) {
        return m8149A(((AbstractC1879a) interfaceC1914m0).mo8286d(interfaceC1881a1));
    }

    /* renamed from: E */
    public static int m8153E(int i11) {
        if (i11 > 4096) {
            return 4096;
        }
        return i11;
    }

    /* renamed from: F */
    public static int m8154F(int i11, ByteString byteString) {
        return (m8165Q(1) * 2) + m8166R(2, i11) + m8179h(3, byteString);
    }

    /* renamed from: G */
    public static int m8155G(int i11, int i12) {
        return m8165Q(i11) + m8156H(i12);
    }

    /* renamed from: H */
    public static int m8156H(int i11) {
        return 4;
    }

    /* renamed from: I */
    public static int m8157I(int i11, long j11) {
        return m8165Q(i11) + m8158J(j11);
    }

    /* renamed from: J */
    public static int m8158J(long j11) {
        return 8;
    }

    /* renamed from: K */
    public static int m8159K(int i11, int i12) {
        return m8165Q(i11) + m8160L(i12);
    }

    /* renamed from: L */
    public static int m8160L(int i11) {
        return m8167S(m8170V(i11));
    }

    /* renamed from: M */
    public static int m8161M(int i11, long j11) {
        return m8165Q(i11) + m8162N(j11);
    }

    /* renamed from: N */
    public static int m8162N(long j11) {
        return m8169U(m8171W(j11));
    }

    /* renamed from: O */
    public static int m8163O(int i11, String str) {
        return m8165Q(i11) + m8164P(str);
    }

    /* renamed from: P */
    public static int m8164P(String str) {
        int length;
        try {
            length = Utf8.m8334j(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(AbstractC1933w.f6883b).length;
        }
        return m8149A(length);
    }

    /* renamed from: Q */
    public static int m8165Q(int i11) {
        return m8167S(WireFormat.m8387c(i11, 0));
    }

    /* renamed from: R */
    public static int m8166R(int i11, int i12) {
        return m8165Q(i11) + m8167S(i12);
    }

    /* renamed from: S */
    public static int m8167S(int i11) {
        return (352 - (Integer.numberOfLeadingZeros(i11) * 9)) >>> 6;
    }

    /* renamed from: T */
    public static int m8168T(int i11, long j11) {
        return m8165Q(i11) + m8169U(j11);
    }

    /* renamed from: U */
    public static int m8169U(long j11) {
        return (640 - (Long.numberOfLeadingZeros(j11) * 9)) >>> 6;
    }

    /* renamed from: V */
    public static int m8170V(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    /* renamed from: W */
    public static long m8171W(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    /* renamed from: a0 */
    public static CodedOutputStream m8172a0(OutputStream outputStream, int i11) {
        return new C1814d(outputStream, i11);
    }

    /* renamed from: b0 */
    public static CodedOutputStream m8173b0(byte[] bArr) {
        return m8175c0(bArr, 0, bArr.length);
    }

    /* renamed from: c0 */
    public static CodedOutputStream m8175c0(byte[] bArr, int i11, int i12) {
        return new C1813c(bArr, i11, i12);
    }

    /* renamed from: e */
    public static int m8176e(int i11, boolean z11) {
        return m8165Q(i11) + m8177f(z11);
    }

    /* renamed from: f */
    public static int m8177f(boolean z11) {
        return 1;
    }

    /* renamed from: g */
    public static int m8178g(byte[] bArr) {
        return m8149A(bArr.length);
    }

    /* renamed from: h */
    public static int m8179h(int i11, ByteString byteString) {
        return m8165Q(i11) + m8180i(byteString);
    }

    /* renamed from: i */
    public static int m8180i(ByteString byteString) {
        return m8149A(byteString.size());
    }

    /* renamed from: j */
    public static int m8181j(int i11, double d11) {
        return m8165Q(i11) + m8182k(d11);
    }

    /* renamed from: k */
    public static int m8182k(double d11) {
        return 8;
    }

    /* renamed from: l */
    public static int m8183l(int i11, int i12) {
        return m8165Q(i11) + m8184m(i12);
    }

    /* renamed from: m */
    public static int m8184m(int i11) {
        return m8195x(i11);
    }

    /* renamed from: n */
    public static int m8185n(int i11, int i12) {
        return m8165Q(i11) + m8186o(i12);
    }

    /* renamed from: o */
    public static int m8186o(int i11) {
        return 4;
    }

    /* renamed from: p */
    public static int m8187p(int i11, long j11) {
        return m8165Q(i11) + m8188q(j11);
    }

    /* renamed from: q */
    public static int m8188q(long j11) {
        return 8;
    }

    /* renamed from: r */
    public static int m8189r(int i11, float f11) {
        return m8165Q(i11) + m8190s(f11);
    }

    /* renamed from: s */
    public static int m8190s(float f11) {
        return 4;
    }

    /* renamed from: t */
    public static int m8191t(int i11, InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1) {
        return (m8165Q(i11) * 2) + m8193v(interfaceC1914m0, interfaceC1881a1);
    }

    /* renamed from: u */
    public static int m8192u(InterfaceC1914m0 interfaceC1914m0) {
        return interfaceC1914m0.getSerializedSize();
    }

    /* renamed from: v */
    public static int m8193v(InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1) {
        return ((AbstractC1879a) interfaceC1914m0).mo8286d(interfaceC1881a1);
    }

    /* renamed from: w */
    public static int m8194w(int i11, int i12) {
        return m8165Q(i11) + m8195x(i12);
    }

    /* renamed from: x */
    public static int m8195x(int i11) {
        return m8169U(i11);
    }

    /* renamed from: y */
    public static int m8196y(int i11, long j11) {
        return m8165Q(i11) + m8197z(j11);
    }

    /* renamed from: z */
    public static int m8197z(long j11) {
        return m8169U(j11);
    }

    /* renamed from: A0 */
    public abstract void mo8198A0(int i11);

    /* renamed from: B0 */
    public final void m8199B0(int i11, long j11) {
        mo8218U0(i11, j11);
    }

    /* renamed from: C0 */
    public final void m8200C0(long j11) {
        mo8219V0(j11);
    }

    /* renamed from: D0 */
    public abstract void mo8201D0(int i11, InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1);

    /* renamed from: E0 */
    public abstract void mo8202E0(InterfaceC1914m0 interfaceC1914m0);

    /* renamed from: F0 */
    public abstract void mo8203F0(int i11, InterfaceC1914m0 interfaceC1914m0);

    /* renamed from: G0 */
    public abstract void mo8204G0(int i11, ByteString byteString);

    /* renamed from: H0 */
    public final void m8205H0(int i11, int i12) {
        mo8237p0(i11, i12);
    }

    /* renamed from: I0 */
    public final void m8206I0(int i11) {
        mo8238q0(i11);
    }

    /* renamed from: J0 */
    public final void m8207J0(int i11, long j11) {
        mo8239r0(i11, j11);
    }

    /* renamed from: K0 */
    public final void m8208K0(long j11) {
        mo8240s0(j11);
    }

    /* renamed from: L0 */
    public final void m8209L0(int i11, int i12) {
        mo8216S0(i11, m8170V(i12));
    }

    /* renamed from: M0 */
    public final void m8210M0(int i11) {
        mo8217T0(m8170V(i11));
    }

    /* renamed from: N0 */
    public final void m8211N0(int i11, long j11) {
        mo8218U0(i11, m8171W(j11));
    }

    /* renamed from: O0 */
    public final void m8212O0(long j11) {
        mo8219V0(m8171W(j11));
    }

    /* renamed from: P0 */
    public abstract void mo8213P0(int i11, String str);

    /* renamed from: Q0 */
    public abstract void mo8214Q0(String str);

    /* renamed from: R0 */
    public abstract void mo8215R0(int i11, int i12);

    /* renamed from: S0 */
    public abstract void mo8216S0(int i11, int i12);

    /* renamed from: T0 */
    public abstract void mo8217T0(int i11);

    /* renamed from: U0 */
    public abstract void mo8218U0(int i11, long j11);

    /* renamed from: V0 */
    public abstract void mo8219V0(long j11);

    /* renamed from: X */
    public abstract void mo8220X();

    /* renamed from: Y */
    public final void m8221Y(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws OutOfSpaceException {
        f6644c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(AbstractC1933w.f6883b);
        try {
            mo8217T0(bytes.length);
            mo8223b(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e11) {
            throw new OutOfSpaceException(e11);
        }
    }

    /* renamed from: Z */
    public boolean m8222Z() {
        return this.f6647b;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1900h
    /* renamed from: b */
    public abstract void mo8223b(byte[] bArr, int i11, int i12);

    /* renamed from: d */
    public final void m8224d() {
        if (mo8225d0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: d0 */
    public abstract int mo8225d0();

    /* renamed from: e0 */
    public abstract void mo8226e0(byte b11);

    /* renamed from: f0 */
    public abstract void mo8227f0(int i11, boolean z11);

    /* renamed from: g0 */
    public final void m8228g0(boolean z11) {
        mo8226e0(z11 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: h0 */
    public final void m8229h0(byte[] bArr) {
        mo8230i0(bArr, 0, bArr.length);
    }

    /* renamed from: i0 */
    public abstract void mo8230i0(byte[] bArr, int i11, int i12);

    /* renamed from: j0 */
    public abstract void mo8231j0(int i11, ByteString byteString);

    /* renamed from: k0 */
    public abstract void mo8232k0(ByteString byteString);

    /* renamed from: l0 */
    public final void m8233l0(int i11, double d11) {
        mo8239r0(i11, Double.doubleToRawLongBits(d11));
    }

    /* renamed from: m0 */
    public final void m8234m0(double d11) {
        mo8240s0(Double.doubleToRawLongBits(d11));
    }

    /* renamed from: n0 */
    public final void m8235n0(int i11, int i12) {
        mo8247z0(i11, i12);
    }

    /* renamed from: o0 */
    public final void m8236o0(int i11) {
        mo8198A0(i11);
    }

    /* renamed from: p0 */
    public abstract void mo8237p0(int i11, int i12);

    /* renamed from: q0 */
    public abstract void mo8238q0(int i11);

    /* renamed from: r0 */
    public abstract void mo8239r0(int i11, long j11);

    /* renamed from: s0 */
    public abstract void mo8240s0(long j11);

    /* renamed from: t0 */
    public final void m8241t0(int i11, float f11) {
        mo8237p0(i11, Float.floatToRawIntBits(f11));
    }

    /* renamed from: u0 */
    public final void m8242u0(float f11) {
        mo8238q0(Float.floatToRawIntBits(f11));
    }

    /* renamed from: v0 */
    public final void m8243v0(int i11, InterfaceC1914m0 interfaceC1914m0) {
        mo8215R0(i11, 3);
        m8245x0(interfaceC1914m0);
        mo8215R0(i11, 4);
    }

    /* renamed from: w0 */
    public final void m8244w0(int i11, InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1) {
        mo8215R0(i11, 3);
        m8246y0(interfaceC1914m0, interfaceC1881a1);
        mo8215R0(i11, 4);
    }

    /* renamed from: x0 */
    public final void m8245x0(InterfaceC1914m0 interfaceC1914m0) {
        interfaceC1914m0.mo8285c(this);
    }

    /* renamed from: y0 */
    public final void m8246y0(InterfaceC1914m0 interfaceC1914m0, InterfaceC1881a1 interfaceC1881a1) {
        interfaceC1881a1.mo8449i(interfaceC1914m0, this.f6646a);
    }

    /* renamed from: z0 */
    public abstract void mo8247z0(int i11, int i12);

    public CodedOutputStream() {
    }
}
