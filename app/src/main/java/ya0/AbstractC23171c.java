package ya0;

import java.util.Locale;

/* renamed from: ya0.c */
/* loaded from: classes3.dex */
public abstract class AbstractC23171c {
    /* renamed from: a */
    public static String m73454a(String str, String str2) {
        if (m73456c(str) || m73456c(str2)) {
            return null;
        }
        return str.trim() + "$" + str2.trim();
    }

    /* renamed from: b */
    public static String m73455b(String str, String str2) {
        if (m73456c(str) || m73456c(str2)) {
            return null;
        }
        return (str.trim() + "$" + str2.trim()).toLowerCase(Locale.US);
    }

    /* renamed from: c */
    public static boolean m73456c(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i11 = 0; i11 < length; i11++) {
                if (!Character.isWhitespace(str.charAt(i11))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m73457d(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: e */
    public static boolean m73458e(String str) {
        return !m73456c(str);
    }

    /* renamed from: f */
    public static boolean m73459f(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        return str != null && str.equals(str2);
    }

    /* renamed from: g */
    public static String[] m73460g(String str, String str2) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (m73456c(str2)) {
            return new String[]{str2};
        }
        try {
            return str.split(str2);
        } catch (Throwable unused) {
            return new String[]{str};
        }
    }
}
