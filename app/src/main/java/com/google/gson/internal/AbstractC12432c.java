package com.google.gson.internal;

/* renamed from: com.google.gson.internal.c */
/* loaded from: classes5.dex */
public abstract class AbstractC12432c {

    /* renamed from: a */
    public static final int f37384a = m44817a();

    /* renamed from: a */
    public static int m44817a() {
        return m44819c(System.getProperty("java.version"));
    }

    /* renamed from: b */
    public static int m44818b(String str) {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb2.append(cCharAt);
            }
            return Integer.parseInt(sb2.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: c */
    public static int m44819c(String str) throws NumberFormatException {
        int iM44821e = m44821e(str);
        if (iM44821e == -1) {
            iM44821e = m44818b(str);
        }
        if (iM44821e == -1) {
            return 6;
        }
        return iM44821e;
    }

    /* renamed from: d */
    public static boolean m44820d() {
        return f37384a >= 9;
    }

    /* renamed from: e */
    public static int m44821e(String str) throws NumberFormatException {
        try {
            String[] strArrSplit = str.split("[._]");
            int i11 = Integer.parseInt(strArrSplit[0]);
            return (i11 != 1 || strArrSplit.length <= 1) ? i11 : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
