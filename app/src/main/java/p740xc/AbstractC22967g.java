package p740xc;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.adjust.sdk.Constants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: xc.g */
/* loaded from: classes4.dex */
public abstract class AbstractC22967g {
    /* renamed from: a */
    public static String m72810a(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (str.charAt(iIndexOf + 1) == '/' && str.charAt(iIndexOf + 2) == '/') {
            return str;
        }
        return WVUtils.URL_SEPARATOR + str;
    }

    /* renamed from: b */
    public static URI m72811b(String str, String str2, int i11, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder();
        if (str2 != null) {
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            } else {
                sb2.append(WVUtils.URL_SEPARATOR);
            }
            sb2.append(str2);
            if (i11 > 0) {
                sb2.append(':');
                sb2.append(i11);
            }
        }
        if (str3 == null || !str3.startsWith("/")) {
            sb2.append('/');
        }
        if (str3 != null) {
            sb2.append(str3);
        }
        if (str4 != null) {
            sb2.append('?');
            sb2.append(str4);
        }
        if (str5 != null) {
            sb2.append('#');
            sb2.append(str5);
        }
        return new URI(sb2.toString());
    }

    /* renamed from: c */
    public static String m72812c(String str, String str2) {
        if (str2 == null) {
            str2 = Constants.ENCODING;
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: d */
    public static String m72813d(Map map, String str) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String strM72812c = m72812c((String) entry.getKey(), str);
            String str2 = (String) entry.getValue();
            String strM72812c2 = str2 != null ? m72812c(str2, str) : "";
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(strM72812c);
            sb2.append("=");
            sb2.append(strM72812c2);
        }
        return sb2.toString();
    }

    /* renamed from: e */
    public static LinkedHashMap m72814e(Uri uri) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : queryParameterNames) {
            linkedHashMap.put(str, uri.getQueryParameter(str));
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public static LinkedHashMap m72815f(LinkedHashMap linkedHashMap, Uri uri) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (linkedHashMap != null) {
            linkedHashMap2.putAll(linkedHashMap);
        }
        LinkedHashMap linkedHashMapM72814e = m72814e(uri);
        if (linkedHashMapM72814e != null && !linkedHashMapM72814e.isEmpty()) {
            linkedHashMap2.putAll(linkedHashMapM72814e);
        }
        return linkedHashMap2;
    }

    /* renamed from: g */
    public static Uri m72816g(String str) {
        return m72817h(str, true);
    }

    /* renamed from: h */
    public static Uri m72817h(String str, boolean z11) {
        if (z11) {
            try {
                str = m72810a(str);
            } catch (Exception unused) {
                return null;
            }
        }
        return Uri.parse(str);
    }
}
