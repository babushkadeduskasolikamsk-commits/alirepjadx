package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.mlkit_common.ic */
/* loaded from: classes5.dex */
public final class C9778ic implements InterfaceC9733fc {

    /* renamed from: a */
    public final List f29874a;

    public C9778ic(Context context, AbstractC9763hc abstractC9763hc) {
        ArrayList arrayList = new ArrayList();
        this.f29874a = arrayList;
        if (abstractC9763hc.mo36254c()) {
            arrayList.add(new C9963vc(context, abstractC9763hc));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC9733fc
    /* renamed from: a */
    public final void mo36338a(InterfaceC9718ec interfaceC9718ec) {
        Iterator it = this.f29874a.iterator();
        while (it.hasNext()) {
            ((InterfaceC9733fc) it.next()).mo36338a(interfaceC9718ec);
        }
    }
}
