package b60;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.TreeMap;

/* renamed from: b60.f */
/* loaded from: classes5.dex */
public abstract class AbstractC3309f {
    /* renamed from: a */
    public static TreeMap m14981a(String str, boolean z11) {
        TreeMap treeMap = new TreeMap();
        if (str != null) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    if (z11) {
                        treeMap.put(m14984d(strArrSplit[0]), m14984d(strArrSplit[1]));
                    } else {
                        treeMap.put(strArrSplit[0], strArrSplit[1]);
                    }
                } else if (!TextUtils.isEmpty(strArrSplit[0])) {
                    if (z11) {
                        treeMap.put(m14984d(strArrSplit[0]), "");
                    } else {
                        treeMap.put(strArrSplit[0], "");
                    }
                }
            }
        }
        return treeMap;
    }

    /* renamed from: b */
    public static TreeMap m14982b(URI uri, boolean z11) {
        return m14981a(uri.getRawQuery(), z11);
    }

    /* renamed from: c */
    public static String m14983c(String str) {
        int i11;
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        String strM14985e = m14985e(str);
        int length = strM14985e.length();
        int i12 = 0;
        while (i12 < length) {
            char cCharAt = strM14985e.charAt(i12);
            if (cCharAt == '*') {
                sb2.append("%2A");
            } else if (cCharAt == '+') {
                sb2.append("%20");
            } else if (cCharAt == '%' && (i11 = i12 + 2) < length && strM14985e.charAt(i12 + 1) == '7' && strM14985e.charAt(i11) == 'E') {
                sb2.append('~');
                i12 = i11;
            } else {
                sb2.append(cCharAt);
            }
            i12++;
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static String m14984d(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException(e11.getMessage(), e11);
        }
    }

    /* renamed from: e */
    public static String m14985e(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF8");
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException(e11.getMessage(), e11);
        }
    }
}
