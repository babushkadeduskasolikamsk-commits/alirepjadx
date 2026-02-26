package p234g;

import java.util.HashMap;
import java.util.Map;

/* renamed from: g.a */
/* loaded from: classes3.dex */
public class C14657a {

    /* renamed from: a */
    public Map f43525a = new HashMap();

    /* renamed from: b */
    public Map f43526b = new HashMap();

    /* renamed from: c */
    public boolean f43527c = false;

    /* renamed from: a */
    public void m51657a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.f43526b.put(str, str2);
    }

    /* renamed from: b */
    public void m51658b(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            m51657a((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* renamed from: c */
    public void m51659c(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.f43525a.put(str, str2);
    }

    /* renamed from: d */
    public void m51660d(boolean z11) {
        this.f43527c = z11;
    }
}
