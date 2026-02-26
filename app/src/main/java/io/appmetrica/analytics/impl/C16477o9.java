package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.appmetrica.analytics.impl.o9 */
/* loaded from: classes6.dex */
public final class C16477o9 {

    /* renamed from: a */
    public final List f48290a;

    /* renamed from: b */
    public final InterfaceC16552r9 f48291b;

    /* renamed from: c */
    public final AtomicBoolean f48292c = new AtomicBoolean(true);

    public C16477o9(ArrayList arrayList, InterfaceC16552r9 interfaceC16552r9) {
        this.f48290a = arrayList;
        this.f48291b = interfaceC16552r9;
    }

    /* renamed from: a */
    public final void m55205a() {
        C16348j5 c16348j5 = (C16348j5) this.f48291b;
        synchronized (c16348j5) {
            c16348j5.f47956e.m55402b();
        }
    }

    /* renamed from: b */
    public final void m55206b() {
        if (this.f48292c.get()) {
            if (this.f48290a.isEmpty()) {
                C16348j5 c16348j5 = (C16348j5) this.f48291b;
                synchronized (c16348j5) {
                    c16348j5.f47956e.m55402b();
                }
                return;
            }
            Iterator it = this.f48290a.iterator();
            boolean zMo53661a = false;
            while (it.hasNext()) {
                zMo53661a |= ((InterfaceC15518B8) it.next()).mo53661a();
            }
            if (zMo53661a) {
                m55205a();
            }
        }
    }
}
