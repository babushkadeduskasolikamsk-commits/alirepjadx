package com.aliexpress.common.util;

import android.taobao.windvane.jsbridge.utils.WVUtils;

/* renamed from: com.aliexpress.common.util.l */
/* loaded from: classes4.dex */
public abstract class AbstractC7870l {
    /* renamed from: a */
    public static String m29456a(String str, String str2, String str3) {
        return m29457b(str, str2, str3, false);
    }

    /* renamed from: b */
    public static String m29457b(String str, String str2, String str3, boolean z11) {
        StringBuffer stringBuffer = new StringBuffer(str);
        if (stringBuffer.toString().indexOf(WVUtils.URL_DATA_CHAR) == -1) {
            stringBuffer.append(WVUtils.URL_DATA_CHAR);
        }
        int iIndexOf = stringBuffer.toString().indexOf(str2);
        int iIndexOf2 = stringBuffer.toString().indexOf(WVUtils.URL_DATA_CHAR);
        if (iIndexOf == -1 || iIndexOf < iIndexOf2) {
            if (!stringBuffer.toString().endsWith(WVUtils.URL_DATA_CHAR) && !stringBuffer.toString().endsWith("&")) {
                stringBuffer.append("&");
            }
            stringBuffer.append(str2);
            stringBuffer.append("=");
            stringBuffer.append(str3);
        } else if (z11) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str2);
            stringBuffer2.append("=");
            stringBuffer2.append(str3);
            String strSubstring = stringBuffer.substring(iIndexOf);
            int iIndexOf3 = strSubstring.indexOf("&");
            stringBuffer.replace(iIndexOf, (iIndexOf3 == -1 ? strSubstring.length() : strSubstring.substring(0, iIndexOf3).length()) + iIndexOf, stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m29458c(String str) {
        return str.contains(WVUtils.URL_DATA_CHAR) ? str.substring(0, str.indexOf(WVUtils.URL_DATA_CHAR)) : str;
    }
}
