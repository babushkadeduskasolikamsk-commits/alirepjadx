package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.BiFunction;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: io.appmetrica.analytics.impl.Cm */
/* loaded from: classes6.dex */
public final class C15557Cm {

    /* renamed from: a */
    public final InterfaceC15532Bm f45974a;

    /* renamed from: b */
    public final BiFunction f45975b;

    /* renamed from: c */
    public final InterfaceC16059Xe f45976c;

    public C15557Cm() {
        this(new C16765zm(), new C16228ea(), C16647v4.m55487h().m55497j());
    }

    /* renamed from: a */
    public final ArrayList m53722a(Thread thread, Thread thread2) {
        Map<Thread, StackTraceElement[]> allStackTraces;
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new C15507Am());
        try {
            ((C16765zm) this.f45974a).getClass();
            allStackTraces = Thread.getAllStackTraces();
        } catch (SecurityException unused) {
            allStackTraces = null;
        }
        if (allStackTraces != null) {
            treeMap.putAll(allStackTraces);
        }
        if (thread2 != null) {
            treeMap.remove(thread2);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread3 = (Thread) entry.getKey();
            if (thread3 != thread && thread3 != thread2) {
                arrayList.add(this.f45975b.apply(thread3, (StackTraceElement[]) entry.getValue()));
            }
        }
        return arrayList;
    }

    public C15557Cm(C16765zm c16765zm, C16228ea c16228ea, C15936Sb c15936Sb) {
        this.f45974a = c16765zm;
        this.f45975b = c16228ea;
        this.f45976c = c15936Sb;
    }
}
