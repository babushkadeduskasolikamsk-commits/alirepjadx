package com.google.android.gms.internal.location;

import b00.C3170k;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;

/* renamed from: com.google.android.gms.internal.location.w */
/* loaded from: classes5.dex */
public final class C9204w implements C3170k.b {

    /* renamed from: a */
    public final /* synthetic */ LocationAvailability f28889a;

    public C9204w(BinderC9208y binderC9208y, LocationAvailability locationAvailability) {
        this.f28889a = locationAvailability;
    }

    @Override // b00.C3170k.b
    /* renamed from: a */
    public final /* synthetic */ void mo14739a(Object obj) {
        ((LocationCallback) obj).onLocationAvailability(this.f28889a);
    }

    @Override // b00.C3170k.b
    /* renamed from: b */
    public final void mo14740b() {
    }
}
