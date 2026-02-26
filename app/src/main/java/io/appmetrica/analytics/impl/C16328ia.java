package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.ia */
/* loaded from: classes6.dex */
public final class C16328ia {

    /* renamed from: a */
    public final HashMap f47904a;

    /* renamed from: b */
    public final boolean f47905b;

    public C16328ia() {
        this(false);
    }

    /* renamed from: a */
    public final void m54956a(Object obj, Object obj2) {
        Collection collection = (Collection) this.f47904a.get(obj);
        ArrayList arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
        arrayList.add(obj2);
    }

    public final String toString() {
        return this.f47904a.toString();
    }

    public C16328ia(boolean z11) {
        this.f47904a = new HashMap();
        this.f47905b = z11;
    }
}
