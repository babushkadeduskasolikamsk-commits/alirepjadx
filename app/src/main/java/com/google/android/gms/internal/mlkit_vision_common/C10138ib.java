package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.ib */
/* loaded from: classes5.dex */
public final class C10138ib implements InterfaceC10099fb {

    /* renamed from: a */
    public final List f30674a;

    public C10138ib(Context context, AbstractC10125hb abstractC10125hb) {
        ArrayList arrayList = new ArrayList();
        this.f30674a = arrayList;
        if (abstractC10125hb.mo36524c()) {
            arrayList.add(new C10268sb(context, abstractC10125hb));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.InterfaceC10099fb
    /* renamed from: a */
    public final void mo36545a(InterfaceC10086eb interfaceC10086eb) {
        Iterator it = this.f30674a.iterator();
        while (it.hasNext()) {
            ((InterfaceC10099fb) it.next()).mo36545a(interfaceC10086eb);
        }
    }
}
