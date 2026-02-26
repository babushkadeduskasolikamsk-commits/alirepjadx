package com.aliexpress.service.utils;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import java.util.HashMap;
import java.util.regex.Pattern;

/* renamed from: com.aliexpress.service.utils.m */
/* loaded from: classes.dex */
public abstract class AbstractC8194m {

    /* renamed from: a */
    public static final Pattern f25227a = Pattern.compile("^\\s*[\\w\\-\\.]+@[a-zA-Z0-9]+(?:[-.][a-zA-Z0-9]+)*\\.[a-zA-Z]+\\s*$");

    /* renamed from: b */
    public static String f25228b = WVUtils.URL_DATA_CHAR;

    /* renamed from: c */
    public static String f25229c = "=";

    /* renamed from: d */
    public static String f25230d = "&";

    /* renamed from: a */
    public static boolean m30880a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        return charSequence.equals(charSequence2);
    }

    /* renamed from: b */
    public static String m30881b(String str) {
        return m30883d(str) ? "" : str;
    }

    /* renamed from: c */
    public static HashMap m30882c(String str) {
        if (str == null) {
            return null;
        }
        if (str.contains(f25228b)) {
            String[] strArrSplit = str.substring(str.indexOf(f25228b) + 1, str.length()).split(f25230d);
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return null;
            }
            HashMap map = new HashMap(strArrSplit.length);
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(f25229c);
                if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                }
            }
            return map;
        }
        String[] strArrSplit3 = str.split(f25230d);
        if (strArrSplit3 == null || strArrSplit3.length <= 0) {
            return null;
        }
        HashMap map2 = new HashMap(strArrSplit3.length);
        for (String str3 : strArrSplit3) {
            String[] strArrSplit4 = str3.split(f25229c);
            if (strArrSplit4 != null && strArrSplit4.length >= 2) {
                map2.put(strArrSplit4[0], strArrSplit4[1]);
            }
        }
        return map2;
    }

    /* renamed from: d */
    public static boolean m30883d(String str) {
        return str == null || "".equals(str.trim());
    }

    /* renamed from: e */
    public static boolean m30884e(String str) {
        return f25227a.matcher(str).matches();
    }

    /* renamed from: f */
    public static boolean m30885f(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: g */
    public static boolean m30886g(String str) {
        return !m30883d(str);
    }

    /* renamed from: h */
    public static String m30887h(String str, Object... objArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (i11 > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(objArr[i11]);
        }
        return stringBuffer.toString();
    }

    /* renamed from: i */
    public static String m30888i(Object[] objArr, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (i11 > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(objArr[i11]);
        }
        return stringBuffer.toString();
    }
}
