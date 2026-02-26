package com.p117my.tracker.obfuscated;

import com.adjust.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import kotlin.KotlinVersion;

/* renamed from: com.my.tracker.obfuscated.p0 */
/* loaded from: classes5.dex */
public final class C12704p0 {

    /* renamed from: a */
    public static final Charset f38292a = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public static int m46352a(double d11, OutputStream outputStream) throws IOException {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d11);
        outputStream.write(((int) jDoubleToRawLongBits) & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write(((int) (jDoubleToRawLongBits >> 8)) & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write(((int) (jDoubleToRawLongBits >> 16)) & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write(((int) (jDoubleToRawLongBits >> 24)) & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write(((int) (jDoubleToRawLongBits >> 32)) & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write(((int) (jDoubleToRawLongBits >> 40)) & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write(((int) (jDoubleToRawLongBits >> 48)) & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write(((int) (jDoubleToRawLongBits >> 56)) & KotlinVersion.MAX_COMPONENT_VALUE);
        return 8;
    }

    /* renamed from: b */
    public static int m46367b(int i11, int i12, OutputStream outputStream) {
        return m46356a(i11, 0, outputStream) + m46368b(i12, outputStream);
    }

    /* renamed from: a */
    public static int m46353a(float f11, OutputStream outputStream) throws IOException {
        int iFloatToRawIntBits = Float.floatToRawIntBits(f11);
        outputStream.write(iFloatToRawIntBits & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write((iFloatToRawIntBits >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write((iFloatToRawIntBits >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
        outputStream.write((iFloatToRawIntBits >> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
        return 4;
    }

    /* renamed from: b */
    public static int m46368b(int i11, OutputStream outputStream) {
        return i11 < 0 ? m46363a(i11, outputStream) : m46359a(i11, outputStream);
    }

    /* renamed from: a */
    public static int m46354a(int i11, double d11, OutputStream outputStream) {
        return m46356a(i11, 1, outputStream) + m46352a(d11, outputStream);
    }

    /* renamed from: a */
    public static int m46355a(int i11, float f11, OutputStream outputStream) {
        return m46356a(i11, 5, outputStream) + m46353a(f11, outputStream);
    }

    /* renamed from: a */
    public static int m46356a(int i11, int i12, OutputStream outputStream) {
        return m46359a((i11 << 3) | i12, outputStream);
    }

    /* renamed from: a */
    public static int m46357a(int i11, long j11, OutputStream outputStream) {
        return m46356a(i11, 0, outputStream) + m46363a(j11, outputStream);
    }

    /* renamed from: a */
    public static int m46358a(int i11, ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream) {
        if (byteArrayOutputStream == null) {
            return 0;
        }
        return m46356a(i11, 2, outputStream) + m46364a(byteArrayOutputStream, outputStream);
    }

    /* renamed from: a */
    public static int m46359a(int i11, OutputStream outputStream) throws IOException {
        int i12 = 0;
        while (true) {
            i12++;
            if ((i11 & (-128)) == 0) {
                outputStream.write(i11);
                return i12;
            }
            outputStream.write((i11 & 127) | 128);
            i11 >>>= 7;
        }
    }

    /* renamed from: a */
    public static int m46360a(int i11, String str, OutputStream outputStream) {
        if (str == null) {
            return 0;
        }
        return m46356a(i11, 2, outputStream) + m46365a(str, outputStream);
    }

    /* renamed from: a */
    public static int m46361a(int i11, byte[] bArr, OutputStream outputStream) {
        if (bArr == null) {
            return 0;
        }
        return m46356a(i11, 2, outputStream) + m46366a(bArr, outputStream);
    }

    /* renamed from: a */
    public static int m46362a(int i11, String[] strArr, OutputStream outputStream) {
        if (strArr == null) {
            return 0;
        }
        int iM46360a = 0;
        for (String str : strArr) {
            iM46360a += m46360a(i11, str, outputStream);
        }
        return iM46360a;
    }

    /* renamed from: a */
    public static int m46363a(long j11, OutputStream outputStream) throws IOException {
        int i11 = 0;
        while (true) {
            i11++;
            if (((-128) & j11) == 0) {
                outputStream.write((int) j11);
                return i11;
            }
            outputStream.write(((int) (127 & j11)) | 128);
            j11 >>>= 7;
        }
    }

    /* renamed from: a */
    public static int m46364a(ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream) throws IOException {
        int size = byteArrayOutputStream.size();
        int iM46368b = m46368b(size, outputStream) + size;
        byteArrayOutputStream.writeTo(outputStream);
        return iM46368b;
    }

    /* renamed from: a */
    public static int m46365a(String str, OutputStream outputStream) {
        return m46366a(str.getBytes(f38292a), outputStream);
    }

    /* renamed from: a */
    public static int m46366a(byte[] bArr, OutputStream outputStream) throws IOException {
        int iM46368b = m46368b(bArr.length, outputStream) + bArr.length;
        outputStream.write(bArr);
        return iM46368b;
    }
}
