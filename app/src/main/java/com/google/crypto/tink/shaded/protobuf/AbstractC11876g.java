package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.google.crypto.tink.shaded.protobuf.g */
/* loaded from: classes5.dex */
public abstract class AbstractC11876g {

    /* renamed from: a */
    public static final ThreadLocal f35886a = new ThreadLocal();

    /* renamed from: b */
    public static final Class f35887b;

    /* renamed from: c */
    public static final long f35888c;

    static {
        Class clsM42465e = m42465e("java.io.FileOutputStream");
        f35887b = clsM42465e;
        f35888c = m42462b(clsM42465e);
    }

    /* renamed from: a */
    public static byte[] m42461a() {
        SoftReference softReference = (SoftReference) f35886a.get();
        if (softReference == null) {
            return null;
        }
        return (byte[]) softReference.get();
    }

    /* renamed from: b */
    public static long m42462b(Class cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (AbstractC11878g1.m42480I()) {
                return AbstractC11878g1.m42483L(cls.getDeclaredField("channel"));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* renamed from: c */
    public static byte[] m42463c(int i11) {
        int iMax = Math.max(i11, 1024);
        byte[] bArrM42461a = m42461a();
        if (bArrM42461a != null && !m42464d(iMax, bArrM42461a.length)) {
            return bArrM42461a;
        }
        byte[] bArr = new byte[iMax];
        if (iMax <= 16384) {
            m42466f(bArr);
        }
        return bArr;
    }

    /* renamed from: d */
    public static boolean m42464d(int i11, int i12) {
        return i12 < i11 && ((float) i12) < ((float) i11) * 0.5f;
    }

    /* renamed from: e */
    public static Class m42465e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static void m42466f(byte[] bArr) {
        f35886a.set(new SoftReference(bArr));
    }

    /* renamed from: g */
    public static void m42467g(ByteBuffer byteBuffer, OutputStream outputStream) {
        int iPosition = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!m42468h(byteBuffer, outputStream)) {
                byte[] bArrM42463c = m42463c(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int iMin = Math.min(byteBuffer.remaining(), bArrM42463c.length);
                    byteBuffer.get(bArrM42463c, 0, iMin);
                    outputStream.write(bArrM42463c, 0, iMin);
                }
            }
            byteBuffer.position(iPosition);
        } catch (Throwable th2) {
            byteBuffer.position(iPosition);
            throw th2;
        }
    }

    /* renamed from: h */
    public static boolean m42468h(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        long j11 = f35888c;
        if (j11 < 0 || !f35887b.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (WritableByteChannel) AbstractC11878g1.m42478G(outputStream, j11);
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
