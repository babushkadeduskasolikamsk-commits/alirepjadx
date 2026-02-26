package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.google.protobuf.g */
/* loaded from: classes5.dex */
public abstract class AbstractC12546g {

    /* renamed from: a */
    public static final ThreadLocal f37590a = new ThreadLocal();

    /* renamed from: b */
    public static final Class f37591b;

    /* renamed from: c */
    public static final long f37592c;

    static {
        Class clsM45403e = m45403e("java.io.FileOutputStream");
        f37591b = clsM45403e;
        f37592c = m45400b(clsM45403e);
    }

    /* renamed from: a */
    public static byte[] m45399a() {
        SoftReference softReference = (SoftReference) f37590a.get();
        if (softReference == null) {
            return null;
        }
        return (byte[]) softReference.get();
    }

    /* renamed from: b */
    public static long m45400b(Class cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (AbstractC12554i1.m45496I()) {
                return AbstractC12554i1.m45499L(cls.getDeclaredField("channel"));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* renamed from: c */
    public static byte[] m45401c(int i11) {
        int iMax = Math.max(i11, 1024);
        byte[] bArrM45399a = m45399a();
        if (bArrM45399a != null && !m45402d(iMax, bArrM45399a.length)) {
            return bArrM45399a;
        }
        byte[] bArr = new byte[iMax];
        if (iMax <= 16384) {
            m45404f(bArr);
        }
        return bArr;
    }

    /* renamed from: d */
    public static boolean m45402d(int i11, int i12) {
        return i12 < i11 && ((float) i12) < ((float) i11) * 0.5f;
    }

    /* renamed from: e */
    public static Class m45403e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static void m45404f(byte[] bArr) {
        f37590a.set(new SoftReference(bArr));
    }

    /* renamed from: g */
    public static void m45405g(ByteBuffer byteBuffer, OutputStream outputStream) {
        int iPosition = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!m45406h(byteBuffer, outputStream)) {
                byte[] bArrM45401c = m45401c(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int iMin = Math.min(byteBuffer.remaining(), bArrM45401c.length);
                    byteBuffer.get(bArrM45401c, 0, iMin);
                    outputStream.write(bArrM45401c, 0, iMin);
                }
            }
            AbstractC12585y.m45731c(byteBuffer, iPosition);
        } catch (Throwable th2) {
            AbstractC12585y.m45731c(byteBuffer, iPosition);
            throw th2;
        }
    }

    /* renamed from: h */
    public static boolean m45406h(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        long j11 = f37592c;
        if (j11 < 0 || !f37591b.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (WritableByteChannel) AbstractC12554i1.m45494G(outputStream, j11);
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
