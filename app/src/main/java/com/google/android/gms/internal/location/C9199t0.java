package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import b00.InterfaceC3154g;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.zzb;

/* renamed from: com.google.android.gms.internal.location.t0 */
/* loaded from: classes5.dex */
public final class C9199t0 extends AbstractC9160a implements InterfaceC9201u0 {
    public C9199t0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9201u0
    /* renamed from: F1 */
    public final void mo34686F1(PendingIntent pendingIntent) {
        Parcel parcelM34666u = m34666u();
        AbstractC9190p.m34682c(parcelM34666u, pendingIntent);
        m34665B2(6, parcelM34666u);
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9201u0
    /* renamed from: G1 */
    public final void mo34687G1(zzb zzbVar, PendingIntent pendingIntent, InterfaceC3154g interfaceC3154g) {
        Parcel parcelM34666u = m34666u();
        AbstractC9190p.m34682c(parcelM34666u, zzbVar);
        AbstractC9190p.m34682c(parcelM34666u, pendingIntent);
        AbstractC9190p.m34683d(parcelM34666u, interfaceC3154g);
        m34665B2(70, parcelM34666u);
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9201u0
    /* renamed from: h1 */
    public final void mo34688h1(zzdf zzdfVar) {
        Parcel parcelM34666u = m34666u();
        AbstractC9190p.m34682c(parcelM34666u, zzdfVar);
        m34665B2(59, parcelM34666u);
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9201u0
    /* renamed from: t2 */
    public final void mo34689t2(zzdb zzdbVar, InterfaceC3154g interfaceC3154g) {
        Parcel parcelM34666u = m34666u();
        AbstractC9190p.m34682c(parcelM34666u, zzdbVar);
        AbstractC9190p.m34683d(parcelM34666u, interfaceC3154g);
        m34665B2(89, parcelM34666u);
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9201u0
    /* renamed from: u0 */
    public final void mo34690u0(zzdb zzdbVar, LocationRequest locationRequest, InterfaceC3154g interfaceC3154g) {
        Parcel parcelM34666u = m34666u();
        AbstractC9190p.m34682c(parcelM34666u, zzdbVar);
        AbstractC9190p.m34682c(parcelM34666u, locationRequest);
        AbstractC9190p.m34683d(parcelM34666u, interfaceC3154g);
        m34665B2(88, parcelM34666u);
    }
}
