package okio;

import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.KotlinVersion;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Typography;
import okio.internal.AbstractC19792a;

/* renamed from: okio.e */
/* loaded from: classes3.dex */
public final class C19781e implements InterfaceC19785g, InterfaceC19783f, Cloneable, ByteChannel {

    /* renamed from: a */
    public C19786g0 f58437a;

    /* renamed from: b */
    public long f58438b;

    /* renamed from: okio.e$a */
    public static final class a implements Closeable {

        /* renamed from: a */
        public C19781e f58439a;

        /* renamed from: b */
        public C19786g0 f58440b;

        /* renamed from: d */
        public byte[] f58442d;

        /* renamed from: c */
        public long f58441c = -1;

        /* renamed from: e */
        public int f58443e = -1;

        /* renamed from: f */
        public int f58444f = -1;

        /* renamed from: a */
        public final void m63842a(C19786g0 c19786g0) {
            this.f58440b = c19786g0;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f58439a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f58439a = null;
            m63842a(null);
            this.f58441c = -1L;
            this.f58442d = null;
            this.f58443e = -1;
            this.f58444f = -1;
        }
    }

    /* renamed from: okio.e$c */
    /* loaded from: classes6.dex */
    public static final class c extends OutputStream {
        public c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return C19781e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i11) {
            C19781e.this.writeByte(i11);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i11, int i12) {
            Intrinsics.checkNotNullParameter(data, "data");
            C19781e.this.write(data, i11, i12);
        }
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: A */
    public C19781e mo63775A() {
        return this;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: C0 */
    public short mo63776C0() {
        return AbstractC19775b.m63725h(readShort());
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public C19781e write(byte[] source, int i11, int i12) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j11 = i12;
        AbstractC19775b.m63719b(source.length, i11, j11);
        int i13 = i12 + i11;
        while (i11 < i13) {
            C19786g0 c19786g0M63833s0 = m63833s0(1);
            int iMin = Math.min(i13 - i11, 8192 - c19786g0M63833s0.f58458c);
            int i14 = i11 + iMin;
            ArraysKt.copyInto(source, c19786g0M63833s0.f58456a, c19786g0M63833s0.f58458c, i11, i14);
            c19786g0M63833s0.f58458c += iMin;
            i11 = i14;
        }
        m63821i0(size() + j11);
        return this;
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: D1, reason: merged with bridge method [inline-methods] */
    public C19781e mo63826n0(String string, int i11, int i12) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (i11 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i11).toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i12 + " < " + i11).toString());
        }
        if (i12 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i12 + " > " + string.length()).toString());
        }
        while (i11 < i12) {
            char cCharAt2 = string.charAt(i11);
            if (cCharAt2 < 128) {
                C19786g0 c19786g0M63833s0 = m63833s0(1);
                byte[] bArr = c19786g0M63833s0.f58456a;
                int i13 = c19786g0M63833s0.f58458c - i11;
                int iMin = Math.min(i12, 8192 - i13);
                int i14 = i11 + 1;
                bArr[i11 + i13] = (byte) cCharAt2;
                while (true) {
                    i11 = i14;
                    if (i11 >= iMin || (cCharAt = string.charAt(i11)) >= 128) {
                        break;
                    }
                    i14 = i11 + 1;
                    bArr[i11 + i13] = (byte) cCharAt;
                }
                int i15 = c19786g0M63833s0.f58458c;
                int i16 = (i13 + i11) - i15;
                c19786g0M63833s0.f58458c = i15 + i16;
                m63821i0(size() + i16);
            } else {
                if (cCharAt2 < 2048) {
                    C19786g0 c19786g0M63833s02 = m63833s0(2);
                    byte[] bArr2 = c19786g0M63833s02.f58456a;
                    int i17 = c19786g0M63833s02.f58458c;
                    bArr2[i17] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i17 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c19786g0M63833s02.f58458c = i17 + 2;
                    m63821i0(size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C19786g0 c19786g0M63833s03 = m63833s0(3);
                    byte[] bArr3 = c19786g0M63833s03.f58456a;
                    int i18 = c19786g0M63833s03.f58458c;
                    bArr3[i18] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i18 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i18 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c19786g0M63833s03.f58458c = i18 + 3;
                    m63821i0(size() + 3);
                } else {
                    int i19 = i11 + 1;
                    char cCharAt3 = i19 < i12 ? string.charAt(i19) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i11 = i19;
                    } else {
                        int i21 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C19786g0 c19786g0M63833s04 = m63833s0(4);
                        byte[] bArr4 = c19786g0M63833s04.f58456a;
                        int i22 = c19786g0M63833s04.f58458c;
                        bArr4[i22] = (byte) ((i21 >> 18) | 240);
                        bArr4[i22 + 1] = (byte) (((i21 >> 12) & 63) | 128);
                        bArr4[i22 + 2] = (byte) (((i21 >> 6) & 63) | 128);
                        bArr4[i22 + 3] = (byte) ((i21 & 63) | 128);
                        c19786g0M63833s04.f58458c = i22 + 4;
                        m63821i0(size() + 4);
                        i11 += 2;
                    }
                }
                i11++;
            }
        }
        return this;
    }

    /* renamed from: E */
    public long m63779E(ByteString targetBytes, long j11) {
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
        }
        C19786g0 c19786g0 = this.f58437a;
        if (c19786g0 == null) {
            return -1L;
        }
        if (size() - j11 < j11) {
            size = size();
            while (size > j11) {
                c19786g0 = c19786g0.f58462g;
                Intrinsics.checkNotNull(c19786g0);
                size -= c19786g0.f58458c - c19786g0.f58457b;
            }
            if (targetBytes.size() == 2) {
                byte b11 = targetBytes.getByte(0);
                byte b12 = targetBytes.getByte(1);
                while (size < size()) {
                    byte[] bArr = c19786g0.f58456a;
                    i11 = (int) ((c19786g0.f58457b + j11) - size);
                    int i13 = c19786g0.f58458c;
                    while (i11 < i13) {
                        byte b13 = bArr[i11];
                        if (b13 == b11 || b13 == b12) {
                            i12 = c19786g0.f58457b;
                        } else {
                            i11++;
                        }
                    }
                    size += c19786g0.f58458c - c19786g0.f58457b;
                    c19786g0 = c19786g0.f58461f;
                    Intrinsics.checkNotNull(c19786g0);
                    j11 = size;
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < size()) {
                    byte[] bArr2 = c19786g0.f58456a;
                    i11 = (int) ((c19786g0.f58457b + j11) - size);
                    int i14 = c19786g0.f58458c;
                    while (i11 < i14) {
                        byte b14 = bArr2[i11];
                        for (byte b15 : bArrInternalArray$okio) {
                            if (b14 == b15) {
                                i12 = c19786g0.f58457b;
                            }
                        }
                        i11++;
                    }
                    size += c19786g0.f58458c - c19786g0.f58457b;
                    c19786g0 = c19786g0.f58461f;
                    Intrinsics.checkNotNull(c19786g0);
                    j11 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j12 = (c19786g0.f58458c - c19786g0.f58457b) + size;
            if (j12 > j11) {
                break;
            }
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
            size = j12;
        }
        if (targetBytes.size() == 2) {
            byte b16 = targetBytes.getByte(0);
            byte b17 = targetBytes.getByte(1);
            while (size < size()) {
                byte[] bArr3 = c19786g0.f58456a;
                i11 = (int) ((c19786g0.f58457b + j11) - size);
                int i15 = c19786g0.f58458c;
                while (i11 < i15) {
                    byte b18 = bArr3[i11];
                    if (b18 == b16 || b18 == b17) {
                        i12 = c19786g0.f58457b;
                    } else {
                        i11++;
                    }
                }
                size += c19786g0.f58458c - c19786g0.f58457b;
                c19786g0 = c19786g0.f58461f;
                Intrinsics.checkNotNull(c19786g0);
                j11 = size;
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < size()) {
                byte[] bArr4 = c19786g0.f58456a;
                i11 = (int) ((c19786g0.f58457b + j11) - size);
                int i16 = c19786g0.f58458c;
                while (i11 < i16) {
                    byte b19 = bArr4[i11];
                    for (byte b21 : bArrInternalArray$okio2) {
                        if (b19 == b21) {
                            i12 = c19786g0.f58457b;
                        }
                    }
                    i11++;
                }
                size += c19786g0.f58458c - c19786g0.f58457b;
                c19786g0 = c19786g0.f58461f;
                Intrinsics.checkNotNull(c19786g0);
                j11 = size;
            }
        }
        return -1L;
        return (i11 - i12) + size;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: E0 */
    public long mo63780E0() {
        return AbstractC19775b.m63724g(m63793N());
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public C19781e writeByte(int i11) {
        C19786g0 c19786g0M63833s0 = m63833s0(1);
        byte[] bArr = c19786g0M63833s0.f58456a;
        int i12 = c19786g0M63833s0.f58458c;
        c19786g0M63833s0.f58458c = i12 + 1;
        bArr[i12] = (byte) i11;
        m63821i0(size() + 1);
        return this;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: F1 */
    public int mo63782F1() {
        return AbstractC19775b.m63723f(readInt());
    }

    /* renamed from: G */
    public boolean m63783G(long j11, ByteString bytes, int i11, int i12) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (j11 < 0 || i11 < 0 || i12 < 0 || size() - j11 < i12 || bytes.size() - i11 < i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (m63825n(i13 + j11) != bytes.getByte(i11 + i13)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: G1 */
    public C19781e m63784G1(int i11) {
        if (i11 < 128) {
            writeByte(i11);
            return this;
        }
        if (i11 < 2048) {
            C19786g0 c19786g0M63833s0 = m63833s0(2);
            byte[] bArr = c19786g0M63833s0.f58456a;
            int i12 = c19786g0M63833s0.f58458c;
            bArr[i12] = (byte) ((i11 >> 6) | 192);
            bArr[i12 + 1] = (byte) ((i11 & 63) | 128);
            c19786g0M63833s0.f58458c = i12 + 2;
            m63821i0(size() + 2);
            return this;
        }
        if (55296 <= i11 && i11 < 57344) {
            writeByte(63);
            return this;
        }
        if (i11 < 65536) {
            C19786g0 c19786g0M63833s02 = m63833s0(3);
            byte[] bArr2 = c19786g0M63833s02.f58456a;
            int i13 = c19786g0M63833s02.f58458c;
            bArr2[i13] = (byte) ((i11 >> 12) | 224);
            bArr2[i13 + 1] = (byte) (((i11 >> 6) & 63) | 128);
            bArr2[i13 + 2] = (byte) ((i11 & 63) | 128);
            c19786g0M63833s02.f58458c = i13 + 3;
            m63821i0(size() + 3);
            return this;
        }
        if (i11 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + AbstractC19775b.m63727j(i11));
        }
        C19786g0 c19786g0M63833s03 = m63833s0(4);
        byte[] bArr3 = c19786g0M63833s03.f58456a;
        int i14 = c19786g0M63833s03.f58458c;
        bArr3[i14] = (byte) ((i11 >> 18) | 240);
        bArr3[i14 + 1] = (byte) (((i11 >> 12) & 63) | 128);
        bArr3[i14 + 2] = (byte) (((i11 >> 6) & 63) | 128);
        bArr3[i14 + 3] = (byte) ((i11 & 63) | 128);
        c19786g0M63833s03.f58458c = i14 + 4;
        m63821i0(size() + 4);
        return this;
    }

    /* renamed from: I */
    public ByteString m63785I() {
        return mo63796P0(size());
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: I0 */
    public void mo63786I0(long j11) throws EOFException {
        if (this.f58438b < j11) {
            throw new EOFException();
        }
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: J */
    public long mo63787J(ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m63832s(bytes, 0L);
    }

    /* renamed from: K */
    public void m63789K(byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i11 = 0;
        while (i11 < sink.length) {
            int i12 = read(sink, i11, sink.length - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public C19781e mo63788J0(long j11) {
        boolean z11;
        if (j11 == 0) {
            return writeByte(48);
        }
        int i11 = 1;
        if (j11 < 0) {
            j11 = -j11;
            if (j11 < 0) {
                return mo63816f0("-9223372036854775808");
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (j11 >= 100000000) {
            i11 = j11 < 1000000000000L ? j11 < 10000000000L ? j11 < 1000000000 ? 9 : 10 : j11 < 100000000000L ? 11 : 12 : j11 < 1000000000000000L ? j11 < 10000000000000L ? 13 : j11 < 100000000000000L ? 14 : 15 : j11 < 100000000000000000L ? j11 < 10000000000000000L ? 16 : 17 : j11 < 1000000000000000000L ? 18 : 19;
        } else if (j11 >= 10000) {
            i11 = j11 < 1000000 ? j11 < 100000 ? 5 : 6 : j11 < 10000000 ? 7 : 8;
        } else if (j11 >= 100) {
            i11 = j11 < 1000 ? 3 : 4;
        } else if (j11 >= 10) {
            i11 = 2;
        }
        if (z11) {
            i11++;
        }
        C19786g0 c19786g0M63833s0 = m63833s0(i11);
        byte[] bArr = c19786g0M63833s0.f58456a;
        int i12 = c19786g0M63833s0.f58458c + i11;
        while (j11 != 0) {
            long j12 = 10;
            i12--;
            bArr[i12] = AbstractC19792a.m63913a()[(int) (j11 % j12)];
            j11 /= j12;
        }
        if (z11) {
            bArr[i12 - 1] = 45;
        }
        c19786g0M63833s0.f58458c += i11;
        m63821i0(size() + i11);
        return this;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: M0 */
    public String mo63791M0(long j11) throws EOFException {
        return m63798S(j11, Charsets.UTF_8);
    }

    /* renamed from: N */
    public long m63793N() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        C19786g0 c19786g0 = this.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        int i11 = c19786g0.f58457b;
        int i12 = c19786g0.f58458c;
        if (i12 - i11 < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = c19786g0.f58456a;
        int i13 = i11 + 7;
        long j11 = ((bArr[i11 + 3] & 255) << 32) | ((bArr[i11] & 255) << 56) | ((bArr[i11 + 1] & 255) << 48) | ((bArr[i11 + 2] & 255) << 40) | ((bArr[i11 + 4] & 255) << 24) | ((bArr[i11 + 5] & 255) << 16) | ((bArr[i11 + 6] & 255) << 8);
        int i14 = i11 + 8;
        long j12 = j11 | (bArr[i13] & 255);
        m63821i0(size() - 8);
        if (i14 != i12) {
            c19786g0.f58457b = i14;
            return j12;
        }
        this.f58437a = c19786g0.m63849b();
        C19788h0.m63856b(c19786g0);
        return j12;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: O */
    public long mo63794O(byte b11, long j11, long j12) {
        C19786g0 c19786g0;
        int i11;
        long size = 0;
        if (0 > j11 || j11 > j12) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j11 + " toIndex=" + j12).toString());
        }
        if (j12 > size()) {
            j12 = size();
        }
        if (j11 == j12 || (c19786g0 = this.f58437a) == null) {
            return -1L;
        }
        if (size() - j11 < j11) {
            size = size();
            while (size > j11) {
                c19786g0 = c19786g0.f58462g;
                Intrinsics.checkNotNull(c19786g0);
                size -= c19786g0.f58458c - c19786g0.f58457b;
            }
            while (size < j12) {
                byte[] bArr = c19786g0.f58456a;
                int iMin = (int) Math.min(c19786g0.f58458c, (c19786g0.f58457b + j12) - size);
                i11 = (int) ((c19786g0.f58457b + j11) - size);
                while (i11 < iMin) {
                    if (bArr[i11] != b11) {
                        i11++;
                    }
                }
                size += c19786g0.f58458c - c19786g0.f58457b;
                c19786g0 = c19786g0.f58461f;
                Intrinsics.checkNotNull(c19786g0);
                j11 = size;
            }
            return -1L;
        }
        while (true) {
            long j13 = (c19786g0.f58458c - c19786g0.f58457b) + size;
            if (j13 > j11) {
                break;
            }
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
            size = j13;
        }
        while (size < j12) {
            byte[] bArr2 = c19786g0.f58456a;
            int iMin2 = (int) Math.min(c19786g0.f58458c, (c19786g0.f58457b + j12) - size);
            i11 = (int) ((c19786g0.f58457b + j11) - size);
            while (i11 < iMin2) {
                if (bArr2[i11] != b11) {
                    i11++;
                }
            }
            size += c19786g0.f58458c - c19786g0.f58457b;
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
            j11 = size;
        }
        return -1L;
        return (i11 - c19786g0.f58457b) + size;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: P */
    public long mo63795P(ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return m63779E(targetBytes, 0L);
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: P0 */
    public ByteString mo63796P0(long j11) throws EOFException {
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j11).toString());
        }
        if (size() < j11) {
            throw new EOFException();
        }
        if (j11 < 4096) {
            return new ByteString(mo63840z0(j11));
        }
        ByteString byteStringM63830r0 = m63830r0((int) j11);
        skip(j11);
        return byteStringM63830r0;
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: Q1 */
    public long mo16137Q1(C19781e sink, long j11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j11 > size()) {
            j11 = size();
        }
        sink.mo16242l0(this, j11);
        return j11;
    }

    /* renamed from: S */
    public String m63798S(long j11, Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j11).toString());
        }
        if (this.f58438b < j11) {
            throw new EOFException();
        }
        if (j11 == 0) {
            return "";
        }
        C19786g0 c19786g0 = this.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        int i11 = c19786g0.f58457b;
        if (i11 + j11 > c19786g0.f58458c) {
            return new String(mo63840z0(j11), charset);
        }
        int i12 = (int) j11;
        String str = new String(c19786g0.f58456a, i11, i12, charset);
        int i13 = c19786g0.f58457b + i12;
        c19786g0.f58457b = i13;
        this.f58438b -= j11;
        if (i13 == c19786g0.f58458c) {
            this.f58437a = c19786g0.m63849b();
            C19788h0.m63856b(c19786g0);
        }
        return str;
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public C19781e mo63838x1(long j11) {
        if (j11 == 0) {
            return writeByte(48);
        }
        long j12 = (j11 >>> 1) | j11;
        long j13 = j12 | (j12 >>> 2);
        long j14 = j13 | (j13 >>> 4);
        long j15 = j14 | (j14 >>> 8);
        long j16 = j15 | (j15 >>> 16);
        long j17 = j16 | (j16 >>> 32);
        long j18 = j17 - ((j17 >>> 1) & 6148914691236517205L);
        long j19 = ((j18 >>> 2) & 3689348814741910323L) + (j18 & 3689348814741910323L);
        long j21 = ((j19 >>> 4) + j19) & 1085102592571150095L;
        long j22 = j21 + (j21 >>> 8);
        long j23 = j22 + (j22 >>> 16);
        int i11 = (int) ((((j23 & 63) + ((j23 >>> 32) & 63)) + 3) / 4);
        C19786g0 c19786g0M63833s0 = m63833s0(i11);
        byte[] bArr = c19786g0M63833s0.f58456a;
        int i12 = c19786g0M63833s0.f58458c;
        for (int i13 = (i12 + i11) - 1; i13 >= i12; i13--) {
            bArr[i13] = AbstractC19792a.m63913a()[(int) (15 & j11)];
            j11 >>>= 4;
        }
        c19786g0M63833s0.f58458c += i11;
        m63821i0(size() + i11);
        return this;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: T1 */
    public long mo63800T1(InterfaceC19790i0 sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.mo16242l0(this, size);
        }
        return size;
    }

    /* renamed from: U */
    public String m63801U() {
        return m63798S(this.f58438b, Charsets.UTF_8);
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C19781e writeInt(int i11) {
        C19786g0 c19786g0M63833s0 = m63833s0(4);
        byte[] bArr = c19786g0M63833s0.f58456a;
        int i12 = c19786g0M63833s0.f58458c;
        bArr[i12] = (byte) ((i11 >>> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[i12 + 1] = (byte) ((i11 >>> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[i12 + 2] = (byte) ((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[i12 + 3] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
        c19786g0M63833s0.f58458c = i12 + 4;
        m63821i0(size() + 4);
        return this;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: X */
    public String mo63803X(long j11) throws EOFException {
        if (j11 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j11).toString());
        }
        long j12 = LongCompanionObject.MAX_VALUE;
        if (j11 != LongCompanionObject.MAX_VALUE) {
            j12 = j11 + 1;
        }
        long j13 = j12;
        long jMo63794O = mo63794O((byte) 10, 0L, j13);
        if (jMo63794O != -1) {
            return AbstractC19792a.m63915c(this, jMo63794O);
        }
        if (j13 < size() && m63825n(j13 - 1) == 13 && m63825n(j13) == 10) {
            return AbstractC19792a.m63915c(this, j13);
        }
        C19781e c19781e = new C19781e();
        m63822j(c19781e, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j11) + " content=" + c19781e.m63785I().hex() + Typography.ellipsis);
    }

    /* renamed from: Z0 */
    public C19781e m63804Z0(int i11) {
        return writeInt(AbstractC19775b.m63723f(i11));
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: Z1 */
    public OutputStream mo63805Z1() {
        return new c();
    }

    /* renamed from: a */
    public final void m63806a() {
        skip(size());
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: a1 */
    public byte[] mo63807a1() {
        return mo63840z0(size());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7 A[EDGE_INSN: B:43:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // okio.InterfaceC19785g
    /* renamed from: a2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo63808a2() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.size()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lb1
            r0 = 0
            r4 = r2
            r1 = 0
        Ld:
            okio.g0 r6 = r15.f58437a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            byte[] r7 = r6.f58456a
            int r8 = r6.f58457b
            int r9 = r6.f58458c
        L18:
            if (r8 >= r9) goto L93
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L27
            r11 = 57
            if (r10 > r11) goto L27
            int r11 = r10 + (-48)
            goto L3c
        L27:
            r11 = 97
            if (r10 < r11) goto L32
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L32
            int r11 = r10 + (-87)
            goto L3c
        L32:
            r11 = 65
            if (r10 < r11) goto L74
            r11 = 70
            if (r10 > r11) goto L74
            int r11 = r10 + (-55)
        L3c:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L4c
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L4c:
            okio.e r0 = new okio.e
            r0.<init>()
            okio.e r0 = r0.mo63838x1(r4)
            okio.e r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.m63801U()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L74:
            if (r0 == 0) goto L78
            r1 = 1
            goto L93
        L78:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = okio.AbstractC19775b.m63726i(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L93:
            if (r8 != r9) goto L9f
            okio.g0 r7 = r6.m63849b()
            r15.f58437a = r7
            okio.C19788h0.m63856b(r6)
            goto La1
        L9f:
            r6.f58457b = r8
        La1:
            if (r1 != 0) goto La7
            okio.g0 r6 = r15.f58437a
            if (r6 != 0) goto Ld
        La7:
            long r1 = r15.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.m63821i0(r1)
            return r4
        Lb1:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C19781e.mo63808a2():long");
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C19781e clone() {
        return m63819h();
    }

    /* renamed from: c0 */
    public int m63810c0() throws EOFException {
        int i11;
        int i12;
        int i13;
        if (size() == 0) {
            throw new EOFException();
        }
        byte bM63825n = m63825n(0L);
        if ((bM63825n & ByteCompanionObject.MIN_VALUE) == 0) {
            i11 = bM63825n & ByteCompanionObject.MAX_VALUE;
            i12 = 1;
            i13 = 0;
        } else if ((bM63825n & 224) == 192) {
            i11 = bM63825n & 31;
            i12 = 2;
            i13 = 128;
        } else if ((bM63825n & 240) == 224) {
            i11 = bM63825n & 15;
            i12 = 3;
            i13 = 2048;
        } else {
            if ((bM63825n & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i11 = bM63825n & 7;
            i12 = 4;
            i13 = 65536;
        }
        long j11 = i12;
        if (size() < j11) {
            throw new EOFException("size < " + i12 + ": " + size() + " (to read code point prefixed 0x" + AbstractC19775b.m63726i(bM63825n) + ')');
        }
        for (int i14 = 1; i14 < i12; i14++) {
            long j12 = i14;
            byte bM63825n2 = m63825n(j12);
            if ((bM63825n2 & 192) != 128) {
                skip(j12);
                return 65533;
            }
            i11 = (i11 << 6) | (bM63825n2 & 63);
        }
        skip(j11);
        if (i11 > 1114111) {
            return 65533;
        }
        if ((55296 > i11 || i11 >= 57344) && i11 >= i13) {
            return i11;
        }
        return 65533;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: c1 */
    public boolean mo63811c1() {
        return this.f58438b == 0;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: c2 */
    public InputStream mo63812c2() {
        return new b();
    }

    @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: d2 */
    public int mo63813d2(C19774a0 options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iM63917e = AbstractC19792a.m63917e(this, options, false, 2, null);
        if (iM63917e == -1) {
            return -1;
        }
        skip(options.m63710i()[iM63917e].size());
        return iM63917e;
    }

    /* renamed from: e */
    public final long m63814e() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        C19786g0 c19786g0 = this.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        C19786g0 c19786g02 = c19786g0.f58462g;
        Intrinsics.checkNotNull(c19786g02);
        return (c19786g02.f58458c >= 8192 || !c19786g02.f58460e) ? size : size - (r3 - c19786g02.f58457b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19781e)) {
            return false;
        }
        C19781e c19781e = (C19781e) obj;
        if (size() != c19781e.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        C19786g0 c19786g0 = this.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        C19786g0 c19786g02 = c19781e.f58437a;
        Intrinsics.checkNotNull(c19786g02);
        int i11 = c19786g0.f58457b;
        int i12 = c19786g02.f58457b;
        long j11 = 0;
        while (j11 < size()) {
            long jMin = Math.min(c19786g0.f58458c - i11, c19786g02.f58458c - i12);
            long j12 = 0;
            while (j12 < jMin) {
                int i13 = i11 + 1;
                int i14 = i12 + 1;
                if (c19786g0.f58456a[i11] != c19786g02.f58456a[i12]) {
                    return false;
                }
                j12++;
                i11 = i13;
                i12 = i14;
            }
            if (i11 == c19786g0.f58458c) {
                c19786g0 = c19786g0.f58461f;
                Intrinsics.checkNotNull(c19786g0);
                i11 = c19786g0.f58457b;
            }
            if (i12 == c19786g02.f58458c) {
                c19786g02 = c19786g02.f58461f;
                Intrinsics.checkNotNull(c19786g02);
                i12 = c19786g02.f58457b;
            }
            j11 += jMin;
        }
        return true;
    }

    @Override // okio.InterfaceC19785g, okio.InterfaceC19783f
    /* renamed from: f */
    public C19781e mo63815f() {
        return this;
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: f1, reason: merged with bridge method [inline-methods] */
    public C19781e writeShort(int i11) {
        C19786g0 c19786g0M63833s0 = m63833s0(2);
        byte[] bArr = c19786g0M63833s0.f58456a;
        int i12 = c19786g0M63833s0.f58458c;
        bArr[i12] = (byte) ((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[i12 + 1] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
        c19786g0M63833s0.f58458c = i12 + 2;
        m63821i0(size() + 2);
        return this;
    }

    @Override // okio.InterfaceC19783f, okio.InterfaceC19790i0, java.io.Flushable
    public void flush() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        r1 = new okio.C19781e().m63790L0(r8).m63781F0(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        r1.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: " + r1.m63801U());
     */
    @Override // okio.InterfaceC19785g
    /* renamed from: g1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo63818g1() throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C19781e.mo63818g1():long");
    }

    /* renamed from: h */
    public final C19781e m63819h() {
        C19781e c19781e = new C19781e();
        if (size() == 0) {
            return c19781e;
        }
        C19786g0 c19786g0 = this.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        C19786g0 c19786g0M63851d = c19786g0.m63851d();
        c19781e.f58437a = c19786g0M63851d;
        c19786g0M63851d.f58462g = c19786g0M63851d;
        c19786g0M63851d.f58461f = c19786g0M63851d;
        for (C19786g0 c19786g02 = c19786g0.f58461f; c19786g02 != c19786g0; c19786g02 = c19786g02.f58461f) {
            C19786g0 c19786g03 = c19786g0M63851d.f58462g;
            Intrinsics.checkNotNull(c19786g03);
            Intrinsics.checkNotNull(c19786g02);
            c19786g03.m63850c(c19786g02.m63851d());
        }
        c19781e.m63821i0(size());
        return c19781e;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: h0 */
    public boolean mo63820h0(long j11, ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m63783G(j11, bytes, 0, bytes.size());
    }

    public int hashCode() {
        C19786g0 c19786g0 = this.f58437a;
        if (c19786g0 == null) {
            return 0;
        }
        int i11 = 1;
        do {
            int i12 = c19786g0.f58458c;
            for (int i13 = c19786g0.f58457b; i13 < i12; i13++) {
                i11 = (i11 * 31) + c19786g0.f58456a[i13];
            }
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
        } while (c19786g0 != this.f58437a);
        return i11;
    }

    /* renamed from: i0 */
    public final void m63821i0(long j11) {
        this.f58438b = j11;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* renamed from: j */
    public final C19781e m63822j(C19781e out, long j11, long j12) {
        Intrinsics.checkNotNullParameter(out, "out");
        long j13 = j11;
        AbstractC19775b.m63719b(size(), j13, j12);
        if (j12 != 0) {
            out.m63821i0(out.size() + j12);
            C19786g0 c19786g0 = this.f58437a;
            while (true) {
                Intrinsics.checkNotNull(c19786g0);
                int i11 = c19786g0.f58458c;
                int i12 = c19786g0.f58457b;
                if (j13 < i11 - i12) {
                    break;
                }
                j13 -= i11 - i12;
                c19786g0 = c19786g0.f58461f;
            }
            C19786g0 c19786g02 = c19786g0;
            long j14 = j12;
            while (j14 > 0) {
                Intrinsics.checkNotNull(c19786g02);
                C19786g0 c19786g0M63851d = c19786g02.m63851d();
                int i13 = c19786g0M63851d.f58457b + ((int) j13);
                c19786g0M63851d.f58457b = i13;
                c19786g0M63851d.f58458c = Math.min(i13 + ((int) j14), c19786g0M63851d.f58458c);
                C19786g0 c19786g03 = out.f58437a;
                if (c19786g03 == null) {
                    c19786g0M63851d.f58462g = c19786g0M63851d;
                    c19786g0M63851d.f58461f = c19786g0M63851d;
                    out.f58437a = c19786g0M63851d;
                } else {
                    Intrinsics.checkNotNull(c19786g03);
                    C19786g0 c19786g04 = c19786g03.f58462g;
                    Intrinsics.checkNotNull(c19786g04);
                    c19786g04.m63850c(c19786g0M63851d);
                }
                j14 -= c19786g0M63851d.f58458c - c19786g0M63851d.f58457b;
                c19786g02 = c19786g02.f58461f;
                j13 = 0;
            }
        }
        return this;
    }

    /* renamed from: k1 */
    public C19781e m63823k1(String string, int i11, int i12, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (i11 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i11).toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i12 + " < " + i11).toString());
        }
        if (i12 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i12 + " > " + string.length()).toString());
        }
        if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
            return mo63826n0(string, i11, i12);
        }
        String strSubstring = string.substring(i11, i12);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return write(bytes, 0, bytes.length);
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: l0 */
    public void mo16242l0(C19781e source, long j11) {
        C19786g0 c19786g0;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC19775b.m63719b(source.size(), 0L, j11);
        while (j11 > 0) {
            C19786g0 c19786g02 = source.f58437a;
            Intrinsics.checkNotNull(c19786g02);
            int i11 = c19786g02.f58458c;
            Intrinsics.checkNotNull(source.f58437a);
            if (j11 < i11 - r1.f58457b) {
                C19786g0 c19786g03 = this.f58437a;
                if (c19786g03 != null) {
                    Intrinsics.checkNotNull(c19786g03);
                    c19786g0 = c19786g03.f58462g;
                } else {
                    c19786g0 = null;
                }
                if (c19786g0 != null && c19786g0.f58460e) {
                    if ((c19786g0.f58458c + j11) - (c19786g0.f58459d ? 0 : c19786g0.f58457b) <= 8192) {
                        C19786g0 c19786g04 = source.f58437a;
                        Intrinsics.checkNotNull(c19786g04);
                        c19786g04.m63853f(c19786g0, (int) j11);
                        source.m63821i0(source.size() - j11);
                        m63821i0(size() + j11);
                        return;
                    }
                }
                C19786g0 c19786g05 = source.f58437a;
                Intrinsics.checkNotNull(c19786g05);
                source.f58437a = c19786g05.m63852e((int) j11);
            }
            C19786g0 c19786g06 = source.f58437a;
            Intrinsics.checkNotNull(c19786g06);
            long j12 = c19786g06.f58458c - c19786g06.f58457b;
            source.f58437a = c19786g06.m63849b();
            C19786g0 c19786g07 = this.f58437a;
            if (c19786g07 == null) {
                this.f58437a = c19786g06;
                c19786g06.f58462g = c19786g06;
                c19786g06.f58461f = c19786g06;
            } else {
                Intrinsics.checkNotNull(c19786g07);
                C19786g0 c19786g08 = c19786g07.f58462g;
                Intrinsics.checkNotNull(c19786g08);
                c19786g08.m63850c(c19786g06).m63848a();
            }
            source.m63821i0(source.size() - j12);
            m63821i0(size() + j12);
            j11 -= j12;
        }
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C19781e mo63797R() {
        return this;
    }

    /* renamed from: n */
    public final byte m63825n(long j11) {
        AbstractC19775b.m63719b(size(), j11, 1L);
        C19786g0 c19786g0 = this.f58437a;
        if (c19786g0 == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        if (size() - j11 < j11) {
            long size = size();
            while (size > j11) {
                c19786g0 = c19786g0.f58462g;
                Intrinsics.checkNotNull(c19786g0);
                size -= c19786g0.f58458c - c19786g0.f58457b;
            }
            Intrinsics.checkNotNull(c19786g0);
            return c19786g0.f58456a[(int) ((c19786g0.f58457b + j11) - size)];
        }
        long j12 = 0;
        while (true) {
            long j13 = (c19786g0.f58458c - c19786g0.f58457b) + j12;
            if (j13 > j11) {
                Intrinsics.checkNotNull(c19786g0);
                return c19786g0.f58456a[(int) ((c19786g0.f58457b + j11) - j12)];
            }
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
            j12 = j13;
        }
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: n1, reason: merged with bridge method [inline-methods] */
    public C19781e mo63841z1(String string, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return m63823k1(string, 0, string.length(), charset);
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: o */
    public C19804l0 mo60810o() {
        return C19804l0.f58522e;
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: o0 */
    public long mo63828o0(InterfaceC19802k0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j11 = 0;
        while (true) {
            long jMo16137Q1 = source.mo16137Q1(this, 8192L);
            if (jMo16137Q1 == -1) {
                return j11;
            }
            j11 += jMo16137Q1;
        }
    }

    @Override // okio.InterfaceC19785g
    public InterfaceC19785g peek() {
        return AbstractC19818x.m64009d(new C19780d0(this));
    }

    /* renamed from: q0 */
    public final ByteString m63829q0() {
        if (size() <= 2147483647L) {
            return m63830r0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    /* renamed from: r0 */
    public final ByteString m63830r0(int i11) {
        if (i11 == 0) {
            return ByteString.EMPTY;
        }
        AbstractC19775b.m63719b(size(), 0L, i11);
        C19786g0 c19786g0 = this.f58437a;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            Intrinsics.checkNotNull(c19786g0);
            int i15 = c19786g0.f58458c;
            int i16 = c19786g0.f58457b;
            if (i15 == i16) {
                throw new AssertionError("s.limit == s.pos");
            }
            i13 += i15 - i16;
            i14++;
            c19786g0 = c19786g0.f58461f;
        }
        byte[][] bArr = new byte[i14][];
        int[] iArr = new int[i14 * 2];
        C19786g0 c19786g02 = this.f58437a;
        int i17 = 0;
        while (i12 < i11) {
            Intrinsics.checkNotNull(c19786g02);
            bArr[i17] = c19786g02.f58456a;
            i12 += c19786g02.f58458c - c19786g02.f58457b;
            iArr[i17] = Math.min(i12, i11);
            iArr[i17 + i14] = c19786g02.f58457b;
            c19786g02.f58459d = true;
            i17++;
            c19786g02 = c19786g02.f58461f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: r1, reason: merged with bridge method [inline-methods] */
    public C19781e mo63816f0(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return mo63826n0(string, 0, string.length());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        C19786g0 c19786g0 = this.f58437a;
        if (c19786g0 == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), c19786g0.f58458c - c19786g0.f58457b);
        sink.put(c19786g0.f58456a, c19786g0.f58457b, iMin);
        int i11 = c19786g0.f58457b + iMin;
        c19786g0.f58457b = i11;
        this.f58438b -= iMin;
        if (i11 == c19786g0.f58458c) {
            this.f58437a = c19786g0.m63849b();
            C19788h0.m63856b(c19786g0);
        }
        return iMin;
    }

    @Override // okio.InterfaceC19785g
    public byte readByte() {
        if (size() == 0) {
            throw new EOFException();
        }
        C19786g0 c19786g0 = this.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        int i11 = c19786g0.f58457b;
        int i12 = c19786g0.f58458c;
        int i13 = i11 + 1;
        byte b11 = c19786g0.f58456a[i11];
        m63821i0(size() - 1);
        if (i13 != i12) {
            c19786g0.f58457b = i13;
            return b11;
        }
        this.f58437a = c19786g0.m63849b();
        C19788h0.m63856b(c19786g0);
        return b11;
    }

    @Override // okio.InterfaceC19785g
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        C19786g0 c19786g0 = this.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        int i11 = c19786g0.f58457b;
        int i12 = c19786g0.f58458c;
        if (i12 - i11 < 4) {
            return ((readByte() & UByte.MAX_VALUE) << 24) | ((readByte() & UByte.MAX_VALUE) << 16) | ((readByte() & UByte.MAX_VALUE) << 8) | (readByte() & UByte.MAX_VALUE);
        }
        byte[] bArr = c19786g0.f58456a;
        int i13 = i11 + 3;
        int i14 = ((bArr[i11 + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i11] & UByte.MAX_VALUE) << 24) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 8);
        int i15 = i11 + 4;
        int i16 = (bArr[i13] & UByte.MAX_VALUE) | i14;
        m63821i0(size() - 4);
        if (i15 != i12) {
            c19786g0.f58457b = i15;
            return i16;
        }
        this.f58437a = c19786g0.m63849b();
        C19788h0.m63856b(c19786g0);
        return i16;
    }

    @Override // okio.InterfaceC19785g
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        C19786g0 c19786g0 = this.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        int i11 = c19786g0.f58457b;
        int i12 = c19786g0.f58458c;
        if (i12 - i11 < 2) {
            return (short) (((readByte() & UByte.MAX_VALUE) << 8) | (readByte() & UByte.MAX_VALUE));
        }
        byte[] bArr = c19786g0.f58456a;
        int i13 = i11 + 1;
        int i14 = (bArr[i11] & UByte.MAX_VALUE) << 8;
        int i15 = i11 + 2;
        int i16 = (bArr[i13] & UByte.MAX_VALUE) | i14;
        m63821i0(size() - 2);
        if (i15 == i12) {
            this.f58437a = c19786g0.m63849b();
            C19788h0.m63856b(c19786g0);
        } else {
            c19786g0.f58457b = i15;
        }
        return (short) i16;
    }

    @Override // okio.InterfaceC19785g
    public boolean request(long j11) {
        return this.f58438b >= j11;
    }

    /* renamed from: s */
    public long m63832s(ByteString bytes, long j11) {
        int i11;
        long j12 = j11;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j12 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j12).toString());
        }
        C19786g0 c19786g0 = this.f58437a;
        if (c19786g0 == null) {
            return -1L;
        }
        if (size() - j12 < j12) {
            size = size();
            while (size > j12) {
                c19786g0 = c19786g0.f58462g;
                Intrinsics.checkNotNull(c19786g0);
                size -= c19786g0.f58458c - c19786g0.f58457b;
            }
            byte[] bArrInternalArray$okio = bytes.internalArray$okio();
            byte b11 = bArrInternalArray$okio[0];
            int size2 = bytes.size();
            long size3 = (size() - size2) + 1;
            while (size < size3) {
                byte[] bArr = c19786g0.f58456a;
                long j13 = size3;
                int iMin = (int) Math.min(c19786g0.f58458c, (c19786g0.f58457b + size3) - size);
                i11 = (int) ((c19786g0.f58457b + j12) - size);
                while (i11 < iMin) {
                    if (bArr[i11] != b11 || !AbstractC19792a.m63914b(c19786g0, i11 + 1, bArrInternalArray$okio, 1, size2)) {
                        i11++;
                    }
                }
                size += c19786g0.f58458c - c19786g0.f58457b;
                c19786g0 = c19786g0.f58461f;
                Intrinsics.checkNotNull(c19786g0);
                j12 = size;
                size3 = j13;
            }
            return -1L;
        }
        while (true) {
            long j14 = (c19786g0.f58458c - c19786g0.f58457b) + size;
            if (j14 > j12) {
                break;
            }
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
            size = j14;
        }
        byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
        byte b12 = bArrInternalArray$okio2[0];
        int size4 = bytes.size();
        long size5 = (size() - size4) + 1;
        while (size < size5) {
            byte[] bArr2 = c19786g0.f58456a;
            int iMin2 = (int) Math.min(c19786g0.f58458c, (c19786g0.f58457b + size5) - size);
            i11 = (int) ((c19786g0.f58457b + j12) - size);
            while (i11 < iMin2) {
                if (bArr2[i11] == b12 && AbstractC19792a.m63914b(c19786g0, i11 + 1, bArrInternalArray$okio2, 1, size4)) {
                }
                i11++;
            }
            size += c19786g0.f58458c - c19786g0.f58457b;
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
            j12 = size;
        }
        return -1L;
        return (i11 - c19786g0.f58457b) + size;
    }

    /* renamed from: s0 */
    public final C19786g0 m63833s0(int i11) {
        if (i11 < 1 || i11 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C19786g0 c19786g0 = this.f58437a;
        if (c19786g0 != null) {
            Intrinsics.checkNotNull(c19786g0);
            C19786g0 c19786g02 = c19786g0.f58462g;
            Intrinsics.checkNotNull(c19786g02);
            return (c19786g02.f58458c + i11 > 8192 || !c19786g02.f58460e) ? c19786g02.m63850c(C19788h0.m63857c()) : c19786g02;
        }
        C19786g0 c19786g0M63857c = C19788h0.m63857c();
        this.f58437a = c19786g0M63857c;
        c19786g0M63857c.f58462g = c19786g0M63857c;
        c19786g0M63857c.f58461f = c19786g0M63857c;
        return c19786g0M63857c;
    }

    public final long size() {
        return this.f58438b;
    }

    @Override // okio.InterfaceC19785g
    public void skip(long j11) throws EOFException {
        while (j11 > 0) {
            C19786g0 c19786g0 = this.f58437a;
            if (c19786g0 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j11, c19786g0.f58458c - c19786g0.f58457b);
            long j12 = iMin;
            m63821i0(size() - j12);
            j11 -= j12;
            int i11 = c19786g0.f58457b + iMin;
            c19786g0.f58457b = i11;
            if (i11 == c19786g0.f58458c) {
                this.f58437a = c19786g0.m63849b();
                C19788h0.m63856b(c19786g0);
            }
        }
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public C19781e mo63792M1(ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: t1 */
    public String mo63835t1(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return m63798S(this.f58438b, charset);
    }

    public String toString() {
        return m63829q0().toString();
    }

    /* renamed from: v0 */
    public C19781e m63836v0(InterfaceC19802k0 source, long j11) {
        Intrinsics.checkNotNullParameter(source, "source");
        while (j11 > 0) {
            long jMo16137Q1 = source.mo16137Q1(this, j11);
            if (jMo16137Q1 == -1) {
                throw new EOFException();
            }
            j11 -= jMo16137Q1;
        }
        return this;
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public C19781e write(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return write(source, 0, source.length);
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: y0 */
    public String mo63839y0() {
        return mo63803X(LongCompanionObject.MAX_VALUE);
    }

    @Override // okio.InterfaceC19785g
    /* renamed from: z0 */
    public byte[] mo63840z0(long j11) throws EOFException {
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j11).toString());
        }
        if (size() < j11) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j11];
        m63789K(bArr);
        return bArr;
    }

    /* renamed from: okio.e$b */
    public static final class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C19781e.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (C19781e.this.size() > 0) {
                return C19781e.this.readByte() & UByte.MAX_VALUE;
            }
            return -1;
        }

        public String toString() {
            return C19781e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i11, int i12) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return C19781e.this.read(sink, i11, i12);
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i11 = iRemaining;
        while (i11 > 0) {
            C19786g0 c19786g0M63833s0 = m63833s0(1);
            int iMin = Math.min(i11, 8192 - c19786g0M63833s0.f58458c);
            source.get(c19786g0M63833s0.f58456a, c19786g0M63833s0.f58458c, iMin);
            i11 -= iMin;
            c19786g0M63833s0.f58458c += iMin;
        }
        this.f58438b += iRemaining;
        return iRemaining;
    }

    public int read(byte[] sink, int i11, int i12) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        AbstractC19775b.m63719b(sink.length, i11, i12);
        C19786g0 c19786g0 = this.f58437a;
        if (c19786g0 == null) {
            return -1;
        }
        int iMin = Math.min(i12, c19786g0.f58458c - c19786g0.f58457b);
        byte[] bArr = c19786g0.f58456a;
        int i13 = c19786g0.f58457b;
        ArraysKt.copyInto(bArr, sink, i11, i13, i13 + iMin);
        c19786g0.f58457b += iMin;
        m63821i0(size() - iMin);
        if (c19786g0.f58457b == c19786g0.f58458c) {
            this.f58437a = c19786g0.m63849b();
            C19788h0.m63856b(c19786g0);
        }
        return iMin;
    }
}
