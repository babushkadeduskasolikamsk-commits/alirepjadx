package p601s5;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p383l5.C18868c;

/* renamed from: s5.e */
/* loaded from: classes3.dex */
public abstract class AbstractC21432e {
    /* renamed from: a */
    public static boolean m68803a(C18868c c18868c, int i11) {
        return c18868c.m60619r() && i11 >= 300 && i11 < 400 && i11 != 304 && c18868c.m60614m() < 10;
    }

    /* renamed from: b */
    public static Map m68804b(Map map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            map2.put(entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        return map2;
    }

    /* renamed from: c */
    public static List m68805c(Map map, String str) {
        if (map != null && !map.isEmpty() && !TextUtils.isEmpty(str)) {
            for (Map.Entry entry : map.entrySet()) {
                if (str.equalsIgnoreCase((String) entry.getKey())) {
                    return (List) entry.getValue();
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public static String m68806d(Map map, String str) {
        List listM68805c = m68805c(map, str);
        if (listM68805c == null || listM68805c.isEmpty()) {
            return null;
        }
        return (String) listM68805c.get(0);
    }

    /* renamed from: e */
    public static int m68807e(Map map) {
        try {
            return Integer.parseInt(m68806d(map, "Content-Length"));
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: f */
    public static long m68808f(Map map) {
        try {
            List list = (List) map.get("s-rt");
            if (list == null || list.isEmpty()) {
                return 0L;
            }
            return Long.parseLong((String) list.get(0));
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* renamed from: g */
    public static int m68809g(Map map) {
        try {
            List list = (List) map.get(":status");
            if (list != null && !list.isEmpty()) {
                return Integer.parseInt((String) list.get(0));
            }
        } catch (NumberFormatException unused) {
        }
        return 0;
    }

    /* renamed from: h */
    public static void m68810h(Map map, String str) {
        if (str == null) {
            return;
        }
        Iterator it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            } else if (str.equalsIgnoreCase((String) it.next())) {
                break;
            }
        }
        if (str != null) {
            map.remove(str);
        }
    }

    /* renamed from: i */
    public static String m68811i(String str) {
        int iLastIndexOf;
        int iLastIndexOf2;
        if (str == null) {
            return null;
        }
        try {
            int length = str.length();
            if (length > 1 && (iLastIndexOf = str.lastIndexOf(47)) != -1 && iLastIndexOf != length - 1 && (iLastIndexOf2 = str.lastIndexOf(46)) != -1 && iLastIndexOf2 > iLastIndexOf) {
                return str.substring(iLastIndexOf2 + 1, length);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
