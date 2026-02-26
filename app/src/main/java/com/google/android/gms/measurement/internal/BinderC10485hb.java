package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.hb */
/* loaded from: classes5.dex */
public final class BinderC10485hb extends AbstractBinderC10463g5 {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f31758a;

    /* renamed from: g */
    public final /* synthetic */ C10598oc f31759g;

    public BinderC10485hb(C10598oc c10598oc, AtomicReference atomicReference) {
        this.f31758a = atomicReference;
        Objects.requireNonNull(c10598oc);
        this.f31759g = c10598oc;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10479h5
    /* renamed from: m2 */
    public final void mo36932m2(zzop zzopVar) {
        AtomicReference atomicReference = this.f31758a;
        synchronized (atomicReference) {
            this.f31759g.f31753a.mo36887a().m37588w().m37557b("[sgtm] Got upload batches from service. count", Integer.valueOf(zzopVar.f32567a.size()));
            atomicReference.set(zzopVar);
            atomicReference.notifyAll();
        }
    }
}
