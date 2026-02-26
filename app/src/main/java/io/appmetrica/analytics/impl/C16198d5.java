package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: io.appmetrica.analytics.impl.d5 */
/* loaded from: classes6.dex */
public final class C16198d5 {

    /* renamed from: a */
    public final CopyOnWriteArrayList f47510a = new CopyOnWriteArrayList();

    /* renamed from: a */
    public final void m54688a(@NonNull InterfaceC16697x4 interfaceC16697x4) {
        this.f47510a.add(interfaceC16697x4);
    }

    /* renamed from: b */
    public final void m54689b(@NonNull InterfaceC16697x4 interfaceC16697x4) {
        this.f47510a.remove(interfaceC16697x4);
    }

    /* renamed from: a */
    public final List<InterfaceC16697x4> m54687a() {
        return this.f47510a;
    }
}
