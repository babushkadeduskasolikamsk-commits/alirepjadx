package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.oc */
/* loaded from: classes6.dex */
public class C16480oc {

    /* renamed from: a */
    public final Map f48296a;

    /* renamed from: b */
    public final Object f48297b;

    public C16480oc(Object obj) {
        this(new HashMap(), obj);
    }

    /* renamed from: a */
    public final void m55209a(Object obj, Object obj2) {
        this.f48296a.put(obj, obj2);
    }

    public C16480oc(HashMap map, Object obj) {
        this.f48296a = map;
        this.f48297b = obj;
    }

    /* renamed from: a */
    public final Object m55208a(Object obj) {
        Object obj2 = this.f48296a.get(obj);
        return obj2 == null ? this.f48297b : obj2;
    }
}
