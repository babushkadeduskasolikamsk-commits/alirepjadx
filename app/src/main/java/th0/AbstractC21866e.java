package th0;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Typography;

/* renamed from: th0.e */
/* loaded from: classes6.dex */
public abstract class AbstractC21866e {

    /* renamed from: a */
    public static final byte[] f64948a;

    /* renamed from: b */
    public static final byte[] f64949b;

    static {
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "\r\n".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        f64948a = bytes;
        byte[] bytes2 = "--".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
        f64949b = bytes2;
    }

    /* renamed from: f */
    public static final void m69885f(StringBuilder sb2, String str) {
        sb2.append(Typography.quote);
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\"' || cCharAt == '\\' || cCharAt == '\r') {
                for (int i12 = 0; i12 < str.length(); i12++) {
                    char cCharAt2 = str.charAt(i12);
                    if (cCharAt2 == '\"' || cCharAt2 == '\\' || cCharAt2 == '\r') {
                        sb2.append('\\');
                    }
                    sb2.append(cCharAt2);
                }
                sb2.append(Typography.quote);
            }
        }
        sb2.append(str);
        sb2.append(Typography.quote);
    }

    /* renamed from: g */
    public static final int m69886g(String str) {
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            i11 += cCharAt <= 127 ? 1 : cCharAt <= 2047 ? 2 : 3;
        }
        return i11;
    }

    /* renamed from: h */
    public static final void m69887h(OutputStream outputStream, String str) throws IOException {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 127) {
                outputStream.write(cCharAt);
            } else if (cCharAt <= 2047) {
                outputStream.write((cCharAt >> 6) | 192);
                outputStream.write((cCharAt & '?') | 128);
            } else {
                outputStream.write((cCharAt >> '\f') | 224);
                outputStream.write(((cCharAt >> 6) & 63) | 128);
                outputStream.write((cCharAt & '?') | 128);
            }
        }
    }
}
