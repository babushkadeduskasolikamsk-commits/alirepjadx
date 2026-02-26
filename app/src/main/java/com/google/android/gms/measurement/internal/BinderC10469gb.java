package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.gb */
/* loaded from: classes5.dex */
public final class BinderC10469gb extends AbstractBinderC10415d5 {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f31698a;

    public BinderC10469gb(C10598oc c10598oc, AtomicReference atomicReference) {
        this.f31698a = atomicReference;
        Objects.requireNonNull(c10598oc);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10431e5
    /* renamed from: F0 */
    public final void mo36844F0(List list) {
        AtomicReference atomicReference = this.f31698a;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
