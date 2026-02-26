package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.q */
/* loaded from: classes5.dex */
public final class C9481q extends AbstractC9379k implements InterfaceC9430n {

    /* renamed from: c */
    public final List f29267c;

    /* renamed from: d */
    public final List f29268d;

    /* renamed from: e */
    public C9486q4 f29269e;

    public C9481q(C9481q c9481q) {
        super(c9481q.f29136a);
        ArrayList arrayList = new ArrayList(c9481q.f29267c.size());
        this.f29267c = arrayList;
        arrayList.addAll(c9481q.f29267c);
        ArrayList arrayList2 = new ArrayList(c9481q.f29268d.size());
        this.f29268d = arrayList2;
        arrayList2.addAll(c9481q.f29268d);
        this.f29269e = c9481q.f29269e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9379k
    /* renamed from: a */
    public final InterfaceC9498r mo34726a(C9486q4 c9486q4, List list) {
        C9486q4 c9486q4M35422c = this.f29269e.m35422c();
        int i11 = 0;
        while (true) {
            List list2 = this.f29267c;
            if (i11 >= list2.size()) {
                break;
            }
            if (i11 < list.size()) {
                c9486q4M35422c.m35425f((String) list2.get(i11), c9486q4.m35420a((InterfaceC9498r) list.get(i11)));
            } else {
                c9486q4M35422c.m35425f((String) list2.get(i11), InterfaceC9498r.f29284U);
            }
            i11++;
        }
        for (InterfaceC9498r interfaceC9498r : this.f29268d) {
            InterfaceC9498r interfaceC9498rM35420a = c9486q4M35422c.m35420a(interfaceC9498r);
            if (interfaceC9498rM35420a instanceof C9515s) {
                interfaceC9498rM35420a = c9486q4M35422c.m35420a(interfaceC9498r);
            }
            if (interfaceC9498rM35420a instanceof C9329h) {
                return ((C9329h) interfaceC9498rM35420a).m34970a();
            }
        }
        return InterfaceC9498r.f29284U;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9379k, com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: k */
    public final InterfaceC9498r mo34919k() {
        return new C9481q(this);
    }

    public C9481q(String str, List list, List list2, C9486q4 c9486q4) {
        super(str);
        this.f29267c = new ArrayList();
        this.f29269e = c9486q4;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f29267c.add(((InterfaceC9498r) it.next()).mo34914c());
            }
        }
        this.f29268d = new ArrayList(list2);
    }
}
