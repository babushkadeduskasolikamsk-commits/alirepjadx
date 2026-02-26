package p235g0;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.taobao.windvane.util.MimeTypeEnum;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: g0.n */
/* loaded from: classes.dex */
public abstract class AbstractC14673n {

    /* renamed from: a */
    public static Map f43550a = new HashMap();

    static {
        for (MimeTypeEnum mimeTypeEnum : MimeTypeEnum.values()) {
            f43550a.put(mimeTypeEnum.getSuffix(), mimeTypeEnum.getMimeType());
        }
    }

    /* renamed from: a */
    public static String m51745a(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll("^((?i)https:)?//", "http://");
    }

    /* renamed from: b */
    public static String m51746b(String str) {
        String str2 = (String) f43550a.get(m51749e(str));
        return str2 == null ? "" : str2;
    }

    /* renamed from: c */
    public static String m51747c(String str) {
        if (str.contains("??")) {
            str = str.replaceFirst("\\?\\?", "");
        }
        return m51746b(str);
    }

    /* renamed from: d */
    public static int m51748d(String str) {
        int iIndexOf;
        int length = str.length();
        int i11 = 0;
        while (true) {
            iIndexOf = str.indexOf(WVUtils.URL_DATA_CHAR, i11);
            if (iIndexOf == -1) {
                return -1;
            }
            int i12 = iIndexOf + 1;
            if (i12 >= length || str.charAt(i12) != '?') {
                break;
            }
            i11 = iIndexOf + 2;
        }
        return iIndexOf;
    }

    /* renamed from: e */
    public static String m51749e(String str) {
        String path;
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (path = Uri.parse(str).getPath()) == null || (iLastIndexOf = path.lastIndexOf(".")) == -1) ? "" : path.substring(iLastIndexOf + 1);
    }

    /* renamed from: f */
    public static boolean m51750f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().startsWith("http://") || str.toLowerCase().startsWith("https://");
    }

    /* renamed from: g */
    public static boolean m51751g(String str) {
        String path;
        if (!TextUtils.isEmpty(str) && !str.contains("??") && (path = Uri.parse(str).getPath()) != null) {
            if (path.endsWith("." + MimeTypeEnum.HTM.getSuffix())) {
                return true;
            }
            if (path.endsWith("." + MimeTypeEnum.HTML.getSuffix()) || TextUtils.isEmpty(path) || "/".equals(path)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public static String[] m51752h(String str) {
        String strM51754j = m51754j(str);
        int iIndexOf = strM51754j.indexOf("??");
        if (-1 == iIndexOf) {
            return null;
        }
        return strM51754j.substring(iIndexOf + 2).split("\\,");
    }

    /* renamed from: i */
    public static String m51753i(String str) {
        return (TextUtils.isEmpty(str) || str.indexOf("#") == -1) ? str : str.substring(0, str.indexOf("#"));
    }

    /* renamed from: j */
    public static String m51754j(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int iM51748d = m51748d(str);
        return iM51748d != -1 ? str.substring(0, iM51748d) : str.indexOf("#") > 0 ? str.substring(0, str.indexOf("#")) : str;
    }

    /* renamed from: k */
    public static String m51755k(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strReplace = str.startsWith("http:") ? str.replace("http:", "") : null;
        if (str.startsWith("https:")) {
            strReplace = str.replace("https:", "");
        }
        return TextUtils.isEmpty(strReplace) ? str : strReplace;
    }
}
