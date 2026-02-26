package n00;

import android.util.Base64;

/* renamed from: n00.c */
/* loaded from: classes.dex */
public abstract class AbstractC19269c {
    /* renamed from: a */
    public static byte[] m61909a(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 11);
    }

    /* renamed from: b */
    public static String m61910b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 0);
    }

    /* renamed from: c */
    public static String m61911c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 10);
    }

    /* renamed from: d */
    public static String m61912d(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 11);
    }
}
