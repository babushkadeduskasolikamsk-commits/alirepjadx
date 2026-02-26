package com.alibaba.aliexpress.gundam.ocean.netscene;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p035b7.C3316g;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.netscene.h */
/* loaded from: classes.dex */
public class C4080h implements InterfaceC4079g {

    /* renamed from: a */
    public CopyOnWriteArrayList f13903a;

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.netscene.h$a */
    public static class a {

        /* renamed from: a */
        public static final C4080h f13904a = new C4080h();
    }

    /* renamed from: e */
    public static C4080h m17142e() {
        return a.f13904a;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.InterfaceC4079g
    /* renamed from: a */
    public boolean mo17139a(AbstractC4077e abstractC4077e) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f13903a;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (((InterfaceC4079g) it.next()).mo17139a(abstractC4077e)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.InterfaceC4079g
    /* renamed from: b */
    public boolean mo17140b(AbstractC4077e abstractC4077e, C3316g c3316g) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f13903a;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (((InterfaceC4079g) it.next()).mo17140b(abstractC4077e, c3316g)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.InterfaceC4079g
    /* renamed from: c */
    public boolean mo17141c(AbstractC4077e abstractC4077e, Object obj) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f13903a;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (((InterfaceC4079g) it.next()).mo17141c(abstractC4077e, obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public void m17143d(InterfaceC4079g interfaceC4079g) {
        if (this.f13903a == null) {
            this.f13903a = new CopyOnWriteArrayList();
        }
        this.f13903a.add(interfaceC4079g);
    }
}
