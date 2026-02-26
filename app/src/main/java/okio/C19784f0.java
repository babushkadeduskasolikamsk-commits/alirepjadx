package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.CharsKt;
import kotlin.text.Typography;
import okio.internal.AbstractC19792a;

/* renamed from: okio.f0 */
/* loaded from: classes3.dex */
public final class C19784f0 implements InterfaceC19785g {

    /* renamed from: a */
    public final InterfaceC19802k0 f58451a;

    /* renamed from: b */
    public final C19781e f58452b;

    /* renamed from: c */
    public boolean f58453c;

    public C19784f0(InterfaceC19802k0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f58451a = source;
        this.f58452b = new C19781e();
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: A */
    public C19781e mo63775A() {
        return this.f58452b;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: C0 */
    public short mo63776C0() throws EOFException {
        mo63786I0(2L);
        return this.f58452b.mo63776C0();
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: E0 */
    public long mo63780E0() throws EOFException {
        mo63786I0(8L);
        return this.f58452b.mo63780E0();
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: F1 */
    public int mo63782F1() throws EOFException {
        mo63786I0(4L);
        return this.f58452b.mo63782F1();
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: I0 */
    public void mo63786I0(long j11) throws EOFException {
        if (!request(j11)) {
            throw new EOFException();
        }
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: J */
    public long mo63787J(ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m63845b(bytes, 0L);
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: M0 */
    public String mo63791M0(long j11) throws EOFException {
        mo63786I0(j11);
        return this.f58452b.mo63791M0(j11);
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: O */
    public long mo63794O(byte b11, long j11, long j12) {
        if (this.f58453c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j11 || j11 > j12) {
            throw new IllegalArgumentException(("fromIndex=" + j11 + " toIndex=" + j12).toString());
        }
        long jMax = j11;
        while (jMax < j12) {
            byte b12 = b11;
            long j13 = j12;
            long jMo63794O = this.f58452b.mo63794O(b12, jMax, j13);
            if (jMo63794O != -1) {
                return jMo63794O;
            }
            long size = this.f58452b.size();
            if (size >= j13 || this.f58451a.mo16137Q1(this.f58452b, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b11 = b12;
            j12 = j13;
        }
        return -1L;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: P */
    public long mo63795P(ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return m63846c(targetBytes, 0L);
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: P0 */
    public ByteString mo63796P0(long j11) throws EOFException {
        mo63786I0(j11);
        return this.f58452b.mo63796P0(j11);
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: Q1 */
    public long mo16137Q1(C19781e sink, long j11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (this.f58453c) {
            throw new IllegalStateException("closed");
        }
        if (this.f58452b.size() == 0 && this.f58451a.mo16137Q1(this.f58452b, 8192L) == -1) {
            return -1L;
        }
        return this.f58452b.mo16137Q1(sink, Math.min(j11, this.f58452b.size()));
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: T1 */
    public long mo63800T1(InterfaceC19790i0 sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j11 = 0;
        while (this.f58451a.mo16137Q1(this.f58452b, 8192L) != -1) {
            long jM63814e = this.f58452b.m63814e();
            if (jM63814e > 0) {
                j11 += jM63814e;
                sink.mo16242l0(this.f58452b, jM63814e);
            }
        }
        if (this.f58452b.size() <= 0) {
            return j11;
        }
        long size = j11 + this.f58452b.size();
        C19781e c19781e = this.f58452b;
        sink.mo16242l0(c19781e, c19781e.size());
        return size;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: X */
    public String mo63803X(long j11) throws EOFException {
        if (j11 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j11).toString());
        }
        long j12 = j11 == LongCompanionObject.MAX_VALUE ? Long.MAX_VALUE : j11 + 1;
        long jMo63794O = mo63794O((byte) 10, 0L, j12);
        if (jMo63794O != -1) {
            return AbstractC19792a.m63915c(this.f58452b, jMo63794O);
        }
        if (j12 < LongCompanionObject.MAX_VALUE && request(j12) && this.f58452b.m63825n(j12 - 1) == 13 && request(1 + j12) && this.f58452b.m63825n(j12) == 10) {
            return AbstractC19792a.m63915c(this.f58452b, j12);
        }
        C19781e c19781e = new C19781e();
        C19781e c19781e2 = this.f58452b;
        c19781e2.m63822j(c19781e, 0L, Math.min(32, c19781e2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f58452b.size(), j11) + " content=" + c19781e.m63785I().hex() + Typography.ellipsis);
    }

    /* renamed from: a */
    public long m63844a(byte b11) {
        return mo63794O(b11, 0L, LongCompanionObject.MAX_VALUE);
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: a1 */
    public byte[] mo63807a1() {
        this.f58452b.mo63828o0(this.f58451a);
        return this.f58452b.mo63807a1();
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: a2 */
    public long mo63808a2() throws EOFException {
        byte bM63825n;
        mo63786I0(1L);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (!request(i12)) {
                break;
            }
            bM63825n = this.f58452b.m63825n(i11);
            if ((bM63825n < 48 || bM63825n > 57) && ((bM63825n < 97 || bM63825n > 102) && (bM63825n < 65 || bM63825n > 70))) {
                break;
            }
            i11 = i12;
        }
        if (i11 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(bM63825n, CharsKt.checkRadix(CharsKt.checkRadix(16)));
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            sb2.append(string);
            throw new NumberFormatException(sb2.toString());
        }
        return this.f58452b.mo63808a2();
    }

    /* renamed from: b */
    public long m63845b(ByteString bytes, long j11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.f58453c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jM63832s = this.f58452b.m63832s(bytes, j11);
            if (jM63832s != -1) {
                return jM63832s;
            }
            long size = this.f58452b.size();
            if (this.f58451a.mo16137Q1(this.f58452b, 8192L) == -1) {
                return -1L;
            }
            j11 = Math.max(j11, (size - bytes.size()) + 1);
        }
    }

    /* renamed from: c */
    public long m63846c(ByteString targetBytes, long j11) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        if (this.f58453c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jM63779E = this.f58452b.m63779E(targetBytes, j11);
            if (jM63779E != -1) {
                return jM63779E;
            }
            long size = this.f58452b.size();
            if (this.f58451a.mo16137Q1(this.f58452b, 8192L) == -1) {
                return -1L;
            }
            j11 = Math.max(j11, size);
        }
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: c1 */
    public boolean mo63811c1() {
        if (this.f58453c) {
            throw new IllegalStateException("closed");
        }
        return this.f58452b.mo63811c1() && this.f58451a.mo16137Q1(this.f58452b, 8192L) == -1;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: c2 */
    public InputStream mo63812c2() {
        return new a();
    }

    @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f58453c) {
            return;
        }
        this.f58453c = true;
        this.f58451a.close();
        this.f58452b.m63806a();
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: d2 */
    public int mo63813d2(C19774a0 options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        if (this.f58453c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iM63916d = AbstractC19792a.m63916d(this.f58452b, options, true);
            if (iM63916d != -2) {
                if (iM63916d == -1) {
                    return -1;
                }
                this.f58452b.skip(options.m63710i()[iM63916d].size());
                return iM63916d;
            }
        } while (this.f58451a.mo16137Q1(this.f58452b, 8192L) != -1);
        return -1;
    }

    /* renamed from: e */
    public boolean m63847e(long j11, ByteString bytes, int i11, int i12) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.f58453c) {
            throw new IllegalStateException("closed");
        }
        if (j11 < 0 || i11 < 0 || i12 < 0 || bytes.size() - i11 < i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            long j12 = i13 + j11;
            if (!request(1 + j12) || this.f58452b.m63825n(j12) != bytes.getByte(i11 + i13)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.InterfaceC19785g, okio.InterfaceC19783f
    /* renamed from: f */
    public C19781e mo63815f() {
        return this.f58452b;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: g1 */
    public long mo63818g1() throws EOFException {
        byte bM63825n;
        mo63786I0(1L);
        long j11 = 0;
        while (true) {
            long j12 = j11 + 1;
            if (!request(j12)) {
                break;
            }
            bM63825n = this.f58452b.m63825n(j11);
            if ((bM63825n < 48 || bM63825n > 57) && !(j11 == 0 && bM63825n == 45)) {
                break;
            }
            j11 = j12;
        }
        if (j11 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected a digit or '-' but was 0x");
            String string = Integer.toString(bM63825n, CharsKt.checkRadix(CharsKt.checkRadix(16)));
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            sb2.append(string);
            throw new NumberFormatException(sb2.toString());
        }
        return this.f58452b.mo63818g1();
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: h0 */
    public boolean mo63820h0(long j11, ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m63847e(j11, bytes, 0, bytes.size());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f58453c;
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: o */
    public C19804l0 mo60810o() {
        return this.f58451a.mo60810o();
    }

    @Override // okio.InterfaceC19785g
    public InterfaceC19785g peek() {
        return AbstractC19818x.m64009d(new C19780d0(this));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.f58452b.size() == 0 && this.f58451a.mo16137Q1(this.f58452b, 8192L) == -1) {
            return -1;
        }
        return this.f58452b.read(sink);
    }

    @Override // okio.InterfaceC19785g
    public byte readByte() throws EOFException {
        mo63786I0(1L);
        return this.f58452b.readByte();
    }

    @Override // okio.InterfaceC19785g
    public int readInt() throws EOFException {
        mo63786I0(4L);
        return this.f58452b.readInt();
    }

    @Override // okio.InterfaceC19785g
    public short readShort() throws EOFException {
        mo63786I0(2L);
        return this.f58452b.readShort();
    }

    @Override // okio.InterfaceC19785g
    public boolean request(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (this.f58453c) {
            throw new IllegalStateException("closed");
        }
        while (this.f58452b.size() < j11) {
            if (this.f58451a.mo16137Q1(this.f58452b, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.InterfaceC19785g
    public void skip(long j11) throws EOFException {
        if (this.f58453c) {
            throw new IllegalStateException("closed");
        }
        while (j11 > 0) {
            if (this.f58452b.size() == 0 && this.f58451a.mo16137Q1(this.f58452b, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j11, this.f58452b.size());
            this.f58452b.skip(jMin);
            j11 -= jMin;
        }
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: t1 */
    public String mo63835t1(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.f58452b.mo63828o0(this.f58451a);
        return this.f58452b.mo63835t1(charset);
    }

    public String toString() {
        return "buffer(" + this.f58451a + ')';
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: y0 */
    public String mo63839y0() {
        return mo63803X(LongCompanionObject.MAX_VALUE);
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: z0 */
    public byte[] mo63840z0(long j11) throws EOFException {
        mo63786I0(j11);
        return this.f58452b.mo63840z0(j11);
    }

    /* renamed from: okio.f0$a */
    /* loaded from: classes6.dex */
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            C19784f0 c19784f0 = C19784f0.this;
            if (c19784f0.f58453c) {
                throw new IOException("closed");
            }
            return (int) Math.min(c19784f0.f58452b.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C19784f0.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            C19784f0 c19784f0 = C19784f0.this;
            if (c19784f0.f58453c) {
                throw new IOException("closed");
            }
            if (c19784f0.f58452b.size() == 0) {
                C19784f0 c19784f02 = C19784f0.this;
                if (c19784f02.f58451a.mo16137Q1(c19784f02.f58452b, 8192L) == -1) {
                    return -1;
                }
            }
            return C19784f0.this.f58452b.readByte() & UByte.MAX_VALUE;
        }

        public String toString() {
            return C19784f0.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i11, int i12) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (!C19784f0.this.f58453c) {
                AbstractC19775b.m63719b(data.length, i11, i12);
                if (C19784f0.this.f58452b.size() == 0) {
                    C19784f0 c19784f0 = C19784f0.this;
                    if (c19784f0.f58451a.mo16137Q1(c19784f0.f58452b, 8192L) == -1) {
                        return -1;
                    }
                }
                return C19784f0.this.f58452b.read(data, i11, i12);
            }
            throw new IOException("closed");
        }
    }
}
