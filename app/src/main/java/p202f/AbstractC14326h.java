package p202f;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.taobao.orange.OConstant;
import java.net.URLEncoder;
import p235g0.AbstractC14661b;

/* renamed from: f.h */
/* loaded from: classes.dex */
public abstract class AbstractC14326h {

    /* renamed from: a */
    public static boolean f42396a = false;

    /* renamed from: b */
    public static boolean f42397b = false;

    /* renamed from: c */
    public static String f42398c;

    /* renamed from: a */
    public static synchronized boolean m50535a() {
        int i11;
        if (f42396a) {
            return f42397b;
        }
        f42396a = true;
        String strM50507a = C14319a.m50505e().m50507a();
        if (strM50507a == null) {
            f42397b = false;
            f42396a = false;
            return false;
        }
        char[] charArray = strM50507a.toCharArray();
        while (i11 < charArray.length) {
            char c11 = charArray[i11];
            i11 = (c11 >= '0' && c11 <= '9') ? i11 + 1 : 0;
            f42397b = false;
            return false;
        }
        f42397b = true;
        return true;
    }

    /* renamed from: b */
    public static synchronized String m50536b() {
        if (f42398c == null) {
            try {
                String strEncode = URLEncoder.encode(C14319a.m50505e().m50509c(), OConstant.UTF_8);
                f42398c = strEncode;
                strEncode.replace("-", "%2D");
            } catch (Exception unused) {
            }
        }
        return f42398c;
    }

    /* renamed from: c */
    public static String m50537c() {
        try {
            String cookie = CookieManager.getInstance().getCookie("h5." + C14319a.f42264v.getValue() + ".taobao.com");
            if (TextUtils.isEmpty(cookie)) {
                return null;
            }
            int iIndexOf = cookie.indexOf("abt=");
            char cCharAt = iIndexOf == -1 ? 'a' : cookie.charAt(iIndexOf + 4);
            if ('a' > cCharAt || cCharAt > 'z') {
                return null;
            }
            String strValueOf = String.valueOf(cCharAt);
            if (!strValueOf.equals(AbstractC14661b.m51680j("wv_main_config", "abt", ""))) {
                AbstractC14661b.m51683m("wv_main_config", "abt", strValueOf);
            }
            return strValueOf;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static boolean m50538d(String str, String str2) {
        Long lValueOf;
        String str3;
        if (str.contains(".")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit != null && strArrSplit.length >= 2) {
                lValueOf = Long.valueOf(Long.parseLong(strArrSplit[0]));
                str3 = strArrSplit[1];
            }
            return false;
        }
        lValueOf = Long.valueOf(Long.parseLong(str));
        str3 = null;
        String[] strArrSplit2 = AbstractC14661b.m51680j("wv_main_config", str2, "0").split("\\.");
        if (lValueOf.longValue() > Long.parseLong(strArrSplit2[0])) {
            return true;
        }
        if (lValueOf.longValue() == Long.parseLong(strArrSplit2[0])) {
            if (str3 != null) {
                if ((strArrSplit2.length > 1 && !str3.equals(strArrSplit2[1])) || strArrSplit2.length < 2) {
                    return true;
                }
            } else if (strArrSplit2.length > 1) {
                return true;
            }
        }
        return false;
    }
}
