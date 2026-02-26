package com.aliexpress.aer.core.mixer.p074ab.storage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.ab.storage.e */
/* loaded from: classes.dex */
public abstract class AbstractC4950e implements InterfaceC4948c {

    /* renamed from: a */
    public final Set f17516a = new LinkedHashSet();

    @Override // com.aliexpress.aer.core.mixer.p074ab.storage.InterfaceC4948c
    /* renamed from: b */
    public void mo20489b(InterfaceC4949d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f17516a.add(listener);
    }

    /* renamed from: e */
    public final void m20493e(Set updateKeys) {
        Intrinsics.checkNotNullParameter(updateKeys, "updateKeys");
        if (updateKeys.isEmpty()) {
            return;
        }
        Iterator it = this.f17516a.iterator();
        while (it.hasNext()) {
            ((InterfaceC4949d) it.next()).mo20490a(updateKeys);
        }
    }
}
