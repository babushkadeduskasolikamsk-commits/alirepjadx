package com.google.android.gms.internal.location;

import b00.C3170k;
import c10.AbstractBinderC3540g0;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* renamed from: com.google.android.gms.internal.location.y */
/* loaded from: classes5.dex */
public final class BinderC9208y extends AbstractBinderC3540g0 {

    /* renamed from: a */
    public final InterfaceC9200u f28894a;

    public BinderC9208y(InterfaceC9200u interfaceC9200u) {
        this.f28894a = interfaceC9200u;
    }

    /* renamed from: D2 */
    public final BinderC9208y m34692D2(C3170k c3170k) {
        this.f28894a.mo34677a(c3170k);
        return this;
    }

    @Override // c10.InterfaceC3542h0
    /* renamed from: E1 */
    public final void mo15518E1(LocationResult locationResult) {
        this.f28894a.zza().m14736c(new C9202v(this, locationResult));
    }

    /* renamed from: E2 */
    public final void m34693E2() {
        this.f28894a.zza().m14734a();
    }

    @Override // c10.InterfaceC3542h0
    /* renamed from: f */
    public final void mo15514f() {
        this.f28894a.zza().m14736c(new C9206x(this));
    }

    @Override // c10.InterfaceC3542h0
    /* renamed from: q0 */
    public final void mo15519q0(LocationAvailability locationAvailability) {
        this.f28894a.zza().m14736c(new C9204w(this, locationAvailability));
    }
}
