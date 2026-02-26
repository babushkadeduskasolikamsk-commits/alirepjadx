package n20;

import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: n20.n */
/* loaded from: classes5.dex */
public abstract class AbstractC19356n {

    /* renamed from: a */
    public static final Set f56751a = new HashSet(Arrays.asList("app_update", "review"));

    /* renamed from: b */
    public static final Set f56752b = new HashSet(Arrays.asList("native", PluginErrorDetails.Platform.UNITY));

    /* renamed from: c */
    public static final Map f56753c = new HashMap();

    /* renamed from: d */
    public static final C19358p f56754d = new C19358p("PlayCoreVersion");

    /* renamed from: a */
    public static synchronized Map m62094a(String str) {
        Map map;
        try {
            map = f56753c;
            if (!map.containsKey("app_update")) {
                HashMap map2 = new HashMap();
                map2.put("java", 11004);
                map.put("app_update", map2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Map) map.get("app_update");
    }
}
