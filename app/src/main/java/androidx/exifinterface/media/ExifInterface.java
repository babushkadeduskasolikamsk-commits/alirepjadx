package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.RestrictTo;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import kotlin.KotlinVersion;
import p315j$.util.DesugarTimeZone;
import p315j$.util.Objects;

/* loaded from: classes.dex */
public class ExifInterface {

    /* renamed from: U */
    public static SimpleDateFormat f7096U;

    /* renamed from: V */
    public static SimpleDateFormat f7097V;

    /* renamed from: Z */
    public static final C1989e[] f7101Z;

    /* renamed from: a0 */
    public static final C1989e[] f7102a0;

    /* renamed from: b0 */
    public static final C1989e[] f7103b0;

    /* renamed from: c0 */
    public static final C1989e[] f7104c0;

    /* renamed from: d0 */
    public static final C1989e[] f7105d0;

    /* renamed from: e0 */
    public static final C1989e f7106e0;

    /* renamed from: f0 */
    public static final C1989e[] f7107f0;

    /* renamed from: g0 */
    public static final C1989e[] f7108g0;

    /* renamed from: h0 */
    public static final C1989e[] f7109h0;

    /* renamed from: i0 */
    public static final C1989e[] f7110i0;

    /* renamed from: j0 */
    public static final C1989e[][] f7111j0;

    /* renamed from: k0 */
    public static final C1989e[] f7112k0;

    /* renamed from: l0 */
    public static final C1989e f7113l0;

    /* renamed from: m0 */
    public static final C1989e f7114m0;

    /* renamed from: n0 */
    public static final HashMap[] f7115n0;

    /* renamed from: o0 */
    public static final HashMap[] f7116o0;

    /* renamed from: p0 */
    public static final HashSet f7117p0;

    /* renamed from: q0 */
    public static final HashMap f7118q0;

    /* renamed from: r0 */
    public static final Charset f7119r0;

    /* renamed from: s0 */
    public static final byte[] f7120s0;

    /* renamed from: t0 */
    public static final byte[] f7121t0;

    /* renamed from: u0 */
    public static final Pattern f7122u0;

    /* renamed from: v0 */
    public static final Pattern f7124v0;

    /* renamed from: w0 */
    public static final Pattern f7126w0;

    /* renamed from: x0 */
    public static final Pattern f7128x0;

    /* renamed from: a */
    public String f7131a;

    /* renamed from: b */
    public FileDescriptor f7132b;

    /* renamed from: c */
    public AssetManager.AssetInputStream f7133c;

    /* renamed from: d */
    public int f7134d;

    /* renamed from: e */
    public boolean f7135e;

    /* renamed from: f */
    public final HashMap[] f7136f;

    /* renamed from: g */
    public Set f7137g;

    /* renamed from: h */
    public ByteOrder f7138h;

    /* renamed from: i */
    public boolean f7139i;

    /* renamed from: j */
    public boolean f7140j;

    /* renamed from: k */
    public boolean f7141k;

    /* renamed from: l */
    public int f7142l;

    /* renamed from: m */
    public int f7143m;

    /* renamed from: n */
    public byte[] f7144n;

    /* renamed from: o */
    public int f7145o;

    /* renamed from: p */
    public int f7146p;

    /* renamed from: q */
    public int f7147q;

    /* renamed from: r */
    public int f7148r;

    /* renamed from: s */
    public int f7149s;

    /* renamed from: t */
    public boolean f7150t;

    /* renamed from: u */
    public boolean f7151u;

    /* renamed from: v */
    public static final boolean f7123v = Log.isLoggable("ExifInterface", 3);

    /* renamed from: w */
    public static final List f7125w = Arrays.asList(1, 6, 3, 8);

    /* renamed from: x */
    public static final List f7127x = Arrays.asList(2, 7, 4, 5);

    /* renamed from: y */
    public static final int[] f7129y = {8, 8, 8};

    /* renamed from: z */
    public static final int[] f7130z = {4};

    /* renamed from: A */
    public static final int[] f7076A = {8};

    /* renamed from: B */
    public static final byte[] f7077B = {-1, -40, -1};

    /* renamed from: C */
    public static final byte[] f7078C = {102, 116, 121, 112};

    /* renamed from: D */
    public static final byte[] f7079D = {109, 105, 102, 49};

    /* renamed from: E */
    public static final byte[] f7080E = {104, 101, 105, 99};

    /* renamed from: F */
    public static final byte[] f7081F = {79, 76, 89, 77, 80, 0};

    /* renamed from: G */
    public static final byte[] f7082G = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: H */
    public static final byte[] f7083H = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: I */
    public static final byte[] f7084I = {101, 88, 73, 102};

    /* renamed from: J */
    public static final byte[] f7085J = {73, 72, 68, 82};

    /* renamed from: K */
    public static final byte[] f7086K = {73, 69, 78, 68};

    /* renamed from: L */
    public static final byte[] f7087L = {82, 73, 70, 70};

    /* renamed from: M */
    public static final byte[] f7088M = {87, 69, 66, 80};

    /* renamed from: N */
    public static final byte[] f7089N = {69, 88, 73, 70};

    /* renamed from: O */
    public static final byte[] f7090O = {-99, 1, 42};

    /* renamed from: P */
    public static final byte[] f7091P = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: Q */
    public static final byte[] f7092Q = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: R */
    public static final byte[] f7093R = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: S */
    public static final byte[] f7094S = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: T */
    public static final byte[] f7095T = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: W */
    public static final String[] f7098W = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: X */
    public static final int[] f7099X = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: Y */
    public static final byte[] f7100Y = {65, 83, 67, 73, 73, 0, 0, 0};

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface ExifStreamType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface IfdType {
    }

    /* renamed from: androidx.exifinterface.media.ExifInterface$a */
    /* loaded from: classes3.dex */
    public class C1985a extends MediaDataSource {

        /* renamed from: a */
        public long f7152a;

        /* renamed from: b */
        public final /* synthetic */ C1986b f7153b;

        public C1985a(C1986b c1986b) {
            this.f7153b = c1986b;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j11, byte[] bArr, int i11, int i12) {
            if (i12 == 0) {
                return 0;
            }
            if (j11 < 0) {
                return -1;
            }
            try {
                long j12 = this.f7152a;
                if (j12 != j11) {
                    if (j12 >= 0 && j11 >= j12 + this.f7153b.available()) {
                        return -1;
                    }
                    this.f7153b.m9414e(j11);
                    this.f7152a = j11;
                }
                if (i12 > this.f7153b.available()) {
                    i12 = this.f7153b.available();
                }
                int i13 = this.f7153b.read(bArr, i11, i12);
                if (i13 >= 0) {
                    this.f7152a += i13;
                    return i13;
                }
            } catch (IOException unused) {
            }
            this.f7152a = -1L;
            return -1;
        }
    }

    /* renamed from: androidx.exifinterface.media.ExifInterface$b */
    public static class C1986b extends InputStream implements DataInput {

        /* renamed from: e */
        public static final ByteOrder f7155e = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: f */
        public static final ByteOrder f7156f = ByteOrder.BIG_ENDIAN;

        /* renamed from: a */
        public DataInputStream f7157a;

        /* renamed from: b */
        public ByteOrder f7158b;

        /* renamed from: c */
        public final int f7159c;

        /* renamed from: d */
        public int f7160d;

        public C1986b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        /* renamed from: a */
        public int m9411a() {
            return this.f7159c;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f7157a.available();
        }

        /* renamed from: b */
        public int m9412b() {
            return this.f7160d;
        }

        /* renamed from: c */
        public long m9413c() {
            return readInt() & 4294967295L;
        }

        /* renamed from: e */
        public void m9414e(long j11) throws IOException {
            int i11 = this.f7160d;
            if (i11 > j11) {
                this.f7160d = 0;
                this.f7157a.reset();
                this.f7157a.mark(this.f7159c);
            } else {
                j11 -= i11;
            }
            int i12 = (int) j11;
            if (skipBytes(i12) != i12) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        /* renamed from: g */
        public void m9415g(ByteOrder byteOrder) {
            this.f7158b = byteOrder;
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i11) {
            this.f7157a.mark(i11);
        }

        @Override // java.io.InputStream
        public int read() {
            this.f7160d++;
            return this.f7157a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f7160d++;
            return this.f7157a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            int i11 = this.f7160d + 1;
            this.f7160d = i11;
            if (i11 > this.f7159c) {
                throw new EOFException();
            }
            int i12 = this.f7157a.read();
            if (i12 >= 0) {
                return (byte) i12;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f7160d += 2;
            return this.f7157a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i11, int i12) throws IOException {
            int i13 = this.f7160d + i12;
            this.f7160d = i13;
            if (i13 > this.f7159c) {
                throw new EOFException();
            }
            if (this.f7157a.read(bArr, i11, i12) != i12) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            int i11 = this.f7160d + 4;
            this.f7160d = i11;
            if (i11 > this.f7159c) {
                throw new EOFException();
            }
            int i12 = this.f7157a.read();
            int i13 = this.f7157a.read();
            int i14 = this.f7157a.read();
            int i15 = this.f7157a.read();
            if ((i12 | i13 | i14 | i15) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f7158b;
            if (byteOrder == f7155e) {
                return (i15 << 24) + (i14 << 16) + (i13 << 8) + i12;
            }
            if (byteOrder == f7156f) {
                return (i12 << 24) + (i13 << 16) + (i14 << 8) + i15;
            }
            throw new IOException("Invalid byte order: " + this.f7158b);
        }

        @Override // java.io.DataInput
        public String readLine() {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            int i11 = this.f7160d + 8;
            this.f7160d = i11;
            if (i11 > this.f7159c) {
                throw new EOFException();
            }
            int i12 = this.f7157a.read();
            int i13 = this.f7157a.read();
            int i14 = this.f7157a.read();
            int i15 = this.f7157a.read();
            int i16 = this.f7157a.read();
            int i17 = this.f7157a.read();
            int i18 = this.f7157a.read();
            int i19 = this.f7157a.read();
            if ((i12 | i13 | i14 | i15 | i16 | i17 | i18 | i19) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f7158b;
            if (byteOrder == f7155e) {
                return (i19 << 56) + (i18 << 48) + (i17 << 40) + (i16 << 32) + (i15 << 24) + (i14 << 16) + (i13 << 8) + i12;
            }
            if (byteOrder == f7156f) {
                return (i12 << 56) + (i13 << 48) + (i14 << 40) + (i15 << 32) + (i16 << 24) + (i17 << 16) + (i18 << 8) + i19;
            }
            throw new IOException("Invalid byte order: " + this.f7158b);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i11 = this.f7160d + 2;
            this.f7160d = i11;
            if (i11 > this.f7159c) {
                throw new EOFException();
            }
            int i12 = this.f7157a.read();
            int i13 = this.f7157a.read();
            if ((i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f7158b;
            if (byteOrder == f7155e) {
                return (short) ((i13 << 8) + i12);
            }
            if (byteOrder == f7156f) {
                return (short) ((i12 << 8) + i13);
            }
            throw new IOException("Invalid byte order: " + this.f7158b);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f7160d += 2;
            return this.f7157a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f7160d++;
            return this.f7157a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            int i11 = this.f7160d + 2;
            this.f7160d = i11;
            if (i11 > this.f7159c) {
                throw new EOFException();
            }
            int i12 = this.f7157a.read();
            int i13 = this.f7157a.read();
            if ((i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f7158b;
            if (byteOrder == f7155e) {
                return (i13 << 8) + i12;
            }
            if (byteOrder == f7156f) {
                return (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f7158b);
        }

        @Override // java.io.DataInput
        public int skipBytes(int i11) {
            int iMin = Math.min(i11, this.f7159c - this.f7160d);
            int iSkipBytes = 0;
            while (iSkipBytes < iMin) {
                iSkipBytes += this.f7157a.skipBytes(iMin - iSkipBytes);
            }
            this.f7160d += iSkipBytes;
            return iSkipBytes;
        }

        public C1986b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.f7158b = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f7157a = dataInputStream;
            int iAvailable = dataInputStream.available();
            this.f7159c = iAvailable;
            this.f7160d = 0;
            this.f7157a.mark(iAvailable);
            this.f7158b = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) throws IOException {
            int i13 = this.f7157a.read(bArr, i11, i12);
            this.f7160d += i13;
            return i13;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            int length = this.f7160d + bArr.length;
            this.f7160d = length;
            if (length <= this.f7159c) {
                if (this.f7157a.read(bArr, 0, bArr.length) != bArr.length) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        public C1986b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }
    }

    /* renamed from: androidx.exifinterface.media.ExifInterface$c */
    /* loaded from: classes3.dex */
    public static class C1987c extends FilterOutputStream {

        /* renamed from: a */
        public final OutputStream f7161a;

        /* renamed from: b */
        public ByteOrder f7162b;

        public C1987c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f7161a = outputStream;
            this.f7162b = byteOrder;
        }

        /* renamed from: a */
        public void m9416a(ByteOrder byteOrder) {
            this.f7162b = byteOrder;
        }

        /* renamed from: b */
        public void m9417b(int i11) throws IOException {
            this.f7161a.write(i11);
        }

        /* renamed from: c */
        public void m9418c(int i11) throws IOException {
            ByteOrder byteOrder = this.f7162b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f7161a.write(i11 & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f7161a.write((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f7161a.write((i11 >>> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f7161a.write((i11 >>> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f7161a.write((i11 >>> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f7161a.write((i11 >>> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f7161a.write((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f7161a.write(i11 & KotlinVersion.MAX_COMPONENT_VALUE);
            }
        }

        /* renamed from: e */
        public void m9419e(short s11) throws IOException {
            ByteOrder byteOrder = this.f7162b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f7161a.write(s11 & 255);
                this.f7161a.write((s11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f7161a.write((s11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
                this.f7161a.write(s11 & 255);
            }
        }

        /* renamed from: g */
        public void m9420g(long j11) throws IOException {
            m9418c((int) j11);
        }

        /* renamed from: h */
        public void m9421h(int i11) throws IOException {
            m9419e((short) i11);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f7161a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) throws IOException {
            this.f7161a.write(bArr, i11, i12);
        }
    }

    /* renamed from: androidx.exifinterface.media.ExifInterface$d */
    public static class C1988d {

        /* renamed from: a */
        public final int f7163a;

        /* renamed from: b */
        public final int f7164b;

        /* renamed from: c */
        public final long f7165c;

        /* renamed from: d */
        public final byte[] f7166d;

        public C1988d(int i11, int i12, byte[] bArr) {
            this(i11, i12, -1L, bArr);
        }

        /* renamed from: a */
        public static C1988d m9422a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new C1988d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(ExifInterface.f7119r0);
            return new C1988d(1, bytes.length, bytes);
        }

        /* renamed from: b */
        public static C1988d m9423b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f7099X[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d11 : dArr) {
                byteBufferWrap.putDouble(d11);
            }
            return new C1988d(12, dArr.length, byteBufferWrap.array());
        }

        /* renamed from: c */
        public static C1988d m9424c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f7099X[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i11 : iArr) {
                byteBufferWrap.putInt(i11);
            }
            return new C1988d(9, iArr.length, byteBufferWrap.array());
        }

        /* renamed from: d */
        public static C1988d m9425d(C1990f[] c1990fArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f7099X[10] * c1990fArr.length]);
            byteBufferWrap.order(byteOrder);
            for (C1990f c1990f : c1990fArr) {
                byteBufferWrap.putInt((int) c1990f.f7171a);
                byteBufferWrap.putInt((int) c1990f.f7172b);
            }
            return new C1988d(10, c1990fArr.length, byteBufferWrap.array());
        }

        /* renamed from: e */
        public static C1988d m9426e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.f7119r0);
            return new C1988d(2, bytes.length, bytes);
        }

        /* renamed from: f */
        public static C1988d m9427f(long j11, ByteOrder byteOrder) {
            return m9428g(new long[]{j11}, byteOrder);
        }

        /* renamed from: g */
        public static C1988d m9428g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f7099X[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j11 : jArr) {
                byteBufferWrap.putInt((int) j11);
            }
            return new C1988d(4, jArr.length, byteBufferWrap.array());
        }

        /* renamed from: h */
        public static C1988d m9429h(C1990f c1990f, ByteOrder byteOrder) {
            return m9430i(new C1990f[]{c1990f}, byteOrder);
        }

        /* renamed from: i */
        public static C1988d m9430i(C1990f[] c1990fArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f7099X[5] * c1990fArr.length]);
            byteBufferWrap.order(byteOrder);
            for (C1990f c1990f : c1990fArr) {
                byteBufferWrap.putInt((int) c1990f.f7171a);
                byteBufferWrap.putInt((int) c1990f.f7172b);
            }
            return new C1988d(5, c1990fArr.length, byteBufferWrap.array());
        }

        /* renamed from: j */
        public static C1988d m9431j(int i11, ByteOrder byteOrder) {
            return m9432k(new int[]{i11}, byteOrder);
        }

        /* renamed from: k */
        public static C1988d m9432k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f7099X[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i11 : iArr) {
                byteBufferWrap.putShort((short) i11);
            }
            return new C1988d(3, iArr.length, byteBufferWrap.array());
        }

        /* renamed from: l */
        public double m9433l(ByteOrder byteOrder) throws Throwable {
            Object objM9436o = m9436o(byteOrder);
            if (objM9436o == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objM9436o instanceof String) {
                return Double.parseDouble((String) objM9436o);
            }
            if (objM9436o instanceof long[]) {
                if (((long[]) objM9436o).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM9436o instanceof int[]) {
                if (((int[]) objM9436o).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM9436o instanceof double[]) {
                double[] dArr = (double[]) objM9436o;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM9436o instanceof C1990f[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            C1990f[] c1990fArr = (C1990f[]) objM9436o;
            if (c1990fArr.length == 1) {
                return c1990fArr[0].m9439a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* renamed from: m */
        public int m9434m(ByteOrder byteOrder) throws Throwable {
            Object objM9436o = m9436o(byteOrder);
            if (objM9436o == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objM9436o instanceof String) {
                return Integer.parseInt((String) objM9436o);
            }
            if (objM9436o instanceof long[]) {
                long[] jArr = (long[]) objM9436o;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM9436o instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objM9436o;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* renamed from: n */
        public String m9435n(ByteOrder byteOrder) throws Throwable {
            Object objM9436o = m9436o(byteOrder);
            if (objM9436o == null) {
                return null;
            }
            if (objM9436o instanceof String) {
                return (String) objM9436o;
            }
            StringBuilder sb2 = new StringBuilder();
            int i11 = 0;
            if (objM9436o instanceof long[]) {
                long[] jArr = (long[]) objM9436o;
                while (i11 < jArr.length) {
                    sb2.append(jArr[i11]);
                    i11++;
                    if (i11 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objM9436o instanceof int[]) {
                int[] iArr = (int[]) objM9436o;
                while (i11 < iArr.length) {
                    sb2.append(iArr[i11]);
                    i11++;
                    if (i11 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objM9436o instanceof double[]) {
                double[] dArr = (double[]) objM9436o;
                while (i11 < dArr.length) {
                    sb2.append(dArr[i11]);
                    i11++;
                    if (i11 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objM9436o instanceof C1990f[])) {
                return null;
            }
            C1990f[] c1990fArr = (C1990f[]) objM9436o;
            while (i11 < c1990fArr.length) {
                sb2.append(c1990fArr[i11].f7171a);
                sb2.append('/');
                sb2.append(c1990fArr[i11].f7172b);
                i11++;
                if (i11 != c1990fArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v17, types: [int[]] */
        /* JADX WARN: Type inference failed for: r11v19, types: [long[]] */
        /* JADX WARN: Type inference failed for: r11v21, types: [androidx.exifinterface.media.ExifInterface$f[]] */
        /* JADX WARN: Type inference failed for: r11v23, types: [int[]] */
        /* JADX WARN: Type inference failed for: r11v25, types: [int[]] */
        /* JADX WARN: Type inference failed for: r11v27, types: [androidx.exifinterface.media.ExifInterface$f[]] */
        /* JADX WARN: Type inference failed for: r11v29, types: [double[]] */
        /* JADX WARN: Type inference failed for: r11v32, types: [double[]] */
        /* renamed from: o */
        public Object m9436o(ByteOrder byteOrder) throws Throwable {
            C1986b c1986b;
            byte b11;
            byte b12;
            String str;
            C1986b c1986b2 = null;
            try {
                c1986b = new C1986b(this.f7166d);
                try {
                    c1986b.m9415g(byteOrder);
                    int length = 0;
                    switch (this.f7163a) {
                        case 1:
                        case 6:
                            byte[] bArr = this.f7166d;
                            if (bArr.length == 1 && (b11 = bArr[0]) >= 0 && b11 <= 1) {
                                str = new String(new char[]{(char) (b11 + 48)});
                                break;
                            } else {
                                String str2 = new String(bArr, ExifInterface.f7119r0);
                                try {
                                    c1986b.close();
                                    return str2;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                    return str2;
                                }
                            }
                        case 2:
                        case 7:
                            if (this.f7164b >= ExifInterface.f7100Y.length) {
                                int i11 = 0;
                                while (true) {
                                    byte[] bArr2 = ExifInterface.f7100Y;
                                    if (i11 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (this.f7166d[i11] == bArr2[i11]) {
                                        i11++;
                                    }
                                }
                            }
                            StringBuilder sb2 = new StringBuilder();
                            while (length < this.f7164b && (b12 = this.f7166d[length]) != 0) {
                                if (b12 >= 32) {
                                    sb2.append((char) b12);
                                } else {
                                    sb2.append('?');
                                }
                                length++;
                            }
                            str = sb2.toString();
                            break;
                        case 3:
                            ?? r11 = new int[this.f7164b];
                            while (true) {
                                str = r11;
                                if (length < this.f7164b) {
                                    r11[length] = c1986b.readUnsignedShort();
                                    length++;
                                }
                            }
                            break;
                        case 4:
                            ?? r112 = new long[this.f7164b];
                            while (true) {
                                str = r112;
                                if (length < this.f7164b) {
                                    r112[length] = c1986b.m9413c();
                                    length++;
                                }
                            }
                            break;
                        case 5:
                            ?? r113 = new C1990f[this.f7164b];
                            while (true) {
                                str = r113;
                                if (length < this.f7164b) {
                                    r113[length] = new C1990f(c1986b.m9413c(), c1986b.m9413c());
                                    length++;
                                }
                            }
                            break;
                        case 8:
                            ?? r114 = new int[this.f7164b];
                            while (true) {
                                str = r114;
                                if (length < this.f7164b) {
                                    r114[length] = c1986b.readShort();
                                    length++;
                                }
                            }
                            break;
                        case 9:
                            ?? r115 = new int[this.f7164b];
                            while (true) {
                                str = r115;
                                if (length < this.f7164b) {
                                    r115[length] = c1986b.readInt();
                                    length++;
                                }
                            }
                            break;
                        case 10:
                            ?? r116 = new C1990f[this.f7164b];
                            while (true) {
                                str = r116;
                                if (length < this.f7164b) {
                                    r116[length] = new C1990f(c1986b.readInt(), c1986b.readInt());
                                    length++;
                                }
                            }
                            break;
                        case 11:
                            ?? r117 = new double[this.f7164b];
                            while (true) {
                                str = r117;
                                if (length < this.f7164b) {
                                    r117[length] = c1986b.readFloat();
                                    length++;
                                }
                            }
                            break;
                        case 12:
                            ?? r118 = new double[this.f7164b];
                            while (true) {
                                str = r118;
                                if (length < this.f7164b) {
                                    r118[length] = c1986b.readDouble();
                                    length++;
                                }
                            }
                            break;
                        default:
                            try {
                                c1986b.close();
                                return null;
                            } catch (IOException e12) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                return null;
                            }
                    }
                    try {
                        c1986b.close();
                        return str;
                    } catch (IOException e13) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                        return str;
                    }
                } catch (IOException unused) {
                    if (c1986b != null) {
                        try {
                            c1986b.close();
                        } catch (IOException e14) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    c1986b2 = c1986b;
                    if (c1986b2 != null) {
                        try {
                            c1986b2.close();
                        } catch (IOException e15) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                        }
                    }
                    throw th;
                }
            } catch (IOException unused2) {
                c1986b = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* renamed from: p */
        public int m9437p() {
            return ExifInterface.f7099X[this.f7163a] * this.f7164b;
        }

        public String toString() {
            return "(" + ExifInterface.f7098W[this.f7163a] + ", data length:" + this.f7166d.length + ")";
        }

        public C1988d(int i11, int i12, long j11, byte[] bArr) {
            this.f7163a = i11;
            this.f7164b = i12;
            this.f7165c = j11;
            this.f7166d = bArr;
        }
    }

    /* renamed from: androidx.exifinterface.media.ExifInterface$f */
    /* loaded from: classes3.dex */
    public static class C1990f {

        /* renamed from: a */
        public final long f7171a;

        /* renamed from: b */
        public final long f7172b;

        public C1990f(double d11) {
            this((long) (d11 * 10000.0d), 10000L);
        }

        /* renamed from: a */
        public double m9439a() {
            return this.f7171a / this.f7172b;
        }

        public String toString() {
            return this.f7171a + "/" + this.f7172b;
        }

        public C1990f(long j11, long j12) {
            if (j12 == 0) {
                this.f7171a = 0L;
                this.f7172b = 1L;
            } else {
                this.f7171a = j11;
                this.f7172b = j12;
            }
        }
    }

    static {
        C1989e[] c1989eArr = {new C1989e("NewSubfileType", 254, 4), new C1989e("SubfileType", KotlinVersion.MAX_COMPONENT_VALUE, 4), new C1989e("ImageWidth", 256, 3, 4), new C1989e("ImageLength", 257, 3, 4), new C1989e("BitsPerSample", 258, 3), new C1989e("Compression", 259, 3), new C1989e("PhotometricInterpretation", 262, 3), new C1989e("ImageDescription", 270, 2), new C1989e("Make", 271, 2), new C1989e("Model", 272, 2), new C1989e("StripOffsets", 273, 3, 4), new C1989e("Orientation", 274, 3), new C1989e("SamplesPerPixel", 277, 3), new C1989e("RowsPerStrip", 278, 3, 4), new C1989e("StripByteCounts", 279, 3, 4), new C1989e("XResolution", 282, 5), new C1989e("YResolution", 283, 5), new C1989e("PlanarConfiguration", 284, 3), new C1989e("ResolutionUnit", 296, 3), new C1989e("TransferFunction", 301, 3), new C1989e("Software", SecExceptionCode.SEC_ERROR_STA_INCORRECT_DATA_FILE_DATA, 2), new C1989e("DateTime", SecExceptionCode.SEC_ERROR_STA_KEY_NOT_EXISTED, 2), new C1989e("Artist", 315, 2), new C1989e("WhitePoint", 318, 5), new C1989e("PrimaryChromaticities", 319, 5), new C1989e("SubIFDPointer", 330, 4), new C1989e("JPEGInterchangeFormat", 513, 4), new C1989e("JPEGInterchangeFormatLength", 514, 4), new C1989e("YCbCrCoefficients", 529, 5), new C1989e("YCbCrSubSampling", 530, 3), new C1989e("YCbCrPositioning", 531, 3), new C1989e("ReferenceBlackWhite", 532, 5), new C1989e("Copyright", 33432, 2), new C1989e("ExifIFDPointer", 34665, 4), new C1989e("GPSInfoIFDPointer", 34853, 4), new C1989e("SensorTopBorder", 4, 4), new C1989e("SensorLeftBorder", 5, 4), new C1989e("SensorBottomBorder", 6, 4), new C1989e("SensorRightBorder", 7, 4), new C1989e("ISO", 23, 3), new C1989e("JpgFromRaw", 46, 7), new C1989e("Xmp", 700, 1)};
        f7101Z = c1989eArr;
        C1989e[] c1989eArr2 = {new C1989e("ExposureTime", 33434, 5), new C1989e("FNumber", 33437, 5), new C1989e("ExposureProgram", 34850, 3), new C1989e("SpectralSensitivity", 34852, 2), new C1989e("PhotographicSensitivity", 34855, 3), new C1989e("OECF", 34856, 7), new C1989e("SensitivityType", 34864, 3), new C1989e("StandardOutputSensitivity", 34865, 4), new C1989e("RecommendedExposureIndex", 34866, 4), new C1989e("ISOSpeed", 34867, 4), new C1989e("ISOSpeedLatitudeyyy", 34868, 4), new C1989e("ISOSpeedLatitudezzz", 34869, 4), new C1989e("ExifVersion", 36864, 2), new C1989e("DateTimeOriginal", 36867, 2), new C1989e("DateTimeDigitized", 36868, 2), new C1989e("OffsetTime", 36880, 2), new C1989e("OffsetTimeOriginal", 36881, 2), new C1989e("OffsetTimeDigitized", 36882, 2), new C1989e("ComponentsConfiguration", 37121, 7), new C1989e("CompressedBitsPerPixel", 37122, 5), new C1989e("ShutterSpeedValue", 37377, 10), new C1989e("ApertureValue", 37378, 5), new C1989e("BrightnessValue", 37379, 10), new C1989e("ExposureBiasValue", 37380, 10), new C1989e("MaxApertureValue", 37381, 5), new C1989e("SubjectDistance", 37382, 5), new C1989e("MeteringMode", 37383, 3), new C1989e("LightSource", 37384, 3), new C1989e("Flash", 37385, 3), new C1989e("FocalLength", 37386, 5), new C1989e("SubjectArea", 37396, 3), new C1989e("MakerNote", 37500, 7), new C1989e("UserComment", 37510, 7), new C1989e("SubSecTime", 37520, 2), new C1989e("SubSecTimeOriginal", 37521, 2), new C1989e("SubSecTimeDigitized", 37522, 2), new C1989e("FlashpixVersion", 40960, 7), new C1989e("ColorSpace", 40961, 3), new C1989e("PixelXDimension", 40962, 3, 4), new C1989e("PixelYDimension", 40963, 3, 4), new C1989e("RelatedSoundFile", 40964, 2), new C1989e("InteroperabilityIFDPointer", 40965, 4), new C1989e("FlashEnergy", 41483, 5), new C1989e("SpatialFrequencyResponse", 41484, 7), new C1989e("FocalPlaneXResolution", 41486, 5), new C1989e("FocalPlaneYResolution", 41487, 5), new C1989e("FocalPlaneResolutionUnit", 41488, 3), new C1989e("SubjectLocation", 41492, 3), new C1989e("ExposureIndex", 41493, 5), new C1989e("SensingMethod", 41495, 3), new C1989e("FileSource", 41728, 7), new C1989e("SceneType", 41729, 7), new C1989e("CFAPattern", 41730, 7), new C1989e("CustomRendered", 41985, 3), new C1989e("ExposureMode", 41986, 3), new C1989e("WhiteBalance", 41987, 3), new C1989e("DigitalZoomRatio", 41988, 5), new C1989e("FocalLengthIn35mmFilm", 41989, 3), new C1989e("SceneCaptureType", 41990, 3), new C1989e("GainControl", 41991, 3), new C1989e("Contrast", 41992, 3), new C1989e("Saturation", 41993, 3), new C1989e("Sharpness", 41994, 3), new C1989e("DeviceSettingDescription", 41995, 7), new C1989e("SubjectDistanceRange", 41996, 3), new C1989e("ImageUniqueID", 42016, 2), new C1989e("CameraOwnerName", 42032, 2), new C1989e("BodySerialNumber", 42033, 2), new C1989e("LensSpecification", 42034, 5), new C1989e("LensMake", 42035, 2), new C1989e("LensModel", 42036, 2), new C1989e("Gamma", 42240, 5), new C1989e("DNGVersion", 50706, 1), new C1989e("DefaultCropSize", 50720, 3, 4)};
        f7102a0 = c1989eArr2;
        C1989e[] c1989eArr3 = {new C1989e("GPSVersionID", 0, 1), new C1989e("GPSLatitudeRef", 1, 2), new C1989e("GPSLatitude", 2, 5, 10), new C1989e("GPSLongitudeRef", 3, 2), new C1989e("GPSLongitude", 4, 5, 10), new C1989e("GPSAltitudeRef", 5, 1), new C1989e("GPSAltitude", 6, 5), new C1989e("GPSTimeStamp", 7, 5), new C1989e("GPSSatellites", 8, 2), new C1989e("GPSStatus", 9, 2), new C1989e("GPSMeasureMode", 10, 2), new C1989e("GPSDOP", 11, 5), new C1989e("GPSSpeedRef", 12, 2), new C1989e("GPSSpeed", 13, 5), new C1989e("GPSTrackRef", 14, 2), new C1989e("GPSTrack", 15, 5), new C1989e("GPSImgDirectionRef", 16, 2), new C1989e("GPSImgDirection", 17, 5), new C1989e("GPSMapDatum", 18, 2), new C1989e("GPSDestLatitudeRef", 19, 2), new C1989e("GPSDestLatitude", 20, 5), new C1989e("GPSDestLongitudeRef", 21, 2), new C1989e("GPSDestLongitude", 22, 5), new C1989e("GPSDestBearingRef", 23, 2), new C1989e("GPSDestBearing", 24, 5), new C1989e("GPSDestDistanceRef", 25, 2), new C1989e("GPSDestDistance", 26, 5), new C1989e("GPSProcessingMethod", 27, 7), new C1989e("GPSAreaInformation", 28, 7), new C1989e("GPSDateStamp", 29, 2), new C1989e("GPSDifferential", 30, 3), new C1989e("GPSHPositioningError", 31, 5)};
        f7103b0 = c1989eArr3;
        C1989e[] c1989eArr4 = {new C1989e("InteroperabilityIndex", 1, 2)};
        f7104c0 = c1989eArr4;
        C1989e[] c1989eArr5 = {new C1989e("NewSubfileType", 254, 4), new C1989e("SubfileType", KotlinVersion.MAX_COMPONENT_VALUE, 4), new C1989e("ThumbnailImageWidth", 256, 3, 4), new C1989e("ThumbnailImageLength", 257, 3, 4), new C1989e("BitsPerSample", 258, 3), new C1989e("Compression", 259, 3), new C1989e("PhotometricInterpretation", 262, 3), new C1989e("ImageDescription", 270, 2), new C1989e("Make", 271, 2), new C1989e("Model", 272, 2), new C1989e("StripOffsets", 273, 3, 4), new C1989e("ThumbnailOrientation", 274, 3), new C1989e("SamplesPerPixel", 277, 3), new C1989e("RowsPerStrip", 278, 3, 4), new C1989e("StripByteCounts", 279, 3, 4), new C1989e("XResolution", 282, 5), new C1989e("YResolution", 283, 5), new C1989e("PlanarConfiguration", 284, 3), new C1989e("ResolutionUnit", 296, 3), new C1989e("TransferFunction", 301, 3), new C1989e("Software", SecExceptionCode.SEC_ERROR_STA_INCORRECT_DATA_FILE_DATA, 2), new C1989e("DateTime", SecExceptionCode.SEC_ERROR_STA_KEY_NOT_EXISTED, 2), new C1989e("Artist", 315, 2), new C1989e("WhitePoint", 318, 5), new C1989e("PrimaryChromaticities", 319, 5), new C1989e("SubIFDPointer", 330, 4), new C1989e("JPEGInterchangeFormat", 513, 4), new C1989e("JPEGInterchangeFormatLength", 514, 4), new C1989e("YCbCrCoefficients", 529, 5), new C1989e("YCbCrSubSampling", 530, 3), new C1989e("YCbCrPositioning", 531, 3), new C1989e("ReferenceBlackWhite", 532, 5), new C1989e("Copyright", 33432, 2), new C1989e("ExifIFDPointer", 34665, 4), new C1989e("GPSInfoIFDPointer", 34853, 4), new C1989e("DNGVersion", 50706, 1), new C1989e("DefaultCropSize", 50720, 3, 4)};
        f7105d0 = c1989eArr5;
        f7106e0 = new C1989e("StripOffsets", 273, 3);
        C1989e[] c1989eArr6 = {new C1989e("ThumbnailImage", 256, 7), new C1989e("CameraSettingsIFDPointer", 8224, 4), new C1989e("ImageProcessingIFDPointer", 8256, 4)};
        f7107f0 = c1989eArr6;
        C1989e[] c1989eArr7 = {new C1989e("PreviewImageStart", 257, 4), new C1989e("PreviewImageLength", 258, 4)};
        f7108g0 = c1989eArr7;
        C1989e[] c1989eArr8 = {new C1989e("AspectFrame", 4371, 3)};
        f7109h0 = c1989eArr8;
        C1989e[] c1989eArr9 = {new C1989e("ColorSpace", 55, 3)};
        f7110i0 = c1989eArr9;
        C1989e[][] c1989eArr10 = {c1989eArr, c1989eArr2, c1989eArr3, c1989eArr4, c1989eArr5, c1989eArr, c1989eArr6, c1989eArr7, c1989eArr8, c1989eArr9};
        f7111j0 = c1989eArr10;
        f7112k0 = new C1989e[]{new C1989e("SubIFDPointer", 330, 4), new C1989e("ExifIFDPointer", 34665, 4), new C1989e("GPSInfoIFDPointer", 34853, 4), new C1989e("InteroperabilityIFDPointer", 40965, 4), new C1989e("CameraSettingsIFDPointer", 8224, 1), new C1989e("ImageProcessingIFDPointer", 8256, 1)};
        f7113l0 = new C1989e("JPEGInterchangeFormat", 513, 4);
        f7114m0 = new C1989e("JPEGInterchangeFormatLength", 514, 4);
        f7115n0 = new HashMap[c1989eArr10.length];
        f7116o0 = new HashMap[c1989eArr10.length];
        f7117p0 = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f7118q0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f7119r0 = charsetForName;
        f7120s0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f7121t0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f7096U = simpleDateFormat;
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f7097V = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i11 = 0;
        while (true) {
            C1989e[][] c1989eArr11 = f7111j0;
            if (i11 >= c1989eArr11.length) {
                HashMap map = f7118q0;
                C1989e[] c1989eArr12 = f7112k0;
                map.put(Integer.valueOf(c1989eArr12[0].f7167a), 5);
                map.put(Integer.valueOf(c1989eArr12[1].f7167a), 1);
                map.put(Integer.valueOf(c1989eArr12[2].f7167a), 2);
                map.put(Integer.valueOf(c1989eArr12[3].f7167a), 3);
                map.put(Integer.valueOf(c1989eArr12[4].f7167a), 7);
                map.put(Integer.valueOf(c1989eArr12[5].f7167a), 8);
                f7122u0 = Pattern.compile(".*[1-9].*");
                f7124v0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f7126w0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f7128x0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f7115n0[i11] = new HashMap();
            f7116o0[i11] = new HashMap();
            for (C1989e c1989e : c1989eArr11[i11]) {
                f7115n0[i11].put(Integer.valueOf(c1989e.f7167a), c1989e);
                f7116o0[i11].put(c1989e.f7168b, c1989e);
            }
            i11++;
        }
    }

    public ExifInterface(File file) throws Throwable {
        C1989e[][] c1989eArr = f7111j0;
        this.f7136f = new HashMap[c1989eArr.length];
        this.f7137g = new HashSet(c1989eArr.length);
        this.f7138h = ByteOrder.BIG_ENDIAN;
        if (file == null) {
            throw new NullPointerException("file cannot be null");
        }
        m9360H(file.getAbsolutePath());
    }

    /* renamed from: E */
    public static Pair m9342E(String str) throws NumberFormatException {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairM9342E = m9342E(strArrSplit[0]);
            if (((Integer) pairM9342E.first).intValue() == 2) {
                return pairM9342E;
            }
            for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                Pair pairM9342E2 = m9342E(strArrSplit[i11]);
                int iIntValue = (((Integer) pairM9342E2.first).equals(pairM9342E.first) || ((Integer) pairM9342E2.second).equals(pairM9342E.first)) ? ((Integer) pairM9342E.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairM9342E.second).intValue() == -1 || !(((Integer) pairM9342E2.first).equals(pairM9342E.second) || ((Integer) pairM9342E2.second).equals(pairM9342E.second))) ? -1 : ((Integer) pairM9342E.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairM9342E = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairM9342E = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairM9342E;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j11 = Long.parseLong(str);
                    return (j11 < 0 || j11 > 65535) ? j11 < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return new Pair(12, -1);
                }
            } catch (NumberFormatException unused2) {
                return new Pair(2, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j12 = (long) Double.parseDouble(strArrSplit2[0]);
                long j13 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j12 >= 0 && j13 >= 0) {
                    if (j12 <= 2147483647L && j13 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    /* renamed from: I */
    public static boolean m9343I(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f7120s0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i11 = 0;
        while (true) {
            byte[] bArr3 = f7120s0;
            if (i11 >= bArr3.length) {
                return true;
            }
            if (bArr2[i11] != bArr3[i11]) {
                return false;
            }
            i11++;
        }
    }

    /* renamed from: L */
    public static boolean m9344L(byte[] bArr) {
        int i11 = 0;
        while (true) {
            byte[] bArr2 = f7077B;
            if (i11 >= bArr2.length) {
                return true;
            }
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
            i11++;
        }
    }

    /* renamed from: Q */
    public static boolean m9345Q(FileDescriptor fileDescriptor) throws ErrnoException {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m9346b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b11 : bArr) {
            sb2.append(String.format("%02x", Byte.valueOf(b11)));
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static void m9347c(FileDescriptor fileDescriptor) throws ErrnoException {
        try {
            Os.close(fileDescriptor);
        } catch (Exception unused) {
            Log.e("ExifInterface", "Error closing fd.");
        }
    }

    /* renamed from: d */
    public static void m9348d(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: f */
    public static double m9349f(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d11 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d12 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d13 = d11 + (d12 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d13;
            }
            return -d13;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: g */
    public static long[] m9350g(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            jArr[i11] = iArr[i11];
        }
        return jArr;
    }

    /* renamed from: h */
    public static int m9351h(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i11 = 0;
        while (true) {
            int i12 = inputStream.read(bArr);
            if (i12 == -1) {
                return i11;
            }
            i11 += i12;
            outputStream.write(bArr, 0, i12);
        }
    }

    /* renamed from: i */
    public static void m9352i(InputStream inputStream, OutputStream outputStream, int i11) throws IOException {
        byte[] bArr = new byte[8192];
        while (i11 > 0) {
            int iMin = Math.min(i11, 8192);
            int i12 = inputStream.read(bArr, 0, iMin);
            if (i12 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i11 -= i12;
            outputStream.write(bArr, 0, i12);
        }
    }

    /* renamed from: m0 */
    public static boolean m9353m0(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < bArr2.length; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: A */
    public final void m9354A(C1986b c1986b) throws IOException {
        byte[] bArr = f7120s0;
        c1986b.skipBytes(bArr.length);
        byte[] bArr2 = new byte[c1986b.available()];
        c1986b.readFully(bArr2);
        this.f7146p = bArr.length;
        m9375Z(bArr2, 0);
    }

    /* renamed from: B */
    public byte[] m9355B() {
        int i11 = this.f7145o;
        if (i11 == 6 || i11 == 7) {
            return m9356C();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] m9356C() throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r10.f7139i
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            byte[] r0 = r10.f7144n
            if (r0 == 0) goto Lb
            return r0
        Lb:
            android.content.res.AssetManager$AssetInputStream r0 = r10.f7133c     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L3a
            if (r0 == 0) goto L29
            boolean r2 = r0.markSupported()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L21
            if (r2 == 0) goto L25
            r0.reset()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L21
        L18:
            r2 = r1
            goto L54
        L1a:
            r2 = move-exception
            r9 = r1
            r1 = r0
            r0 = r2
            r2 = r9
            goto L9c
        L21:
            r2 = r1
            goto La5
        L25:
            m9348d(r0)
            return r1
        L29:
            java.lang.String r0 = r10.f7131a     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L3a
            if (r0 == 0) goto L3f
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L3a
            java.lang.String r2 = r10.f7131a     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L3a
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L3a
            goto L18
        L35:
            r2 = move-exception
            r0 = r2
            r2 = r1
            goto L9c
        L3a:
            r0 = r1
            r2 = r0
            goto La5
        L3f:
            java.io.FileDescriptor r0 = r10.f7132b     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L3a
            java.io.FileDescriptor r0 = android.system.Os.dup(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L3a
            int r2 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L98
            r3 = 0
            android.system.Os.lseek(r0, r3, r2)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L98
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L98
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L98
            r9 = r2
            r2 = r0
            r0 = r9
        L54:
            int r3 = r10.f7142l     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            int r4 = r10.f7146p     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            int r3 = r3 + r4
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            long r3 = r0.skip(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            int r5 = r10.f7142l     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            int r6 = r10.f7146p     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            int r5 = r5 + r6
            long r5 = (long) r5
            java.lang.String r7 = "Corrupted image"
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 != 0) goto L8e
            int r3 = r10.f7143m     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            int r4 = r0.read(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            int r5 = r10.f7143m     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            if (r4 != r5) goto L88
            r10.f7144n = r3     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            m9348d(r0)
            if (r2 == 0) goto L80
            m9347c(r2)
        L80:
            return r3
        L81:
            r1 = move-exception
            r9 = r1
            r1 = r0
        L84:
            r0 = r9
            goto L9c
        L86:
            goto La5
        L88:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            throw r3     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
        L8e:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
            throw r3     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L86
        L94:
            r2 = move-exception
            r9 = r2
            r2 = r0
            goto L84
        L98:
            r2 = r0
            r0 = r1
            goto La5
        L9c:
            m9348d(r1)
            if (r2 == 0) goto La4
            m9347c(r2)
        La4:
            throw r0
        La5:
            m9348d(r0)
            if (r2 == 0) goto Lad
            m9347c(r2)
        Lad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m9356C():byte[]");
    }

    /* renamed from: D */
    public final void m9357D(C1986b c1986b) throws Throwable {
        if (f7123v) {
            Objects.toString(c1986b);
        }
        c1986b.mark(0);
        c1986b.m9415g(ByteOrder.LITTLE_ENDIAN);
        c1986b.skipBytes(f7087L.length);
        int i11 = c1986b.readInt() + 8;
        int iSkipBytes = c1986b.skipBytes(f7088M.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (c1986b.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i12 = c1986b.readInt();
                int i13 = iSkipBytes + 8;
                if (Arrays.equals(f7089N, bArr)) {
                    byte[] bArr2 = new byte[i12];
                    if (c1986b.read(bArr2) == i12) {
                        this.f7146p = i13;
                        m9375Z(bArr2, 0);
                        m9392l0(new C1986b(bArr2));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m9346b(bArr));
                    }
                }
                if (i12 % 2 == 1) {
                    i12++;
                }
                int i14 = i13 + i12;
                if (i14 == i11) {
                    return;
                }
                if (i14 > i11) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int iSkipBytes2 = c1986b.skipBytes(i12);
                if (iSkipBytes2 != i12) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                iSkipBytes = i13 + iSkipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* renamed from: F */
    public final void m9358F(C1986b c1986b, HashMap map) throws Throwable {
        C1988d c1988d = (C1988d) map.get("JPEGInterchangeFormat");
        C1988d c1988d2 = (C1988d) map.get("JPEGInterchangeFormatLength");
        if (c1988d == null || c1988d2 == null) {
            return;
        }
        int iM9434m = c1988d.m9434m(this.f7138h);
        int iM9434m2 = c1988d2.m9434m(this.f7138h);
        if (this.f7134d == 7) {
            iM9434m += this.f7147q;
        }
        int iMin = Math.min(iM9434m2, c1986b.m9411a() - iM9434m);
        if (iM9434m <= 0 || iMin <= 0) {
            return;
        }
        this.f7139i = true;
        if (this.f7131a == null && this.f7133c == null && this.f7132b == null) {
            byte[] bArr = new byte[iMin];
            c1986b.skip(iM9434m);
            c1986b.read(bArr);
            this.f7144n = bArr;
        }
        this.f7142l = iM9434m;
        this.f7143m = iMin;
    }

    /* renamed from: G */
    public final void m9359G(C1986b c1986b, HashMap map) {
        C1988d c1988d = (C1988d) map.get("StripOffsets");
        C1988d c1988d2 = (C1988d) map.get("StripByteCounts");
        if (c1988d == null || c1988d2 == null) {
            return;
        }
        long[] jArrM9350g = m9350g(c1988d.m9436o(this.f7138h));
        long[] jArrM9350g2 = m9350g(c1988d2.m9436o(this.f7138h));
        if (jArrM9350g == null || jArrM9350g.length == 0 || jArrM9350g2 == null || jArrM9350g2.length == 0 || jArrM9350g.length != jArrM9350g2.length) {
            return;
        }
        long j11 = 0;
        for (long j12 : jArrM9350g2) {
            j11 += j12;
        }
        int i11 = (int) j11;
        byte[] bArr = new byte[i11];
        this.f7141k = true;
        this.f7140j = true;
        this.f7139i = true;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < jArrM9350g.length; i14++) {
            int i15 = (int) jArrM9350g[i14];
            int i16 = (int) jArrM9350g2[i14];
            if (i14 < jArrM9350g.length - 1 && i15 + i16 != jArrM9350g[i14 + 1]) {
                this.f7141k = false;
            }
            int i17 = i15 - i12;
            if (i17 < 0) {
                return;
            }
            long j13 = i17;
            if (c1986b.skip(j13) != j13) {
                return;
            }
            int i18 = i12 + i17;
            byte[] bArr2 = new byte[i16];
            if (c1986b.read(bArr2) != i16) {
                return;
            }
            i12 = i18 + i16;
            System.arraycopy(bArr2, 0, bArr, i13, i16);
            i13 += i16;
        }
        this.f7144n = bArr;
        if (this.f7141k) {
            this.f7142l = (int) jArrM9350g[0];
            this.f7143m = i11;
        }
    }

    /* renamed from: H */
    public final void m9360H(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f7133c = null;
        this.f7131a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (m9345Q(fileInputStream2.getFD())) {
                    this.f7132b = fileInputStream2.getFD();
                } else {
                    this.f7132b = null;
                }
                m9371V(fileInputStream2);
                m9348d(fileInputStream2);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                m9348d(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: J */
    public boolean m9361J() {
        int iM9396o = m9396o("Orientation", 1);
        return iM9396o == 2 || iM9396o == 7 || iM9396o == 4 || iM9396o == 5;
    }

    /* renamed from: K */
    public final boolean m9362K(byte[] bArr) throws Throwable {
        C1986b c1986b;
        long length;
        byte[] bArr2;
        long j11;
        C1986b c1986b2 = null;
        try {
            c1986b = new C1986b(bArr);
            try {
                length = c1986b.readInt();
                bArr2 = new byte[4];
                c1986b.read(bArr2);
            } catch (Exception unused) {
                c1986b2 = c1986b;
                if (c1986b2 != null) {
                    c1986b2.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                c1986b2 = c1986b;
                if (c1986b2 != null) {
                    c1986b2.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
        if (!Arrays.equals(bArr2, f7078C)) {
            c1986b.close();
            return false;
        }
        if (length == 1) {
            length = c1986b.readLong();
            j11 = 16;
            if (length < 16) {
                c1986b.close();
                return false;
            }
        } else {
            j11 = 8;
        }
        if (length > bArr.length) {
            length = bArr.length;
        }
        long j12 = length - j11;
        if (j12 < 8) {
            c1986b.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z11 = false;
        boolean z12 = false;
        for (long j13 = 0; j13 < j12 / 4; j13++) {
            if (c1986b.read(bArr3) != 4) {
                c1986b.close();
                return false;
            }
            if (j13 != 1) {
                if (Arrays.equals(bArr3, f7079D)) {
                    z11 = true;
                } else if (Arrays.equals(bArr3, f7080E)) {
                    z12 = true;
                }
                if (z11 && z12) {
                    c1986b.close();
                    return true;
                }
            }
        }
        c1986b.close();
        return false;
    }

    /* renamed from: M */
    public final boolean m9363M(byte[] bArr) throws Throwable {
        C1986b c1986b;
        C1986b c1986b2 = null;
        try {
            c1986b = new C1986b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ByteOrder byteOrderM9374Y = m9374Y(c1986b);
            this.f7138h = byteOrderM9374Y;
            c1986b.m9415g(byteOrderM9374Y);
            short s11 = c1986b.readShort();
            boolean z11 = s11 == 20306 || s11 == 21330;
            c1986b.close();
            return z11;
        } catch (Exception unused2) {
            c1986b2 = c1986b;
            if (c1986b2 != null) {
                c1986b2.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            c1986b2 = c1986b;
            if (c1986b2 != null) {
                c1986b2.close();
            }
            throw th;
        }
    }

    /* renamed from: N */
    public final boolean m9364N(byte[] bArr) {
        int i11 = 0;
        while (true) {
            byte[] bArr2 = f7083H;
            if (i11 >= bArr2.length) {
                return true;
            }
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
            i11++;
        }
    }

    /* renamed from: O */
    public final boolean m9365O(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i11 = 0; i11 < bytes.length; i11++) {
            if (bArr[i11] != bytes[i11]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: P */
    public final boolean m9366P(byte[] bArr) throws Throwable {
        C1986b c1986b;
        C1986b c1986b2 = null;
        try {
            c1986b = new C1986b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ByteOrder byteOrderM9374Y = m9374Y(c1986b);
            this.f7138h = byteOrderM9374Y;
            c1986b.m9415g(byteOrderM9374Y);
            boolean z11 = c1986b.readShort() == 85;
            c1986b.close();
            return z11;
        } catch (Exception unused2) {
            c1986b2 = c1986b;
            if (c1986b2 != null) {
                c1986b2.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            c1986b2 = c1986b;
            if (c1986b2 != null) {
                c1986b2.close();
            }
            throw th;
        }
    }

    /* renamed from: R */
    public final boolean m9367R(HashMap map) throws Throwable {
        C1988d c1988d;
        C1988d c1988d2 = (C1988d) map.get("BitsPerSample");
        if (c1988d2 == null) {
            return false;
        }
        int[] iArr = (int[]) c1988d2.m9436o(this.f7138h);
        int[] iArr2 = f7129y;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.f7134d != 3 || (c1988d = (C1988d) map.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int iM9434m = c1988d.m9434m(this.f7138h);
        return (iM9434m == 1 && Arrays.equals(iArr, f7076A)) || (iM9434m == 6 && Arrays.equals(iArr, iArr2));
    }

    /* renamed from: S */
    public final boolean m9368S() {
        int i11 = this.f7134d;
        return i11 == 4 || i11 == 13 || i11 == 14;
    }

    /* renamed from: T */
    public final boolean m9369T(HashMap map) {
        C1988d c1988d = (C1988d) map.get("ImageLength");
        C1988d c1988d2 = (C1988d) map.get("ImageWidth");
        if (c1988d == null || c1988d2 == null) {
            return false;
        }
        return c1988d.m9434m(this.f7138h) <= 512 && c1988d2.m9434m(this.f7138h) <= 512;
    }

    /* renamed from: U */
    public final boolean m9370U(byte[] bArr) {
        int i11 = 0;
        while (true) {
            byte[] bArr2 = f7087L;
            if (i11 >= bArr2.length) {
                int i12 = 0;
                while (true) {
                    byte[] bArr3 = f7088M;
                    if (i12 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f7087L.length + i12 + 4] != bArr3[i12]) {
                        return false;
                    }
                    i12++;
                }
            } else {
                if (bArr[i11] != bArr2[i11]) {
                    return false;
                }
                i11++;
            }
        }
    }

    /* renamed from: V */
    public final void m9371V(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i11 = 0; i11 < f7111j0.length; i11++) {
            try {
                try {
                    this.f7136f[i11] = new HashMap();
                } catch (IOException unused) {
                    boolean z11 = f7123v;
                    m9376a();
                    if (z11) {
                        m9373X();
                        return;
                    }
                    return;
                }
            } catch (Throwable th2) {
                m9376a();
                if (f7123v) {
                    m9373X();
                }
                throw th2;
            }
        }
        if (!this.f7135e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f7134d = m9404t(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        C1986b c1986b = new C1986b(inputStream);
        if (this.f7135e) {
            m9354A(c1986b);
        } else {
            switch (this.f7134d) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    m9408x(c1986b);
                    break;
                case 4:
                    m9402r(c1986b, 0, 0);
                    m9376a();
                    if (f7123v) {
                        m9373X();
                        return;
                    }
                    return;
                case 7:
                    m9405u(c1986b);
                    break;
                case 9:
                    m9407w(c1986b);
                    m9376a();
                    if (f7123v) {
                        m9373X();
                        return;
                    }
                    return;
                case 10:
                    m9410z(c1986b);
                    m9376a();
                    if (f7123v) {
                        m9373X();
                        return;
                    }
                    return;
                case 12:
                    m9400q(c1986b);
                    break;
                case 13:
                    m9406v(c1986b);
                    m9376a();
                    if (f7123v) {
                        m9373X();
                        return;
                    }
                    return;
                case 14:
                    m9357D(c1986b);
                    m9376a();
                    if (f7123v) {
                        m9373X();
                        return;
                    }
                    return;
            }
        }
        c1986b.m9414e(this.f7146p);
        m9392l0(c1986b);
        m9376a();
        if (f7123v) {
            m9373X();
        }
    }

    /* renamed from: W */
    public final void m9372W(C1986b c1986b, int i11) throws IOException {
        ByteOrder byteOrderM9374Y = m9374Y(c1986b);
        this.f7138h = byteOrderM9374Y;
        c1986b.m9415g(byteOrderM9374Y);
        int unsignedShort = c1986b.readUnsignedShort();
        int i12 = this.f7134d;
        if (i12 != 7 && i12 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i13 = c1986b.readInt();
        if (i13 < 8 || i13 >= i11) {
            throw new IOException("Invalid first Ifd offset: " + i13);
        }
        int i14 = i13 - 8;
        if (i14 <= 0 || c1986b.skipBytes(i14) == i14) {
            return;
        }
        throw new IOException("Couldn't jump to first Ifd: " + i14);
    }

    /* renamed from: X */
    public final void m9373X() throws Throwable {
        for (int i11 = 0; i11 < this.f7136f.length; i11++) {
            this.f7136f[i11].size();
            for (Map.Entry entry : this.f7136f[i11].entrySet()) {
                C1988d c1988d = (C1988d) entry.getValue();
                c1988d.toString();
                c1988d.m9435n(this.f7138h);
            }
        }
    }

    /* renamed from: Y */
    public final ByteOrder m9374Y(C1986b c1986b) throws IOException {
        short s11 = c1986b.readShort();
        if (s11 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s11 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s11));
    }

    /* renamed from: Z */
    public final void m9375Z(byte[] bArr, int i11) throws IOException {
        C1986b c1986b = new C1986b(bArr);
        m9372W(c1986b, bArr.length);
        m9377a0(c1986b, i11);
    }

    /* renamed from: a */
    public final void m9376a() {
        String strM9393m = m9393m("DateTimeOriginal");
        if (strM9393m != null && m9393m("DateTime") == null) {
            this.f7136f[0].put("DateTime", C1988d.m9426e(strM9393m));
        }
        if (m9393m("ImageWidth") == null) {
            this.f7136f[0].put("ImageWidth", C1988d.m9427f(0L, this.f7138h));
        }
        if (m9393m("ImageLength") == null) {
            this.f7136f[0].put("ImageLength", C1988d.m9427f(0L, this.f7138h));
        }
        if (m9393m("Orientation") == null) {
            this.f7136f[0].put("Orientation", C1988d.m9427f(0L, this.f7138h));
        }
        if (m9393m("LightSource") == null) {
            this.f7136f[1].put("LightSource", C1988d.m9427f(0L, this.f7138h));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bc  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9377a0(androidx.exifinterface.media.ExifInterface.C1986b r30, int r31) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m9377a0(androidx.exifinterface.media.ExifInterface$b, int):void");
    }

    /* renamed from: b0 */
    public final void m9378b0(String str) {
        for (int i11 = 0; i11 < f7111j0.length; i11++) {
            this.f7136f[i11].remove(str);
        }
    }

    /* renamed from: c0 */
    public final void m9379c0(C1986b c1986b, int i11) throws Throwable {
        C1988d c1988d = (C1988d) this.f7136f[i11].get("ImageLength");
        C1988d c1988d2 = (C1988d) this.f7136f[i11].get("ImageWidth");
        if (c1988d == null || c1988d2 == null) {
            C1988d c1988d3 = (C1988d) this.f7136f[i11].get("JPEGInterchangeFormat");
            C1988d c1988d4 = (C1988d) this.f7136f[i11].get("JPEGInterchangeFormatLength");
            if (c1988d3 == null || c1988d4 == null) {
                return;
            }
            int iM9434m = c1988d3.m9434m(this.f7138h);
            int iM9434m2 = c1988d3.m9434m(this.f7138h);
            c1986b.m9414e(iM9434m);
            byte[] bArr = new byte[iM9434m2];
            c1986b.read(bArr);
            m9402r(new C1986b(bArr), iM9434m, i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00da A[Catch: all -> 0x00ea, Exception -> 0x00ed, TryCatch #20 {Exception -> 0x00ed, all -> 0x00ea, blocks: (B:59:0x00d6, B:61:0x00da, B:68:0x00f7, B:67:0x00ef), top: B:111:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef A[Catch: all -> 0x00ea, Exception -> 0x00ed, TryCatch #20 {Exception -> 0x00ed, all -> 0x00ea, blocks: (B:59:0x00d6, B:61:0x00da, B:68:0x00f7, B:67:0x00ef), top: B:111:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013b  */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m9380d0() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m9380d0():void");
    }

    /* renamed from: e */
    public final String m9381e(double d11) {
        long j11 = (long) d11;
        double d12 = d11 - j11;
        long j12 = (long) (d12 * 60.0d);
        return j11 + "/1," + j12 + "/1," + Math.round((d12 - (j12 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    /* renamed from: e0 */
    public final void m9382e0(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (f7123v) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        C1987c c1987c = new C1987c(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        c1987c.m9417b(-1);
        if (dataInputStream.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        c1987c.m9417b(-40);
        C1988d c1988d = (m9393m("Xmp") == null || !this.f7151u) ? null : (C1988d) this.f7136f[0].remove("Xmp");
        c1987c.m9417b(-1);
        c1987c.m9417b(-31);
        m9401q0(c1987c);
        if (c1988d != null) {
            this.f7136f[0].put("Xmp", c1988d);
        }
        byte[] bArr = new byte[4096];
        while (dataInputStream.readByte() == -1) {
            byte b11 = dataInputStream.readByte();
            if (b11 == -39 || b11 == -38) {
                c1987c.m9417b(-1);
                c1987c.m9417b(b11);
                m9351h(dataInputStream, c1987c);
                return;
            }
            if (b11 != -31) {
                c1987c.m9417b(-1);
                c1987c.m9417b(b11);
                int unsignedShort = dataInputStream.readUnsignedShort();
                c1987c.m9421h(unsignedShort);
                int i11 = unsignedShort - 2;
                if (i11 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i11 > 0) {
                    int i12 = dataInputStream.read(bArr, 0, Math.min(i11, 4096));
                    if (i12 >= 0) {
                        c1987c.write(bArr, 0, i12);
                        i11 -= i12;
                    }
                }
            } else {
                int unsignedShort2 = dataInputStream.readUnsignedShort();
                int i13 = unsignedShort2 - 2;
                if (i13 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i13 >= 6) {
                    if (dataInputStream.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, f7120s0)) {
                        int i14 = unsignedShort2 - 8;
                        if (dataInputStream.skipBytes(i14) != i14) {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                c1987c.m9417b(-1);
                c1987c.m9417b(b11);
                c1987c.m9421h(unsignedShort2);
                if (i13 >= 6) {
                    i13 = unsignedShort2 - 8;
                    c1987c.write(bArr2);
                }
                while (i13 > 0) {
                    int i15 = dataInputStream.read(bArr, 0, Math.min(i13, 4096));
                    if (i15 >= 0) {
                        c1987c.write(bArr, 0, i15);
                        i13 -= i15;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    /* renamed from: f0 */
    public final void m9383f0(InputStream inputStream, OutputStream outputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        if (f7123v) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        C1987c c1987c = new C1987c(outputStream, byteOrder);
        m9352i(dataInputStream, c1987c, f7083H.length);
        if (this.f7146p == 0) {
            int i11 = dataInputStream.readInt();
            c1987c.m9418c(i11);
            m9352i(dataInputStream, c1987c, i11 + 8);
        } else {
            m9352i(dataInputStream, c1987c, (r2 - r7.length) - 8);
            dataInputStream.skipBytes(dataInputStream.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            C1987c c1987c2 = new C1987c(byteArrayOutputStream, byteOrder);
            m9401q0(c1987c2);
            byte[] byteArray = ((ByteArrayOutputStream) c1987c2.f7161a).toByteArray();
            c1987c.write(byteArray);
            CRC32 crc32 = new CRC32();
            crc32.update(byteArray, 4, byteArray.length - 4);
            c1987c.m9418c((int) crc32.getValue());
            m9348d(byteArrayOutputStream);
            m9351h(dataInputStream, c1987c);
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream2 = byteArrayOutputStream;
            m9348d(byteArrayOutputStream2);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0194 A[Catch: all -> 0x0053, Exception -> 0x0057, TryCatch #4 {Exception -> 0x0057, all -> 0x0053, blocks: (B:7:0x0030, B:9:0x003b, B:66:0x01b4, B:14:0x005b, B:16:0x0063, B:18:0x006d, B:20:0x0075, B:22:0x0079, B:25:0x0089, B:27:0x0094, B:28:0x0099, B:30:0x00a6, B:31:0x00ab, B:32:0x00af, B:33:0x00bb, B:35:0x00c3, B:37:0x00cb, B:39:0x00d3, B:41:0x00d7, B:43:0x00e4, B:45:0x00f1, B:47:0x00f9, B:59:0x0147, B:61:0x0194, B:65:0x01ae, B:62:0x01a0, B:64:0x01a8, B:49:0x010a, B:50:0x0111, B:51:0x0112, B:53:0x011c, B:55:0x0122, B:56:0x013b, B:57:0x0142, B:69:0x01cc, B:70:0x01d3), top: B:80:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a0 A[Catch: all -> 0x0053, Exception -> 0x0057, TryCatch #4 {Exception -> 0x0057, all -> 0x0053, blocks: (B:7:0x0030, B:9:0x003b, B:66:0x01b4, B:14:0x005b, B:16:0x0063, B:18:0x006d, B:20:0x0075, B:22:0x0079, B:25:0x0089, B:27:0x0094, B:28:0x0099, B:30:0x00a6, B:31:0x00ab, B:32:0x00af, B:33:0x00bb, B:35:0x00c3, B:37:0x00cb, B:39:0x00d3, B:41:0x00d7, B:43:0x00e4, B:45:0x00f1, B:47:0x00f9, B:59:0x0147, B:61:0x0194, B:65:0x01ae, B:62:0x01a0, B:64:0x01a8, B:49:0x010a, B:50:0x0111, B:51:0x0112, B:53:0x011c, B:55:0x0122, B:56:0x013b, B:57:0x0142, B:69:0x01cc, B:70:0x01d3), top: B:80:0x0030 }] */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9384g0(java.io.InputStream r22, java.io.OutputStream r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m9384g0(java.io.InputStream, java.io.OutputStream):void");
    }

    /* renamed from: h0 */
    public void m9385h0(double d11) throws NumberFormatException {
        String str = d11 >= 0.0d ? "0" : "1";
        m9386i0("GPSAltitude", new C1990f(Math.abs(d11)).toString());
        m9386i0("GPSAltitudeRef", str);
    }

    /* renamed from: i0 */
    public void m9386i0(String str, String str2) throws NumberFormatException {
        C1989e c1989e;
        int i11;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = f7126w0.matcher(strReplaceAll).find();
            boolean zFind2 = f7128x0.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19) {
                return;
            }
            if (!zFind && !zFind2) {
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", StringUtils.PROCESS_POSTFIX_DELIMITER);
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i12 = 2;
        int i13 = 1;
        if (strReplaceAll != null && f7117p0.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = f7124v0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = new C1990f(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        }
        int i14 = 0;
        while (i14 < f7111j0.length) {
            if ((i14 != 4 || this.f7139i) && (c1989e = (C1989e) f7116o0[i14].get(str3)) != null) {
                if (strReplaceAll != null) {
                    Pair pairM9342E = m9342E(strReplaceAll);
                    if (c1989e.f7169c == ((Integer) pairM9342E.first).intValue() || c1989e.f7169c == ((Integer) pairM9342E.second).intValue()) {
                        i11 = c1989e.f7169c;
                    } else {
                        int i15 = c1989e.f7170d;
                        if (i15 == -1 || !(i15 == ((Integer) pairM9342E.first).intValue() || c1989e.f7170d == ((Integer) pairM9342E.second).intValue())) {
                            int i16 = c1989e.f7169c;
                            if (i16 == i13 || i16 == 7 || i16 == i12) {
                                i11 = i16;
                            } else if (f7123v) {
                                String[] strArr = f7098W;
                                String str4 = strArr[c1989e.f7169c];
                                if (c1989e.f7170d != -1) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                                    sb2.append(strArr[c1989e.f7170d]);
                                }
                                String str5 = strArr[((Integer) pairM9342E.first).intValue()];
                                if (((Integer) pairM9342E.second).intValue() != -1) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(AVFSCacheConstants.COMMA_SEP);
                                    sb3.append(strArr[((Integer) pairM9342E.second).intValue()]);
                                }
                            }
                        } else {
                            i11 = c1989e.f7170d;
                        }
                    }
                    switch (i11) {
                        case 1:
                            this.f7136f[i14].put(str3, C1988d.m9422a(strReplaceAll));
                            continue;
                        case 2:
                        case 7:
                            this.f7136f[i14].put(str3, C1988d.m9426e(strReplaceAll));
                            continue;
                        case 3:
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                                iArr[i17] = Integer.parseInt(strArrSplit[i17]);
                            }
                            this.f7136f[i14].put(str3, C1988d.m9432k(iArr, this.f7138h));
                            continue;
                        case 4:
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i18 = 0; i18 < strArrSplit2.length; i18++) {
                                jArr[i18] = Long.parseLong(strArrSplit2[i18]);
                            }
                            this.f7136f[i14].put(str3, C1988d.m9428g(jArr, this.f7138h));
                            continue;
                        case 5:
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            C1990f[] c1990fArr = new C1990f[strArrSplit3.length];
                            for (int i19 = 0; i19 < strArrSplit3.length; i19++) {
                                String[] strArrSplit4 = strArrSplit3[i19].split("/", -1);
                                c1990fArr[i19] = new C1990f((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]));
                            }
                            this.f7136f[i14].put(str3, C1988d.m9430i(c1990fArr, this.f7138h));
                            continue;
                        case 9:
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i21 = 0; i21 < strArrSplit5.length; i21++) {
                                iArr2[i21] = Integer.parseInt(strArrSplit5[i21]);
                            }
                            this.f7136f[i14].put(str3, C1988d.m9424c(iArr2, this.f7138h));
                            continue;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            C1990f[] c1990fArr2 = new C1990f[strArrSplit6.length];
                            int i22 = 0;
                            while (i22 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i22].split("/", -1);
                                c1990fArr2[i22] = new C1990f((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i13]));
                                i22++;
                                i13 = 1;
                            }
                            this.f7136f[i14].put(str3, C1988d.m9425d(c1990fArr2, this.f7138h));
                            continue;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i23 = 0; i23 < strArrSplit8.length; i23++) {
                                dArr[i23] = Double.parseDouble(strArrSplit8[i23]);
                            }
                            this.f7136f[i14].put(str3, C1988d.m9423b(dArr, this.f7138h));
                            break;
                    }
                } else {
                    this.f7136f[i14].remove(str3);
                }
            }
            i14++;
            i12 = 2;
            i13 = 1;
        }
    }

    /* renamed from: j */
    public final void m9387j(C1986b c1986b, C1987c c1987c, byte[] bArr, byte[] bArr2) throws IOException {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (c1986b.read(bArr3) != 4) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = f7119r0;
                sb2.append(new String(bArr, charset));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or " + new String(bArr2, charset);
                }
                sb2.append(str);
                throw new IOException(sb2.toString());
            }
            m9389k(c1986b, c1987c, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    /* renamed from: j0 */
    public void m9388j0(Location location) throws NumberFormatException {
        if (location == null) {
            return;
        }
        m9386i0("GPSProcessingMethod", location.getProvider());
        m9390k0(location.getLatitude(), location.getLongitude());
        m9385h0(location.getAltitude());
        m9386i0("GPSSpeedRef", "K");
        m9386i0("GPSSpeed", new C1990f((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = f7096U.format(new Date(location.getTime())).split("\\s+", -1);
        m9386i0("GPSDateStamp", strArrSplit[0]);
        m9386i0("GPSTimeStamp", strArrSplit[1]);
    }

    /* renamed from: k */
    public final void m9389k(C1986b c1986b, C1987c c1987c, byte[] bArr) throws IOException {
        int i11 = c1986b.readInt();
        c1987c.write(bArr);
        c1987c.m9418c(i11);
        if (i11 % 2 == 1) {
            i11++;
        }
        m9352i(c1986b, c1987c, i11);
    }

    /* renamed from: k0 */
    public void m9390k0(double d11, double d12) throws NumberFormatException {
        if (d11 < -90.0d || d11 > 90.0d || Double.isNaN(d11)) {
            throw new IllegalArgumentException("Latitude value " + d11 + " is not valid.");
        }
        if (d12 < -180.0d || d12 > 180.0d || Double.isNaN(d12)) {
            throw new IllegalArgumentException("Longitude value " + d12 + " is not valid.");
        }
        m9386i0("GPSLatitudeRef", d11 >= 0.0d ? "N" : "S");
        m9386i0("GPSLatitude", m9381e(Math.abs(d11)));
        m9386i0("GPSLongitudeRef", d12 >= 0.0d ? "E" : "W");
        m9386i0("GPSLongitude", m9381e(Math.abs(d12)));
    }

    /* renamed from: l */
    public double m9391l(double d11) {
        double dM9394n = m9394n("GPSAltitude", -1.0d);
        int iM9396o = m9396o("GPSAltitudeRef", -1);
        if (dM9394n < 0.0d || iM9396o < 0) {
            return d11;
        }
        return dM9394n * (iM9396o != 1 ? 1 : -1);
    }

    /* renamed from: l0 */
    public final void m9392l0(C1986b c1986b) throws Throwable {
        HashMap map = this.f7136f[4];
        C1988d c1988d = (C1988d) map.get("Compression");
        if (c1988d == null) {
            this.f7145o = 6;
            m9358F(c1986b, map);
            return;
        }
        int iM9434m = c1988d.m9434m(this.f7138h);
        this.f7145o = iM9434m;
        if (iM9434m != 1) {
            if (iM9434m == 6) {
                m9358F(c1986b, map);
                return;
            } else if (iM9434m != 7) {
                return;
            }
        }
        if (m9367R(map)) {
            m9359G(c1986b, map);
        }
    }

    /* renamed from: m */
    public String m9393m(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C1988d c1988dM9398p = m9398p(str);
        if (c1988dM9398p != null) {
            if (!f7117p0.contains(str)) {
                return c1988dM9398p.m9435n(this.f7138h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i11 = c1988dM9398p.f7163a;
                if (i11 != 5 && i11 != 10) {
                    return null;
                }
                C1990f[] c1990fArr = (C1990f[]) c1988dM9398p.m9436o(this.f7138h);
                if (c1990fArr == null || c1990fArr.length != 3) {
                    Arrays.toString(c1990fArr);
                    return null;
                }
                C1990f c1990f = c1990fArr[0];
                Integer numValueOf = Integer.valueOf((int) (c1990f.f7171a / c1990f.f7172b));
                C1990f c1990f2 = c1990fArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (c1990f2.f7171a / c1990f2.f7172b));
                C1990f c1990f3 = c1990fArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (c1990f3.f7171a / c1990f3.f7172b)));
            }
            try {
                return Double.toString(c1988dM9398p.m9433l(this.f7138h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: n */
    public double m9394n(String str, double d11) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C1988d c1988dM9398p = m9398p(str);
        if (c1988dM9398p != null) {
            try {
                return c1988dM9398p.m9433l(this.f7138h);
            } catch (NumberFormatException unused) {
            }
        }
        return d11;
    }

    /* renamed from: n0 */
    public final void m9395n0(int i11, int i12) throws Throwable {
        if (this.f7136f[i11].isEmpty() || this.f7136f[i12].isEmpty()) {
            return;
        }
        C1988d c1988d = (C1988d) this.f7136f[i11].get("ImageLength");
        C1988d c1988d2 = (C1988d) this.f7136f[i11].get("ImageWidth");
        C1988d c1988d3 = (C1988d) this.f7136f[i12].get("ImageLength");
        C1988d c1988d4 = (C1988d) this.f7136f[i12].get("ImageWidth");
        if (c1988d == null || c1988d2 == null || c1988d3 == null || c1988d4 == null) {
            return;
        }
        int iM9434m = c1988d.m9434m(this.f7138h);
        int iM9434m2 = c1988d2.m9434m(this.f7138h);
        int iM9434m3 = c1988d3.m9434m(this.f7138h);
        int iM9434m4 = c1988d4.m9434m(this.f7138h);
        if (iM9434m >= iM9434m3 || iM9434m2 >= iM9434m4) {
            return;
        }
        HashMap[] mapArr = this.f7136f;
        HashMap map = mapArr[i11];
        mapArr[i11] = mapArr[i12];
        mapArr[i12] = map;
    }

    /* renamed from: o */
    public int m9396o(String str, int i11) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C1988d c1988dM9398p = m9398p(str);
        if (c1988dM9398p != null) {
            try {
                return c1988dM9398p.m9434m(this.f7138h);
            } catch (NumberFormatException unused) {
            }
        }
        return i11;
    }

    /* renamed from: o0 */
    public final void m9397o0(C1986b c1986b, int i11) throws Throwable {
        C1988d c1988dM9431j;
        C1988d c1988dM9431j2;
        C1988d c1988d = (C1988d) this.f7136f[i11].get("DefaultCropSize");
        C1988d c1988d2 = (C1988d) this.f7136f[i11].get("SensorTopBorder");
        C1988d c1988d3 = (C1988d) this.f7136f[i11].get("SensorLeftBorder");
        C1988d c1988d4 = (C1988d) this.f7136f[i11].get("SensorBottomBorder");
        C1988d c1988d5 = (C1988d) this.f7136f[i11].get("SensorRightBorder");
        if (c1988d != null) {
            if (c1988d.f7163a == 5) {
                C1990f[] c1990fArr = (C1990f[]) c1988d.m9436o(this.f7138h);
                if (c1990fArr == null || c1990fArr.length != 2) {
                    Arrays.toString(c1990fArr);
                    return;
                } else {
                    c1988dM9431j = C1988d.m9429h(c1990fArr[0], this.f7138h);
                    c1988dM9431j2 = C1988d.m9429h(c1990fArr[1], this.f7138h);
                }
            } else {
                int[] iArr = (int[]) c1988d.m9436o(this.f7138h);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    c1988dM9431j = C1988d.m9431j(iArr[0], this.f7138h);
                    c1988dM9431j2 = C1988d.m9431j(iArr[1], this.f7138h);
                }
            }
            this.f7136f[i11].put("ImageWidth", c1988dM9431j);
            this.f7136f[i11].put("ImageLength", c1988dM9431j2);
            return;
        }
        if (c1988d2 == null || c1988d3 == null || c1988d4 == null || c1988d5 == null) {
            m9379c0(c1986b, i11);
            return;
        }
        int iM9434m = c1988d2.m9434m(this.f7138h);
        int iM9434m2 = c1988d4.m9434m(this.f7138h);
        int iM9434m3 = c1988d5.m9434m(this.f7138h);
        int iM9434m4 = c1988d3.m9434m(this.f7138h);
        if (iM9434m2 <= iM9434m || iM9434m3 <= iM9434m4) {
            return;
        }
        C1988d c1988dM9431j3 = C1988d.m9431j(iM9434m2 - iM9434m, this.f7138h);
        C1988d c1988dM9431j4 = C1988d.m9431j(iM9434m3 - iM9434m4, this.f7138h);
        this.f7136f[i11].put("ImageLength", c1988dM9431j3);
        this.f7136f[i11].put("ImageWidth", c1988dM9431j4);
    }

    /* renamed from: p */
    public final C1988d m9398p(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i11 = 0; i11 < f7111j0.length; i11++) {
            C1988d c1988d = (C1988d) this.f7136f[i11].get(str);
            if (c1988d != null) {
                return c1988d;
            }
        }
        return null;
    }

    /* renamed from: p0 */
    public final void m9399p0() throws Throwable {
        m9395n0(0, 5);
        m9395n0(0, 4);
        m9395n0(5, 4);
        C1988d c1988d = (C1988d) this.f7136f[1].get("PixelXDimension");
        C1988d c1988d2 = (C1988d) this.f7136f[1].get("PixelYDimension");
        if (c1988d != null && c1988d2 != null) {
            this.f7136f[0].put("ImageWidth", c1988d);
            this.f7136f[0].put("ImageLength", c1988d2);
        }
        if (this.f7136f[4].isEmpty() && m9369T(this.f7136f[5])) {
            HashMap[] mapArr = this.f7136f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        m9369T(this.f7136f[4]);
    }

    /* renamed from: q */
    public final void m9400q(C1986b c1986b) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new C1985a(c1986b));
            } else {
                FileDescriptor fileDescriptor = this.f7132b;
                if (fileDescriptor != null) {
                    mediaMetadataRetriever.setDataSource(fileDescriptor);
                } else {
                    String str = this.f7131a;
                    if (str == null) {
                        mediaMetadataRetriever.release();
                        return;
                    }
                    mediaMetadataRetriever.setDataSource(str);
                }
            }
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
            String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
            if ("yes".equals(strExtractMetadata6)) {
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(strExtractMetadata7)) {
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                strExtractMetadata = null;
                strExtractMetadata2 = null;
                strExtractMetadata3 = null;
            }
            if (strExtractMetadata != null) {
                this.f7136f[0].put("ImageWidth", C1988d.m9431j(Integer.parseInt(strExtractMetadata), this.f7138h));
            }
            if (strExtractMetadata2 != null) {
                this.f7136f[0].put("ImageLength", C1988d.m9431j(Integer.parseInt(strExtractMetadata2), this.f7138h));
            }
            if (strExtractMetadata3 != null) {
                int i11 = Integer.parseInt(strExtractMetadata3);
                this.f7136f[0].put("Orientation", C1988d.m9431j(i11 != 90 ? i11 != 180 ? i11 != 270 ? 1 : 8 : 3 : 6, this.f7138h));
            }
            if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                int i12 = Integer.parseInt(strExtractMetadata4);
                int i13 = Integer.parseInt(strExtractMetadata5);
                if (i13 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                c1986b.m9414e(i12);
                byte[] bArr = new byte[6];
                if (c1986b.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i14 = i12 + 6;
                int i15 = i13 - 6;
                if (!Arrays.equals(bArr, f7120s0)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i15];
                if (c1986b.read(bArr2) != i15) {
                    throw new IOException("Can't read exif");
                }
                this.f7146p = i14;
                m9375Z(bArr2, 0);
            }
            mediaMetadataRetriever.release();
        } catch (Throwable th2) {
            mediaMetadataRetriever.release();
            throw th2;
        }
    }

    /* renamed from: q0 */
    public final int m9401q0(C1987c c1987c) throws IOException {
        char c11;
        C1989e[][] c1989eArr = f7111j0;
        int[] iArr = new int[c1989eArr.length];
        int[] iArr2 = new int[c1989eArr.length];
        for (C1989e c1989e : f7112k0) {
            m9378b0(c1989e.f7168b);
        }
        m9378b0(f7113l0.f7168b);
        m9378b0(f7114m0.f7168b);
        for (int i11 = 0; i11 < f7111j0.length; i11++) {
            for (Object obj : this.f7136f[i11].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f7136f[i11].remove(entry.getKey());
                }
            }
        }
        if (!this.f7136f[1].isEmpty()) {
            this.f7136f[0].put(f7112k0[1].f7168b, C1988d.m9427f(0L, this.f7138h));
        }
        if (!this.f7136f[2].isEmpty()) {
            this.f7136f[0].put(f7112k0[2].f7168b, C1988d.m9427f(0L, this.f7138h));
        }
        if (!this.f7136f[3].isEmpty()) {
            this.f7136f[1].put(f7112k0[3].f7168b, C1988d.m9427f(0L, this.f7138h));
        }
        if (this.f7139i) {
            this.f7136f[4].put(f7113l0.f7168b, C1988d.m9427f(0L, this.f7138h));
            this.f7136f[4].put(f7114m0.f7168b, C1988d.m9427f(this.f7143m, this.f7138h));
        }
        for (int i12 = 0; i12 < f7111j0.length; i12++) {
            Iterator it = this.f7136f[i12].entrySet().iterator();
            int i13 = 0;
            while (it.hasNext()) {
                int iM9437p = ((C1988d) ((Map.Entry) it.next()).getValue()).m9437p();
                if (iM9437p > 4) {
                    i13 += iM9437p;
                }
            }
            iArr2[i12] = iArr2[i12] + i13;
        }
        int size = 8;
        for (int i14 = 0; i14 < f7111j0.length; i14++) {
            if (!this.f7136f[i14].isEmpty()) {
                iArr[i14] = size;
                size += (this.f7136f[i14].size() * 12) + 6 + iArr2[i14];
            }
        }
        if (this.f7139i) {
            c11 = 2;
            this.f7136f[4].put(f7113l0.f7168b, C1988d.m9427f(size, this.f7138h));
            this.f7142l = size;
            size += this.f7143m;
        } else {
            c11 = 2;
        }
        if (this.f7134d == 4) {
            size += 8;
        }
        if (f7123v) {
            for (int i15 = 0; i15 < f7111j0.length; i15++) {
                Integer numValueOf = Integer.valueOf(i15);
                Integer numValueOf2 = Integer.valueOf(iArr[i15]);
                Integer numValueOf3 = Integer.valueOf(this.f7136f[i15].size());
                Integer numValueOf4 = Integer.valueOf(iArr2[i15]);
                Integer numValueOf5 = Integer.valueOf(size);
                Object[] objArr = new Object[5];
                objArr[0] = numValueOf;
                objArr[1] = numValueOf2;
                objArr[c11] = numValueOf3;
                objArr[3] = numValueOf4;
                objArr[4] = numValueOf5;
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", objArr);
            }
        }
        if (!this.f7136f[1].isEmpty()) {
            this.f7136f[0].put(f7112k0[1].f7168b, C1988d.m9427f(iArr[1], this.f7138h));
        }
        if (!this.f7136f[c11].isEmpty()) {
            this.f7136f[0].put(f7112k0[c11].f7168b, C1988d.m9427f(iArr[c11], this.f7138h));
        }
        if (!this.f7136f[3].isEmpty()) {
            this.f7136f[1].put(f7112k0[3].f7168b, C1988d.m9427f(iArr[3], this.f7138h));
        }
        int i16 = this.f7134d;
        if (i16 == 4) {
            c1987c.m9421h(size);
            c1987c.write(f7120s0);
        } else if (i16 == 13) {
            c1987c.m9418c(size);
            c1987c.write(f7084I);
        } else if (i16 == 14) {
            c1987c.write(f7089N);
            c1987c.m9418c(size);
        }
        c1987c.m9419e(this.f7138h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        c1987c.m9416a(this.f7138h);
        c1987c.m9421h(42);
        c1987c.m9420g(8L);
        for (int i17 = 0; i17 < f7111j0.length; i17++) {
            if (!this.f7136f[i17].isEmpty()) {
                c1987c.m9421h(this.f7136f[i17].size());
                int size2 = iArr[i17] + 2 + (this.f7136f[i17].size() * 12) + 4;
                for (Map.Entry entry2 : this.f7136f[i17].entrySet()) {
                    int i18 = ((C1989e) f7116o0[i17].get(entry2.getKey())).f7167a;
                    C1988d c1988d = (C1988d) entry2.getValue();
                    int iM9437p2 = c1988d.m9437p();
                    c1987c.m9421h(i18);
                    c1987c.m9421h(c1988d.f7163a);
                    c1987c.m9418c(c1988d.f7164b);
                    if (iM9437p2 > 4) {
                        c1987c.m9420g(size2);
                        size2 += iM9437p2;
                    } else {
                        c1987c.write(c1988d.f7166d);
                        if (iM9437p2 < 4) {
                            while (iM9437p2 < 4) {
                                c1987c.m9417b(0);
                                iM9437p2++;
                            }
                        }
                    }
                }
                if (i17 != 0 || this.f7136f[4].isEmpty()) {
                    c1987c.m9420g(0L);
                } else {
                    c1987c.m9420g(iArr[4]);
                }
                Iterator it2 = this.f7136f[i17].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((C1988d) ((Map.Entry) it2.next()).getValue()).f7166d;
                    if (bArr.length > 4) {
                        c1987c.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.f7139i) {
            c1987c.write(m9356C());
        }
        if (this.f7134d == 14 && size % 2 == 1) {
            c1987c.m9417b(0);
        }
        c1987c.m9416a(ByteOrder.BIG_ENDIAN);
        return size;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0147, code lost:
    
        r19.m9415g(r18.f7138h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x014c, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013b A[SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9402r(androidx.exifinterface.media.ExifInterface.C1986b r19, int r20, int r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m9402r(androidx.exifinterface.media.ExifInterface$b, int, int):void");
    }

    /* renamed from: s */
    public double[] m9403s() {
        String strM9393m = m9393m("GPSLatitude");
        String strM9393m2 = m9393m("GPSLatitudeRef");
        String strM9393m3 = m9393m("GPSLongitude");
        String strM9393m4 = m9393m("GPSLongitudeRef");
        if (strM9393m == null || strM9393m2 == null || strM9393m3 == null || strM9393m4 == null) {
            return null;
        }
        try {
            return new double[]{m9349f(strM9393m, strM9393m2), m9349f(strM9393m3, strM9393m4)};
        } catch (IllegalArgumentException unused) {
            String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strM9393m, strM9393m2, strM9393m3, strM9393m4);
            return null;
        }
    }

    /* renamed from: t */
    public final int m9404t(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m9344L(bArr)) {
            return 4;
        }
        if (m9365O(bArr)) {
            return 9;
        }
        if (m9362K(bArr)) {
            return 12;
        }
        if (m9363M(bArr)) {
            return 7;
        }
        if (m9366P(bArr)) {
            return 10;
        }
        if (m9364N(bArr)) {
            return 13;
        }
        return m9370U(bArr) ? 14 : 0;
    }

    /* renamed from: u */
    public final void m9405u(C1986b c1986b) throws Throwable {
        int i11;
        int i12;
        m9408x(c1986b);
        C1988d c1988d = (C1988d) this.f7136f[1].get("MakerNote");
        if (c1988d != null) {
            C1986b c1986b2 = new C1986b(c1988d.f7166d);
            c1986b2.m9415g(this.f7138h);
            byte[] bArr = f7081F;
            byte[] bArr2 = new byte[bArr.length];
            c1986b2.readFully(bArr2);
            c1986b2.m9414e(0L);
            byte[] bArr3 = f7082G;
            byte[] bArr4 = new byte[bArr3.length];
            c1986b2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c1986b2.m9414e(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c1986b2.m9414e(12L);
            }
            m9377a0(c1986b2, 6);
            C1988d c1988d2 = (C1988d) this.f7136f[7].get("PreviewImageStart");
            C1988d c1988d3 = (C1988d) this.f7136f[7].get("PreviewImageLength");
            if (c1988d2 != null && c1988d3 != null) {
                this.f7136f[5].put("JPEGInterchangeFormat", c1988d2);
                this.f7136f[5].put("JPEGInterchangeFormatLength", c1988d3);
            }
            C1988d c1988d4 = (C1988d) this.f7136f[8].get("AspectFrame");
            if (c1988d4 != null) {
                int[] iArr = (int[]) c1988d4.m9436o(this.f7138h);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i13 = iArr[2];
                int i14 = iArr[0];
                if (i13 <= i14 || (i11 = iArr[3]) <= (i12 = iArr[1])) {
                    return;
                }
                int i15 = (i13 - i14) + 1;
                int i16 = (i11 - i12) + 1;
                if (i15 < i16) {
                    int i17 = i15 + i16;
                    i16 = i17 - i16;
                    i15 = i17 - i16;
                }
                C1988d c1988dM9431j = C1988d.m9431j(i15, this.f7138h);
                C1988d c1988dM9431j2 = C1988d.m9431j(i16, this.f7138h);
                this.f7136f[0].put("ImageWidth", c1988dM9431j);
                this.f7136f[0].put("ImageLength", c1988dM9431j2);
            }
        }
    }

    /* renamed from: v */
    public final void m9406v(C1986b c1986b) throws Throwable {
        if (f7123v) {
            Objects.toString(c1986b);
        }
        c1986b.mark(0);
        c1986b.m9415g(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f7083H;
        c1986b.skipBytes(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i11 = c1986b.readInt();
                byte[] bArr2 = new byte[4];
                if (c1986b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i12 = length + 8;
                if (i12 == 16 && !Arrays.equals(bArr2, f7085J)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f7086K)) {
                    return;
                }
                if (Arrays.equals(bArr2, f7084I)) {
                    byte[] bArr3 = new byte[i11];
                    if (c1986b.read(bArr3) != i11) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m9346b(bArr2));
                    }
                    int i13 = c1986b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i13) {
                        this.f7146p = i12;
                        m9375Z(bArr3, 0);
                        m9399p0();
                        m9392l0(new C1986b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i13 + ", calculated CRC value: " + crc32.getValue());
                }
                int i14 = i11 + 4;
                c1986b.skipBytes(i14);
                length = i12 + i14;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* renamed from: w */
    public final void m9407w(C1986b c1986b) throws Throwable {
        if (f7123v) {
            Objects.toString(c1986b);
        }
        c1986b.mark(0);
        c1986b.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c1986b.read(bArr);
        c1986b.read(bArr2);
        c1986b.read(bArr3);
        int i11 = ByteBuffer.wrap(bArr).getInt();
        int i12 = ByteBuffer.wrap(bArr2).getInt();
        int i13 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i12];
        c1986b.m9414e(i11);
        c1986b.read(bArr4);
        m9402r(new C1986b(bArr4), i11, 5);
        c1986b.m9414e(i13);
        c1986b.m9415g(ByteOrder.BIG_ENDIAN);
        int i14 = c1986b.readInt();
        for (int i15 = 0; i15 < i14; i15++) {
            int unsignedShort = c1986b.readUnsignedShort();
            int unsignedShort2 = c1986b.readUnsignedShort();
            if (unsignedShort == f7106e0.f7167a) {
                short s11 = c1986b.readShort();
                short s12 = c1986b.readShort();
                C1988d c1988dM9431j = C1988d.m9431j(s11, this.f7138h);
                C1988d c1988dM9431j2 = C1988d.m9431j(s12, this.f7138h);
                this.f7136f[0].put("ImageLength", c1988dM9431j);
                this.f7136f[0].put("ImageWidth", c1988dM9431j2);
                return;
            }
            c1986b.skipBytes(unsignedShort2);
        }
    }

    /* renamed from: x */
    public final void m9408x(C1986b c1986b) throws Throwable {
        C1988d c1988d;
        m9372W(c1986b, c1986b.available());
        m9377a0(c1986b, 0);
        m9397o0(c1986b, 0);
        m9397o0(c1986b, 5);
        m9397o0(c1986b, 4);
        m9399p0();
        if (this.f7134d != 8 || (c1988d = (C1988d) this.f7136f[1].get("MakerNote")) == null) {
            return;
        }
        C1986b c1986b2 = new C1986b(c1988d.f7166d);
        c1986b2.m9415g(this.f7138h);
        c1986b2.m9414e(6L);
        m9377a0(c1986b2, 9);
        C1988d c1988d2 = (C1988d) this.f7136f[9].get("ColorSpace");
        if (c1988d2 != null) {
            this.f7136f[1].put("ColorSpace", c1988d2);
        }
    }

    /* renamed from: y */
    public int m9409y() {
        switch (m9396o("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    /* renamed from: z */
    public final void m9410z(C1986b c1986b) throws Throwable {
        if (f7123v) {
            Objects.toString(c1986b);
        }
        m9408x(c1986b);
        C1988d c1988d = (C1988d) this.f7136f[0].get("JpgFromRaw");
        if (c1988d != null) {
            m9402r(new C1986b(c1988d.f7166d), (int) c1988d.f7165c, 5);
        }
        C1988d c1988d2 = (C1988d) this.f7136f[0].get("ISO");
        C1988d c1988d3 = (C1988d) this.f7136f[1].get("PhotographicSensitivity");
        if (c1988d2 == null || c1988d3 != null) {
            return;
        }
        this.f7136f[1].put("PhotographicSensitivity", c1988d2);
    }

    /* renamed from: androidx.exifinterface.media.ExifInterface$e */
    public static class C1989e {

        /* renamed from: a */
        public final int f7167a;

        /* renamed from: b */
        public final String f7168b;

        /* renamed from: c */
        public final int f7169c;

        /* renamed from: d */
        public final int f7170d;

        public C1989e(String str, int i11, int i12) {
            this.f7168b = str;
            this.f7167a = i11;
            this.f7169c = i12;
            this.f7170d = -1;
        }

        /* renamed from: a */
        public boolean m9438a(int i11) {
            int i12;
            int i13 = this.f7169c;
            if (i13 == 7 || i11 == 7 || i13 == i11 || (i12 = this.f7170d) == i11) {
                return true;
            }
            if ((i13 == 4 || i12 == 4) && i11 == 3) {
                return true;
            }
            if ((i13 == 9 || i12 == 9) && i11 == 8) {
                return true;
            }
            return (i13 == 12 || i12 == 12) && i11 == 11;
        }

        public C1989e(String str, int i11, int i12, int i13) {
            this.f7168b = str;
            this.f7167a = i11;
            this.f7169c = i12;
            this.f7170d = i13;
        }
    }

    public ExifInterface(String str) throws Throwable {
        C1989e[][] c1989eArr = f7111j0;
        this.f7136f = new HashMap[c1989eArr.length];
        this.f7137g = new HashSet(c1989eArr.length);
        this.f7138h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            m9360H(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public ExifInterface(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ExifInterface(java.io.InputStream r4, int r5) throws java.lang.Throwable {
        /*
            r3 = this;
            r3.<init>()
            androidx.exifinterface.media.ExifInterface$e[][] r0 = androidx.exifinterface.media.ExifInterface.f7111j0
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r3.f7136f = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r0 = r0.length
            r1.<init>(r0)
            r3.f7137g = r1
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r3.f7138h = r0
            if (r4 == 0) goto L62
            r0 = 0
            r3.f7131a = r0
            r1 = 1
            if (r5 != r1) goto L34
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream
            r2 = 5000(0x1388, float:7.006E-42)
            r5.<init>(r4, r2)
            boolean r4 = m9343I(r5)
            if (r4 != 0) goto L2c
            return
        L2c:
            r3.f7135e = r1
            r3.f7133c = r0
            r3.f7132b = r0
            r4 = r5
            goto L5e
        L34:
            boolean r5 = r4 instanceof android.content.res.AssetManager.AssetInputStream
            if (r5 == 0) goto L40
            r5 = r4
            android.content.res.AssetManager$AssetInputStream r5 = (android.content.res.AssetManager.AssetInputStream) r5
            r3.f7133c = r5
            r3.f7132b = r0
            goto L5e
        L40:
            boolean r5 = r4 instanceof java.io.FileInputStream
            if (r5 == 0) goto L5a
            r5 = r4
            java.io.FileInputStream r5 = (java.io.FileInputStream) r5
            java.io.FileDescriptor r1 = r5.getFD()
            boolean r1 = m9345Q(r1)
            if (r1 == 0) goto L5a
            r3.f7133c = r0
            java.io.FileDescriptor r5 = r5.getFD()
            r3.f7132b = r5
            goto L5e
        L5a:
            r3.f7133c = r0
            r3.f7132b = r0
        L5e:
            r3.m9371V(r4)
            return
        L62:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "inputStream cannot be null"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.<init>(java.io.InputStream, int):void");
    }
}
