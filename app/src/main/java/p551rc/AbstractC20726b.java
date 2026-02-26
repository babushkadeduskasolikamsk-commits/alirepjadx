package p551rc;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: rc.b */
/* loaded from: classes4.dex */
public abstract class AbstractC20726b {
    /* renamed from: a */
    public static void m66335a(Closeable... closeableArr) throws IOException {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e11) {
                    AbstractC20728d.m66351i("IOUtils", e11.getMessage(), e11);
                }
            }
        }
    }

    /* renamed from: b */
    public static long m66336b(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return j11;
            }
            outputStream.write(bArr, 0, i11);
            j11 += i11;
        }
    }

    /* renamed from: c */
    public static byte[] m66337c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m66336b(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
