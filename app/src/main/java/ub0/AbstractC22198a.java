package ub0;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.taobao.orange.OConstant;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import ya0.AbstractC23171c;

/* renamed from: ub0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC22198a {
    /* renamed from: a */
    public static String m70721a(Map map, String str) {
        if (map == null) {
            return null;
        }
        if (AbstractC23171c.m73456c(str)) {
            str = OConstant.UTF_8;
        }
        StringBuilder sb2 = new StringBuilder(64);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            try {
                String strEncode = entry.getKey() != null ? URLEncoder.encode((String) entry.getKey(), str) : null;
                String strEncode2 = entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), str) : null;
                sb2.append(strEncode);
                sb2.append("=");
                sb2.append((Object) strEncode2);
                if (it.hasNext()) {
                    sb2.append("&");
                }
            } catch (Throwable th2) {
                TBSdkLog.m61546d("mtopsdk.NetworkConverterUtils", "[createParamQueryStr]getQueryStr error ---" + th2.toString());
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static URL m70722b(String str, Map map) {
        if (AbstractC23171c.m73456c(str)) {
            TBSdkLog.m61546d("mtopsdk.NetworkConverterUtils", "[initUrl]baseUrl is blank,initUrl error");
            return null;
        }
        try {
            StringBuilder sb2 = new StringBuilder(str);
            if (map != null) {
                String strM70721a = m70721a(map, OConstant.UTF_8);
                if (AbstractC23171c.m73458e(strM70721a) && !str.contains(WVUtils.URL_DATA_CHAR)) {
                    sb2.append(WVUtils.URL_DATA_CHAR);
                    sb2.append(strM70721a);
                }
            }
            return new URL(sb2.toString());
        } catch (Exception e11) {
            TBSdkLog.m61549g("mtopsdk.NetworkConverterUtils", "[initUrl] build fullUrl error", e11);
            return null;
        }
    }
}
