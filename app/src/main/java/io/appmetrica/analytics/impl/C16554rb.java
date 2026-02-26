package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.rb */
/* loaded from: classes6.dex */
public final class C16554rb {

    /* renamed from: a */
    public final C16246f3 f48471a;

    /* renamed from: b */
    public final C16470o2 f48472b;

    /* renamed from: c */
    public final ArrayList f48473c;

    public C16554rb(C16246f3 c16246f3, C16470o2 c16470o2) {
        ArrayList arrayList = new ArrayList();
        this.f48473c = arrayList;
        this.f48471a = c16246f3;
        arrayList.add(c16246f3);
        this.f48472b = c16470o2;
        arrayList.add(c16470o2);
    }

    /* renamed from: a */
    public final synchronized void m55311a() {
        Iterator it = this.f48473c.iterator();
        while (it.hasNext()) {
            ((InterfaceC15529Bj) it.next()).onCreate();
        }
    }

    /* renamed from: a */
    public final synchronized void m55312a(C16253fa c16253fa) {
        this.f48473c.add(c16253fa);
    }
}
