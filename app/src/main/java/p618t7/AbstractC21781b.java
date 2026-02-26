package p618t7;

import com.adjust.sdk.Constants;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: t7.b */
/* loaded from: classes4.dex */
public abstract class AbstractC21781b {
    /* renamed from: a */
    public static int m69649a(InputStream inputStream) throws IOException {
        int i11 = inputStream.read();
        if (i11 != -1) {
            return i11;
        }
        throw new EOFException();
    }

    /* renamed from: b */
    public static int m69650b(InputStream inputStream) {
        return (m69649a(inputStream) << 24) | m69649a(inputStream) | (m69649a(inputStream) << 8) | (m69649a(inputStream) << 16);
    }

    /* renamed from: c */
    public static long m69651c(InputStream inputStream) {
        return (m69649a(inputStream) & 255) | ((m69649a(inputStream) & 255) << 8) | ((m69649a(inputStream) & 255) << 16) | ((m69649a(inputStream) & 255) << 24) | ((m69649a(inputStream) & 255) << 32) | ((m69649a(inputStream) & 255) << 40) | ((m69649a(inputStream) & 255) << 48) | ((255 & m69649a(inputStream)) << 56);
    }

    /* renamed from: d */
    public static String m69652d(InputStream inputStream) {
        return new String(m69653e(inputStream, (int) m69651c(inputStream)), Constants.ENCODING);
    }

    /* renamed from: e */
    public static byte[] m69653e(InputStream inputStream, int i11) throws IOException {
        if (i11 <= 0) {
            throw new IOException("length must more than 0 byte");
        }
        byte[] bArr = new byte[i11];
        int i12 = 0;
        while (i12 < i11) {
            int i13 = inputStream.read(bArr, i12, i11 - i12);
            if (i13 == -1) {
                break;
            }
            i12 += i13;
        }
        if (i12 == i11) {
            return bArr;
        }
        throw new IOException("Expected " + i11 + " bytes, read " + i12 + " bytes");
    }
}
