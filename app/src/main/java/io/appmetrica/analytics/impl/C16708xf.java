package io.appmetrica.analytics.impl;

import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.xf */
/* loaded from: classes6.dex */
public final class C16708xf implements InterfaceC16608tf {

    /* renamed from: a */
    public final /* synthetic */ C15525Bf f48863a;

    public C16708xf(C15525Bf c15525Bf) {
        this.f48863a = c15525Bf;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16608tf
    @WorkerThread
    /* renamed from: a */
    public final void mo55445a() {
        C15525Bf c15525Bf = this.f48863a;
        ArrayList arrayList = c15525Bf.f45928g;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C15797Mf c15797Mf = (C15797Mf) next;
            c15525Bf.f45924c.getClass();
            String str = c15797Mf != null ? c15797Mf.f46517a : null;
            if (!(str == null || str.length() == 0)) {
                arrayList2.add(next);
            }
        }
        c15525Bf.m53684a(c15525Bf.f45924c.m54351a(CollectionsKt.filterNotNull(arrayList2)));
    }
}
