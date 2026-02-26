package t20;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: t20.c0 */
/* loaded from: classes5.dex */
public final class C21683c0 {

    /* renamed from: a */
    public final Map f64060a = new HashMap();

    /* renamed from: a */
    public final C21683c0 m69489a(String str, String str2, String str3) {
        if (!this.f64060a.containsKey(str2)) {
            this.f64060a.put(str2, new HashMap());
        }
        ((Map) this.f64060a.get(str2)).put(str, str3);
        return this;
    }

    /* renamed from: b */
    public final C21687e0 m69490b() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f64060a.entrySet()) {
            map.put((String) entry.getKey(), Collections.unmodifiableMap(new HashMap((Map) entry.getValue())));
        }
        return new C21687e0(Collections.unmodifiableMap(map), null);
    }
}
