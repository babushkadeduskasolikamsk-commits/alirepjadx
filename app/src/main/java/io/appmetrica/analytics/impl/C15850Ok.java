package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.Ok */
/* loaded from: classes6.dex */
public final class C15850Ok implements InterfaceC16464nl {

    /* renamed from: a */
    public final /* synthetic */ C15898Qk f46644a;

    public C15850Ok(C15898Qk c15898Qk) {
        this.f46644a = c15898Qk;
    }

    /* renamed from: a */
    public final void m54131a(String str, EnumC15945Sk enumC15945Sk, C16539ql c16539ql) {
        ArrayList arrayList;
        synchronized (this.f46644a.f46745b) {
            try {
                Collection collection = (Collection) this.f46644a.f46744a.f47904a.get(str);
                arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC16113Zk) it.next()).mo53885a(enumC15945Sk, c16539ql);
        }
    }
}
