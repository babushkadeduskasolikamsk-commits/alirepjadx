package androidx.profileinstaller;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.UByte;

/* renamed from: androidx.profileinstaller.e */
/* loaded from: classes3.dex */
public abstract class AbstractC2537e {
    /* renamed from: a */
    public static int m11607a(int i11) {
        return ((i11 + 7) & (-8)) / 8;
    }

    /* renamed from: b */
    public static byte[] m11608b(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th2) {
            deflater.end();
            throw th2;
        }
    }

    /* renamed from: c */
    public static RuntimeException m11609c(String str) {
        return new IllegalStateException(str);
    }

    /* renamed from: d */
    public static byte[] m11610d(InputStream inputStream, int i11) throws IOException {
        byte[] bArr = new byte[i11];
        int i12 = 0;
        while (i12 < i11) {
            int i13 = inputStream.read(bArr, i12, i11 - i12);
            if (i13 < 0) {
                throw m11609c("Not enough bytes to read: " + i11);
            }
            i12 += i13;
        }
        return bArr;
    }

    /* renamed from: e */
    public static byte[] m11611e(InputStream inputStream, int i11, int i12) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i12];
            byte[] bArr2 = new byte[2048];
            int i13 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i13 < i11) {
                int i14 = inputStream.read(bArr2);
                if (i14 < 0) {
                    throw m11609c("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i11 + " bytes");
                }
                inflater.setInput(bArr2, 0, i14);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i12 - iInflate);
                    i13 += i14;
                } catch (DataFormatException e11) {
                    throw m11609c(e11.getMessage());
                }
            }
            if (i13 == i11) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw m11609c("Inflater did not finish");
            }
            throw m11609c("Didn't read enough bytes during decompression. expected=" + i11 + " actual=" + i13);
        } finally {
            inflater.end();
        }
    }

    /* renamed from: f */
    public static String m11612f(InputStream inputStream, int i11) {
        return new String(m11610d(inputStream, i11), StandardCharsets.UTF_8);
    }

    /* renamed from: g */
    public static long m11613g(InputStream inputStream, int i11) throws IOException {
        byte[] bArrM11610d = m11610d(inputStream, i11);
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            j11 += (bArrM11610d[i12] & UByte.MAX_VALUE) << (i12 * 8);
        }
        return j11;
    }

    /* renamed from: h */
    public static int m11614h(InputStream inputStream) {
        return (int) m11613g(inputStream, 2);
    }

    /* renamed from: i */
    public static long m11615i(InputStream inputStream) {
        return m11613g(inputStream, 4);
    }

    /* renamed from: j */
    public static int m11616j(InputStream inputStream) {
        return (int) m11613g(inputStream, 1);
    }

    /* renamed from: k */
    public static int m11617k(String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }

    /* renamed from: l */
    public static void m11618l(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[512];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i11);
            }
        }
    }

    /* renamed from: m */
    public static void m11619m(OutputStream outputStream, byte[] bArr) throws IOException {
        m11623q(outputStream, bArr.length);
        byte[] bArrM11608b = m11608b(bArr);
        m11623q(outputStream, bArrM11608b.length);
        outputStream.write(bArrM11608b);
    }

    /* renamed from: n */
    public static void m11620n(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    /* renamed from: o */
    public static void m11621o(OutputStream outputStream, long j11, int i11) throws IOException {
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) ((j11 >> (i12 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    /* renamed from: p */
    public static void m11622p(OutputStream outputStream, int i11) throws IOException {
        m11621o(outputStream, i11, 2);
    }

    /* renamed from: q */
    public static void m11623q(OutputStream outputStream, long j11) throws IOException {
        m11621o(outputStream, j11, 4);
    }

    /* renamed from: r */
    public static void m11624r(OutputStream outputStream, int i11) throws IOException {
        m11621o(outputStream, i11, 1);
    }
}
