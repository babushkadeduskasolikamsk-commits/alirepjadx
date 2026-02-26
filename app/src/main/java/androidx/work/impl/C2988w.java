package androidx.work.impl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p667v4.AbstractC22390x;
import p667v4.C22379m;
import p667v4.C22387u;

/* renamed from: androidx.work.impl.w */
/* loaded from: classes.dex */
public final class C2988w {

    /* renamed from: a */
    public final Object f10853a = new Object();

    /* renamed from: b */
    public final Map f10854b = new LinkedHashMap();

    /* renamed from: a */
    public final boolean m14015a(C22379m id2) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.f10853a) {
            zContainsKey = this.f10854b.containsKey(id2);
        }
        return zContainsKey;
    }

    /* renamed from: b */
    public final C2987v m14016b(C22379m id2) {
        C2987v c2987v;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.f10853a) {
            c2987v = (C2987v) this.f10854b.remove(id2);
        }
        return c2987v;
    }

    /* renamed from: c */
    public final List m14017c(String workSpecId) {
        List list;
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        synchronized (this.f10853a) {
            try {
                Map map = this.f10854b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (Intrinsics.areEqual(((C22379m) entry.getKey()).m71324b(), workSpecId)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    this.f10854b.remove((C22379m) it.next());
                }
                list = CollectionsKt.toList(linkedHashMap.values());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return list;
    }

    /* renamed from: d */
    public final C2987v m14018d(C22379m id2) {
        C2987v c2987v;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.f10853a) {
            try {
                Map map = this.f10854b;
                Object c2987v2 = map.get(id2);
                if (c2987v2 == null) {
                    c2987v2 = new C2987v(id2);
                    map.put(id2, c2987v2);
                }
                c2987v = (C2987v) c2987v2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2987v;
    }

    /* renamed from: e */
    public final C2987v m14019e(C22387u spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return m14018d(AbstractC22390x.m71375a(spec));
    }
}
