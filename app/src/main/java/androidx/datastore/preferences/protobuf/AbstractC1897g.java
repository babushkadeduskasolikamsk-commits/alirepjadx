package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: androidx.datastore.preferences.protobuf.g */
/* loaded from: classes3.dex */
public abstract class AbstractC1897g {

    /* renamed from: a */
    public static final ThreadLocal f6742a = new ThreadLocal();

    /* renamed from: b */
    public static final Class f6743b;

    /* renamed from: c */
    public static final long f6744c;

    static {
        Class clsM8608e = m8608e("java.io.FileOutputStream");
        f6743b = clsM8608e;
        f6744c = m8605b(clsM8608e);
    }

    /* renamed from: a */
    public static byte[] m8604a() {
        SoftReference softReference = (SoftReference) f6742a.get();
        if (softReference == null) {
            return null;
        }
        return (byte[]) softReference.get();
    }

    /* renamed from: b */
    public static long m8605b(Class cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (AbstractC1908j1.m8842I()) {
                return AbstractC1908j1.m8845L(cls.getDeclaredField("channel"));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* renamed from: c */
    public static byte[] m8606c(int i11) {
        int iMax = Math.max(i11, 1024);
        byte[] bArrM8604a = m8604a();
        if (bArrM8604a != null && !m8607d(iMax, bArrM8604a.length)) {
            return bArrM8604a;
        }
        byte[] bArr = new byte[iMax];
        if (iMax <= 16384) {
            m8609f(bArr);
        }
        return bArr;
    }

    /* renamed from: d */
    public static boolean m8607d(int i11, int i12) {
        return i12 < i11 && ((float) i12) < ((float) i11) * 0.5f;
    }

    /* renamed from: e */
    public static Class m8608e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static void m8609f(byte[] bArr) {
        f6742a.set(new SoftReference(bArr));
    }

    /* renamed from: g */
    public static void m8610g(ByteBuffer byteBuffer, OutputStream outputStream) {
        int iPosition = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!m8611h(byteBuffer, outputStream)) {
                byte[] bArrM8606c = m8606c(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int iMin = Math.min(byteBuffer.remaining(), bArrM8606c.length);
                    byteBuffer.get(bArrM8606c, 0, iMin);
                    outputStream.write(bArrM8606c, 0, iMin);
                }
            }
            AbstractC1937y.m9097c(byteBuffer, iPosition);
        } catch (Throwable th2) {
            AbstractC1937y.m9097c(byteBuffer, iPosition);
            throw th2;
        }
    }

    /* renamed from: h */
    public static boolean m8611h(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        long j11 = f6744c;
        if (j11 < 0 || !f6743b.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (WritableByteChannel) AbstractC1908j1.m8840G(outputStream, j11);
        } catch (ClassCastException unused) {
            writableByteChannel = null;
        }
        if (writableByteChannel == null) {
            return false;
        }
        writableByteChannel.write(byteBuffer);
        return true;
    }
}
