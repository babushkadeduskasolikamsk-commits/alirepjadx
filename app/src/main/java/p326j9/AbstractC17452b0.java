package p326j9;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import kotlin.KotlinVersion;

/* renamed from: j9.b0 */
/* loaded from: classes4.dex */
public abstract class AbstractC17452b0 {

    /* renamed from: a */
    public static int f50483a;

    /* renamed from: b */
    public static int f50484b;

    /* renamed from: c */
    public static HashMap f50485c = new HashMap();

    /* renamed from: a */
    public static synchronized boolean m57005a(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (z11) {
            if (str.length() > 1024) {
                return false;
            }
        } else if (str.length() > 256) {
            return false;
        }
        return f50483a + str.length() <= 32768;
    }

    /* renamed from: b */
    public static synchronized void m57006b() {
        f50485c.clear();
        f50483a = 0;
        f50484b = 0;
    }

    /* renamed from: c */
    public static synchronized byte[] m57007c(String str) {
        return m57008d(str, false);
    }

    /* renamed from: d */
    public static synchronized byte[] m57008d(String str, boolean z11) {
        byte[] byteArray;
        int i11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (m57005a(str, z11)) {
            try {
                i11 = Integer.parseInt((String) f50485c.get(str));
            } catch (Exception unused) {
                i11 = -1;
            }
            if (i11 >= 0) {
                byteArrayOutputStream.write(m57011g(1, i11));
            } else {
                m57012h(str);
                byteArrayOutputStream.write(m57011g(2, str.getBytes().length));
                byteArrayOutputStream.write(str.getBytes());
            }
        } else if (TextUtils.isEmpty(str)) {
            byteArrayOutputStream.write(m57011g(3, 0));
        } else {
            byteArrayOutputStream.write(m57011g(3, str.getBytes().length));
            byteArrayOutputStream.write(str.getBytes());
        }
        byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return byteArray;
    }

    /* renamed from: e */
    public static synchronized byte[] m57009e(String str) {
        return m57008d(str, true);
    }

    /* renamed from: f */
    public static byte[] m57010f(int i11) {
        return m57011g(0, i11);
    }

    /* renamed from: g */
    public static byte[] m57011g(int i11, int i12) {
        int i13 = 1 << (8 - i11);
        byte b11 = (byte) i13;
        int i14 = i13 - 1;
        if (i12 < i14) {
            return AbstractC17455e.m57031c(i12 | b11);
        }
        byte[] bArr = new byte[5];
        bArr[0] = (byte) ((b11 | i14) & KotlinVersion.MAX_COMPONENT_VALUE);
        int i15 = i12 - i14;
        int i16 = 1;
        while (i15 >= 128) {
            bArr[i16] = (byte) ((128 | (i15 % 128)) & KotlinVersion.MAX_COMPONENT_VALUE);
            i15 /= 128;
            i16++;
        }
        bArr[i16] = (byte) (i15 & 127);
        return AbstractC17455e.m57035g(bArr, 0, i16 + 1);
    }

    /* renamed from: h */
    public static synchronized void m57012h(String str) {
        f50485c.put(str, "" + f50484b);
        f50483a = f50483a + str.length();
        f50484b = f50484b + 1;
    }
}
