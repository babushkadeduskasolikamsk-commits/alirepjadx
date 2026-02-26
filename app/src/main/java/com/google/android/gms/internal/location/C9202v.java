package com.google.android.gms.internal.location;

import b00.C3170k;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;

/* renamed from: com.google.android.gms.internal.location.v */
/* loaded from: classes5.dex */
public final class C9202v implements C3170k.b {

    /* renamed from: a */
    public final /* synthetic */ LocationResult f28888a;

    public C9202v(BinderC9208y binderC9208y, LocationResult locationResult) {
        this.f28888a = locationResult;
    }

    @Override // b00.C3170k.b
    /* renamed from: a */
    public final /* synthetic */ void mo14739a(Object obj) {
        ((LocationCallback) obj).onLocationResult(this.f28888a);
    }

    @Override // b00.C3170k.b
    /* renamed from: b */
    public final void mo14740b() {
    }
}
