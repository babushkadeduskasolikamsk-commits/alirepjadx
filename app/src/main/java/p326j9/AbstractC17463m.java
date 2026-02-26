package p326j9;

import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import p252h.AbstractC14982b;

/* renamed from: j9.m */
/* loaded from: classes.dex */
public abstract class AbstractC17463m {
    /* renamed from: a */
    public static Map m57067a(Map map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        if (map == null || map.size() <= 0 || (r1 = map.keySet().iterator()) == null) {
            return null;
        }
        for (String str : map.keySet()) {
            String strM57095c = AbstractC17472v.m57095c(map.get(str));
            if (str != null) {
                map2.put(str, strM57095c);
            }
        }
        return map2;
    }

    /* renamed from: b */
    public static Map m57068b(Properties properties) {
        if (properties == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (Object obj : properties.keySet()) {
            if (obj instanceof String) {
                String strM57095c = AbstractC17472v.m57095c(obj);
                String strM57095c2 = AbstractC17472v.m57095c(properties.get(obj));
                if (!AbstractC17472v.m57098f(strM57095c) && !AbstractC17472v.m57098f(strM57095c2)) {
                    map.put(strM57095c, strM57095c2);
                }
            }
        }
        return map;
    }

    /* renamed from: c */
    public static Map m57069c(Map map) {
        if (map == null) {
            return map;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (AbstractC14982b.m52392a(str)) {
                String str2 = (String) map.get(str);
                if (!AbstractC17472v.m57098f(str) && !AbstractC17472v.m57098f(str2)) {
                    try {
                        map2.put(URLEncoder.encode(str, Constants.ENCODING), URLEncoder.encode(str2, Constants.ENCODING));
                    } catch (UnsupportedEncodingException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        return map2;
    }
}
