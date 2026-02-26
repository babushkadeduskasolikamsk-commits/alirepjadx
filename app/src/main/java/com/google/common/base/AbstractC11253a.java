package com.google.common.base;

/* renamed from: com.google.common.base.a */
/* loaded from: classes5.dex */
public abstract class AbstractC11253a {
    /* renamed from: a */
    public static boolean m40552a(char c11) {
        return c11 >= 'a' && c11 <= 'z';
    }

    /* renamed from: b */
    public static boolean m40553b(char c11) {
        return c11 >= 'A' && c11 <= 'Z';
    }

    /* renamed from: c */
    public static String m40554c(String str) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            if (m40553b(str.charAt(i11))) {
                char[] charArray = str.toCharArray();
                while (i11 < length) {
                    char c11 = charArray[i11];
                    if (m40553b(c11)) {
                        charArray[i11] = (char) (c11 ^ ' ');
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return str;
    }

    /* renamed from: d */
    public static char m40555d(char c11) {
        return m40552a(c11) ? (char) (c11 ^ ' ') : c11;
    }

    /* renamed from: e */
    public static String m40556e(String str) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            if (m40552a(str.charAt(i11))) {
                char[] charArray = str.toCharArray();
                while (i11 < length) {
                    char c11 = charArray[i11];
                    if (m40552a(c11)) {
                        charArray[i11] = (char) (c11 ^ ' ');
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return str;
    }
}
