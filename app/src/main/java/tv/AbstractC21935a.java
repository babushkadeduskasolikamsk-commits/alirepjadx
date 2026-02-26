package tv;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.UByte;

/* renamed from: tv.a */
/* loaded from: classes.dex */
public abstract class AbstractC21935a {

    /* renamed from: a */
    public static final AtomicReference f65306a = new AtomicReference();

    /* renamed from: tv.a$b */
    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a */
        public final int f65309a;

        /* renamed from: b */
        public final int f65310b;

        /* renamed from: c */
        public final byte[] f65311c;

        public b(byte[] bArr, int i11, int i12) {
            this.f65311c = bArr;
            this.f65309a = i11;
            this.f65310b = i12;
        }
    }

    /* renamed from: a */
    public static ByteBuffer m70028a(File file) throws Throwable {
        Throwable th2;
        RandomAccessFile randomAccessFile;
        FileChannel channel;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                channel = randomAccessFile.getChannel();
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                return mappedByteBufferLoad;
            } catch (Throwable th4) {
                th2 = th4;
                fileChannel = channel;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th2;
                }
                try {
                    randomAccessFile.close();
                    throw th2;
                } catch (IOException unused4) {
                    throw th2;
                }
            }
        } catch (Throwable th5) {
            th2 = th5;
            randomAccessFile = null;
        }
    }

    /* renamed from: b */
    public static ByteBuffer m70029b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] bArr = (byte[]) f65306a.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[16384];
        }
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 < 0) {
                f65306a.set(bArr);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return m70031d(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* renamed from: c */
    public static b m70030c(ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    /* renamed from: d */
    public static ByteBuffer m70031d(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    /* renamed from: e */
    public static byte[] m70032e(ByteBuffer byteBuffer) {
        b bVarM70030c = m70030c(byteBuffer);
        if (bVarM70030c != null && bVarM70030c.f65309a == 0 && bVarM70030c.f65310b == bVarM70030c.f65311c.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        m70031d(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: f */
    public static void m70033f(ByteBuffer byteBuffer, File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        m70031d(byteBuffer);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
        try {
            channel = randomAccessFile.getChannel();
            channel.write(byteBuffer);
            channel.force(false);
            channel.close();
            randomAccessFile.close();
            try {
                channel.close();
            } catch (IOException unused) {
            }
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
            if (channel != null) {
                try {
                    channel.close();
                } catch (IOException unused3) {
                }
            }
            if (randomAccessFile == null) {
                throw th;
            }
            try {
                randomAccessFile.close();
                throw th;
            } catch (IOException unused4) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public static InputStream m70034g(ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }

    /* renamed from: tv.a$a */
    public static class a extends InputStream {

        /* renamed from: a */
        public final ByteBuffer f65307a;

        /* renamed from: b */
        public int f65308b = -1;

        public a(ByteBuffer byteBuffer) {
            this.f65307a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f65307a.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i11) {
            this.f65308b = this.f65307a.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f65307a.hasRemaining()) {
                return this.f65307a.get() & UByte.MAX_VALUE;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i11 = this.f65308b;
            if (i11 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f65307a.position(i11);
        }

        @Override // java.io.InputStream
        public long skip(long j11) {
            if (!this.f65307a.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j11, available());
            this.f65307a.position((int) (r0.position() + jMin));
            return jMin;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) {
            if (!this.f65307a.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i12, available());
            this.f65307a.get(bArr, i11, iMin);
            return iMin;
        }
    }
}
