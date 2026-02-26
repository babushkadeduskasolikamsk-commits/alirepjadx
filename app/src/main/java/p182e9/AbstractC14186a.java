package p182e9;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import p326j9.AbstractC17461k;

/* renamed from: e9.a */
/* loaded from: classes4.dex */
public abstract class AbstractC14186a {

    /* renamed from: a */
    public static Pattern f41926a = Pattern.compile("(\\|\\||[\t\r\n]|\u0001|\u0000)+");

    /* renamed from: a */
    public static String m50160a(String str) {
        return m50161b(str);
    }

    /* renamed from: b */
    public static String m50161b(String str) {
        return (str == null || "".equals(str)) ? str : f41926a.matcher(str).replaceAll("");
    }

    /* renamed from: c */
    public static Map m50162c(Map map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        Iterator it = map.keySet().iterator();
        if (it != null) {
            while (it.hasNext()) {
                try {
                    String str = (String) it.next();
                    if (str != null) {
                        map2.put(str, m50160a((String) map.get(str)));
                    }
                } catch (Throwable th2) {
                    AbstractC17461k.m57051h("[_checkMapFields]", th2, new Object[0]);
                }
            }
        }
        return map2;
    }
}
