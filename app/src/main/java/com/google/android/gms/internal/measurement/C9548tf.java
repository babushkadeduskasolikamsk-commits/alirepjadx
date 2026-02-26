package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.tf */
/* loaded from: classes5.dex */
public final class C9548tf {

    /* renamed from: a */
    public final TreeMap f29333a = new TreeMap();

    /* renamed from: b */
    public final TreeMap f29334b = new TreeMap();

    /* renamed from: c */
    public static final int m35611c(C9486q4 c9486q4, C9481q c9481q, InterfaceC9498r interfaceC9498r) {
        InterfaceC9498r interfaceC9498rMo34726a = c9481q.mo34726a(c9486q4, Collections.singletonList(interfaceC9498r));
        if (interfaceC9498rMo34726a instanceof C9362j) {
            return AbstractC9504r5.m35517g(interfaceC9498rMo34726a.mo34915d().doubleValue());
        }
        return -1;
    }

    /* renamed from: a */
    public final void m35612a(String str, int i11, C9481q c9481q, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f29334b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f29333a;
        }
        if (treeMap.containsKey(Integer.valueOf(i11))) {
            i11 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i11), c9481q);
    }

    /* renamed from: b */
    public final void m35613b(C9486q4 c9486q4, C9244c c9244c) {
        C9491q9 c9491q9 = new C9491q9(c9244c);
        TreeMap treeMap = this.f29333a;
        for (Integer num : treeMap.keySet()) {
            C9227b c9227bClone = c9244c.m34794c().clone();
            int iM35611c = m35611c(c9486q4, (C9481q) treeMap.get(num), c9491q9);
            if (iM35611c == 2 || iM35611c == -1) {
                c9244c.m34795d(c9227bClone);
            }
        }
        TreeMap treeMap2 = this.f29334b;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            m35611c(c9486q4, (C9481q) treeMap2.get((Integer) it.next()), c9491q9);
        }
    }
}
