package ya0;

import java.util.List;
import java.util.Map;

/* renamed from: ya0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC23169a {
    /* renamed from: a */
    public static List m73451a(Map map, String str) {
        if (map != null && !map.isEmpty() && !AbstractC23171c.m73456c(str)) {
            for (Map.Entry entry : map.entrySet()) {
                if (str.equalsIgnoreCase((String) entry.getKey())) {
                    return (List) entry.getValue();
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m73452b(Map map, String str) {
        List listM73451a = m73451a(map, str);
        if (listM73451a == null || listM73451a.isEmpty()) {
            return null;
        }
        return (String) listM73451a.get(0);
    }
}
