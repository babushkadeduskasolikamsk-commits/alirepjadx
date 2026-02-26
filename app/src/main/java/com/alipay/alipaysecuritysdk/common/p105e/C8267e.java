package com.alipay.alipaysecuritysdk.common.p105e;

import com.alipay.alipaysecuritysdk.common.p103c.C8256b;

/* renamed from: com.alipay.alipaysecuritysdk.common.e.e */
/* loaded from: classes.dex */
public final class C8267e {
    /* renamed from: a */
    public static int m31128a(String str, int i11) {
        if (str == null) {
            return i11;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i11;
        }
    }

    /* renamed from: b */
    public static boolean m31131b(String str) {
        for (byte b11 : str.getBytes()) {
            if ((b11 >= 0 && b11 <= 31) || b11 >= 127) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m31132c(String str) {
        if (str != null) {
            try {
                int length = str.length();
                if (length != 0) {
                    for (int i11 = 0; i11 < length; i11++) {
                        if (!Character.isWhitespace(str.charAt(i11))) {
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                C8256b.m31039a("SEC_SDK-tool", th2);
            }
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m31133d(String str) {
        return !m31132c(str);
    }

    /* renamed from: e */
    public static String m31134e(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static long m31129a(String str) {
        if (str == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static boolean m31130a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }
}
