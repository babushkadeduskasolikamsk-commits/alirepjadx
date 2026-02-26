package w30;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;

/* renamed from: w30.h */
/* loaded from: classes.dex */
public class C22638h implements Closeable {

    /* renamed from: g */
    public static final Logger f67291g = Logger.getLogger(C22638h.class.getName());

    /* renamed from: a */
    public final RandomAccessFile f67292a;

    /* renamed from: b */
    public int f67293b;

    /* renamed from: c */
    public int f67294c;

    /* renamed from: d */
    public b f67295d;

    /* renamed from: e */
    public b f67296e;

    /* renamed from: f */
    public final byte[] f67297f = new byte[16];

    /* renamed from: w30.h$a */
    /* loaded from: classes5.dex */
    public class a implements d {

        /* renamed from: a */
        public boolean f67298a = true;

        /* renamed from: b */
        public final /* synthetic */ StringBuilder f67299b;

        public a(StringBuilder sb2) {
            this.f67299b = sb2;
        }

        @Override // w30.C22638h.d
        /* renamed from: a */
        public void mo72128a(InputStream inputStream, int i11) {
            if (this.f67298a) {
                this.f67298a = false;
            } else {
                this.f67299b.append(AVFSCacheConstants.COMMA_SEP);
            }
            this.f67299b.append(i11);
        }
    }

    /* renamed from: w30.h$b */
    public static class b {

        /* renamed from: c */
        public static final b f67301c = new b(0, 0);

        /* renamed from: a */
        public final int f67302a;

        /* renamed from: b */
        public final int f67303b;

        public b(int i11, int i12) {
            this.f67302a = i11;
            this.f67303b = i12;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f67302a + ", length = " + this.f67303b + "]";
        }
    }

    /* renamed from: w30.h$c */
    public final class c extends InputStream {

        /* renamed from: a */
        public int f67304a;

        /* renamed from: b */
        public int f67305b;

        public /* synthetic */ c(C22638h c22638h, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) throws IOException {
            C22638h.m72109s(bArr, "buffer");
            if ((i11 | i12) < 0 || i12 > bArr.length - i11) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i13 = this.f67305b;
            if (i13 <= 0) {
                return -1;
            }
            if (i12 > i13) {
                i12 = i13;
            }
            C22638h.this.m72116S(this.f67304a, bArr, i11, i12);
            this.f67304a = C22638h.this.m72123i0(this.f67304a + i12);
            this.f67305b -= i12;
            return i12;
        }

        public c(b bVar) {
            this.f67304a = C22638h.this.m72123i0(bVar.f67302a + 4);
            this.f67305b = bVar.f67303b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f67305b == 0) {
                return -1;
            }
            C22638h.this.f67292a.seek(this.f67304a);
            int i11 = C22638h.this.f67292a.read();
            this.f67304a = C22638h.this.m72123i0(this.f67304a + 1);
            this.f67305b--;
            return i11;
        }
    }

    /* renamed from: w30.h$d */
    public interface d {
        /* renamed from: a */
        void mo72128a(InputStream inputStream, int i11);
    }

    public C22638h(File file) throws IOException {
        if (!file.exists()) {
            m72107m(file);
        }
        this.f67292a = m72111t(file);
        m72113G();
    }

    /* renamed from: I */
    public static int m72102I(byte[] bArr, int i11) {
        return ((bArr[i11] & UByte.MAX_VALUE) << 24) + ((bArr[i11 + 1] & UByte.MAX_VALUE) << 16) + ((bArr[i11 + 2] & UByte.MAX_VALUE) << 8) + (bArr[i11 + 3] & UByte.MAX_VALUE);
    }

    /* renamed from: m */
    public static void m72107m(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileM72111t = m72111t(file2);
        try {
            randomAccessFileM72111t.setLength(4096L);
            randomAccessFileM72111t.seek(0L);
            byte[] bArr = new byte[16];
            m72110s0(bArr, 4096, 0, 0, 0);
            randomAccessFileM72111t.write(bArr);
            randomAccessFileM72111t.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th2) {
            randomAccessFileM72111t.close();
            throw th2;
        }
    }

    /* renamed from: r0 */
    public static void m72108r0(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) (i12 >> 24);
        bArr[i11 + 1] = (byte) (i12 >> 16);
        bArr[i11 + 2] = (byte) (i12 >> 8);
        bArr[i11 + 3] = (byte) i12;
    }

    /* renamed from: s */
    public static Object m72109s(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: s0 */
    public static void m72110s0(byte[] bArr, int... iArr) {
        int i11 = 0;
        for (int i12 : iArr) {
            m72108r0(bArr, i11, i12);
            i11 += 4;
        }
    }

    /* renamed from: t */
    public static RandomAccessFile m72111t(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    /* renamed from: E */
    public final b m72112E(int i11) throws IOException {
        if (i11 == 0) {
            return b.f67301c;
        }
        this.f67292a.seek(i11);
        return new b(i11, this.f67292a.readInt());
    }

    /* renamed from: G */
    public final void m72113G() throws IOException {
        this.f67292a.seek(0L);
        this.f67292a.readFully(this.f67297f);
        int iM72102I = m72102I(this.f67297f, 0);
        this.f67293b = iM72102I;
        if (iM72102I <= this.f67292a.length()) {
            this.f67294c = m72102I(this.f67297f, 4);
            int iM72102I2 = m72102I(this.f67297f, 8);
            int iM72102I3 = m72102I(this.f67297f, 12);
            this.f67295d = m72112E(iM72102I2);
            this.f67296e = m72112E(iM72102I3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f67293b + ", Actual length: " + this.f67292a.length());
    }

    /* renamed from: K */
    public final int m72114K() {
        return this.f67293b - m72119d0();
    }

    /* renamed from: N */
    public synchronized void m72115N() {
        try {
            if (m72126n()) {
                throw new NoSuchElementException();
            }
            if (this.f67294c == 1) {
                m72122i();
            } else {
                b bVar = this.f67295d;
                int iM72123i0 = m72123i0(bVar.f67302a + 4 + bVar.f67303b);
                m72116S(iM72123i0, this.f67297f, 0, 4);
                int iM72102I = m72102I(this.f67297f, 0);
                m72127q0(this.f67293b, this.f67294c - 1, iM72123i0, this.f67296e.f67302a);
                this.f67294c--;
                this.f67295d = new b(iM72123i0, iM72102I);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: S */
    public final void m72116S(int i11, byte[] bArr, int i12, int i13) throws IOException {
        int iM72123i0 = m72123i0(i11);
        int i14 = iM72123i0 + i13;
        int i15 = this.f67293b;
        if (i14 <= i15) {
            this.f67292a.seek(iM72123i0);
            this.f67292a.readFully(bArr, i12, i13);
            return;
        }
        int i16 = i15 - iM72123i0;
        this.f67292a.seek(iM72123i0);
        this.f67292a.readFully(bArr, i12, i16);
        this.f67292a.seek(16L);
        this.f67292a.readFully(bArr, i12 + i16, i13 - i16);
    }

    /* renamed from: U */
    public final void m72117U(int i11, byte[] bArr, int i12, int i13) throws IOException {
        int iM72123i0 = m72123i0(i11);
        int i14 = iM72123i0 + i13;
        int i15 = this.f67293b;
        if (i14 <= i15) {
            this.f67292a.seek(iM72123i0);
            this.f67292a.write(bArr, i12, i13);
            return;
        }
        int i16 = i15 - iM72123i0;
        this.f67292a.seek(iM72123i0);
        this.f67292a.write(bArr, i12, i16);
        this.f67292a.seek(16L);
        this.f67292a.write(bArr, i12 + i16, i13 - i16);
    }

    /* renamed from: c0 */
    public final void m72118c0(int i11) throws IOException {
        this.f67292a.setLength(i11);
        this.f67292a.getChannel().force(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f67292a.close();
    }

    /* renamed from: d0 */
    public int m72119d0() {
        if (this.f67294c == 0) {
            return 16;
        }
        b bVar = this.f67296e;
        int i11 = bVar.f67302a;
        int i12 = this.f67295d.f67302a;
        return i11 >= i12 ? (i11 - i12) + 4 + bVar.f67303b + 16 : (((i11 + 4) + bVar.f67303b) + this.f67293b) - i12;
    }

    /* renamed from: g */
    public void m72120g(byte[] bArr) {
        m72121h(bArr, 0, bArr.length);
    }

    /* renamed from: h */
    public synchronized void m72121h(byte[] bArr, int i11, int i12) {
        int iM72123i0;
        try {
            m72109s(bArr, "buffer");
            if ((i11 | i12) < 0 || i12 > bArr.length - i11) {
                throw new IndexOutOfBoundsException();
            }
            m72124j(i12);
            boolean zM72126n = m72126n();
            if (zM72126n) {
                iM72123i0 = 16;
            } else {
                b bVar = this.f67296e;
                iM72123i0 = m72123i0(bVar.f67302a + 4 + bVar.f67303b);
            }
            b bVar2 = new b(iM72123i0, i12);
            m72108r0(this.f67297f, 0, i12);
            m72117U(bVar2.f67302a, this.f67297f, 0, 4);
            m72117U(bVar2.f67302a + 4, bArr, i11, i12);
            m72127q0(this.f67293b, this.f67294c + 1, zM72126n ? bVar2.f67302a : this.f67295d.f67302a, bVar2.f67302a);
            this.f67296e = bVar2;
            this.f67294c++;
            if (zM72126n) {
                this.f67295d = bVar2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: i */
    public synchronized void m72122i() {
        try {
            m72127q0(4096, 0, 0, 0);
            this.f67294c = 0;
            b bVar = b.f67301c;
            this.f67295d = bVar;
            this.f67296e = bVar;
            if (this.f67293b > 4096) {
                m72118c0(4096);
            }
            this.f67293b = 4096;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: i0 */
    public final int m72123i0(int i11) {
        int i12 = this.f67293b;
        return i11 < i12 ? i11 : (i11 + 16) - i12;
    }

    /* renamed from: j */
    public final void m72124j(int i11) throws IOException {
        int i12 = i11 + 4;
        int iM72114K = m72114K();
        if (iM72114K >= i12) {
            return;
        }
        int i13 = this.f67293b;
        do {
            iM72114K += i13;
            i13 <<= 1;
        } while (iM72114K < i12);
        m72118c0(i13);
        b bVar = this.f67296e;
        int iM72123i0 = m72123i0(bVar.f67302a + 4 + bVar.f67303b);
        if (iM72123i0 < this.f67295d.f67302a) {
            FileChannel channel = this.f67292a.getChannel();
            channel.position(this.f67293b);
            long j11 = iM72123i0 - 4;
            if (channel.transferTo(16L, j11, channel) != j11) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i14 = this.f67296e.f67302a;
        int i15 = this.f67295d.f67302a;
        if (i14 < i15) {
            int i16 = (this.f67293b + i14) - 16;
            m72127q0(i13, this.f67294c, i15, i16);
            this.f67296e = new b(i16, this.f67296e.f67303b);
        } else {
            m72127q0(i13, this.f67294c, i15, i14);
        }
        this.f67293b = i13;
    }

    /* renamed from: k */
    public synchronized void m72125k(d dVar) {
        int iM72123i0 = this.f67295d.f67302a;
        for (int i11 = 0; i11 < this.f67294c; i11++) {
            b bVarM72112E = m72112E(iM72123i0);
            dVar.mo72128a(new c(this, bVarM72112E, null), bVarM72112E.f67303b);
            iM72123i0 = m72123i0(bVarM72112E.f67302a + 4 + bVarM72112E.f67303b);
        }
    }

    /* renamed from: n */
    public synchronized boolean m72126n() {
        return this.f67294c == 0;
    }

    /* renamed from: q0 */
    public final void m72127q0(int i11, int i12, int i13, int i14) throws IOException {
        m72110s0(this.f67297f, i11, i12, i13, i14);
        this.f67292a.seek(0L);
        this.f67292a.write(this.f67297f);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        sb2.append("fileLength=");
        sb2.append(this.f67293b);
        sb2.append(", size=");
        sb2.append(this.f67294c);
        sb2.append(", first=");
        sb2.append(this.f67295d);
        sb2.append(", last=");
        sb2.append(this.f67296e);
        sb2.append(", element lengths=[");
        try {
            m72125k(new a(sb2));
        } catch (IOException e11) {
            f67291g.log(Level.WARNING, "read error", (Throwable) e11);
        }
        sb2.append("]]");
        return sb2.toString();
    }
}
